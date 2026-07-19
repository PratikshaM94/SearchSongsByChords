package net.chordify.data_layer.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import net.chordify.data_layer.repository.SongsRepository
import net.chordify.domain_layer.repository.SongsRepositoryInterface
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryBindingsModule {

    @Binds
    @Singleton
    abstract fun bindSongsRepository(
        impl: SongsRepository
    ): SongsRepositoryInterface
}
