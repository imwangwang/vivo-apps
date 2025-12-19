package android.window;

import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.content.ComponentName;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.WindowManager;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class TransitionFilter implements Parcelable {
    public static final int CONTAINER_ORDER_ANY = 0;
    public static final int CONTAINER_ORDER_TOP = 1;
    public static final Parcelable.Creator<TransitionFilter> CREATOR = new Parcelable.Creator<TransitionFilter>() { // from class: android.window.TransitionFilter.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TransitionFilter createFromParcel(Parcel in) {
            return new TransitionFilter(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TransitionFilter[] newArray(int size) {
            return new TransitionFilter[size];
        }
    };
    public int mFlags;
    public int mNotFlags;
    public Requirement[] mRequirements;
    public int[] mTypeSet;

    public @interface ContainerOrder {
    }

    public TransitionFilter() {
        this.mTypeSet = null;
        this.mFlags = 0;
        this.mNotFlags = 0;
        this.mRequirements = null;
    }

    private TransitionFilter(Parcel in) {
        this.mTypeSet = null;
        this.mFlags = 0;
        this.mNotFlags = 0;
        this.mRequirements = null;
        this.mTypeSet = in.createIntArray();
        this.mFlags = in.readInt();
        this.mNotFlags = in.readInt();
        this.mRequirements = (Requirement[]) in.createTypedArray(Requirement.CREATOR);
    }

    public boolean matches(TransitionInfo info) {
        if (this.mTypeSet != null) {
            boolean typePass = false;
            int i = 0;
            while (true) {
                if (i >= this.mTypeSet.length) {
                    break;
                }
                if (info.getType() != this.mTypeSet[i]) {
                    i++;
                } else {
                    typePass = true;
                    break;
                }
            }
            if (!typePass) {
                return false;
            }
        }
        if ((info.getFlags() & this.mFlags) != this.mFlags || (info.getFlags() & this.mNotFlags) != 0) {
            return false;
        }
        if (this.mRequirements != null) {
            for (int i2 = 0; i2 < this.mRequirements.length; i2++) {
                boolean matches = this.mRequirements[i2].matches(info);
                if (matches == this.mRequirements[i2].mNot) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeIntArray(this.mTypeSet);
        dest.writeInt(this.mFlags);
        dest.writeInt(this.mNotFlags);
        dest.writeTypedArray(this.mRequirements, flags);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{types=[");
        if (this.mTypeSet != null) {
            int i = 0;
            while (i < this.mTypeSet.length) {
                sb.append((i == 0 ? "" : ",") + WindowManager.transitTypeToString(this.mTypeSet[i]));
                i++;
            }
        }
        sb.append("] flags=0x" + Integer.toHexString(this.mFlags));
        sb.append("] notFlags=0x" + Integer.toHexString(this.mNotFlags));
        sb.append(" checks=[");
        if (this.mRequirements != null) {
            int i2 = 0;
            while (i2 < this.mRequirements.length) {
                sb.append((i2 == 0 ? "" : ",") + this.mRequirements[i2]);
                i2++;
            }
        }
        return sb.append("]}").toString();
    }

    public static final class Requirement implements Parcelable {
        public static final Parcelable.Creator<Requirement> CREATOR = new Parcelable.Creator<Requirement>() { // from class: android.window.TransitionFilter.Requirement.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Requirement createFromParcel(Parcel in) {
                return new Requirement(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Requirement[] newArray(int size) {
                return new Requirement[size];
            }
        };
        public int mActivityType;
        public ComponentName mBaseActivity;
        public int mFlags;
        public IBinder mLaunchCookie;
        public int[] mModes;
        public boolean mMustBeIndependent;
        public boolean mMustBeTask;
        public boolean mNot;
        public int mOrder;
        public ComponentName mOrigActivity;
        public ComponentName mRealActivity;
        public ComponentName mTopActivity;
        public int mUserId;
        public int mVivoFlags;

        public Requirement() {
            this.mActivityType = 0;
            this.mMustBeIndependent = true;
            this.mNot = false;
            this.mModes = null;
            this.mFlags = 0;
            this.mMustBeTask = false;
            this.mOrder = 0;
            this.mUserId = -2;
            this.mVivoFlags = 0;
        }

        private Requirement(Parcel in) {
            this.mActivityType = 0;
            this.mMustBeIndependent = true;
            this.mNot = false;
            this.mModes = null;
            this.mFlags = 0;
            this.mMustBeTask = false;
            this.mOrder = 0;
            this.mUserId = -2;
            this.mVivoFlags = 0;
            this.mActivityType = in.readInt();
            this.mMustBeIndependent = in.readBoolean();
            this.mNot = in.readBoolean();
            this.mModes = in.createIntArray();
            this.mFlags = in.readInt();
            this.mMustBeTask = in.readBoolean();
            this.mOrder = in.readInt();
            this.mTopActivity = (ComponentName) in.readTypedObject(ComponentName.CREATOR);
            this.mLaunchCookie = in.readStrongBinder();
            this.mBaseActivity = (ComponentName) in.readTypedObject(ComponentName.CREATOR);
            this.mOrigActivity = (ComponentName) in.readTypedObject(ComponentName.CREATOR);
            this.mRealActivity = (ComponentName) in.readTypedObject(ComponentName.CREATOR);
            this.mUserId = in.readInt();
            this.mVivoFlags = in.readInt();
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x00b4  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        boolean matches(android.window.TransitionInfo r8) {
            /*
                r7 = this;
                java.util.List r0 = r8.getChanges()
                int r0 = r0.size()
                r1 = 1
                int r0 = r0 - r1
            La:
                if (r0 < 0) goto Ldb
                java.util.List r2 = r8.getChanges()
                java.lang.Object r2 = r2.get(r0)
                android.window.TransitionInfo$Change r2 = (android.window.TransitionInfo.Change) r2
                boolean r3 = r7.mMustBeIndependent
                if (r3 == 0) goto L22
                boolean r3 = android.window.TransitionInfo.isIndependent(r2, r8)
                if (r3 != 0) goto L22
                goto Ld6
            L22:
                int r3 = r7.mOrder
                if (r3 != r1) goto L2a
                if (r0 <= 0) goto L2a
                goto Ld6
            L2a:
                int r3 = r7.mActivityType
                if (r3 == 0) goto L42
                android.app.ActivityManager$RunningTaskInfo r3 = r2.getTaskInfo()
                if (r3 == 0) goto Ld6
                android.app.ActivityManager$RunningTaskInfo r3 = r2.getTaskInfo()
                int r3 = r3.getActivityType()
                int r4 = r7.mActivityType
                if (r3 == r4) goto L42
                goto Ld6
            L42:
                android.app.ActivityManager$RunningTaskInfo r3 = r2.getTaskInfo()
                android.content.ComponentName r4 = r2.getActivityComponent()
                boolean r3 = r7.matchesTopActivity(r3, r4)
                if (r3 != 0) goto L52
                goto Ld6
            L52:
                android.app.ActivityManager$RunningTaskInfo r3 = r2.getTaskInfo()
                boolean r3 = r7.matchesBaseActivity(r3)
                if (r3 != 0) goto L5e
                goto Ld6
            L5e:
                android.app.ActivityManager$RunningTaskInfo r3 = r2.getTaskInfo()
                boolean r3 = r7.matchesOrigActivity(r3)
                if (r3 != 0) goto L6a
                goto Ld6
            L6a:
                android.app.ActivityManager$RunningTaskInfo r3 = r2.getTaskInfo()
                boolean r3 = r7.matchesRealActivity(r3)
                if (r3 != 0) goto L75
                goto Ld6
            L75:
                int r3 = r7.mUserId
                r4 = -2
                if (r3 == r4) goto L8b
                android.app.ActivityManager$RunningTaskInfo r3 = r2.getTaskInfo()
                if (r3 == 0) goto Ld6
                android.app.ActivityManager$RunningTaskInfo r3 = r2.getTaskInfo()
                int r3 = r3.userId
                int r4 = r7.mUserId
                if (r3 == r4) goto L8b
                goto Ld6
            L8b:
                int r3 = r2.getVivoFlags()
                int r4 = r7.mVivoFlags
                r3 = r3 & r4
                int r4 = r7.mVivoFlags
                if (r3 == r4) goto L97
                goto Ld6
            L97:
                int[] r3 = r7.mModes
                if (r3 == 0) goto Lb4
                r3 = 0
                r4 = 0
            L9d:
                int[] r5 = r7.mModes
                int r5 = r5.length
                if (r4 >= r5) goto Lb1
                int[] r5 = r7.mModes
                r5 = r5[r4]
                int r6 = r2.getMode()
                if (r5 != r6) goto Lae
                r3 = 1
                goto Lb1
            Lae:
                int r4 = r4 + 1
                goto L9d
            Lb1:
                if (r3 != 0) goto Lb4
                goto Ld6
            Lb4:
                int r3 = r2.getFlags()
                int r4 = r7.mFlags
                r3 = r3 & r4
                int r4 = r7.mFlags
                if (r3 == r4) goto Lc0
                goto Ld6
            Lc0:
                boolean r3 = r7.mMustBeTask
                if (r3 == 0) goto Lcb
                android.app.ActivityManager$RunningTaskInfo r3 = r2.getTaskInfo()
                if (r3 != 0) goto Lcb
                goto Ld6
            Lcb:
                android.app.ActivityManager$RunningTaskInfo r3 = r2.getTaskInfo()
                boolean r3 = r7.matchesCookie(r3)
                if (r3 != 0) goto Lda
            Ld6:
                int r0 = r0 + (-1)
                goto La
            Lda:
                return r1
            Ldb:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: android.window.TransitionFilter.Requirement.matches(android.window.TransitionInfo):boolean");
        }

        private boolean matchesTopActivity(ActivityManager.RunningTaskInfo taskInfo, ComponentName activityComponent) {
            if (this.mTopActivity == null) {
                return true;
            }
            if (activityComponent != null) {
                return this.mTopActivity.equals(activityComponent);
            }
            if (taskInfo != null) {
                return this.mTopActivity.equals(taskInfo.topActivity);
            }
            return false;
        }

        private boolean matchesCookie(ActivityManager.RunningTaskInfo info) {
            if (this.mLaunchCookie == null) {
                return true;
            }
            if (info == null) {
                return false;
            }
            Iterator<IBinder> it = info.launchCookies.iterator();
            while (it.hasNext()) {
                IBinder cookie = it.next();
                if (this.mLaunchCookie.equals(cookie)) {
                    return true;
                }
            }
            return false;
        }

        private boolean matchesBaseActivity(ActivityManager.RunningTaskInfo info) {
            if (this.mBaseActivity == null) {
                return true;
            }
            if (info == null) {
                return false;
            }
            ComponentName component = info.baseActivity;
            return this.mBaseActivity.equals(component);
        }

        private boolean matchesOrigActivity(ActivityManager.RunningTaskInfo info) {
            if (this.mOrigActivity == null) {
                return true;
            }
            if (info == null) {
                return false;
            }
            ComponentName component = info.origActivity;
            return this.mOrigActivity.equals(component);
        }

        private boolean matchesRealActivity(ActivityManager.RunningTaskInfo info) {
            if (this.mRealActivity == null) {
                return true;
            }
            if (info == null) {
                return false;
            }
            ComponentName component = info.realActivity;
            return this.mRealActivity.equals(component);
        }

        boolean matches(TransitionRequestInfo request) {
            if (this.mActivityType == 0) {
                return true;
            }
            return request.getTriggerTask() != null && request.getTriggerTask().getActivityType() == this.mActivityType && matchesTopActivity(request.getTriggerTask(), null) && matchesCookie(request.getTriggerTask());
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mActivityType);
            dest.writeBoolean(this.mMustBeIndependent);
            dest.writeBoolean(this.mNot);
            dest.writeIntArray(this.mModes);
            dest.writeInt(this.mFlags);
            dest.writeBoolean(this.mMustBeTask);
            dest.writeInt(this.mOrder);
            dest.writeTypedObject(this.mTopActivity, flags);
            dest.writeStrongBinder(this.mLaunchCookie);
            dest.writeTypedObject(this.mBaseActivity, flags);
            dest.writeTypedObject(this.mOrigActivity, flags);
            dest.writeTypedObject(this.mRealActivity, flags);
            dest.writeInt(this.mUserId);
            dest.writeInt(this.mVivoFlags);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            StringBuilder out = new StringBuilder();
            out.append('{');
            if (this.mNot) {
                out.append("NOT ");
            }
            out.append("atype=" + WindowConfiguration.activityTypeToString(this.mActivityType));
            out.append(" independent=" + this.mMustBeIndependent);
            out.append(" modes=[");
            if (this.mModes != null) {
                int i = 0;
                while (i < this.mModes.length) {
                    out.append((i == 0 ? "" : ",") + TransitionInfo.modeToString(this.mModes[i]));
                    i++;
                }
            }
            out.append(NavigationBarInflaterView.SIZE_MOD_END);
            out.append(" flags=" + TransitionInfo.flagsToString(this.mFlags));
            out.append(" mustBeTask=" + this.mMustBeTask);
            out.append(" order=" + TransitionFilter.containerOrderToString(this.mOrder));
            out.append(" topActivity=").append(this.mTopActivity);
            out.append(" launchCookie=").append(this.mLaunchCookie);
            out.append(" baseActivity=").append(this.mBaseActivity);
            out.append(" origActivity=").append(this.mOrigActivity);
            out.append(" realActivity=").append(this.mRealActivity);
            out.append(" userId=").append(this.mUserId);
            out.append(" vivoFlags=").append(this.mVivoFlags);
            out.append("}");
            return out.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String containerOrderToString(int order) {
        switch (order) {
            case 0:
                return "ANY";
            case 1:
                return "TOP";
            default:
                return "UNKNOWN(" + order + NavigationBarInflaterView.KEY_CODE_END;
        }
    }
}
