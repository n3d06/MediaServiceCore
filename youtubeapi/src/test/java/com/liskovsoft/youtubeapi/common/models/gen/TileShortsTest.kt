package com.liskovsoft.youtubeapi.common.models.gen

import com.google.gson.Gson
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** A TV tile with no Shorts badge or style, which only its reel overlay style tells apart. */
class TileShortsTest {
    private fun tile(command: String) = Gson().fromJson("""
        {"tileRenderer": {
            "style": "TILE_STYLE_YTLR_DEFAULT",
            "contentType": "TILE_CONTENT_TYPE_VIDEO",
            "contentId": "video",
            "onSelectCommand": $command
        }}
    """.trimIndent(), ItemWrapper::class.java)

    @Test
    fun tileWithTheShortsOverlayIsAShort() {
        assertTrue(tile("""{"reelWatchEndpoint": {"videoId": "video", "overlay": {"reelPlayerOverlayRenderer":
            {"style": "REEL_PLAYER_OVERLAY_STYLE_SHORTS"}}}}""").isShorts())
    }

    @Test
    fun tileOpeningTheWatchPageIsNot() {
        assertFalse(tile("""{"watchEndpoint": {"videoId": "video"}}""").isShorts())
    }
}
