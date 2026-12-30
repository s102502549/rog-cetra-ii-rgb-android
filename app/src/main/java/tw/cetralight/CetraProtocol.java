package tw.cetralight;

/** One HID output report for the wired Cetra II. All RGB channels share one zone. */
final class CetraProtocol {
    static final int VID = 0x0B05, PID = 0x195A;
    static final int INTERFACE = 3;
    static final int OFF = 0, STATIC = 1, BREATHE = 2, STROBE = 3, CYCLE = 4;
    static final int REPORT_SIZE = 32;
    static final int TIMEOUT_MS = 1500;

    static boolean matches(int vid, int pid) {
        return vid == VID && pid == PID;
    }

    static boolean lightingInterface(int id, int usbClass, int alternate) {
        return id == INTERFACE && usbClass == 3 /* HID */ && alternate == 0;
    }

    static byte[] report(int effect, int rgb, int brightness) {
        if (effect < OFF || effect > CYCLE || rgb < 0 || rgb > 0xffffff
                || brightness < 0 || brightness > 100) {
            throw new IllegalArgumentException("Lighting parameters out of range");
        }
        // Off uses static black. The device supplies its own palette in cycle mode.
        if (effect == OFF || effect == CYCLE) rgb = 0;
        int mode = effect == OFF ? STATIC : effect;
        byte[] bytes = new byte[REPORT_SIZE];
        bytes[0] = (byte) 0xcc;
        bytes[1] = 0x51;
        bytes[2] = 0x28;
        bytes[5] = (byte) mode;
        bytes[6] = (byte) (mode == STATIC ? 0 : 1);
        bytes[8] = (byte) 0xff;
        for (int i = 0; i < 3; ++i) {
            int channel = (rgb >>> (16 - 8 * i)) & 255;
            bytes[10 + i] = (byte) ((channel * brightness + 50) / 100);
        }
        return bytes;
    }

    interface ControlPipe {
        int transfer(int requestType, int request, int value, int index,
                     byte[] buffer, int size, int timeoutMs);
    }

    static int write(ControlPipe pipe, int effect, int rgb, int brightness) {
        byte[] data = report(effect, rgb, brightness);
        // Host to interface, HID SET_REPORT, Output report 0xCC.
        return pipe.transfer(0x21, 0x09, 0x02cc, INTERFACE, data, data.length, TIMEOUT_MS);
    }

    private CetraProtocol() {}
}
