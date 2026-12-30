package tw.cetralight;

import static org.junit.Assert.*;
import org.junit.Test;

public class CetraProtocolTest {
    @Test public void targetIsWiredCetraTwoOnly() {
        assertTrue(CetraProtocol.matches(0x0b05, 0x195a));
        assertFalse(CetraProtocol.matches(0x0b05, 0x1965));
        assertFalse(CetraProtocol.matches(0x0b05, 0x1ad3));
        assertFalse(CetraProtocol.matches(0x1234, 0x195a));
        assertTrue(CetraProtocol.lightingInterface(3, 3, 0));
        assertFalse(CetraProtocol.lightingInterface(3, 1, 0));
        assertFalse(CetraProtocol.lightingInterface(4, 3, 0));
        assertFalse(CetraProtocol.lightingInterface(3, 3, 1));
    }

    private static String hex(byte[] bytes) {
        StringBuilder s = new StringBuilder();
        for (byte b : bytes) s.append(String.format("%02X", b & 255));
        return s.toString();
    }

    private void expect(String prefix, int effect, int rgb, int brightness) {
        byte[] data = CetraProtocol.report(effect, rgb, brightness);
        assertEquals(32, data.length);
        assertEquals(prefix + "00000000000000000000000000000000000000", hex(data));
    }

    @Test public void fixedReports() {
        expect("CC51280000010000FF00000000", 0, 0xabcdef, 100);
        expect("CC51280000010000FF00FF8123", 1, 0xff8123, 100);
        expect("CC51280000020100FF00ABCDEF", 2, 0xabcdef, 100);
        expect("CC51280000030100FF00123456", 3, 0x123456, 100);
        expect("CC51280000040100FF00000000", 4, 0xabcdef, 100);
    }

    @Test public void brightnessIsScaledInRgbSpace() {
        expect("CC51280000010000FF00804001", 1, 0xff8001, 50);
        expect("CC51280000010000FF00000000", 1, 0xffffff, 0);
        expect("CC51280000020100FF00000000", 2, 0x000000, 90);
    }

    @Test public void oneOutputReportAndFiniteTimeout() {
        int[] calls = {0};
        int n = CetraProtocol.write((type, request, value, iface, bytes, size, timeout) -> {
            calls[0]++;
            assertEquals(0x21, type);
            assertEquals(9, request);
            assertEquals(0x02cc, value);
            assertEquals(3, iface);
            assertEquals(32, size);
            assertEquals(32, bytes.length);
            assertTrue(timeout > 0 && timeout <= 2000);
            return 31;
        }, 2, 0xabc123, 75);
        assertEquals(1, calls[0]);
        assertEquals(31, n);
    }

    @Test public void invalidInputsNeverReachUsb() {
        for (int[] args : new int[][] {{5, 0, 90}, {-1, 0, 0}, {1, -1, 20}, {0, 0x1000000, 100},
                {2, 0, -1}, {4, 0, 101}}) {
            assertThrows(IllegalArgumentException.class, () -> CetraProtocol.write(
                    (t, r, v, i, b, n, ms) -> { throw new AssertionError(); },
                    args[0], args[1], args[2]));
        }
    }
}
