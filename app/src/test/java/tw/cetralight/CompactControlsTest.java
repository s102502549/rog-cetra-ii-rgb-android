package tw.cetralight;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.Switch;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = {23, 25})
public class CompactControlsTest {
    private static <T extends View> T find(View root, Class<T> type) {
        if (root.getClass() == type) return type.cast(root);
        if (root instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) root;
            for (int i = 0; i < group.getChildCount(); i++) {
                T result = find(group.getChildAt(i), type);
                if (result != null) return result;
            }
        }
        return null;
    }

    @Test public void nativeUiRequiresAnExplicitApply() {
        try (ActivityController<MainActivity> controller =
                     Robolectric.buildActivity(MainActivity.class).setup()) {
            MainActivity activity = controller.get();
            assertNotNull(find(activity.findViewById(android.R.id.content), CompactControls.class));
            List<String> calls = new ArrayList<>();
            LocalText text = new LocalText(activity);
            CompactControls ui = new CompactControls(activity, text, () -> calls.add("request"),
                    (mode, color, brightness) -> calls.add(mode + "/" + color + "/" + brightness),
                    () -> calls.add("copy"));
            Button apply = find(ui, Button.class);
            ui.update("permission", "", false);
            assertEquals(text.get("grant"), apply.getText().toString());
            apply.performClick();
            assertEquals("request", calls.remove(0));
            ui.update("ready", "", false);
            ((RadioButton) ui.findViewById(4)).performClick();
            assertFalse(find(ui, SeekBar.class).isEnabled());
            ((RadioButton) ui.findViewById(2)).performClick();
            assertTrue(find(ui, SeekBar.class).isEnabled());
            assertTrue(calls.isEmpty());
            apply.performClick();
            assertEquals("2/" + 0xff304d + "/100", calls.remove(0));
            find(ui, Switch.class).performClick();
            ui.update("ready", "", true);
            assertFalse(apply.isEnabled());
            ui.update("ready", "", false);
            assertEquals(text.get("turnOff"), apply.getText().toString());
            assertTrue(calls.isEmpty());
            apply.performClick();
            assertEquals("0/" + 0xff304d + "/100", calls.remove(0));
        }
    }
}
