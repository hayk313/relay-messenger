package com.haykbaghdasaryan.relay.core.data.repository

import com.haykbaghdasaryan.relay.core.model.Chat
import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    /** Chats sorted by most recent message first. */
    fun observeChats(): Flow<List<Chat>>
}
