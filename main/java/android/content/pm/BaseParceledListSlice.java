package android.content.pm;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
abstract class BaseParceledListSlice<T> implements Parcelable {
    private static final boolean DEBUG = false;
    private static final String TAG = "ParceledListSlice";
    private List<T> mList;
    private static final int MAX_IPC_SIZE = IBinder.getSuggestedMaxIpcSizeBytes();
    private static final int WARN_ELM_SIZE = MAX_IPC_SIZE / 4;
    private int mInlineCountLimit = Integer.MAX_VALUE;
    private boolean mHasBeenParceled = false;

    protected abstract Parcelable.Creator<?> readParcelableCreator(Parcel parcel, ClassLoader classLoader);

    protected abstract void writeElement(T t, Parcel parcel, int i);

    protected abstract void writeParcelableCreator(T t, Parcel parcel);

    public BaseParceledListSlice(List<T> list) {
        this.mList = list;
    }

    BaseParceledListSlice(Parcel p, ClassLoader loader) {
        int N = p.readInt();
        this.mList = new ArrayList(N);
        if (N <= 0) {
            return;
        }
        Parcelable.Creator<?> creator = readParcelableCreator(p, loader);
        Class<?> listElementClass = null;
        int i = 0;
        while (i < N && p.readInt() != 0) {
            listElementClass = readVerifyAndAddElement(creator, p, loader, listElementClass);
            i++;
        }
        if (i >= N) {
            return;
        }
        IBinder retriever = p.readStrongBinder();
        while (i < N) {
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            data.writeInt(i);
            try {
                retriever.transact(1, data, reply, 0);
                while (i < N && reply.readInt() != 0) {
                    listElementClass = readVerifyAndAddElement(creator, reply, loader, listElementClass);
                    i++;
                }
                reply.recycle();
                data.recycle();
            } catch (RemoteException e) {
                Log.w(TAG, "Failure retrieving array; only received " + i + " of " + N, e);
                return;
            }
        }
    }

    private Class<?> readVerifyAndAddElement(Parcelable.Creator<?> creator, Parcel p, ClassLoader loader, Class<?> listElementClass) {
        T parcelable = readCreator(creator, p, loader);
        if (listElementClass == null) {
            listElementClass = parcelable.getClass();
        } else {
            verifySameType(listElementClass, parcelable.getClass());
        }
        this.mList.add(parcelable);
        return listElementClass;
    }

    private T readCreator(Parcelable.Creator<?> creator, Parcel parcel, ClassLoader classLoader) {
        if (creator instanceof Parcelable.ClassLoaderCreator) {
            return (T) ((Parcelable.ClassLoaderCreator) creator).createFromParcel(parcel, classLoader);
        }
        return (T) creator.createFromParcel(parcel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void verifySameType(Class<?> expected, Class<?> actual) {
        if (!actual.equals(expected)) {
            throw new IllegalArgumentException("Can't unparcel type " + (actual == null ? null : actual.getName()) + " in list of type " + (expected != null ? expected.getName() : null));
        }
    }

    public List<T> getList() {
        return this.mList;
    }

    public void setInlineCountLimit(int maxCount) {
        this.mInlineCountLimit = maxCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, final int flags) {
        if (this.mHasBeenParceled) {
            throw new IllegalStateException("Can't Parcel a ParceledListSlice more than once");
        }
        this.mHasBeenParceled = true;
        final int N = this.mList.size();
        dest.writeInt(N);
        if (N > 0) {
            final Class<?> listElementClass = this.mList.get(0).getClass();
            writeParcelableCreator(this.mList.get(0), dest);
            int i = 0;
            while (i < N && i < this.mInlineCountLimit && dest.dataSize() < MAX_IPC_SIZE) {
                dest.writeInt(1);
                T parcelable = this.mList.get(i);
                verifySameType(listElementClass, parcelable.getClass());
                writeElement(parcelable, dest, flags);
                i++;
            }
            if (i < N) {
                dest.writeInt(0);
                Binder retriever = new Binder() { // from class: android.content.pm.BaseParceledListSlice.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.os.Binder
                    protected boolean onTransact(int code, Parcel data, Parcel reply, int flags2) throws RemoteException {
                        if (code != 1) {
                            return super.onTransact(code, data, reply, flags2);
                        }
                        if (BaseParceledListSlice.this.mList == null) {
                            throw new IllegalArgumentException("Attempt to transfer null list, did transfer finish?");
                        }
                        int i2 = data.readInt();
                        while (i2 < N && reply.dataSize() < 65536) {
                            reply.writeInt(1);
                            int preWriteSize = reply.dataSize();
                            Object obj = BaseParceledListSlice.this.mList.get(i2);
                            BaseParceledListSlice.verifySameType(listElementClass, obj.getClass());
                            BaseParceledListSlice.this.writeElement(obj, reply, flags);
                            int elmSize = reply.dataSize() - preWriteSize;
                            if (elmSize >= BaseParceledListSlice.WARN_ELM_SIZE) {
                                Log.w(BaseParceledListSlice.TAG, "Element #" + i2 + " is " + elmSize + " bytes.");
                            }
                            i2++;
                        }
                        if (i2 < N) {
                            reply.writeInt(0);
                        } else {
                            BaseParceledListSlice.this.mList = null;
                        }
                        if (reply.dataSize() >= BaseParceledListSlice.WARN_ELM_SIZE + 65536) {
                            Log.w(BaseParceledListSlice.TAG, "Overly large reply size: " + reply.dataSize());
                        }
                        return true;
                    }
                };
                dest.writeStrongBinder(retriever);
            }
        }
    }
}
