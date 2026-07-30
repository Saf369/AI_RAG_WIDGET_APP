package com.example.widget_app.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.widget_app.ui.theme.*
import kotlinx.coroutines.launch
import java.util.UUID

enum class MessageRole { USER, AGENT }

data class MessageSource(val title: String, val page: String? = null)

data class ChatMessage(
    val id: String = UUID.randomUUID().toString(),
    val text: String,
    val role: MessageRole,
    val timestamp: String,
    val sources: List<MessageSource> = emptyList(),
    val isError: Boolean = false
)

@Composable
fun ChatScreen(onBackClick: () -> Unit) {
    var inputText by remember { mutableStateOf("") }
    val messages = remember { mutableStateListOf<ChatMessage>() }
    var isThinking by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size, isThinking) {
        if (messages.isNotEmpty() || isThinking) {
            listState.scrollToItem(if (isThinking) messages.size else messages.size - 1)
        }
    }

    Scaffold(
        topBar = {
            ChatTopBar(onBackClick)
        },
        bottomBar = {
            BrutalistInputBar(
                value = inputText,
                onValueChange = { inputText = it },
                onSendClick = {
                    if (inputText.isNotBlank()) {
                        val userMsg = ChatMessage(
                            text = inputText,
                            role = MessageRole.USER,
                            timestamp = "10:42" // Mock timestamp
                        )
                        messages.add(userMsg)
                        inputText = ""
                        
                        // Mock Agent Response
                        scope.launch {
                            isThinking = true
                            kotlinx.coroutines.delay(2000)
                            isThinking = false
                            messages.add(
                                ChatMessage(
                                    text = "I HAVE ANALYZED YOUR TIMETABLE. YOU HAVE A GAP AT 2PM.",
                                    role = MessageRole.AGENT,
                                    timestamp = "10:43",
                                    sources = listOf(MessageSource("TIMETABLE.PDF", "P.2"))
                                )
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(BrutalWhite)
        ) {
            if (messages.isEmpty() && !isThinking) {
                ChatEmptyState(onPromptClick = { prompt ->
                    inputText = prompt
                })
            } else {
                LazyColumn(
                    state = listState,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    items(messages) { message ->
                        BrutalistChatBubble(message)
                    }
                    if (isThinking) {
                        item {
                            BrutalistThinkingIndicator()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ChatTopBar(onBackClick: () -> Unit) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .border(3.dp, BrutalBlack, RectangleShape)
                    .background(BrutalWhite)
                    .clickable { onBackClick() },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = BrutalBlack)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "ASSISTANT",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Black
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .background(BrutalBlack)
        )
    }
}

@Composable
fun BrutalistChatBubble(message: ChatMessage) {
    val isUser = message.role == MessageRole.USER
    val alignment = if (isUser) Alignment.End else Alignment.Start
    val bgColor = if (isUser) BrutalBlack else BrutalWhite
    val textColor = if (isUser) BrutalWhite else BrutalBlack
    val borderColor = if (message.isError) Color(0xFFFF3B30) else BrutalBlack

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = alignment
    ) {
        if (!isUser) {
            Box(
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .border(2.dp, BrutalBlack, RectangleShape)
                    .background(BrutalAccent)
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            ) {
                Text(
                    text = "AI",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Black
                )
            }
        }

        Box(
            modifier = Modifier
                .widthIn(max = 280.dp)
                .drawBehind {
                    drawRect(
                        color = BrutalBlack,
                        topLeft = Offset(6.dp.toPx(), 6.dp.toPx()),
                        size = size
                    )
                }
                .border(3.dp, borderColor, RectangleShape)
                .background(bgColor)
                .padding(16.dp)
        ) {
            Column {
                Text(
                    text = message.text.uppercase(),
                    color = textColor,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Black
                )
                
                if (message.isError) {
                    Spacer(modifier = Modifier.height(12.dp))
                    BrutalistButton(
                        text = "RETRY",
                        onClick = { /* Retry Action */ },
                        backgroundColor = Color(0xFFFF3B30),
                        shadowOffset = 3.dp
                    )
                }
            }
        }

        if (message.sources.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                message.sources.forEach { source ->
                    BrutalistSourceChip(source)
                }
            }
        }

        Text(
            text = message.timestamp,
            modifier = Modifier.padding(top = 4.dp),
            style = MaterialTheme.typography.labelLarge,
            color = Color.Gray,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun BrutalistSourceChip(source: MessageSource) {
    Box(
        modifier = Modifier
            .border(2.dp, BrutalAccent, RectangleShape)
            .background(BrutalWhite)
            .clickable { /* Expand Source */ }
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = "${source.title}${source.page?.let { " — $it" } ?: ""}".uppercase(),
            style = TextStyle(
                fontFamily = MaterialTheme.typography.labelLarge.fontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp
            )
        )
    }
}

@Composable
fun BrutalistThinkingIndicator() {
    val infiniteTransition = rememberInfiniteTransition(label = "thinking")
    val dotCount = 3
    
    val activeDot by infiniteTransition.animateValue(
        initialValue = 0,
        targetValue = dotCount,
        typeConverter = Int.VectorConverter,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 600
                0 at 0
                1 at 200
                2 at 400
                3 at 600
            },
            repeatMode = RepeatMode.Restart
        ),
        label = "dotAnimation"
    )

    Column(horizontalAlignment = Alignment.Start) {
        Box(
            modifier = Modifier
                .padding(bottom = 8.dp)
                .border(2.dp, BrutalBlack, RectangleShape)
                .background(BrutalAccent)
                .padding(horizontal = 8.dp, vertical = 2.dp)
        ) {
            Text(
                text = "AI",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Black
            )
        }

        Box(
            modifier = Modifier
                .drawBehind {
                    drawRect(
                        color = BrutalBlack,
                        topLeft = Offset(4.dp.toPx(), 4.dp.toPx()),
                        size = size
                    )
                }
                .border(3.dp, BrutalBlack, RectangleShape)
                .background(BrutalWhite)
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "THINKING",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Black
                )
                Spacer(modifier = Modifier.width(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(dotCount) { index ->
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .border(1.dp, BrutalBlack, RectangleShape)
                                .background(if (index < activeDot) BrutalBlack else BrutalWhite)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ChatEmptyState(onPromptClick: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "ASK ME ANYTHING ABOUT YOUR TIMETABLE OR WIDGETS",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Black,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
        Spacer(modifier = Modifier.height(32.dp))
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            BrutalistSuggestedPromptChip("WHAT'S NEXT ON MY SCHEDULE?", onPromptClick)
            BrutalistSuggestedPromptChip("SHOW FREE SLOTS TODAY", onPromptClick)
        }
    }
}

@Composable
fun BrutalistSuggestedPromptChip(text: String, onClick: (String) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .drawBehind {
                drawRect(
                    color = BrutalBlack,
                    topLeft = Offset(4.dp.toPx(), 4.dp.toPx()),
                    size = size
                )
            }
            .border(3.dp, BrutalBlack, RectangleShape)
            .background(BrutalWhite)
            .clickable { onClick(text) }
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Black
        )
    }
}

@Composable
fun BrutalistInputBar(
    value: String,
    onValueChange: (String) -> Unit,
    onSendClick: () -> Unit
) {
    Column {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .background(BrutalBlack)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(BrutalWhite)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .border(3.dp, BrutalBlack, RectangleShape)
                    .background(BrutalWhite)
                    .clickable { /* Attach Action */ },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Add, contentDescription = "Attach", tint = BrutalBlack)
            }
            
            Spacer(modifier = Modifier.width(12.dp))

            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp)
                    .border(3.dp, BrutalBlack, RectangleShape)
                    .background(BrutalWhite)
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                if (value.isEmpty()) {
                    Text(
                        text = "TYPE A MESSAGE",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Gray,
                        fontWeight = FontWeight.Black
                    )
                }
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    textStyle = MaterialTheme.typography.bodyLarge.copy(
                        color = BrutalBlack,
                        fontWeight = FontWeight.Black
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    cursorBrush = SolidColor(BrutalBlack),
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Characters,
                        imeAction = ImeAction.Send
                    )
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            val isSendEnabled = value.isNotBlank()
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .border(3.dp, if (isSendEnabled) BrutalBlack else Color.Gray, RectangleShape)
                    .background(if (isSendEnabled) BrutalAccent else Color.LightGray)
                    .clickable(enabled = isSendEnabled) { onSendClick() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "SEND",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Black,
                    color = if (isSendEnabled) BrutalBlack else Color.Gray
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChatScreenPreview() {
    BrutalistTheme {
        ChatScreen(onBackClick = {})
    }
}

@Preview(showBackground = true)
@Composable
fun ThinkingPreview() {
    BrutalistTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            BrutalistThinkingIndicator()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ErrorMessagePreview() {
    BrutalistTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            BrutalistChatBubble(
                ChatMessage(
                    text = "FAILED TO RESPOND",
                    role = MessageRole.AGENT,
                    timestamp = "10:45",
                    isError = true
                )
            )
        }
    }
}
