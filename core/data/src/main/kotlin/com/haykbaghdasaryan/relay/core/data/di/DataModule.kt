package com.haykbaghdasaryan.relay.core.data.di

import com.haykbaghdasaryan.relay.core.data.repository.ChatRepository
import com.haykbaghdasaryan.relay.core.data.repository.FakeChatRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal interface DataModule {
    @Binds
    @Singleton
    fun bindChatRepository(impl: FakeChatRepository): ChatRepository
}
