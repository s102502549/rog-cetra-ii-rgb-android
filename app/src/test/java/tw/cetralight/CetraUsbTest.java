package tw.cetralight;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;

import org.junit.Before;
import org.junit.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InOrder;

import java.util.HashMap;

/** Test the Android USB boundary offline with a composite-device fixture. */
public class CetraUsbTest {
    private final UsbManager manager = mock(UsbManager.class);
    private final UsbDevice device = mock(UsbDevice.class);
    private final UsbInterface audio = mock(UsbInterface.class);
    private final UsbInterface hid = mock(UsbInterface.class);
    private final UsbDeviceConnection connection = mock(UsbDeviceConnection.class);
    private final HashMap<String, UsbDevice> devices = new HashMap<>();
    private final CetraUsb usb = new CetraUsb(manager);

    @Before public void connect() {
        devices.put("fixture", device);
        when(manager.getDeviceList()).thenReturn(devices);
        when(device.getDeviceId()).thenReturn(22);
        when(device.getVendorId()).thenReturn(0x0b05);
        when(device.getProductId()).thenReturn(0x195a);
        when(device.getInterfaceCount()).thenReturn(2);
        when(device.getInterface(0)).thenReturn(audio);
        when(device.getInterface(1)).thenReturn(hid);
        when(audio.getId()).thenReturn(0);
        when(audio.getInterfaceClass()).thenReturn(1);
        when(hid.getId()).thenReturn(3);
        when(hid.getInterfaceClass()).thenReturn(3);
        when(manager.hasPermission(device)).thenReturn(true);
        when(manager.openDevice(device)).thenReturn(connection);
        when(connection.claimInterface(hid, false)).thenReturn(true);
        when(connection.controlTransfer(anyInt(), anyInt(), anyInt(), anyInt(), any(byte[].class),
                anyInt(), anyInt())).thenReturn(32);
    }

    @Test public void sendsOneReportThenReleasesOnlyHid() {
        assertEquals("ready", usb.find().state);
        assertEquals("sent", usb.send(22, 1, 0x2266cc, 50));
        ArgumentCaptor<byte[]> data = ArgumentCaptor.forClass(byte[].class);
        InOrder calls = inOrder(connection);
        calls.verify(connection).claimInterface(hid, false);
        calls.verify(connection).controlTransfer(eq(0x21), eq(9), eq(0x2cc), eq(3),
                data.capture(), eq(32), eq(1500));
        calls.verify(connection).releaseInterface(hid);
        calls.verify(connection).close();
        verifyNoMoreInteractions(connection);
        assertArrayEquals(CetraProtocol.report(1, 0x113366, 100), data.getValue());
    }

    @Test public void refusalAndUnplugNeverOpenAConnection() {
        when(manager.hasPermission(device)).thenReturn(false);
        assertEquals("permission", usb.find().state);
        assertEquals("disconnected", usb.send(22, 1, 0, 0));
        devices.clear();
        assertEquals("absent", usb.find().state);
        assertEquals("disconnected", usb.send(22, 1, 0, 0));
        verify(manager, never()).openDevice(any());
    }

    @Test public void neverWritesToAnotherModelOrAReconnectedDevice() {
        assertEquals("disconnected", usb.send(21, 1, 0, 0));
        when(device.getProductId()).thenReturn(0x1965);
        assertEquals("other", usb.find().state);
        assertEquals("disconnected", usb.send(22, 1, 0, 0));
        verify(manager, never()).openDevice(any());
    }

    @Test public void noHidOrAmbiguousMatchIsRejected() {
        when(hid.getId()).thenReturn(2);
        assertEquals("noHid", usb.find().state);
        assertEquals("disconnected", usb.send(22, 1, 0, 0));
        devices.put("second", device);
        assertEquals("multiple", usb.find().state);
        assertEquals("disconnected", usb.send(22, 1, 0, 0));
        verifyNoInteractions(connection);
    }

    @Test public void busyDriverOnlyRetriesOnHidAndShortWriteFails() {
        when(connection.claimInterface(hid, false)).thenReturn(false);
        when(connection.claimInterface(hid, true)).thenReturn(true);
        when(connection.controlTransfer(anyInt(), anyInt(), anyInt(), anyInt(), any(byte[].class),
                anyInt(), anyInt())).thenReturn(31);
        assertEquals("transfer 31", usb.send(22, 2, 0x123456, 100));
        verify(connection).claimInterface(hid, true);
        verify(connection, never()).claimInterface(eq(audio), anyBoolean());
        verify(connection).releaseInterface(hid);
        verify(connection).close();
    }

    @Test public void failedClaimClosesWithoutWriting() {
        when(connection.claimInterface(eq(hid), anyBoolean())).thenReturn(false);
        assertEquals("claim", usb.send(22, 3, 0, 10));
        verify(connection).claimInterface(hid, false);
        verify(connection).claimInterface(hid, true);
        verify(connection).close();
        verifyNoMoreInteractions(connection);
    }

    @Test public void driverExceptionReturnsInterfaceAndCloses() {
        when(connection.controlTransfer(anyInt(), anyInt(), anyInt(), anyInt(), any(byte[].class),
                anyInt(), anyInt())).thenThrow(new SecurityException());
        assertThrows(SecurityException.class, () -> usb.send(22, 4, 0, 10));
        verify(connection).releaseInterface(hid);
        verify(connection).close();
    }
}
