package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class yf3 {
    public static final Object a = null;

    public static int a(Context context, String str) {
        if (str == null) {
            throw new NullPointerException("permission must be non-null");
        }
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return ls2.a(new qs2(context).b) ? 0 : -1;
    }

    public static ColorStateList b(Context context, int i) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        nl3 nl3Var;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        ol3 ol3Var = new ol3(resources, theme);
        synchronized (ql3.c) {
            try {
                SparseArray sparseArray = (SparseArray) ql3.b.get(ol3Var);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (nl3Var = (nl3) sparseArray.get(i)) == null) {
                    colorStateList = null;
                } else {
                    if (nl3Var.b.equals(resources.getConfiguration())) {
                        if (theme != null || nl3Var.c != 0) {
                            if (theme == null || nl3Var.c != theme.hashCode()) {
                            }
                        }
                        colorStateList = nl3Var.a;
                    }
                    sparseArray.remove(i);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = ql3.a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.type;
        if (i2 < 28 || i2 > 31) {
            try {
                colorStateListA = dd0.a(resources, resources.getXml(i), theme);
            } catch (Exception unused) {
            }
        }
        if (colorStateListA == null) {
            return ml3.b(resources, i, theme);
        }
        synchronized (ql3.c) {
            try {
                WeakHashMap weakHashMap = ql3.b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(ol3Var);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(ol3Var, sparseArray2);
                }
                sparseArray2.append(i, new nl3(colorStateListA, ol3Var.a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListA;
    }

    public static Executor c(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? kj0.a(context) : new jw1(new Handler(context.getMainLooper()), 1);
    }

    public static String d(String str, String str2) {
        xv1.f(str, "tableName");
        xv1.f(str2, "triggerType");
        return "`room_table_modification_trigger_" + str + '_' + str2 + '`';
    }

    public static String e(Context context) {
        String str = context.getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (u16.d(context, str) == 0) {
            return str;
        }
        throw new RuntimeException(cd2.p("Permission ", str, " is required by your application to receive broadcasts, please add it to your manifest"));
    }

    public static Intent f(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler, int i) {
        int i2 = i & 2;
        if (i2 == 0 && (i & 4) == 0) {
            throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
        }
        if (i2 != 0 && (i & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            return lj0.a(context, broadcastReceiver, intentFilter, null, handler, i);
        }
        if (i3 >= 26) {
            return jj0.a(context, broadcastReceiver, intentFilter, null, handler, i);
        }
        return (i & 4) != 0 ? context.registerReceiver(broadcastReceiver, intentFilter, e(context), handler) : context.registerReceiver(broadcastReceiver, intentFilter, null, handler);
    }

    public static int g(byte[] bArr, int i, h30 h30Var) throws tb5 {
        int iN = n(bArr, i, h30Var);
        int i2 = h30Var.a;
        if (i2 < 0) {
            throw tb5.c();
        }
        if (i2 > bArr.length - iN) {
            throw tb5.e();
        }
        if (i2 == 0) {
            h30Var.c = va5.S;
            return iN;
        }
        h30Var.c = va5.i(iN, bArr, i2);
        return iN + i2;
    }

    public static int h(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static int i(qc5 qc5Var, byte[] bArr, int i, int i2, int i3, h30 h30Var) {
        ic5 ic5Var = (ic5) qc5Var;
        Object objZze = ic5Var.zze();
        int iZ = ic5Var.z(objZze, bArr, i, i2, i3, h30Var);
        ic5Var.zzf(objZze);
        h30Var.c = objZze;
        return iZ;
    }

    public static int j(qc5 qc5Var, byte[] bArr, int i, int i2, h30 h30Var) throws tb5 {
        int iO = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iO = o(i3, bArr, iO, h30Var);
            i3 = h30Var.a;
        }
        int i4 = iO;
        if (i3 < 0 || i3 > i2 - i4) {
            throw tb5.e();
        }
        Object objZze = qc5Var.zze();
        int i5 = i4 + i3;
        qc5Var.a(objZze, bArr, i4, i5, h30Var);
        qc5Var.zzf(objZze);
        h30Var.c = objZze;
        return i5;
    }

    public static int k(qc5 qc5Var, int i, byte[] bArr, int i2, int i3, qb5 qb5Var, h30 h30Var) throws tb5 {
        int iJ = j(qc5Var, bArr, i2, i3, h30Var);
        qb5Var.add(h30Var.c);
        while (iJ < i3) {
            int iN = n(bArr, iJ, h30Var);
            if (i != h30Var.a) {
                break;
            }
            iJ = j(qc5Var, bArr, iN, i3, h30Var);
            qb5Var.add(h30Var.c);
        }
        return iJ;
    }

    public static int l(byte[] bArr, int i, h30 h30Var) throws tb5 {
        int iN = n(bArr, i, h30Var);
        int i2 = h30Var.a;
        if (i2 < 0) {
            throw tb5.c();
        }
        if (i2 == 0) {
            h30Var.c = "";
            return iN;
        }
        h30Var.c = new String(bArr, iN, i2, rb5.a);
        return iN + i2;
    }

    public static int m(int i, byte[] bArr, int i2, int i3, yc5 yc5Var, h30 h30Var) throws tb5 {
        if ((i >>> 3) == 0) {
            throw new tb5("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iQ = q(bArr, i2, h30Var);
            yc5Var.c(i, Long.valueOf(h30Var.b));
            return iQ;
        }
        if (i4 == 1) {
            yc5Var.c(i, Long.valueOf(r(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iN = n(bArr, i2, h30Var);
            int i5 = h30Var.a;
            if (i5 < 0) {
                throw tb5.c();
            }
            if (i5 > bArr.length - iN) {
                throw tb5.e();
            }
            if (i5 == 0) {
                yc5Var.c(i, va5.S);
            } else {
                yc5Var.c(i, va5.i(iN, bArr, i5));
            }
            return iN + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new tb5("Protocol message contained an invalid tag (zero).");
            }
            yc5Var.c(i, Integer.valueOf(h(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        yc5 yc5VarB = yc5.b();
        int i7 = 0;
        while (i2 < i3) {
            int iN2 = n(bArr, i2, h30Var);
            i7 = h30Var.a;
            if (i7 == i6) {
                i2 = iN2;
                break;
            }
            i2 = m(i7, bArr, iN2, i3, yc5VarB, h30Var);
        }
        if (i2 > i3 || i7 != i6) {
            throw tb5.d();
        }
        yc5Var.c(i, yc5VarB);
        return i2;
    }

    public static int n(byte[] bArr, int i, h30 h30Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return o(b, bArr, i2, h30Var);
        }
        h30Var.a = b;
        return i2;
    }

    public static int o(int i, byte[] bArr, int i2, h30 h30Var) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            h30Var.a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            h30Var.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            h30Var.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            h30Var.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                h30Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int p(int i, byte[] bArr, int i2, int i3, qb5 qb5Var, h30 h30Var) {
        nb5 nb5Var = (nb5) qb5Var;
        int iN = n(bArr, i2, h30Var);
        nb5Var.e(h30Var.a);
        while (iN < i3) {
            int iN2 = n(bArr, iN, h30Var);
            if (i != h30Var.a) {
                break;
            }
            iN = n(bArr, iN2, h30Var);
            nb5Var.e(h30Var.a);
        }
        return iN;
    }

    public static int q(byte[] bArr, int i, h30 h30Var) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            h30Var.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        h30Var.b = j2;
        return i3;
    }

    public static long r(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }
}
