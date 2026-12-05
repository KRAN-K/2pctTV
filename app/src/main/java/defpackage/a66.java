package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class a66 {
    public static rv0 a() {
        if (rv0.S != null) {
            return rv0.S;
        }
        synchronized (rv0.class) {
            try {
                if (rv0.S == null) {
                    rv0.S = new rv0(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return rv0.S;
    }

    public static zk1 b() {
        if (zk1.T != null) {
            return zk1.T;
        }
        synchronized (zk1.class) {
            try {
                if (zk1.T == null) {
                    zk1.T = new zk1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zk1.T;
    }

    public static jw1 c() {
        if (jw1.T != null) {
            return jw1.T;
        }
        synchronized (jw1.class) {
            try {
                if (jw1.T == null) {
                    jw1.T = new jw1(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jw1.T;
    }

    public static zj1 d() {
        if (t72.a != null) {
            return t72.a;
        }
        synchronized (t72.class) {
            try {
                if (t72.a == null) {
                    t72.a = new zj1(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t72.a;
    }

    public static void e(Parcel parcel, int i, Boolean bool) {
        if (bool == null) {
            return;
        }
        r(parcel, i, 4);
        parcel.writeInt(bool.booleanValue() ? 1 : 0);
    }

    public static void f(Parcel parcel, int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iP = p(i, parcel);
        parcel.writeBundle(bundle);
        q(iP, parcel);
    }

    public static void g(Parcel parcel, int i, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int iP = p(i, parcel);
        parcel.writeByteArray(bArr);
        q(iP, parcel);
    }

    public static void h(Parcel parcel, int i, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iP = p(i, parcel);
        parcel.writeStrongBinder(iBinder);
        q(iP, parcel);
    }

    public static void i(Parcel parcel, int i, int[] iArr) {
        if (iArr == null) {
            return;
        }
        int iP = p(i, parcel);
        parcel.writeIntArray(iArr);
        q(iP, parcel);
    }

    public static void j(Parcel parcel, int i, long[] jArr) {
        if (jArr == null) {
            return;
        }
        int iP = p(i, parcel);
        parcel.writeLongArray(jArr);
        q(iP, parcel);
    }

    public static void k(Parcel parcel, int i, Parcelable parcelable, int i2) {
        if (parcelable == null) {
            return;
        }
        int iP = p(i, parcel);
        parcelable.writeToParcel(parcel, i2);
        q(iP, parcel);
    }

    public static void l(Parcel parcel, int i, String str) {
        if (str == null) {
            return;
        }
        int iP = p(i, parcel);
        parcel.writeString(str);
        q(iP, parcel);
    }

    public static void m(Parcel parcel, int i, List list) {
        if (list == null) {
            return;
        }
        int iP = p(i, parcel);
        parcel.writeStringList(list);
        q(iP, parcel);
    }

    public static void n(Parcel parcel, int i, Parcelable[] parcelableArr, int i2) {
        if (parcelableArr == null) {
            return;
        }
        int iP = p(i, parcel);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i2);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        q(iP, parcel);
    }

    public static void o(Parcel parcel, int i, List list) {
        if (list == null) {
            return;
        }
        int iP = p(i, parcel);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Parcelable parcelable = (Parcelable) list.get(i2);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        q(iP, parcel);
    }

    public static int p(int i, Parcel parcel) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void q(int i, Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    public static void r(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }
}
