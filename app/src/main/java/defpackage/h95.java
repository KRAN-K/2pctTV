package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h95 extends r85 {
    public final i94 b;
    public final /* synthetic */ int c;
    public final Object d;

    public h95(int i, i94 i94Var) {
        super(i);
        this.b = i94Var;
    }

    @Override // defpackage.r85
    public final boolean a(k85 k85Var) {
        switch (this.c) {
            case 0:
                return ((v85) this.d).a.c;
            default:
                v85 v85Var = (v85) k85Var.j.get((y42) this.d);
                return v85Var != null && v85Var.a.c;
        }
    }

    @Override // defpackage.r85
    public final g91[] b(k85 k85Var) {
        switch (this.c) {
            case 0:
                return ((v85) this.d).a.b;
            default:
                v85 v85Var = (v85) k85Var.j.get((y42) this.d);
                if (v85Var == null) {
                    return null;
                }
                return v85Var.a.b;
        }
    }

    @Override // defpackage.r85
    public final void c(Status status) {
        this.b.c(new nc(status));
    }

    @Override // defpackage.r85
    public final void d(Exception exc) {
        this.b.c(exc);
    }

    @Override // defpackage.r85
    public final void e(k85 k85Var) throws DeadObjectException {
        try {
            h(k85Var);
        } catch (DeadObjectException e) {
            c(r85.g(e));
            throw e;
        } catch (RemoteException e2) {
            c(r85.g(e2));
        } catch (RuntimeException e3) {
            this.b.c(e3);
        }
    }

    @Override // defpackage.r85
    public final /* bridge */ /* synthetic */ void f(sp5 sp5Var, boolean z) {
        int i = this.c;
    }

    public final void h(k85 k85Var) {
        switch (this.c) {
            case 0:
                qi3 qi3Var = ((v85) this.d).a;
                ((j85) ((x85) qi3Var).e.T).accept(k85Var.f, this.b);
                y42 y42Var = ((v85) this.d).a.a.b;
                if (y42Var != null) {
                    k85Var.j.put(y42Var, (v85) this.d);
                }
                break;
            default:
                v85 v85Var = (v85) k85Var.j.remove((y42) this.d);
                if (v85Var == null) {
                    this.b.d(Boolean.FALSE);
                } else {
                    ((oi1) ((y85) v85Var.b).b.U).accept(k85Var.f, this.b);
                    z42 z42Var = v85Var.a.a;
                    z42Var.getClass();
                    z42Var.b = null;
                }
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h95(y42 y42Var, i94 i94Var) {
        this(4, i94Var);
        this.c = 1;
        this.d = y42Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h95(v85 v85Var, i94 i94Var) {
        this(3, i94Var);
        this.c = 0;
        this.d = v85Var;
    }

    private final /* bridge */ /* synthetic */ void i(sp5 sp5Var, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(sp5 sp5Var, boolean z) {
    }
}
