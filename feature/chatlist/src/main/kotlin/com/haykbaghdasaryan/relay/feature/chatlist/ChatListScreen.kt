package com.haykbaghdasaryan.relay.feature.chatlist

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Badge
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.haykbaghdasaryan.relay.core.designsystem.theme.RelayTheme
import kotlin.time.Clock
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.minutes

/** Stateful entry point: wires the ViewModel to [ChatListScreen]. */
@Composable
fun ChatListRoute(
    modifier: Modifier = Modifier,
    viewModel: ChatListViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val notImplementedMessage = stringResource(R.string.feature_chatlist_open_chat_not_implemented)

    LaunchedEffect(viewModel) {
        viewModel.effects.collect { effect ->
            when (effect) {
                // No chat screen yet; replace with navigation once it exists.
                is ChatListEffect.OpenChat -> snackbarHostState.showSnackbar(notImplementedMessage)
            }
        }
    }

    ChatListScreen(
        uiState = uiState,
        onIntent = viewModel::onIntent,
        modifier = modifier,
        snackbarHostState = snackbarHostState,
    )
}

/** Stateless chat list UI. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatListScreen(
    uiState: ChatListUiState,
    onIntent: (ChatListIntent) -> Unit,
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { TopAppBar(title = { Text(stringResource(R.string.feature_chatlist_title)) }) },
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { innerPadding ->
        val contentModifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
        when {
            uiState.isLoading -> Box(contentModifier, contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }

            uiState.chats.isEmpty() -> Box(contentModifier, contentAlignment = Alignment.Center) {
                Text(stringResource(R.string.feature_chatlist_empty))
            }

            else -> LazyColumn(contentModifier) {
                items(uiState.chats, key = { it.id }) { chat ->
                    ChatRow(
                        chat = chat,
                        onClick = { onIntent(ChatListIntent.ChatClicked(chat.id)) },
                    )
                }
            }
        }
    }
}

@Composable
private fun ChatRow(
    chat: ChatItemUi,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ListItem(
        modifier = modifier.clickable(onClick = onClick),
        leadingContent = { Avatar(initials = chat.initials) },
        supportingContent = { Text(chat.lastMessage, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        trailingContent = {
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(formatChatTime(chat.lastMessageAt), style = MaterialTheme.typography.labelSmall)
                if (chat.unreadCount > 0) {
                    Badge { Text(chat.unreadCount.toString()) }
                }
            }
        },
    ) {
        Text(chat.title, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
private fun Avatar(
    initials: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(48.dp)
            .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = initials,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
        )
    }
}

@Preview
@Composable
private fun ChatListScreenContentPreview() {
    val now = Clock.System.now()
    RelayTheme {
        ChatListScreen(
            uiState = ChatListUiState(
                isLoading = false,
                chats = listOf(
                    ChatItemUi("1", "Anna Petrosyan", "AP", "See you tomorrow!", now - 5.minutes, 2),
                    ChatItemUi("2", "Team Relay", "TR", "Build is green 🎉", now - 1.days, 0),
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun ChatListScreenLoadingPreview() {
    RelayTheme {
        ChatListScreen(uiState = ChatListUiState(isLoading = true), onIntent = {})
    }
}

@Preview
@Composable
private fun ChatListScreenEmptyPreview() {
    RelayTheme {
        ChatListScreen(uiState = ChatListUiState(isLoading = false), onIntent = {})
    }
}
