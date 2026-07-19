package net.chordify.domain_layer.usecases

import net.chordify.domain_layer.entities.Song
import net.chordify.domain_layer.entities.generic.ErrorTypes
import net.chordify.domain_layer.repository.SongsRepositoryInterface
import net.chordify.domain_layer.utilities.Result
import net.chordify.domain_layer.utilities.interactor.Interactor
import javax.inject.Inject

class GetSongsInteractor @Inject constructor(
    private val songsRepository: SongsRepositoryInterface
) : Interactor<Result<List<Song>, ErrorTypes>, GetSongsInteractor.RequestValues>() {

    override fun get(requestValues: RequestValues): Result<List<Song>, ErrorTypes> {
        val result = songsRepository.getSongs(requestValues.chord)
        return if (result.isEmpty()) Result.Failure(ErrorTypes.NOT_FOUND) else {
            Result.Success(result)
        }
    }

    class RequestValues(val chord: String): Interactor.RequestValues
}