package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class j95 extends r85 {
    public final h94 b;
    public final i94 c;
    public final l04 d;

    public j95(int i, h94 h94Var, i94 i94Var, l04 l04Var) {
        super(i);
        this.c = i94Var;
        this.b = h94Var;
        this.d = l04Var;
        if (i == 2 && h94Var.b) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // defpackage.r85
    public final boolean a(k85 k85Var) {
        return this.b.b;
    }

    @Override // defpackage.r85
    public final g91[] b(k85 k85Var) {
        return this.b.a;
    }

    @Override // defpackage.r85
    public final void c(Status status) {
        ((jv5) this.d).getClass();
        this.c.c(j26.d(status));
    }

    @Override // defpackage.r85
    public final void d(Exception exc) {
        this.c.c(exc);
    }

    @Override // defpackage.r85
    public final void e(k85 k85Var) throws DeadObjectException {
        i94 i94Var = this.c;
        try {
            h94 h94Var = this.b;
            ((lj3) ((a95) h94Var).d.d).accept(k85Var.f, i94Var);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            c(r85.g(e2));
        } catch (RuntimeException e3) {
            i94Var.c(e3);
        }
    }

    @Override // defpackage.r85
    public final void f(sp5 sp5Var, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) sp5Var.S;
        i94 i94Var = this.c;
        map.put(i94Var, boolValueOf);
        i94Var.a.b(new t65(sp5Var, i94Var, 18));
    }
}
