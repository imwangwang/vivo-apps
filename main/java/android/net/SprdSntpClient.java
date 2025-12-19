package android.net;

import android.util.UniFrameworkComponentFactory;
import java.net.InetAddress;
import java.net.InetSocketAddress;

/* loaded from: classes3.dex */
public class SprdSntpClient {
    public static final int STANDARD_NTP_PORT = 123;
    private static SprdSntpClient sInstance = null;
    private long mNtpTime;
    private long mNtpTimeReference;
    private long mRoundTripTime;
    private InetSocketAddress mServerSocketAddress;

    public static SprdSntpClient getInstance() {
        if (sInstance == null) {
            sInstance = UniFrameworkComponentFactory.getInstance().makeSprdSntpClient();
        }
        return sInstance;
    }

    public boolean requestTime(String host, int port, int timeout, Network network) {
        return true;
    }

    public boolean requestTime(InetAddress address, int port, int timeout, Network network) {
        return true;
    }

    @Deprecated
    public boolean requestTime(String host, int timeout) {
        return true;
    }

    public boolean requestTime(InetAddress[] address, int port, int timeout, Network network) {
        return true;
    }

    public long getNtpTime() {
        return this.mNtpTime;
    }

    public long getNtpTimeReference() {
        return this.mNtpTimeReference;
    }

    public long getRoundTripTime() {
        return this.mRoundTripTime;
    }

    public InetSocketAddress getServerSocketAddress() {
        return this.mServerSocketAddress;
    }
}
