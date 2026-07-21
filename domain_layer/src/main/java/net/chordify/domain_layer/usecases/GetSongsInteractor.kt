package net.chordify.domain_layer.usecases

import net.chordify.domain_layer.entities.Song
import net.chordify.domain_layer.entities.generic.ErrorTypes
import net.chordify.domain_layer.repository.SongsRepositoryInterface
import net.chordify.domain_layer.utilities.Result
import net.chordify.domain_layer.utilities.failure
import net.chordify.domain_layer.utilities.success
import net.chordify.domain_layer.utilities.interactor.Interactor
import javax.inject.Inject

class GetSongsInteractor @Inject constructor(
    private val songsRepository: SongsRepositoryInterface
) : Interactor<Result<List<Song>, ErrorTypes>, GetSongsInteractor.RequestValues>() {

    override suspend fun get(requestValues: RequestValues): Result<List<Song>, ErrorTypes> {
        return when (val repoResult = songsRepository.getSongs(requestValues.chord)) {
            is Result.Failure -> repoResult
            is Result.Success -> {
                if (repoResult.result.isEmpty()) failure(ErrorTypes.NOT_FOUND)
                else success(repoResult.result)
            }
        }
    }

    class RequestValues(val chord: String): Interactor.RequestValues
}