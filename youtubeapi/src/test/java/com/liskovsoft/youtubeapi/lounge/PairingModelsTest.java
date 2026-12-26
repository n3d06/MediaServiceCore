package com.liskovsoft.youtubeapi.lounge;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import android.app.Application;

import com.liskovsoft.googlecommon.common.converters.regexp.typeadapter.RegExpTypeAdapter;
import com.liskovsoft.youtubeapi.lounge.models.bind.PairingCodeV2;
import com.liskovsoft.youtubeapi.lounge.models.bind.ScreenIdV2;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

/** The pairing answers as the phone's Add device screen reads them. No network. */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28, manifest = Config.NONE, application = Application.class)
public class PairingModelsTest {
    @Test
    public void pairingCodeIsReadFromPlainText() {
        assertEquals("836 172 621 048", this.<PairingCodeV2>read(PairingCodeV2.class, "836172621048").getPairingCode());
        assertEquals("836 172 621 048", this.<PairingCodeV2>read(PairingCodeV2.class, "836172621048\n").getPairingCode());
    }

    @Test
    public void pairingCodeIsReadFromJson() {
        assertEquals("836 172 621 048",
                this.<PairingCodeV2>read(PairingCodeV2.class, "{\"code\": \"836172621048\"}").getPairingCode());
    }

    @Test
    public void screenIdSurvivesBeingStored() {
        ScreenIdV2 screen = read(ScreenIdV2.class, "{\"screenId\":\"abc123\",\"screenIdSecret\":\"Cix5+8/6w==\"}");
        ScreenIdV2 restored = ScreenIdV2.fromString(screen.toString());

        assertEquals("abc123", restored.getScreenId());
        assertEquals("Cix5+8/6w==", restored.getScreenIdSecret());
    }

    /** Stored by a version without the secret: dropped, so a new screen id is asked for. */
    @Test
    public void screenIdWithoutSecretIsNotRestored() {
        assertNull(ScreenIdV2.fromString("abc123"));
        assertNull(ScreenIdV2.fromString(null));
    }

    private <T> T read(Class<T> type, String body) {
        return new RegExpTypeAdapter<T>(type).read(new ByteArrayInputStream(body.getBytes(StandardCharsets.UTF_8)));
    }
}
