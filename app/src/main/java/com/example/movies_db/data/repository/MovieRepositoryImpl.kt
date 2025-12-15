package com.example.movies_db.data.repository

import android.content.Context
import coil.ImageLoader
import coil.request.ImageRequest
import com.example.movies_db.data.local.WatchlistDao
import com.example.movies_db.data.model.Movie
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val watchlistDao: WatchlistDao,
    private val context: Context
) : MovieRepository {

    override suspend fun saveMovieToWatchlist(movie: Movie) {

        watchlistDao.insert(movie)


        val imageLoader = ImageLoader(context)


        val request = ImageRequest.Builder(context)
            .data(movie.posterUrl)
            .diskCacheKey(movie.posterUrl)
            .build()


        imageLoader.enqueue(request)
    }
}
