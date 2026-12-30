package tw.cetralight;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;

import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Locale;

/** Native controller for Android 5–7 and devices with an unavailable or outdated WebView. */
final class CompactControls extends ScrollView {
    interface Sender {
        void send(int mode, int color, int brightness);
    }

    private final LinearLayout body;
    private final LocalText labels;
    private final SharedPreferences prefs;
    private final Switch light;
    private final RadioGroup modes;
    private final SeekBar[] bars = new SeekBar[4];
    private final TextView[] values = new TextView[4];
    private final TextView status, preview, guide;
    private final Button action;
    private final String[] controls;
    private final Sender send;
    private String state = "absent", diagnostics = "";
    private boolean busy;

    CompactControls(Activity activity, LocalText labels, Runnable request, Sender send, Runnable copy) {
        super(activity);
        this.labels = labels;
        this.send = send;
        prefs = activity.getSharedPreferences("compact", 0);
        body = new LinearLayout(activity);
        body.setOrientation(LinearLayout.VERTICAL);
        body.setPadding(dp(22), dp(20), dp(22), dp(20));
        addView(body, -1, -2);
        text("ROG CETRA II", 24, true).setTextColor(0xffff5369);
        status = text("", 15, false);
        preview = text("", 18, true);
        preview.setGravity(Gravity.CENTER);
        preview.setMinHeight(dp(64));
        light = new Switch(activity);
        light.setText(labels.get("lighting"));
        light.setChecked(prefs.getBoolean("on", true));
        light.setMinHeight(dp(56));
        body.addView(light, -1, -2);
        modes = new RadioGroup(activity);
        String[] names = {"", "static", "breathe", "strobe", "cycle"};
        for (int i : new int[]{1, 2, 4, 3}) {
            RadioButton b = new RadioButton(activity);
            b.setId(i);
            b.setText(labels.get(names[i]));
            b.setMinHeight(dp(44));
            modes.addView(b, -1, -2);
        }
        modes.check(prefs.getInt("mode", 1));
        body.addView(modes, -1, -2);
        controls = new String[]{"R", "G", "B", labels.get("brightness")};
        int[] defaults = {255,48,77,100};
        for (int i = 0; i < 4; i++) {
            values[i] = text(controls[i], 14, false);
            bars[i] = new SeekBar(activity);
            bars[i].setMax(i == 3 ? 100 : 255);
            bars[i].setProgress(prefs.getInt("channel"+i, defaults[i]));
            bars[i].setContentDescription(controls[i]);
            bars[i].setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                public void onProgressChanged(SeekBar b, int progress, boolean user) { if (user) render(); }
                public void onStartTrackingTouch(SeekBar b) {}
                public void onStopTrackingTouch(SeekBar b) { save(); }
            });
            body.addView(bars[i], -1, dp(44));
        }
        light.setOnCheckedChangeListener((v, checked) -> { save(); render(); });
        modes.setOnCheckedChangeListener((v, id) -> { save(); render(); });
        action = button("");
        action.setBackgroundColor(0xffd11c3a);
        action.setOnClickListener(v -> {
            if ("permission".equals(state)) { request.run(); return; }
            if (!"ready".equals(state)) { showDetails(copy); return; }
            if (light.isChecked() && modes.getCheckedRadioButtonId() == CetraProtocol.STROBE) {
                new AlertDialog.Builder(activity).setTitle(labels.get("strobe"))
                        .setMessage(labels.get("warning"))
                        .setNegativeButton(android.R.string.cancel, null)
                        .setPositiveButton(labels.get("apply"), (dialog, which) -> submit()).show();
            } else submit();
        });
        guide = text("", 14, false);
        button(labels.get("details")).setOnClickListener(v -> showDetails(copy));
        render();
    }

    private void showDetails(Runnable copy) {
        new AlertDialog.Builder(getContext()).setTitle(labels.get("details"))
                .setMessage(labels.get("help_" + state) + "\n\n" + diagnostics)
                .setPositiveButton(android.R.string.ok, null)
                .setNeutralButton(labels.get("copy"), (d, w) -> copy.run()).show();
    }

    private int dp(int n) { return Math.round(n * getResources().getDisplayMetrics().density); }

    private TextView text(String value, int size, boolean bold) {
        TextView v = new TextView(getContext());
        v.setText(value);
        v.setTextSize(size);
        v.setTextColor(0xffe3e4ef);
        v.setPadding(0, dp(5), 0, dp(5));
        if (bold) v.setTypeface(Typeface.DEFAULT_BOLD);
        body.addView(v, -1, -2);
        return v;
    }

    private Button button(String label) {
        Button b = new Button(getContext());
        b.setAllCaps(false);
        b.setText(label);
        b.setMinHeight(dp(50));
        body.addView(b, -1, -2);
        return b;
    }

    private int rgb() {
        return (bars[0].getProgress() << 16) | (bars[1].getProgress() << 8) | bars[2].getProgress();
    }

    private void submit() {
        if (!"ready".equals(state) || busy) return;
        save();
        send.send(light.isChecked() ? modes.getCheckedRadioButtonId() : 0, rgb(), bars[3].getProgress());
    }

    private void save() {
        SharedPreferences.Editor edit = prefs.edit().putBoolean("on", light.isChecked())
                .putInt("mode", modes.getCheckedRadioButtonId());
        for (int i = 0; i < 4; ++i) edit.putInt("channel" + i, bars[i].getProgress());
        edit.apply();
    }

    private void render() {
        boolean on = light.isChecked();
        boolean cycle = on && modes.getCheckedRadioButtonId() == CetraProtocol.CYCLE;
        for (int i = 0; i < modes.getChildCount(); i++) modes.getChildAt(i).setEnabled(on);
        int shown = Color.BLACK;
        for (int i = 0; i < 4; ++i) {
            bars[i].setEnabled(on && !cycle);
            int v = bars[i].getProgress();
            if (i < 3 && on) shown |= ((v * bars[3].getProgress() + 50) / 100) << (16 - 8 * i);
            values[i].setText(controls[i] + "   " + (!on || cycle ? "—" : v + (i == 3 ? "%" : "")));
        }
        GradientDrawable swatch = cycle ? new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{0xffbe1834,0xff14724f,0xff4631be}) : new GradientDrawable();
        if (!cycle) swatch.setColor(shown);
        swatch.setCornerRadius(dp(16));
        preview.setBackground(swatch);
        preview.setTextColor(!cycle && (Color.red(shown) * 299 + Color.green(shown) * 587 + Color.blue(shown) * 114) > 152000 ? Color.BLACK : Color.WHITE);
        preview.setText(cycle ? labels.get("automatic") : !on ? labels.get("off") :
                String.format(Locale.ROOT, "#%06X", rgb()));
        String key = busy ? "sending" : "permission".equals(state) ? "grant" :
                "requesting".equals(state) ? "requesting" :
                "ready".equals(state) ? (on ? "apply" : "turnOff") : "connect";
        action.setText(labels.get(key));
        action.setEnabled(!busy && !"requesting".equals(state));
    }

    void update(String state, String details, boolean busy) {
        this.state = state;
        this.diagnostics = details;
        this.busy = busy;
        status.setText("USB-C  ·  " + labels.get(state));
        guide.setText(labels.get("help_" + state));
        render();
    }

    void event(String code) {
        Toast.makeText(getContext(), labels.get(code.startsWith("transfer") ? "failed" : code),
                Toast.LENGTH_LONG).show();
    }
}
