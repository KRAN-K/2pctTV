package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class nk5 {
    public static final y11 R = new y11("NO_THREAD_ELEMENTS", 4);

    public static boolean b(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static final void c(kk0 kk0Var, Object obj) {
        if (obj == R) {
            return;
        }
        if (!(obj instanceof za4)) {
            Object objQ = kk0Var.q(null, jd0.Z);
            xv1.d(objQ, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            cd2.z(objQ);
            throw null;
        }
        za4 za4Var = (za4) obj;
        wa4[] wa4VarArr = za4Var.b;
        int length = wa4VarArr.length - 1;
        if (length < 0) {
            return;
        }
        wa4 wa4Var = wa4VarArr[length];
        xv1.c(null);
        Object obj2 = za4Var.a[length];
        throw null;
    }

    public static final Object d(kk0 kk0Var, Object obj) {
        if (obj == null) {
            obj = kk0Var.q(0, jd0.Y);
            xv1.c(obj);
        }
        if (obj == 0) {
            return R;
        }
        if (obj instanceof Integer) {
            return kk0Var.q(new za4(((Number) obj).intValue(), kk0Var), jd0.a0);
        }
        cd2.z(obj);
        throw null;
    }
}
