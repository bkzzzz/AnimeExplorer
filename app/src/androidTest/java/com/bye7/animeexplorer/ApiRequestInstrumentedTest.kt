//test
package com.bye7.animeexplorer

import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.runBlocking
import org.junit.Test
import org.junit.runner.RunWith
import com.bye7.animeexplorer.data.remote.NetworkModule

@RunWith(AndroidJUnit4::class)
class ApiRequestInstrumentedTest {

    @Test
    fun fetchAnimeListAndLog() = runBlocking {
        val service = NetworkModule.jikanService
        try {
            val response = service.getAnimeList(query = null, page = 1)
            Log.d("ApiRequestTest", "Retrieved ${response.data.size} items, first title: ${response.data.firstOrNull()?.title}")
            assert(response.data.isNotEmpty())
        } catch (e: Exception) {
            Log.e("ApiRequestTest", "Request failed", e)
            throw e
        }
    }
}