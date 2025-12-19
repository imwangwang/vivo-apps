package android.view;

import android.os.Parcel;
import android.view.WindowManager;

/* loaded from: classes4.dex */
public interface IVivoLayoutParams {
    int copyFrom(WindowManager.LayoutParams layoutParams);

    void dummy();

    void readFromParcel(Parcel parcel);

    String toString();

    void writeToParcel(Parcel parcel, int i);
}
