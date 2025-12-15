package com.example.movies_db.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.Worker
import androidx.work.WorkerParameters
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import com.example.movies_db.repository.MovieRepository

@HiltWorker
class MovieSyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val repository: MovieRepository
) : Worker(context, params) {

    override fun doWork(): Result {
        repository.syncMovies()
        return Result.success()
    }
}
