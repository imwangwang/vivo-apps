package android.preference;

import android.widget.ListAdapter;
import android.widget.ListView;

/* loaded from: classes3.dex */
public interface IVivoPreferenceScreen {
    void bindList(ListView listView);

    ListAdapter getVivoPreferenceGroupAdapter();
}
