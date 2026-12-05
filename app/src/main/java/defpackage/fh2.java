package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fh2 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ ih2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh2(ih2 ih2Var, Looper looper) {
        super(looper);
        this.c = ih2Var;
        this.a = true;
        this.b = true;
    }

    public final void a(boolean z, boolean z2) {
        boolean z3 = false;
        this.a = this.a && z;
        if (this.b && z2) {
            z3 = true;
        }
        this.b = z3;
        if (hasMessages(1)) {
            return;
        }
        sendEmptyMessage(1);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        gg2 gg2Var;
        int iY;
        ih2 ih2Var = this.c;
        yi2 yi2Var = ih2Var.g;
        if (message.what != 1) {
            throw new IllegalStateException("Invalid message what=" + message.what);
        }
        e73 e73VarC = ih2Var.r.c(ih2Var.s.j1(), ih2Var.s.h1(), ih2Var.r.k);
        ih2Var.r = e73VarC;
        boolean z = this.a;
        boolean z2 = this.b;
        e73 e73VarA0 = yi2Var.A0(e73VarC);
        r74 r74Var = yi2Var.g;
        st1 st1VarQ = r74Var.Q();
        for (int i = 0; i < st1VarQ.size(); i++) {
            gg2 gg2Var2 = (gg2) st1VarQ.get(i);
            try {
                ne1 ne1VarV = r74Var.V(gg2Var2);
                if (ne1VarV != null) {
                    iY = ne1VarV.y();
                } else if (!(yi2Var.g.Z(gg2Var2) || ih2Var.h.g.Z(gg2Var2))) {
                    break;
                } else {
                    iY = 0;
                }
                oz2 oz2VarH = k06.h(r74Var.P(gg2Var2), ih2Var.s.q());
                fg2 fg2Var = gg2Var2.d;
                r26.h(fg2Var);
                gg2Var = gg2Var2;
                try {
                    fg2Var.c(iY, e73VarA0, oz2VarH, z, z2, gg2Var2.c);
                } catch (DeadObjectException unused) {
                    yi2Var.g.m0(gg2Var);
                } catch (RemoteException e) {
                    e = e;
                    qi5.h("Exception in " + gg2Var.toString(), e);
                }
            } catch (DeadObjectException unused2) {
                gg2Var = gg2Var2;
            } catch (RemoteException e2) {
                e = e2;
                gg2Var = gg2Var2;
            }
        }
        this.a = true;
        this.b = true;
    }
}
