package com.haykbaghdasaryan.relay.feature.chatlist

import app.cash.turbine.test
import com.haykbaghdasaryan.relay.core.data.repository.ChatRepository
import com.haykbaghdasaryan.relay.core.model.Chat
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import kotlin.time.Instant

class ChatListViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = TestChatRepository()
    private val viewModel = ChatListViewModel(repository)

    @Test
    fun `starts loading, then shows mapped chats`() = runTest {
        viewModel.uiState.test {
            assertEquals(ChatListUiState(isLoading = true), awaitItem())

            repository.emit(listOf(anna, mom))

            assertEquals(
                ChatListUiState(
                    isLoading = false,
                    chats = listOf(
                        ChatItemUi("1", "Anna Petrosyan", "AP", "See you tomorrow!", time, 2),
                        ChatItemUi("2", "Mom", "M", "Did you eat?", time, 0),
                    ),
                ),
                awaitItem(),
            )
        }
    }

    @Test
    fun `empty repository shows empty, not loading`() = runTest {
        viewModel.uiState.test {
            skipItems(1) // initial loading state
            repository.emit(emptyList())
            assertEquals(ChatListUiState(isLoading = false, chats = emptyList()), awaitItem())
        }
    }

    @Test
    fun `clicking a chat emits OpenChat effect`() = runTest {
        viewModel.effects.test {
            viewModel.onIntent(ChatListIntent.ChatClicked("1"))
            assertEquals(ChatListEffect.OpenChat("1"), awaitItem())
        }
    }

    private class TestChatRepository : ChatRepository {
        private val chats = MutableSharedFlow<List<Chat>>(replay = 1)
        suspend fun emit(value: List<Chat>) = chats.emit(value)
        override fun observeChats(): Flow<List<Chat>> = chats
    }

    private companion object {
        val time = Instant.fromEpochSeconds(1_800_000_000)
        val anna = Chat("1", "Anna Petrosyan", "See you tomorrow!", time, unreadCount = 2)
        val mom = Chat("2", "Mom", "Did you eat?", time, unreadCount = 0)
    }
}
