package com.liskovsoft.youtubeapi.next.v2.gen

import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** The player buttons of a TV /next answer: the list of typed buttons wins over the older named ones. */
class ButtonStateTest {
    private fun buttons(json: String) = Gson().fromJson(json, ButtonStateItem::class.java)

    @Test
    fun subscribedComesFromTheSubscribeButton() {
        val item = buttons("""{
            "subscribeButton": {"toggleButtonRenderer": {"isToggled": false}},
            "buttons": [{"type": "TRANSPORT_CONTROLS_BUTTON_TYPE_SUBSCRIBE",
                "button": {"subscribeButtonRenderer": {"subscribed": true, "channelId": "UC1"}}}]}""")

        assertEquals(true, item.isSubscribeToggled())
    }

    @Test
    fun olderAnswerStillWorks() {
        assertEquals(true, buttons("""{"subscribeButton": {"toggleButtonRenderer": {"isToggled": true}}}""").isSubscribeToggled())
        assertNull(buttons("{}").isSubscribeToggled())
    }
}
