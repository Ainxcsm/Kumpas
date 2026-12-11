package com.kumpas.mobile.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kumpas.mobile.ui.components.CameraPreview
import com.kumpas.mobile.ui.theme.*

private enum class MessageSender {
    Signer,
    Worker
}

private data class ConversationMessage(
    val sender: MessageSender,
    val text: String
)

@Composable
fun TranslationScreen() {
    var replyText by remember { mutableStateOf("") }
    val messages = remember {
        mutableStateListOf(
            ConversationMessage(
                MessageSender.Signer,
                "Can you help me?"
            ),
            ConversationMessage(
                MessageSender.Worker,
                "Yes, how can I help you?"
            )
        )
    }

    val conversationScrollState = rememberScrollState()

    LaunchedEffect(messages.size) {
        conversationScrollState.animateScrollTo(
            conversationScrollState.maxValue
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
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

        Column(
            modifier = Modifier
                .weight(1f, fill = false)
                .fillMaxWidth()
                .verticalScroll(conversationScrollState),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            messages.forEach { message ->
                ConversationBubble(message)
            }

            Text(
                text = "Ready for the next sign",
                color = PrimaryPurple,
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 4.dp, bottom = 2.dp)
            )
        }

        MessageComposer(
            message = replyText,
            onMessageChange = { replyText = it },
            onSend = {
                val trimmedMessage = replyText.trim()
                if (trimmedMessage.isNotEmpty()) {
                    messages.add(
                        ConversationMessage(
                            MessageSender.Worker,
                            trimmedMessage
                        )
                    )
                    replyText = ""
                }
            }
        )
    }
}

@Composable
private fun ConversationBubble(message: ConversationMessage) {
    val isSigner = message.sender == MessageSender.Signer
    val bubbleColor = if (isSigner) LightPurple else Color(0xFFD7F7F2)
    val label = if (isSigner) "Signer · English" else "Reply"

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isSigner) {
            Arrangement.Start
        } else {
            Arrangement.End
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(if (isSigner) 0.92f else 0.92f)
                .background(
                    bubbleColor,
                    RoundedCornerShape(20.dp)
                )
                .padding(horizontal = 16.dp, vertical = 13.dp),
            horizontalAlignment = if (isSigner) {
                Alignment.Start
            } else {
                Alignment.End
            },
            verticalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            Text(
                text = label,
                color = if (isSigner) PrimaryPurple else Color(0xFF075B5B),
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = message.text,
                color = TextPrimary,
                fontSize = 19.sp,
                fontWeight = FontWeight.Medium,
                lineHeight = 25.sp
            )
        }
    }
}

@Composable
private fun MessageComposer(
    message: String,
    onMessageChange: (String) -> Unit,
    onSend: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                Color(0xFFB9B8C7),
                RoundedCornerShape(15.dp)
            )
            .background(
                Color.White,
                RoundedCornerShape(15.dp)
            )
            .padding(start = 15.dp, end = 7.dp, top = 7.dp, bottom = 7.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        BasicTextField(
            value = message,
            onValueChange = onMessageChange,
            modifier = Modifier
                .weight(1f)
                .defaultMinSize(minHeight = 34.dp)
                .padding(vertical = 7.dp),
            textStyle = TextStyle(
                color = TextPrimary,
                fontSize = 16.sp
            ),
            decorationBox = { innerTextField ->
                Box {
                    if (message.isEmpty()) {
                        Text(
                            text = "Reply...",
                            color = TextSecondary,
                            fontSize = 16.sp
                        )
                    }
                    innerTextField()
                }
            }
        )

        Button(
            onClick = onSend,
            enabled = message.isNotBlank(),
            modifier = Modifier.size(46.dp),
            contentPadding = PaddingValues(0.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = PrimaryPurple,
                disabledContainerColor = PrimaryPurple.copy(alpha = 0.45f)
            )
        ) {
            Text(
                text = "↑",
                color = Color.White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
