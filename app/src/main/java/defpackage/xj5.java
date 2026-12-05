package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class xj5 {
    public static final im0 a = new im0(26);
    public static final gl0 b;
    public static final hl0 c;

    static {
        int i = 27;
        b = new gl0(i);
        c = new hl0(i);
    }

    public static final oo3 a(ao2 ao2Var) {
        oo3 oo3Var;
        LinkedHashMap linkedHashMap = ao2Var.a;
        wo3 wo3Var = (wo3) linkedHashMap.get(a);
        if (wo3Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        o05 o05Var = (o05) linkedHashMap.get(b);
        if (o05Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(c);
        String str = (String) linkedHashMap.get(hn3.W);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        vo3 vo3VarL = wo3Var.c().l();
        Bundle bundle2 = null;
        so3 so3Var = vo3VarL instanceof so3 ? (so3) vo3VarL : null;
        if (so3Var == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = c(o05Var).b;
        oo3 oo3Var2 = (oo3) linkedHashMap2.get(str);
        if (oo3Var2 != null) {
            return oo3Var2;
        }
        so3Var.b();
        Bundle bundle3 = so3Var.c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = t46.b((qw2[]) Arrays.copyOf(new qw2[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                so3Var.c = null;
            }
            bundle2 = bundle4;
        }
        if (bundle2 != null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            oo3Var = new oo3();
        } else {
            ClassLoader classLoader = oo3.class.getClassLoader();
            xv1.c(classLoader);
            bundle.setClassLoader(classLoader);
            y72 y72Var = new y72(bundle.size());
            for (String str2 : bundle.keySet()) {
                xv1.c(str2);
                y72Var.put(str2, bundle.get(str2));
            }
            oo3Var = new oo3(y72Var.b());
        }
        linkedHashMap2.put(str, oo3Var);
        return oo3Var;
    }

    public static final void b(wo3 wo3Var) {
        r22 r22Var = wo3Var.e().d;
        if (r22Var != r22.S && r22Var != r22.T) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (wo3Var.c().l() == null) {
            so3 so3Var = new so3(wo3Var.c(), (o05) wo3Var);
            wo3Var.c().p("androidx.lifecycle.internal.SavedStateHandlesProvider", so3Var);
            wo3Var.e().a(new sg3(so3Var, 4));
        }
    }

    public static final to3 c(o05 o05Var) {
        qo3 qo3Var = new qo3();
        bl0 bl0VarA = o05Var instanceof ek1 ? ((ek1) o05Var).a() : al0.b;
        xv1.f(bl0VarA, "extras");
        n05 n05VarB = o05Var.b();
        xv1.f(n05VarB, "store");
        return (to3) new r74(n05VarB, qo3Var, bl0VarA).X(bi3.a(to3.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static float d(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    public static long e(int i, byte[] bArr) {
        return ((long) (((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16))) & 4294967295L;
    }

    public static void f(byte[] bArr, long j, int i) {
        int i2 = 0;
        while (i2 < 4) {
            bArr[i + i2] = (byte) (255 & j);
            i2++;
            j >>= 8;
        }
    }
}
