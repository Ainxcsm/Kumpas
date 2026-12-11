
package com.kumpas.mobile.ui.screens

import android.speech.tts.TextToSpeech
import java.util.Locale
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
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
    var workerMessage by remember { mutableStateOf("") }

    val messages = remember {
        mutableStateListOf(
            ConversationMessage(MessageSender.Signer, "Hello, can you help me?"),
            ConversationMessage(MessageSender.Worker, "Yes, how can I help you?")
        )
    }

    val context = LocalContext.current
    var textToSpeech by remember { mutableStateOf<TextToSpeech?>(null) }
    var ttsReady by remember { mutableStateOf(false) }

    DisposableEffect(context) {
        lateinit var engine: TextToSpeech

        engine = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val result = engine.setLanguage(Locale.US)

                ttsReady = result != TextToSpeech.LANG_MISSING_DATA &&
                        result != TextToSpeech.LANG_NOT_SUPPORTED
            }
        }

        textToSpeech = engine

        onDispose {
            engine.stop()
            engine.shutdown()
            textToSpeech = null
            ttsReady = false
        }
    }

    val conversationScrollState = rememberLazyListState()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            conversationScrollState.animateScrollToItem(messages.lastIndex)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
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

        Text(
            text = "Conversation",
            color = TextPrimary,
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold
        )

        LazyColumn(
            state = conversationScrollState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .border(1.dp, BorderLight, RoundedCornerShape(16.dp))
                .background(SurfaceWhite, RoundedCornerShape(16.dp))
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(messages) { message ->
                MessageBubble(message)
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, BorderLight, RoundedCornerShape(16.dp))
                .background(SurfaceWhite, RoundedCornerShape(16.dp))
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            BasicTextField(
                value = workerMessage,
                onValueChange = { workerMessage = it },
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 44.dp, max = 100.dp)
                    .background(Color(0xFFF2EFFB), RoundedCornerShape(10.dp))
                    .padding(horizontal = 12.dp, vertical = 12.dp),
                textStyle = TextStyle(
                    color = TextPrimary,
                    fontSize = 14.sp
                ),
                decorationBox = { innerTextField ->
                    Box {
                        if (workerMessage.isEmpty()) {
                            Text(
                                text = "Type your response...",
                                color = TextSecondary,
                                fontSize = 13.sp
                            )
                        }
                        innerTextField()
                    }
                }
            )

            Button(
                onClick = {
                    val message = workerMessage.trim()

                    if (message.isNotEmpty()) {
                        textToSpeech?.speak(
                            message,
                            TextToSpeech.QUEUE_FLUSH,
                            null,
                            "KUMPAS_REPLY"
                        )
                    }
                },
                enabled = workerMessage.isNotBlank() && ttsReady,
                modifier = Modifier.height(44.dp),
                contentPadding = PaddingValues(horizontal = 12.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = LightPurple,
                    contentColor = PrimaryPurple,
                    disabledContainerColor = LightPurple.copy(alpha = 0.5f),
                    disabledContentColor = PrimaryPurple.copy(alpha = 0.5f)
                )
            ) {
                Text(
                    text = "◖)) Speak",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Button(
                onClick = {
                    val message = workerMessage.trim()

                    if (message.isNotEmpty()) {
                        messages.add(
                            ConversationMessage(
                                MessageSender.Worker,
                                message
                            )
                        )
                        workerMessage = ""
                    }
                },
                enabled = workerMessage.isNotBlank(),
                modifier = Modifier.size(44.dp),
                contentPadding = PaddingValues(0.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryPurple,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "↑",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun MessageBubble(message: ConversationMessage) {
    val isWorker = message.sender == MessageSender.Worker

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isWorker) {
            Arrangement.End
        } else {
            Arrangement.Start
        }
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 270.dp)
                .background(
                    color = if (isWorker) Color(0xFFDDF3F0) else LightPurple,
                    shape = RoundedCornerShape(14.dp)
                )
                .padding(horizontal = 13.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = if (isWorker) "Worker" else "Signer",
                color = if (isWorker) Color(0xFF247C72) else PrimaryPurple,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = message.text,
                color = TextPrimary,
                fontSize = 14.sp
            )
        }
    }
}
