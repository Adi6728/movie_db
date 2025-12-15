package com.example.movies_db.data.repository

import com.example.movies_db.data.local.MovieDao
import com.example.movies_db.data.local.MovieEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import com.example.movies_db.data.remote.ApiService
import com.example.movies_db.domain.model.Movie
import com.example.movies_db.domain.repository.MovieRepository
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val movieDao: MovieDao
) : MovieRepository {

    override suspend fun getPopularMovies(page: Int): List<Movie> {
        // TODO: Call apiService.getPopularMovies() and map to Domain Movie
        return emptyList()
    }

    override fun getWatchlist(): Flow<List<Movie>> {
        // TODO: Call movieDao.getAllMovies() and map to Domain Movie
        return kotlinx.coroutines.flow.emptyFlow()
    }

    override suspend fun toggleWatchlist(movie: Movie) {
    try {
        // 1️⃣ Check if movie already exists in watchlist
        val isInWatchlist = movieDao.isMovieInWatchlist(movie.id)

        if (isInWatchlist) {
            // 2️⃣ Remove from watchlist
            movieDao.deleteMovieById(movie.id)
            return
        }

        // 3️⃣ Fetch full movie details if partial (search result)
        val fullMovie = if (
            movie.runtime == null ||
            movie.tagline.isNullOrBlank() ||
            movie.overview.isNullOrBlank()
        ) {
            apiService.getMovieDetails(movie.id)
        } else {
            movie
        }

        // 4️⃣ Fetch providers
        val providers = apiService.getMovieProviders(movie.id)

        // 5️⃣ Map to Room entity (include providers if needed)
        val entity = MovieEntity(
            id = fullMovie.id,
            title = fullMovie.title,
            overview = fullMovie.overview,
            runtime = fullMovie.runtime,
            tagline = fullMovie.tagline,
            posterPath = fullMovie.posterPath,
            backdropPath = fullMovie.backdropPath,
            providers = providers.joinToString(","),
            isWatchlisted = true
        )

        // 6️⃣ Save to Room
        movieDao.insertMovie(entity)

    } catch (e: Exception) {
        // 7️⃣ Proper error handling
        // Nothing is saved if an error occurs
        throw e
    }
}
dada  ad a