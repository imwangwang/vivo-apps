package com.vivo.vdragdrop.manager;

/* loaded from: classes5.dex */
public interface IDropSupportCallback {
    public static final int MSG_DRAG_SERVICE_CATCH_ITEM_ACTION = 20;
    public static final int MSG_DRAG_SERVICE_CATCH_ITEM_ERROR = 22;
    public static final int MSG_DRAG_SERVICE_CATCH_ITEM_OK = 21;
    public static final int MSG_DRAG_SERVICE_DRAG_CANCEL_ACTION = 40;
    public static final int MSG_DRAG_SERVICE_INIT_LIST_ACTION = 10;
    public static final int MSG_DRAG_SERVICE_INIT_LIST_ERROR = 12;
    public static final int MSG_DRAG_SERVICE_INIT_LIST_OK = 11;
    public static final int MSG_DRAG_SERVICE_INIT_SERVICE_FAIL = -1;
    public static final int MSG_DRAG_SERVICE_INIT_SERVICE_SUCCESS = 1;
    public static final int MSG_DROP_SERVICE_INIT_LIST_ACTION = 100;
    public static final int MSG_DROP_SERVICE_INIT_LIST_FAIL = 10001;
    public static final int MSG_DROP_SERVICE_INIT_LIST_SUCCESS = 10000;
    public static final int MSG_DROP_SERVICE_SHARE_ACTION = 104;
    public static final int MSG_DROP_SERVICE_SHARE_ERROR = 10402;
    public static final int MSG_DROP_SERVICE_SHARE_FAIL = 10401;
    public static final int MSG_DROP_SERVICE_SHARE_SUCCESS = 10400;
    public static final int MSG_DROP_SERVICE_SHOPPING_LINK_ACTION = 103;
    public static final int MSG_DROP_SERVICE_SHOPPING_LINK_ERROR = 10302;
    public static final int MSG_DROP_SERVICE_SHOPPING_LINK_FAIL = 10301;
    public static final int MSG_DROP_SERVICE_SHOPPING_LINK_SUCCESS = 10300;
    public static final int MSG_DROP_SERVICE_SUPPORT_SHARE_ACTION = 102;
    public static final int MSG_DROP_SERVICE_SUPPORT_SHARE_ERROR = 10202;
    public static final int MSG_DROP_SERVICE_SUPPORT_SHARE_FAIL = 10201;
    public static final int MSG_DROP_SERVICE_SUPPORT_SHARE_SINGLE = 10203;
    public static final int MSG_DROP_SERVICE_SUPPORT_SHARE_SUCCESS = 10200;
    public static final int MSG_DROP_SERVICE_SUPPORT_SHOPPING_LINK_ACTION = 101;
    public static final int MSG_DROP_SERVICE_SUPPORT_SHOPPING_LINK_ERROR = 10102;
    public static final int MSG_DROP_SERVICE_SUPPORT_SHOPPING_LINK_FAIL = 10101;
    public static final int MSG_DROP_SERVICE_SUPPORT_SHOPPING_LINK_SUCCESS = 10100;
    public static final int MSG_DROP_SERVICE_SUPPORT_SHOPPING_OR_SHARE_ACTION = 101102;
    public static final int MSG_DROP_SERVICE_UPDATE_CLIP_DATA_ACTION = 105;
    public static final int MSG_DROP_SERVICE_UPDATE_CLIP_DATA_FAIL = 10501;
    public static final int MSG_DROP_SERVICE_UPDATE_CLIP_DATA_NOTHING = 10502;
    public static final int MSG_DROP_SERVICE_UPDATE_CLIP_DATA_SUCCESS = 10500;

    void onCallback(int i);
}
