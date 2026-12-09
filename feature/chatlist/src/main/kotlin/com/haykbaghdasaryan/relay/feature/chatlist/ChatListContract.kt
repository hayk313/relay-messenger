package com.haykbaghdasaryan.relay.feature.chatlist

import com.haykbaghdasaryan.relay.core.model.Chat
import kotlin.time.Instant

/** Everything the chat list screen renders. */
data class ChatListUiState(
    val isLoading: Boolean = true,
    val chats: List<ChatItemUi> = emptyList(),
)

data class ChatItemUi(
    val id: String,
    val title: String,
    val initials: String,
    val lastMessage: String,
    val lastMessageAt: Instant,
    val unreadCount: Int,
)

/** User actions sent from the UI to the ViewModel. */
sealed interface ChatListIntent {
    data class ChatClicked(val chatId: String) : ChatListIntent
}

/** One-off events the UI handles once (navigation, snackbars). */
sealed interface ChatListEffect {
    data class OpenChat(val chatId: String) : ChatListEffect
}

internal fun Chat.toItemUi() = ChatItemUi(
    id = id,
    title = title,
    initials = title.split(' ')
        .filter { it.isNotBlank() }
        .take(2)
        .joinToString("") { it.first().uppercase() },
    lastMessage = lastMessage,
    lastMessageAt = lastMessageAt,
    unreadCount = unreadCount,
)
