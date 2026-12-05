package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h11 extends ea6 {
    public final /* synthetic */ i11 a;

    public h11(i11 i11Var) {
        this.a = i11Var;
    }

    @Override // defpackage.ea6
    public final void b(Throwable th) {
        this.a.a.d(th);
    }

    @Override // defpackage.ea6
    public final void c(r74 r74Var) {
        i11 i11Var = this.a;
        i11Var.c = r74Var;
        r74 r74Var2 = i11Var.c;
        n11 n11Var = i11Var.a;
        i11Var.b = new l65(r74Var2, n11Var.g, n11Var.i, Build.VERSION.SDK_INT >= 34 ? s11.a() : ga6.b());
        n11 n11Var2 = i11Var.a;
        n11Var2.getClass();
        ArrayList arrayList = new ArrayList();
        n11Var2.a.writeLock().lock();
        try {
            n11Var2.c = 1;
            arrayList.addAll(n11Var2.b);
            n11Var2.b.clear();
            n11Var2.a.writeLock().unlock();
            n11Var2.d.post(new ps(arrayList, n11Var2.c, (Throwable) null));
        } catch (Throwable th) {
            n11Var2.a.writeLock().unlock();
            throw th;
        }
    }
}
