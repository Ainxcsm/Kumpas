
package com.kumpas.mobile.ui.components

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner

@Composable
fun CameraPreview() {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var hasPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    var useFrontCamera by remember {
        mutableStateOf(true)
    }

    var cameraActive by remember {
        mutableStateOf(false)
    }

    var cameraError by remember {
        mutableStateOf(false)
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasPermission = granted
    }

    val previewView = remember {
        PreviewView(context).apply {
            scaleType = PreviewView.ScaleType.FILL_CENTER
            implementationMode = PreviewView.ImplementationMode.COMPATIBLE
        }
    }

    DisposableEffect(
        lifecycleOwner,
        previewView,
        hasPermission,
        useFrontCamera
    ) {
        var disposed = false
        var boundPreview: Preview? = null

        if (hasPermission) {
            cameraActive = false
            cameraError = false

            val cameraProviderFuture =
                ProcessCameraProvider.getInstance(context)

            val executor = ContextCompat.getMainExecutor(context)

            cameraProviderFuture.addListener({
                if (!disposed) {
                    try {
                        val cameraProvider = cameraProviderFuture.get()

                        val cameraSelector = if (useFrontCamera) {
                            CameraSelector.DEFAULT_FRONT_CAMERA
                        } else {
                            CameraSelector.DEFAULT_BACK_CAMERA
                        }

                        if (!cameraProvider.hasCamera(cameraSelector)) {
                            cameraError = true
                            cameraActive = false
                            return@addListener
                        }

                        val preview = Preview.Builder()
                            .build()
                            .also {
                                it.surfaceProvider = previewView.surfaceProvider
                            }

                        cameraProvider.unbindAll()

                        cameraProvider.bindToLifecycle(
                            lifecycleOwner,
                            cameraSelector,
                            preview
                        )

                        boundPreview = preview
                        cameraActive = true

                    } catch (exception: Exception) {
                        cameraActive = false
                        cameraError = true
                    }
                }
            }, executor)
        }

        onDispose {
            disposed = true

            boundPreview?.let {
                try {
                    ProcessCameraProvider
                        .getInstance(context)
                        .get()
                        .unbind(it)
                } catch (_: Exception) {
                    cameraActive = false
                }
            }
        }
    }

    val overlayColor = Color(0xB31B2A3B)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(4f / 3f)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF1B2A3B))
    ) {
        if (hasPermission) {
            AndroidView(
                factory = { previewView },
                modifier = Modifier.fillMaxSize()
            )

            Row(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .fillMaxWidth()
                    .padding(10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "● LIVE CAMERA",
                    modifier = Modifier
                        .background(
                            overlayColor,
                            RoundedCornerShape(50)
                        )
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = "↻ Switch",
                    modifier = Modifier
                        .background(
                            overlayColor,
                            RoundedCornerShape(50)
                        )
                        .clickable {
                            useFrontCamera = !useFrontCamera
                        }
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    color = Color.White,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(10.dp)
                    .background(
                        overlayColor,
                        RoundedCornerShape(8.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 9.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "● Hand detection pending",
                    color = Color(0xFF9CEFD4),
                    fontSize = 10.sp
                )

                Text(
                    text = when {
                        cameraError -> "Camera unavailable"
                        cameraActive && useFrontCamera -> "Front camera"
                        cameraActive -> "Back camera"
                        else -> "Starting camera..."
                    },
                    color = Color.White,
                    fontSize = 10.sp
                )
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Camera permission required",
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {
                        permissionLauncher.launch(
                            Manifest.permission.CAMERA
                        )
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6857FF)
                    )
                ) {
                    Text("Enable camera")
                }
            }
        }
    }
}
