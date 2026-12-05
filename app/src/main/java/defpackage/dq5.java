package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dq5 {
    public final sm5 a;
    public final String b;
    public final String c;
    public final Class[] e;
    public volatile Method d = null;
    public final CountDownLatch f = new CountDownLatch(1);

    public dq5(sm5 sm5Var, String str, String str2, Class... clsArr) {
        this.a = sm5Var;
        this.b = str;
        this.c = str2;
        this.e = clsArr;
        sm5Var.b.submit(new ii4(this, 13));
    }
}
