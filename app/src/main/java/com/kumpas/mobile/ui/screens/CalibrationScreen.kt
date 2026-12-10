
package com.kumpas.mobile.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kumpas.mobile.ui.theme.*

@Composable
fun CalibrationScreen() {
    var isCalibrating by remember { mutableStateOf(true) }

    val progress = 0.40f
    val verifiedSamples = 12
    val predictedSamples = 30
    val additionalSamples = predictedSamples - verifiedSamples

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Automatic Calibration",
                color = TextPrimary,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Fine-tuning your recognition model to match the current visitor's unique signing style.",
                color = TextSecondary,
                fontSize = 11.sp,
                lineHeight = 15.sp
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            StatusIndicator("Calibration active", Color(0xFF009B75))
            StatusIndicator("Camera active", PrimaryPurple)
        }

        ProfileDetectionCard()

        CalibrationProgressCard(
            progress = progress,
            verifiedSamples = verifiedSamples,
            predictedSamples = predictedSamples,
            isCalibrating = isCalibrating
        )

        VerifiedSamplesCard(verifiedSamples)

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            SampleMetricCard(
                title = "Predicted Total Samples",
                value = predictedSamples.toString(),
                description = "Based on current performance",
                modifier = Modifier.weight(1f)
            )

            SampleMetricCard(
                title = "Estimated Additional Samples",
                value = additionalSamples.toString(),
                description = "To reach target accuracy (90%)",
                modifier = Modifier.weight(1f)
            )
        }

        RecognizedSignsCard()

        CalibrationInformationCard(
            isCalibrating = isCalibrating,
            onToggle = { isCalibrating = !isCalibrating }
        )

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "Last updated just now",
                color = TextSecondary,
                fontSize = 10.sp
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Profile: SP-001  ·  Auto-save enabled",
                    color = TextSecondary,
                    fontSize = 10.sp
                )

                Box(
                    modifier = Modifier
                        .size(7.dp)
                        .background(Color(0xFF009B75), CircleShape)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun StatusIndicator(
    label: String,
    color: Color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(7.dp)
                .background(color, CircleShape)
        )

        Text(
            text = label,
            fontSize = 10.sp,
            color = color,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun ProfileDetectionCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = LightPurple
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "SIGNING PROFILE DETECTION",
                    color = TextSecondary,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = "● Active",
                    color = Color(0xFF009B75),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .background(
                            Color(0xFFD4F6E9),
                            RoundedCornerShape(20.dp)
                        )
                        .padding(horizontal = 9.dp, vertical = 5.dp)
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "♙",
                    color = PrimaryPurple,
                    fontSize = 28.sp
                )

                Column {
                    Text(
                        text = "Existing signing profile matched",
                        color = TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Profile ID: SP-001   ·   Similarity: 92%",
                        color = TextSecondary,
                        fontSize = 10.sp
                    )
                }
            }

            Text(
                text = "Saved calibration has been loaded. We'll continue improving accuracy if needed.",
                color = TextSecondary,
                fontSize = 10.sp,
                lineHeight = 14.sp
            )
        }
    }
}

@Composable
private fun CalibrationProgressCard(
    progress: Float,
    verifiedSamples: Int,
    predictedSamples: Int,
    isCalibrating: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = LightPurple.copy(alpha = 0.65f)
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "CALIBRATING IN THE BACKGROUND...",
                    color = TextPrimary,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = if (isCalibrating) "In progress" else "Paused",
                    color = PrimaryPurple,
                    fontSize = 9.sp,
                    modifier = Modifier
                        .background(
                            LightPurple,
                            RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 9.dp, vertical = 5.dp)
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier.size(66.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxSize(),
                        color = PrimaryPurple,
                        strokeWidth = 4.dp,
                        trackColor = Color(0xFFDAD4FF)
                    )

                    Text(
                        text = "${(progress * 100).toInt()}%",
                        color = PrimaryPurple,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = if (isCalibrating) {
                        "Continue using the translator. We'll learn from your gestures and improve accuracy automatically."
                    } else {
                        "Calibration is paused. Resume when you're ready to continue."
                    },
                    color = TextSecondary,
                    fontSize = 10.sp,
                    lineHeight = 14.sp
                )
            }

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp),
                color = PrimaryPurple,
                trackColor = Color(0xFFDAD4FF)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "$verifiedSamples / $predictedSamples samples collected",
                    color = PrimaryPurple,
                    fontSize = 9.sp
                )

                Text(
                    text = "About 2 minutes remaining",
                    color = TextSecondary,
                    fontSize = 9.sp
                )
            }
        }
    }
}

@Composable
private fun VerifiedSamplesCard(samples: Int) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = SurfaceWhite
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            Text(
                text = "Verified Samples Collected",
                color = TextPrimary,
                fontSize = 11.sp
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = samples.toString(),
                    color = PrimaryPurple,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "samples",
                    color = TextSecondary,
                    fontSize = 10.sp
                )
            }

            LinearProgressIndicator(
                progress = { samples / 30f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp),
                color = PrimaryPurple,
                trackColor = Color(0xFFEAE6FF)
            )
        }
    }
}

@Composable
private fun SampleMetricCard(
    title: String,
    value: String,
    description: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = SurfaceWhite
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(
                text = title,
                color = TextPrimary,
                fontSize = 10.sp,
                lineHeight = 13.sp
            )

            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = value,
                    color = PrimaryPurple,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "samples",
                    color = TextSecondary,
                    fontSize = 9.sp
                )
            }

            Text(
                text = "ⓘ  $description",
                color = TextSecondary,
                fontSize = 9.sp,
                lineHeight = 12.sp
            )
        }
    }
}

@Composable
private fun RecognizedSignsCard() {
    val signs = listOf(
        "Hello",
        "Thank you",
        "Yes",
        "Help",
        "Good morning"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = SurfaceWhite
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Recognized Signs",
                    color = TextPrimary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Recent gestures",
                    color = TextSecondary,
                    fontSize = 9.sp
                )
            }

            signs.chunked(3).forEach { rowSigns ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    rowSigns.forEach { sign ->
                        Column(
                            modifier = Modifier.weight(1f),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(44.dp)
                                    .background(
                                        Color(0xFFEAE8F5),
                                        RoundedCornerShape(7.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "✋",
                                    fontSize = 23.sp
                                )
                            }

                            Text(
                                text = sign,
                                color = TextSecondary,
                                fontSize = 9.sp
                            )
                        }
                    }

                    repeat(3 - rowSigns.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            Text(
                text = "ⓘ  All recent samples passed the quality check.",
                color = TextSecondary,
                fontSize = 9.sp
            )
        }
    }
}

@Composable
private fun CalibrationInformationCard(
    isCalibrating: Boolean,
    onToggle: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = LightPurple
        )
    ) {
        Column(
            modifier = Modifier.padding(13.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "ⓘ  Verified samples help improve personalized recognition.",
                color = TextPrimary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 15.sp
            )

            Text(
                text = "Use a variety of gestures and keep your hands well lit. Your personalized model is saved automatically.",
                color = TextSecondary,
                fontSize = 10.sp,
                lineHeight = 14.sp
            )

            Button(
                onClick = onToggle,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(42.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = SurfaceWhite,
                    contentColor = PrimaryPurple
                )
            ) {
                Text(
                    text = if (isCalibrating) {
                        "Pause Calibration"
                    } else {
                        "Resume Calibration"
                    },
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
