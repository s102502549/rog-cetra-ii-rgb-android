package tw.cetralight;

import android.app.PendingIntent;
import android.content.Intent;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.os.Looper;
import android.view.ViewGroup;
import android.webkit.WebView;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import static org.robolectric.Shadows.shadowOf;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;
import org.robolectric.shadows.ShadowUsbManager;
import org.robolectric.shadows.ShadowWebView;

import java.time.Duration;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = {26, 30, 32, 33, 36})
public class MainActivityTest {
    @Test public void offlineUiSurvivesConnectGrantDetachAndBackground() throws Exception {
        try (ActivityController<MainActivity> controller =
                     Robolectric.buildActivity(MainActivity.class).setup()) {
            MainActivity activity = controller.get();
            ViewGroup content = activity.findViewById(android.R.id.content);
            WebView web = (WebView) ((ViewGroup) content.getChildAt(0)).getChildAt(0);
            ShadowWebView screen = shadowOf(web);
            String entryPoint = "file:///android_asset/index.html";
            assertEquals(entryPoint, screen.getLastLoadedUrl());
            assertNotNull(screen.getJavascriptInterface("Cetra"));
            assertTrue(web.getSettings().getBlockNetworkLoads());
            assertFalse(web.getSettings().getAllowFileAccess());
            assertFalse(web.getSettings().getAllowContentAccess());
            screen.getWebViewClient().onPageFinished(web, entryPoint);
            assertState(screen, "absent");

            ShadowUsbManager usb = shadowOf(activity.getSystemService(UsbManager.class));
            UsbDevice device = mock(UsbDevice.class);
            UsbInterface hid = mock(UsbInterface.class);
            when(device.getDeviceName()).thenReturn("Cetra II fixture");
            when(device.getVendorId()).thenReturn(0xb05);
            when(device.getProductId()).thenReturn(0x195a);
            when(device.getDeviceId()).thenReturn(19);
            when(device.getInterfaceCount()).thenReturn(1);
            when(device.getInterface(0)).thenReturn(hid);
            when(hid.getInterfaceClass()).thenReturn(3);
            when(hid.getId()).thenReturn(3);
            usb.addOrUpdateUsbDevice(device, false);
            assertState(screen, "permission");
            Object controls = screen.getJavascriptInterface("Cetra");
            // A broadcast alone must never become an authorization.
            Intent action = new Intent("tw.cetralight.action.USB_PERMISSION")
                    .setPackage(activity.getPackageName());
            int flags = PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_NO_CREATE;
            controls.getClass().getMethod("requestUsb").invoke(controls);
            assertState(screen, "requesting");
            PendingIntent refused = PendingIntent.getBroadcast(activity, 19, action, flags);
            assertNotNull(refused);
            refused.send();
            assertState(screen, "permission");

            controls.getClass().getMethod("requestUsb").invoke(controls);
            assertState(screen, "requesting");
            usb.addOrUpdateUsbDevice(device, true);
            PendingIntent granted = PendingIntent.getBroadcast(activity, 19, action, flags);
            assertNotNull(granted);
            granted.send();
            assertState(screen, "ready");
            assertTrue(screen.getLastEvaluatedJavascript().contains("0B05:195A"));
            controller.pause().stop();
            usb.removeUsbDevice(device);
            assertState(screen, "ready"); // no background polling
            controller.restart().start().resume();
            assertState(screen, "absent");
            assertTrue(screen.wasOnPauseCalled());
            assertTrue(screen.wasOnResumeCalled());
        }
    }

    private static void assertState(ShadowWebView screen, String expected) {
        shadowOf(Looper.getMainLooper()).idleFor(Duration.ofSeconds(2));
        String script = screen.getLastEvaluatedJavascript();
        assertTrue(script, script.startsWith("window.onUsb(\"" + expected + "\""));
    }
}
