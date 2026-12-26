package com.liskovsoft.youtubeapi.track

import android.app.Application
import com.liskovsoft.googlecommon.common.helpers.RetrofitHelper
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.ConscryptMode

/**
 * The watch time ping YouTube keeps the resume position of (see TrackingApi#updateWatchTime). Built, not sent.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28], manifest = Config.NONE, application = Application::class)
@ConscryptMode(ConscryptMode.Mode.OFF)
class TrackingApiFinalPingTest {
    @Test
    fun theWatchTimePingEndsTheSession() {
        val api = RetrofitHelper.create(TrackingApi::class.java)
        val url = api.updateWatchTime("video", 600f, 100f, 160f, 160f, "cpn", "ei", "vm", "of").request().url

        assertEquals("1", url.queryParameter("final"))
        assertEquals("160.0", url.queryParameter("et"))
        assertEquals("160.0", url.queryParameter("cmt"))
    }
}
