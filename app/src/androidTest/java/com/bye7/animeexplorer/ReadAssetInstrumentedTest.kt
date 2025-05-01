package com.bye7.animeexplorer

import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ReadAssetInstrumentedTest {

    @Test
    fun readAnimeJsonAndLog() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val jsonText = context.assets.open("anime.json").bufferedReader().use { it.readText() }
        Log.d("ReadAssetTest", jsonText)
        assert(jsonText.isNotBlank())
    }
}