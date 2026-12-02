package com.lagradost.cloudstream.desktop.ui.screens.search

import com.lagradost.cloudstream3.MainAPI
import com.lagradost.cloudstream3.newMovieSearchResponse
import com.lagradost.cloudstream3.newSearchResponseList
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class ProviderSearchTest {
    @Test
    fun searchesPageOneForPaginatedProviders() = runBlocking {
        val api = object : MainAPI() {
            override suspend fun search(query: String, page: Int) =
                newSearchResponseList(listOf(newMovieSearchResponse("$query $page", "/title", fix = false)))
        }
        assertEquals("Dhurandar 1", searchProvider(api, "Dhurandar").single().name)
    }

    @Test
    fun alsoSearchesLegacyProviders() = runBlocking {
        val api = object : MainAPI() {
            override suspend fun search(query: String) =
                listOf(newMovieSearchResponse(query, "/title", fix = false))
        }
        assertEquals("Dhurandar", searchProvider(api, "Dhurandar").single().name)
    }

    @Test
    fun incompatiblePluginCannotAbortOtherSearches() = runBlocking {
        val api = object : MainAPI() {
            override suspend fun search(query: String): Nothing = throw NoSuchMethodError("incompatible plugin")
        }
        assertTrue(searchProvider(api, "Dhurandar").isEmpty())
    }

    @Test
    fun cancellingASearchPropagatesToTheCaller() {
        val api = object : MainAPI() {
            override suspend fun search(query: String): Nothing = throw CancellationException("cancelled")
        }
        assertFailsWith<CancellationException> { runBlocking { searchProvider(api, "Dhurandar") } }
    }
}
