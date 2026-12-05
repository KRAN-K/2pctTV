package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mb2 implements Handler.Callback {
    public final Handler R;
    public final /* synthetic */ nb2 S;

    public mb2(nb2 nb2Var, ra2 ra2Var) {
        this.S = nb2Var;
        Handler handlerL = lw4.l(this);
        this.R = handlerL;
        ra2Var.n(this, handlerL);
    }

    public final void a(long j) {
        Surface surface;
        nb2 nb2Var = this.S;
        if (this != nb2Var.a2 || nb2Var.C0 == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            nb2Var.p1 = true;
            return;
        }
        try {
            nb2Var.v0(j);
            nb2Var.B0(nb2Var.V1);
            nb2Var.r1.e++;
            oy4 oy4Var = nb2Var.B1;
            boolean z = oy4Var.d != 3;
            oy4Var.d = 3;
            ((i74) oy4Var.k).getClass();
            oy4Var.f = lw4.Q(SystemClock.elapsedRealtime());
            if (z && (surface = nb2Var.J1) != null) {
                h93 h93Var = nb2Var.y1;
                Handler handler = (Handler) h93Var.S;
                if (handler != null) {
                    handler.post(new xy4(h93Var, surface, SystemClock.elapsedRealtime()));
                }
                nb2Var.M1 = true;
            }
            nb2Var.d0(j);
        } catch (q61 e) {
            nb2Var.q1 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        int i3 = lw4.a;
        a(((((long) i) & 4294967295L) << 32) | (4294967295L & ((long) i2)));
        return true;
    }
}
