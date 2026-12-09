package com.haykbaghdasaryan.relay.feature.chatlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.haykbaghdasaryan.relay.core.data.repository.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatListViewModel @Inject constructor(
    chatRepository: ChatRepository,
) : ViewModel() {

    val uiState: StateFlow<ChatListUiState> = chatRepository.observeChats()
        .map { chats -> ChatListUiState(isLoading = false, chats = chats.map { it.toItemUi() }) }
        .stateIn(
            scope = viewModelScope,
            // Keep the upstream alive across configuration changes, stop it when the screen is gone.
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
            initialValue = ChatListUiState(),
        )

    private val effectChannel = Channel<ChatListEffect>(Channel.BUFFERED)
    val effects: Flow<ChatListEffect> = effectChannel.receiveAsFlow()

    fun onIntent(intent: ChatListIntent) {
        when (intent) {
            is ChatListIntent.ChatClicked -> viewModelScope.launch {
                effectChannel.send(ChatListEffect.OpenChat(intent.chatId))
            }
        }
    }

    private companion object {
        const val STOP_TIMEOUT_MILLIS = 5_000L
    }
}
