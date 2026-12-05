package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n00 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ x00 S;
    public final /* synthetic */ ArrayList T;

    public /* synthetic */ n00(x00 x00Var, ArrayList arrayList, int i) {
        this.R = i;
        this.S = x00Var;
        this.T = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ah2 ah2Var;
        switch (this.R) {
            case 0:
                x00 x00Var = this.S;
                ArrayList arrayList = this.T;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                boolean z = false;
                boolean z2 = false;
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    il ilVar = (il) obj;
                    if (x00Var.R.d(ilVar.a)) {
                        x00Var.R.R.remove(ilVar.a);
                        arrayList2.add(ilVar.a);
                        if (ilVar.b == y93.class) {
                            z2 = true;
                        }
                    }
                }
                if (arrayList2.isEmpty()) {
                    return;
                }
                x00Var.t("Use cases [" + TextUtils.join(", ", arrayList2) + "] now DETACHED for camera");
                if (z2) {
                    x00Var.X.h.getClass();
                }
                x00Var.p();
                if (x00Var.R.c().isEmpty()) {
                    x00Var.X.l.c = false;
                } else {
                    x00Var.L();
                }
                if (!x00Var.R.b().isEmpty()) {
                    x00Var.K();
                    x00Var.D();
                    if (x00Var.y0 == 9) {
                        x00Var.B();
                        return;
                    }
                    return;
                }
                x00Var.X.j();
                x00Var.D();
                x00Var.X.p(false);
                x00Var.c0 = x00Var.z();
                x00Var.t("Closing camera.");
                switch (t00.B(x00Var.y0)) {
                    case 3:
                        n26.f(null, x00Var.a0 == null);
                        x00Var.E(3);
                        return;
                    case 4:
                    default:
                        x00Var.t("close() ignored due to being in state: ".concat(t00.C(x00Var.y0)));
                        return;
                    case 5:
                    case 6:
                    case 7:
                        if (x00Var.Y.a() || ((ah2Var = (ah2) x00Var.x0.S) != null && !((AtomicBoolean) ah2Var.S).get())) {
                            z = true;
                        }
                        x00Var.x0.d();
                        x00Var.E(5);
                        if (z) {
                            n26.f(null, x00Var.d0.isEmpty());
                            x00Var.r();
                            return;
                        }
                        return;
                    case 8:
                    case 9:
                        x00Var.E(5);
                        x00Var.q();
                        return;
                }
            default:
                x00 x00Var2 = this.S;
                ArrayList arrayList3 = this.T;
                k00 k00Var = x00Var2.X;
                try {
                    x00Var2.H(arrayList3);
                    return;
                } finally {
                    k00Var.j();
                }
        }
    }
}
