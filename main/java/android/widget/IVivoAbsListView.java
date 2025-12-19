package android.widget;

import android.util.SparseArray;
import android.view.View;

/* loaded from: classes4.dex */
public interface IVivoAbsListView {
    int getListScrollHeight(AbsListView absListView, int i);

    void initRecordItem(SparseArray<VivoListViewItemRecord> sparseArray);

    void onRestoreInstanceStateRecordItem(SparseArray<VivoListViewItemRecord> sparseArray);

    void perfBoost(String str);

    void recordItemInfo(AbsListView absListView, int i);

    void requestLayoutInVivoFreeformMode(View view);
}
