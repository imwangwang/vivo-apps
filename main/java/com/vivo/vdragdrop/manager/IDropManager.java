package com.vivo.vdragdrop.manager;

import android.content.Context;
import android.os.Bundle;
import android.view.DragEvent;

/* loaded from: classes5.dex */
public interface IDropManager {
    void initDropService(Context context, Bundle bundle, IDropSupportCallback iDropSupportCallback);

    void isSupportShoppingOrShare(Context context, DragEvent dragEvent, Bundle bundle, IDropSupportCallback iDropSupportCallback);

    void onDragEnd(Context context, DragEvent dragEvent, Bundle bundle, IDropSupportCallback iDropSupportCallback);

    void onDragMove(Context context, DragEvent dragEvent, Bundle bundle, IDropSupportCallback iDropSupportCallback);

    void onDragStart(Context context, DragEvent dragEvent, Bundle bundle, IDropSupportCallback iDropSupportCallback);

    void onDropUpStart(Context context, DragEvent dragEvent, Bundle bundle, IDropSupportCallback iDropSupportCallback);

    void registerDropAnimationCallback(IDropAnimationCallback iDropAnimationCallback);

    void triggerDropShare(Context context, DragEvent dragEvent, Bundle bundle, IDropSupportCallback iDropSupportCallback);

    void triggerDropShopping(Context context, DragEvent dragEvent, Bundle bundle, IDropSupportCallback iDropSupportCallback);

    void unRegisterDropAnimationCallback();

    void updateDropClipData(Context context, DragEvent dragEvent, Bundle bundle, IDropSupportCallback iDropSupportCallback);
}
