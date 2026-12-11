
package com.kumpas.mobile.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kumpas.mobile.ui.theme.*

@Composable
fun CalibrationMetricsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(
                text = "Calibration Metrics",
                color = TextPrimary,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Track your personalized model's performance and calibration progress.",
                color = TextSecondary,
                fontSize = 13.sp,
                lineHeight = 18.sp
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            StatusLabel(
                text = "Calibration active",
                color = Color(0xFF009B78)
            )

            StatusLabel(
                text = "Camera active",
                color = PrimaryPurple
            )
        }

        ProfileStatusCard()

        MetricCard(
            title = "Overall Accuracy",
            value = "92%",
            subtitle = "↗ 22% improvement",
            subtitleColor = Color(0xFF00B98B)
        )

        MetricCard(
            title = "Target Accuracy",
            value = "90%"
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MetricCard(
                title = "Predicted Total Samples",
                value = "30",
                subtitle = "Based on initial analysis",
                modifier = Modifier.weight(1f)
            )

            MetricCard(
                title = "Observed Samples Needed",
                value = "26",
                subtitle = "To reach target accuracy",
                modifier = Modifier.weight(1f)
            )
        }

        AccuracyChartCard()

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun StatusLabel(
    text: String,
    color: Color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Box(
            modifier = Modifier
                .size(7.dp)
                .background(color, RoundedCornerShape(50))
        )

        Text(
            text = text,
            color = color,
            fontSize = 10.sp
        )
    }
}

@Composable
private fun ProfileStatusCard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                LightPurple,
                RoundedCornerShape(18.dp)
            )
            .padding(15.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Last updated: Today, 10:45 AM",
                color = TextSecondary,
                fontSize = 10.sp
            )

            Text(
                text = "● Active",
                color = Color(0xFF009B78),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .background(
                        Color(0xFFC9F3E5),
                        RoundedCornerShape(20.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            )
        }

        Text(
            text = "♙  Signing Profile SP-001",
            color = TextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )

        Text(
            text = "✓  Great! Calibration Complete",
            color = Color(0xFF00B98B),
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Your personalized model has been successfully updated. Enjoy a more accurate and natural translation experience.",
            color = TextSecondary,
            fontSize = 10.sp,
            lineHeight = 15.sp
        )
    }
}

@Composable
private fun MetricCard(
    title: String,
    value: String,
    subtitle: String? = null,
    subtitleColor: Color = TextSecondary,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .border(
                1.dp,
                BorderLight,
                RoundedCornerShape(17.dp)
            )
            .background(
                SurfaceWhite,
                RoundedCornerShape(17.dp)
            )
            .padding(15.dp),
        verticalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        Text(
            text = title,
            color = TextPrimary,
            fontSize = 11.sp,
            lineHeight = 15.sp
        )

        Text(
            text = value,
            color = PrimaryPurple,
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold
        )

        if (subtitle != null) {
            Text(
                text = subtitle,
                color = subtitleColor,
                fontSize = 10.sp,
                lineHeight = 14.sp
            )
        }
    }
}

@Composable
private fun AccuracyChartCard() {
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
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "♧  Accuracy: Number of Calibration Samples",
            color = TextPrimary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Last calibration session  ⌄",
            color = TextPrimary,
            fontSize = 10.sp,
            modifier = Modifier.align(Alignment.End)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            LegendItem(
                color = PrimaryPurple,
                text = "Model accuracy"
            )

            LegendItem(
                color = Color(0xFF00B98B),
                text = "Target accuracy"
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Box(
                modifier = Modifier
                    .width(14.dp)
                    .height(2.dp)
                    .background(Color(0xFF4385FF))
            )

            Text(
                text = "Predicted requirement",
                color = TextPrimary,
                fontSize = 9.sp
            )
        }

        AccuracyChart()

        Text(
            text = "Number of samples",
            color = TextSecondary,
            fontSize = 9.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
private fun LegendItem(
    color: Color,
    text: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Box(
            modifier = Modifier
                .width(12.dp)
                .height(2.dp)
                .background(color)
        )

        Text(
            text = text,
            color = TextSecondary,
            fontSize = 9.sp
        )
    }
}

@Composable
private fun AccuracyChart() {
    val gridColor = Color(0xFFDCE1ED)
    val modelColor = PrimaryPurple
    val targetColor = Color(0xFF00B98B)
    val predictionColor = Color(0xFF4385FF)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(170.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 30.dp, end = 8.dp, top = 8.dp, bottom = 22.dp)
        ) {
            val chartWidth = size.width
            val chartHeight = size.height

            fun x(sample: Float) = chartWidth * sample / 30f
            fun y(accuracy: Float) =
                chartHeight * (1f - (accuracy - 60f) / 40f)

            val levels = listOf(60f, 70f, 80f, 90f, 100f)

            levels.forEach { level ->
                drawLine(
                    color = gridColor,
                    start = androidx.compose.ui.geometry.Offset(
                        0f,
                        y(level)
                    ),
                    end = androidx.compose.ui.geometry.Offset(
                        chartWidth,
                        y(level)
                    ),
                    strokeWidth = 1.dp.toPx()
                )
            }

            drawLine(
                color = targetColor,
                start = androidx.compose.ui.geometry.Offset(
                    0f,
                    y(90f)
                ),
                end = androidx.compose.ui.geometry.Offset(
                    chartWidth,
                    y(90f)
                ),
                strokeWidth = 1.5.dp.toPx()
            )

            val samples = listOf(
                0f to 63f,
                3f to 76f,
                6f to 83f,
                9f to 87f,
                12f to 89f,
                15f to 90f,
                18f to 91f,
                22f to 91.5f,
                26f to 92f
            )

            val modelPath = Path()

            samples.forEachIndexed { index, point ->
                val pointX = x(point.first)
                val pointY = y(point.second)

                if (index == 0) {
                    modelPath.moveTo(pointX, pointY)
                } else {
                    modelPath.lineTo(pointX, pointY)
                }
            }

            drawPath(
                path = modelPath,
                color = modelColor,
                style = androidx.compose.ui.graphics.drawscope.Stroke(
                    width = 2.dp.toPx()
                )
            )

            samples.forEach { point ->
                drawCircle(
                    color = modelColor,
                    radius = 2.dp.toPx(),
                    center = androidx.compose.ui.geometry.Offset(
                        x(point.first),
                        y(point.second)
                    )
                )
            }

            val predictedX = x(30f)

            drawLine(
                color = predictionColor,
                start = androidx.compose.ui.geometry.Offset(
                    predictedX,
                    0f
                ),
                end = androidx.compose.ui.geometry.Offset(
                    predictedX,
                    chartHeight
                ),
                strokeWidth = 1.dp.toPx()
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .fillMaxHeight()
                .padding(vertical = 2.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            listOf("100%", "90%", "80%", "70%", "60%").forEach {
                Text(
                    text = it,
                    color = TextSecondary,
                    fontSize = 8.sp
                )
            }
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(start = 30.dp, end = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            listOf("0", "5", "10", "15", "20", "25", "30").forEach {
                Text(
                    text = it,
                    color = TextSecondary,
                    fontSize = 8.sp
                )
            }
        }

        Text(
            text = "92% accuracy",
            color = Color.White,
            fontSize = 8.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .background(
                    Navy,
                    RoundedCornerShape(5.dp)
                )
                .padding(horizontal = 6.dp, vertical = 4.dp)
        )
    }
}
