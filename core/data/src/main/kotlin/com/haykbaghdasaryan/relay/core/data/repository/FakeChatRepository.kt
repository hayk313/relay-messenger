package com.haykbaghdasaryan.relay.core.data.repository

import com.haykbaghdasaryan.relay.core.model.Chat
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import kotlin.time.Clock
import kotlin.time.Duration
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds

/** In-memory stand-in until there is a real backend. Delays the first emission to simulate a network load. */
class FakeChatRepository @Inject constructor() : ChatRepository {

    override fun observeChats(): Flow<List<Chat>> = flow {
        delay(LOAD_DELAY)
        val now = Clock.System.now()
        emit(
            FAKE_CHATS
                .map { (id, title, message, age, unread) ->
                    Chat(id, title, message, lastMessageAt = now - age, unreadCount = unread)
                }
                .sortedByDescending { it.lastMessageAt },
        )
    }

    private data class FakeChat(
        val id: String,
        val title: String,
        val message: String,
        val age: Duration,
        val unread: Int,
    )

    private companion object {
        val LOAD_DELAY = 1.seconds

        val FAKE_CHATS = listOf(
            FakeChat("1", "Anna Petrosyan", "See you tomorrow!", 5.minutes, 2),
            FakeChat("2", "Team Relay", "Build is green 🎉", 2.hours, 0),
            FakeChat("3", "Mom", "Did you eat?", 3.hours, 1),
            FakeChat("4", "Davit Hakobyan", "Sent you the slides, take a look when you have a minute", 1.days, 0),
            FakeChat("5", "Football on Sundays", "Who's bringing the ball?", 2.days, 12),
            FakeChat("6", "Lilit", "Thanks a lot!", 4.days, 0),
            FakeChat("7", "Book Club", "Next one: The Master and Margarita", 9.days, 0),
            FakeChat("8", "Aram Grigoryan", "👍", 30.days, 0),
        )
    }
}
