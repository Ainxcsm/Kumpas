
package com.kumpas.mobile.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import com.kumpas.mobile.R
import com.kumpas.mobile.ui.components.CameraPreview
import com.kumpas.mobile.ui.theme.*

@Composable
fun TranslationScreen() {
    var workerMessage by remember {
        mutableStateOf("Yes, how can I help you?")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Translation",
                color = TextPrimary,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Sign naturally. Connect in real time.",
                color = TextSecondary,
                fontSize = 13.sp
            )
        }

        CameraPreview()

        TranslationCard()

        WorkerResponseCard(
            message = workerMessage,
            onMessageChange = {
                workerMessage = it
            },
            onClear = {
                workerMessage = ""
            }
        )

        Spacer(modifier = Modifier.height(4.dp))
    }
}

@Composable
private fun TranslationCard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                LightPurple,
                RoundedCornerShape(16.dp)
            )
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "English translation",
                color = TextPrimary,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = "◖))",
                color = PrimaryPurple,
                fontSize = 16.sp
            )
        }

        Text(
            text = "Can you help me?",
            color = TextPrimary,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Translated from sign language",
            color = TextSecondary,
            fontSize = 10.sp
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Color(0xFFDED9FF),
                    RoundedCornerShape(9.dp)
                )
                .padding(horizontal = 11.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            Text(
                text = "≋",
                color = PrimaryPurple,
                fontSize = 18.sp
            )

            Text(
                text = "Listening for the next sign...",
                color = PrimaryPurple,
                fontSize = 10.sp
            )
        }
    }
}

@Composable
private fun WorkerResponseCard(
    message: String,
    onMessageChange: (String) -> Unit,
    onClear: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                BorderLight,
                RoundedCornerShape(18.dp)
            )
            .background(
                SurfaceWhite,
                RoundedCornerShape(18.dp)
            )
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "Type your message",
            color = TextPrimary,
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold
        )

        BasicTextField(
            value = message,
            onValueChange = onMessageChange,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 64.dp)
                .background(
                    Color(0xFFF2EFFB),
                    RoundedCornerShape(11.dp)
                )
                .padding(14.dp),
            textStyle = TextStyle(
                color = Color(0xFF17152E),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            ),
            decorationBox = { innerTextField ->
                Box(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (message.isEmpty()) {
                        Text(
                            text = "Type your response...",
                            color = TextSecondary,
                            fontSize = 14.sp
                        )
                    }

                    innerTextField()
                }
            }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = onClear,
                modifier = Modifier
                    .weight(0.65f)
                    .height(46.dp),
                contentPadding = PaddingValues(4.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = PrimaryPurple
                )
            ) {
                Image(
                    painter = painterResource(id = R.drawable.trash),
                    contentDescription = "Clear message",
                    modifier = Modifier.size(22.dp)
                )
            }

            Button(
                onClick = {},
                modifier = Modifier
                    .weight(1.8f)
                    .height(46.dp),
                contentPadding = PaddingValues(4.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = LightPurple,
                    contentColor = PrimaryPurple
                )
            ) {
                Text(
                    text = "◖)) Speak",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
