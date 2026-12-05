package defpackage;

import android.content.Context;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class fi0 {
    public final i65 a;
    public final Context b;
    public final Object c;
    public final LinkedHashSet d;
    public Object e;

    public fi0(Context context, i65 i65Var) {
        this.a = i65Var;
        Context applicationContext = context.getApplicationContext();
        xv1.e(applicationContext, "context.applicationContext");
        this.b = applicationContext;
        this.c = new Object();
        this.d = new LinkedHashSet();
    }

    public abstract Object a();

    public final void b(Object obj) {
        synchronized (this.c) {
            Object obj2 = this.e;
            if (obj2 == null || !obj2.equals(obj)) {
                this.e = obj;
                ((jw1) this.a.d).execute(new g(ic0.w0(this.d), this, 19));
            }
        }
    }

    public abstract void c();

    public abstract void d();
}
