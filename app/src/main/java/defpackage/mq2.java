package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mq2 extends fi0 {
    public final ConnectivityManager f;
    public final lq2 g;

    public mq2(Context context, i65 i65Var) {
        super(context, i65Var);
        Object systemService = this.b.getSystemService("connectivity");
        xv1.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f = (ConnectivityManager) systemService;
        this.g = new lq2(this, 0);
    }

    @Override // defpackage.fi0
    public final Object a() {
        return nq2.a(this.f);
    }

    @Override // defpackage.fi0
    public final void c() {
        try {
            z62 z62VarD = z62.d();
            String str = nq2.a;
            z62VarD.getClass();
            eq2.a(this.f, this.g);
        } catch (IllegalArgumentException e) {
            z62.d().b(nq2.a, "Received exception while registering network callback", e);
        } catch (SecurityException e2) {
            z62.d().b(nq2.a, "Received exception while registering network callback", e2);
        }
    }

    @Override // defpackage.fi0
    public final void d() {
        try {
            z62 z62VarD = z62.d();
            String str = nq2.a;
            z62VarD.getClass();
            cq2.c(this.f, this.g);
        } catch (IllegalArgumentException e) {
            z62.d().b(nq2.a, "Received exception while unregistering network callback", e);
        } catch (SecurityException e2) {
            z62.d().b(nq2.a, "Received exception while unregistering network callback", e2);
        }
    }
}
