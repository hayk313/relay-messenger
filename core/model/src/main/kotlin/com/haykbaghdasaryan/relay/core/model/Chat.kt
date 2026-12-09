package com.haykbaghdasaryan.relay.core.model

import kotlin.time.Instant

data class Chat(
    val id: String,
    val title: String,
    val lastMessage: String,
    val lastMessageAt: Instant,
    val unreadCount: Int,
)
