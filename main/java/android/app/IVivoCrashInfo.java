package android.app;

import android.os.Parcel;

/* loaded from: classes.dex */
public interface IVivoCrashInfo {
    void initAdditionInfo(Throwable th);

    void readAdditionalInfo(Parcel parcel);

    void retrieveRootCause(Throwable th);

    void writeAdditionalInfo(Parcel parcel, int i);
}
