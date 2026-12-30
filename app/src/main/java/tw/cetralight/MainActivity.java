package tw.cetralight;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Insets;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.window.OnBackInvokedDispatcher;

import org.json.JSONObject;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class MainActivity extends Activity {
    private static final String PERMISSION = "tw.cetralight.action.USB_PERMISSION";
    private final Handler main = new Handler(Looper.getMainLooper());
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private WebView web;
    private FrameLayout parent;
    private LocalText labels;
    private CompactControls compact;
    private CetraUsb usb;
    private boolean loaded, foreground, busy;
    private int requestedId = -1;
    private String previous, lastWrite = "—";
    private int lastId = -1;

    private final BroadcastReceiver receiver = new BroadcastReceiver() {
        @Override public void onReceive(Context context, Intent intent) {
            if (PERMISSION.equals(intent.getAction()) && requestedId != -1) {
                // The immutable PendingIntent needs no device or permission extras.
                // Use the current OS grant for the device we actually requested.
                int id = requestedId;
                requestedId = -1;
                main.removeCallbacks(expire);
                CetraUsb.Target target = detect();
                if (target.sameDevice(id)) {
                    event("ready".equals(target.state) ? "granted" : "denied");
                }
            }
            update();
        }
    };

    private final Runnable expire = () -> {
        requestedId = -1;
        update();
    };

    // Some phones route ATTACHED only to apps with a default USB association.
    // Poll while visible too, so pairing never takes over the user's audio defaults.
    private final Runnable scan = new Runnable() {
        @Override public void run() {
            if (!foreground) return;
            update();
            main.postDelayed(this, 1600);
        }
    };

    // Older platforms lack receiver flags. The broadcast never supplies a trusted
    // grant or device: request results are always checked again with UsbManager.
    @SuppressLint("UnspecifiedRegisterReceiverFlag")
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        labels = new LocalText(this);
        usb = new CetraUsb((UsbManager) getSystemService(USB_SERVICE));
        IntentFilter filter = new IntentFilter(PERMISSION);
        filter.addAction(UsbManager.ACTION_USB_DEVICE_DETACHED);
        filter.addAction(UsbManager.ACTION_USB_DEVICE_ATTACHED);
        if (Build.VERSION.SDK_INT >= 33) registerReceiver(receiver, filter, RECEIVER_NOT_EXPORTED);
        else registerReceiver(receiver, filter);

        parent = new FrameLayout(this);
        parent.setBackgroundColor(0xff0b0c10);
        if (Build.VERSION.SDK_INT >= 30) edgeToEdge();
        setContentView(parent);
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(
                    OnBackInvokedDispatcher.PRIORITY_DEFAULT, this::back);
        }
        if (Build.VERSION.SDK_INT < 26) {
            useCompactControls();
        } else {
            try {
                web = new WebView(this);
                parent.addView(web, ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
                loadUi();
            } catch (RuntimeException | LinkageError missingWebView) {
                useCompactControls();
            }
        }
    }

    @android.annotation.TargetApi(30)
    private void edgeToEdge() {
        if (Build.VERSION.SDK_INT < 35) getWindow().setDecorFitsSystemWindows(false);
        parent.setOnApplyWindowInsetsListener((view, windowInsets) -> {
            Insets safe = windowInsets.getInsets(WindowInsets.Type.systemBars()
                    | WindowInsets.Type.displayCutout() | WindowInsets.Type.ime());
            view.setPadding(safe.left, safe.top, safe.right, safe.bottom);
            return WindowInsets.CONSUMED;
        });
    }

    private void releaseWebView() {
        if (web == null) return;
        parent.removeView(web);
        web.removeJavascriptInterface("Cetra");
        web.destroy();
        web = null;
    }

    private void useCompactControls() {
        if (isDestroyed() || compact != null) return;
        releaseWebView();
        compact = new CompactControls(this, labels, this::request, this::send, this::copyDetails);
        parent.addView(compact, ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        previous = null;
        loaded = true;
        update();
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface"})
    private void loadUi() {
        web.setBackgroundColor(0xff0b0c10);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setAllowFileAccess(false); // android_asset remains available.
        s.setAllowContentAccess(false);
        s.setBlockNetworkLoads(true);
        s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        web.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return true;
            }
            @Override public boolean onRenderProcessGone(WebView view,
                    android.webkit.RenderProcessGoneDetail detail) {
                if (view == web) useCompactControls();
                return true;
            }

            @Override public void onPageFinished(WebView view, String url) {
                if (view != web || !"file:///android_asset/index.html".equals(url)) return;
                view.evaluateJavascript("typeof window.onUsb === 'function' && window.uiReady === true",
                        ok -> {
                            if (view == web && "false".equals(ok)) useCompactControls();
                        });
                loaded = true;
                previous = null;
                update();
            }
        });
        web.addJavascriptInterface(new Controls(), "Cetra");
        web.loadUrl("file:///android_asset/index.html");
    }

    private CetraUsb.Target detect() {
        try {
            return usb.find();
        } catch (RuntimeException e) {
            return new CetraUsb.Target("unavailable", null, null, "");
        }
    }

    private String diagnostics(CetraUsb.Target t) {
        return t.details() + "\nLast transfer  " + lastWrite;
    }

    private void update() {
        if (!loaded || isDestroyed()) return;
        CetraUsb.Target t = detect();
        int id = t.device == null ? -1 : t.device.getDeviceId();
        if (lastId != id) {
            lastId = id;
            lastWrite = "—";
        }
        if (requestedId != -1 && id != requestedId) {
            requestedId = -1;
            main.removeCallbacks(expire);
        }
        String state = requestedId != -1 ? "requesting" : t.state;
        String call = "window.onUsb(" + JSONObject.quote(state) + ","
                + JSONObject.quote(diagnostics(t)) + "," + busy + ")";
        if (!call.equals(previous)) {
            previous = call;
            if (compact != null) compact.update(state, diagnostics(t), busy);
            else if (web != null) web.evaluateJavascript(call, null);
        }
    }

    private void event(String code) {
        if (loaded && !isDestroyed()) {
            if (compact != null) compact.event(code);
            else if (web != null) web.evaluateJavascript("window.onUsbEvent(" + JSONObject.quote(code) + ")", null);
        }
    }

    private void request() {
        if (!foreground || requestedId != -1 || busy) return;
        CetraUsb.Target t = detect();
        if ("permission".equals(t.state)) {
            try {
                requestedId = t.device.getDeviceId();
                Intent result = new Intent(PERMISSION).setPackage(getPackageName());
                PendingIntent reply = PendingIntent.getBroadcast(this, requestedId, result,
                        PendingIntent.FLAG_CANCEL_CURRENT | (Build.VERSION.SDK_INT >= 23
                                ? PendingIntent.FLAG_IMMUTABLE : 0));
                main.postDelayed(expire, 60000);
                usb.manager.requestPermission(t.device, reply);
            } catch (RuntimeException e) {
                requestedId = -1;
                main.removeCallbacks(expire);
                event("denied");
            }
        }
        update();
    }

    private void send(int effect, int rgb, int brightness) {
        if (!foreground || busy || requestedId != -1) return;
        CetraUsb.Target t = detect();
        if (!"ready".equals(t.state) || !t.sameDevice(lastId)) {
            update();
            event("disconnected");
            return;
        }
        int id = lastId;
        busy = true;
        update();
        io.execute(() -> {
            String outcome;
            try {
                outcome = usb.send(id, effect, rgb, brightness);
            } catch (SecurityException e) {
                outcome = "denied";
            } catch (RuntimeException e) {
                outcome = "failed";
            }
            String result = outcome;
            main.post(() -> {
                if (isDestroyed()) return;
                busy = false;
                boolean same = detect().sameDevice(id);
                if (same) lastWrite = result;
                update();
                event(same ? result : "disconnected");
            });
        });
    }

    // Narrow interface for the bundled UI. No URLs, raw packets or arbitrary USB IDs.
    private final class Controls {
        @JavascriptInterface public void refresh() {
            main.post(MainActivity.this::update);
        }
        @JavascriptInterface public void requestUsb() {
            main.post(MainActivity.this::request);
        }
        @JavascriptInterface public void apply(int effect, int rgb, int brightness) {
            main.post(() -> send(effect, rgb, brightness));
        }
        @JavascriptInterface public String strings() {
            return labels.json();
        }
        @JavascriptInterface public void copyDetails() {
            main.post(MainActivity.this::copyDetails);
        }
    }

    private void copyDetails() {
        if (!foreground) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
        if (clipboard == null) return;
        clipboard.setPrimaryClip(ClipData.newPlainText("Cetra Light", diagnostics(detect())));
        event("copied");
    }

    @Override protected void onResume() {
        super.onResume();
        foreground = true;
        if (web != null) web.onResume();
        main.post(scan);
    }

    @Override protected void onPause() {
        foreground = false;
        main.removeCallbacks(scan);
        if (web != null) web.onPause();
        super.onPause();
    }

    // Only called by the platform up to Android 12. Android 13+ registers above.
    @SuppressLint("GestureBackNavigation")
    @Override public void onBackPressed() { back(); }

    private void back() {
        if (!loaded || web == null) { finish(); return; }
        web.evaluateJavascript("window.dismissSheet()", handled -> {
            if (!"true".equals(handled)) finish();
        });
    }

    @Override protected void onDestroy() {
        foreground = loaded = false;
        main.removeCallbacksAndMessages(null);
        io.shutdownNow();
        unregisterReceiver(receiver);
        releaseWebView();
        super.onDestroy();
    }
}
