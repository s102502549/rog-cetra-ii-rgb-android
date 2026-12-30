package tw.cetralight;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.os.Build;

import java.util.Locale;

/** Device selection and one short transaction. Never touches USB audio endpoints. */
final class CetraUsb {
    final UsbManager manager;

    CetraUsb(UsbManager manager) {
        this.manager = manager;
    }

    static final class Target {
        final String state;
        final UsbDevice device;
        final UsbInterface hid;
        final String ids;

        Target(String state, UsbDevice device, UsbInterface hid, String ids) {
            this.state = state;
            this.device = device;
            this.hid = hid;
            this.ids = ids;
        }

        boolean sameDevice(int id) {
            return device != null && id == device.getDeviceId();
        }

        String details() {
            StringBuilder s = new StringBuilder("Cetra Light " + BuildConfig.VERSION_NAME + " • Android API ")
                    .append(Build.VERSION.SDK_INT).append("\nUSB  ")
                    .append(ids.isEmpty() ? "—" : ids).append("\nState  ").append(state);
            if (device != null) {
                for (int i = 0; i < device.getInterfaceCount(); ++i) {
                    UsbInterface iface = device.getInterface(i);
                    s.append(String.format(Locale.ROOT, "\nInterface %d.%d   Class %02X   EP %d",
                            iface.getId(), iface.getAlternateSetting(),
                            iface.getInterfaceClass(), iface.getEndpointCount()));
                }
            }
            return s.toString();
        }
    }

    Target find() {
        if (manager == null) return new Target("unsupported", null, null, "");
        UsbDevice match = null;
        StringBuilder ids = new StringBuilder();
        boolean multiple = false;
        for (UsbDevice device : manager.getDeviceList().values()) {
            int vendor = device.getVendorId();
            int product = device.getProductId();
            // Diagnostics include public IDs of ASUS devices only, never serials.
            if (vendor == CetraProtocol.VID) {
                if (ids.length() > 0) ids.append(", ");
                ids.append(String.format(Locale.ROOT, "%04X:%04X", vendor, product));
            }
            if (CetraProtocol.matches(vendor, product)) {
                multiple |= match != null;
                match = device;
            }
        }
        if (multiple) return new Target("multiple", null, null, ids.toString());
        if (match == null) {
            return new Target(ids.length() == 0 ? "absent" : "other", null, null, ids.toString());
        }
        for (int i = 0; i < match.getInterfaceCount(); i++) {
            UsbInterface candidate = match.getInterface(i);
            if (CetraProtocol.lightingInterface(candidate.getId(), candidate.getInterfaceClass(),
                    candidate.getAlternateSetting())) {
                return new Target(manager.hasPermission(match) ? "ready" : "permission",
                        match, candidate, ids.toString());
            }
        }
        return new Target("noHid", match, null, ids.toString());
    }

    String send(int expectedDevice, int effect, int color, int brightness) {
        Target t = find();
        if (!t.sameDevice(expectedDevice) || !"ready".equals(t.state)) return "disconnected";
        UsbDeviceConnection connection = manager.openDevice(t.device);
        if (connection == null) return "open";
        try {
            // Some Android kernels bind the headset's volume keys to this HID interface.
            // Detach only that driver if necessary, and give it back right after the report.
            if (!connection.claimInterface(t.hid, false) && !connection.claimInterface(t.hid, true)) {
                return "claim";
            }
            try {
                int n = CetraProtocol.write(connection::controlTransfer, effect, color, brightness);
                return n == CetraProtocol.REPORT_SIZE ? "sent" : "transfer " + n;
            } finally {
                connection.releaseInterface(t.hid);
            }
        } finally {
            connection.close();
        }
    }
}
