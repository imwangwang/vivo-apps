package android.vendor.pogokeyboard;

import android.os.RemoteException;
import android.util.Log;

/* loaded from: classes4.dex */
public class PogoKeyboardManager {
    private static final String TAG = "tn_kb_manager";
    private IPogoKeyboardService mService;

    public PogoKeyboardManager(IPogoKeyboardService server) {
        Log.d(TAG, "PogoKeyboardManager");
        this.mService = server;
    }

    public int kb_open(String path) {
        Log.d(TAG, "kb_open str:" + path);
        try {
            if (this.mService == null) {
                return 0;
            }
            int fd = this.mService.kb_open(path);
            return fd;
        } catch (RemoteException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public String kb_read(int fd, int size) {
        Log.d(TAG, "kb_read: fd " + fd + "len " + size);
        return null;
    }

    public byte[] kb_read_data(int fd, int size) {
        Log.d(TAG, "kb read: fd " + fd + "len " + size);
        return null;
    }

    public int kb_write_data(int fd, int size, byte[] data) {
        Log.d(TAG, "kb_write_data: : fd " + fd + "len" + size);
        return 0;
    }

    public void kb_close(int fd) {
        Log.d(TAG, "kb_close: fd: " + fd);
        try {
            this.mService.kb_close(fd);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public byte[] kb_getfeature(int fd, int size, byte[] data) {
        Log.d(TAG, "kb getfeature: : fd " + fd + "len " + size);
        try {
            if (this.mService == null) {
                return null;
            }
            byte[] r_data = this.mService.kb_getfeature(fd, size, data);
            return r_data;
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    public int kb_setfeature(int fd, byte[] data, int size) {
        Log.d(TAG, "kb_setfeature:  fd " + fd + "len " + size);
        try {
            if (this.mService == null) {
                return 0;
            }
            int count = this.mService.kb_setfeature(fd, data, size);
            return count;
        } catch (RemoteException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public String kb_getrawname(int fd) {
        Log.d(TAG, "kb_getrawname: fd " + fd);
        return null;
    }

    public byte[] kb_getrawinfo(int fd) {
        Log.d(TAG, "kbgetrawinfo: fd " + fd);
        return null;
    }
}
