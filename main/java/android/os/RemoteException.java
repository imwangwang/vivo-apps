package android.os;

import android.util.AndroidException;
import vivo.app.VivoFrameworkFactory;
import vivo.app.autorecover.AbsSystemAutoRecoverManager;

/* loaded from: classes3.dex */
public class RemoteException extends AndroidException {
    public RemoteException() {
    }

    public RemoteException(String message) {
        super(message);
    }

    public RemoteException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

    public RemoteException(Throwable cause) {
        this(cause.getMessage(), cause, true, false);
    }

    public RuntimeException rethrowAsRuntimeException() {
        throw new RuntimeException(this);
    }

    public RuntimeException rethrowFromSystemServer() {
        VivoFrameworkFactory frameworkFactory;
        if (this instanceof DeadObjectException) {
            String message = getMessage();
            if (message != null && message.startsWith("Transaction failed on small parcel; remote process probably died") && (frameworkFactory = VivoFrameworkFactory.getFrameworkFactoryImpl()) != null) {
                AbsSystemAutoRecoverManager service = frameworkFactory.getSystemAutoRecoverManager();
                service.reportDeadSystemException();
            }
            throw new DeadSystemRuntimeException();
        }
        throw new RuntimeException(this);
    }
}
