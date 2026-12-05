package defpackage;

import android.os.SystemClock;
import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class b26 {
    public static final String a(es3 es3Var, qx1 qx1Var) {
        xv1.f(es3Var, "<this>");
        xv1.f(qx1Var, "json");
        for (Annotation annotation : es3Var.getAnnotations()) {
            if (annotation instanceof yx1) {
                return ((yx1) annotation).discriminator();
            }
        }
        return qx1Var.a.e;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0032  */
    public static q6 b(zc zcVar, boolean z) {
        boolean z2;
        nj3 nj3VarD = mj3.d(zcVar);
        if (!nj3VarD.T || c24.J(nj3VarD.U)) {
            return null;
        }
        String str = f8.y;
        f8 f8VarF = d26.f(zcVar, e8.BANNER);
        if (c96.c(zcVar) ? f8VarF.b : f8VarF.a) {
            if (z ? f8VarF.u : f8VarF.v) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (!z2 || j93.a.A(zcVar) || SystemClock.elapsedRealtime() < q6.r) {
            return null;
        }
        String str2 = nj3VarD.U;
        if (!k24.u(str2, "https://", true)) {
            return null;
        }
        boolean zC = c96.c(zcVar);
        c8.a.b();
        try {
            return new q6(zcVar, str2, zC, z);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    public static final Object c(o14 o14Var, e02 e02Var) {
        String strD;
        xv1.f(o14Var, "<this>");
        xv1.f(e02Var, "deserializer");
        if (!(e02Var instanceof i83)) {
            return e02Var.deserialize(o14Var);
        }
        zx1 zx1Var = o14Var.H().a;
        String strA = a(e02Var.getDescriptor(), o14Var.H());
        jy1 jy1VarG = o14Var.G();
        es3 descriptor = e02Var.getDescriptor();
        if (!(jy1VarG instanceof az1)) {
            throw a85.a(-1, "Expected " + bi3.a(az1.class) + " as the serialized body of " + descriptor.a() + ", but had " + bi3.a(jy1VarG.getClass()));
        }
        az1 az1Var = (az1) jy1VarG;
        jy1 jy1Var = (jy1) az1Var.get(strA);
        if (jy1Var != null) {
            int i = ly1.a;
            gz1 gz1Var = jy1Var instanceof gz1 ? (gz1) jy1Var : null;
            if (gz1Var == null) {
                throw new IllegalArgumentException("Element " + bi3.a(jy1Var.getClass()) + " is not a JsonPrimitive");
            }
            if (gz1Var instanceof wy1) {
                strD = null;
            } else {
                strD = gz1Var.d();
            }
        } else {
            strD = null;
        }
        try {
            c26.a((i83) e02Var, o14Var, strD);
            throw null;
        } catch (ks3 e) {
            String message = e.getMessage();
            xv1.c(message);
            throw a85.b(message, az1Var.toString(), -1);
        }
    }
}
