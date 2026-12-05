package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nf2 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ qf2 c;

    public nf2(qf2 qf2Var) {
        this.c = qf2Var;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    public static void a(lf2 lf2Var, int i, Object obj, int i2) {
        boolean z;
        vf2 vf2Var = lf2Var.a;
        kf2 kf2Var = lf2Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    kf2Var.l((bg2) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    kf2Var.a();
                    break;
                case 514:
                    kf2Var.c();
                    break;
                case 515:
                    kf2Var.b();
                    break;
            }
        }
        tf2 tf2Var = (i == 264 || i == 262) ? (tf2) ((rw2) obj).b : (tf2) obj;
        tf2 tf2Var2 = (i == 264 || i == 262) ? (tf2) ((rw2) obj).a : null;
        if (tf2Var != null) {
            boolean zD = true;
            if ((lf2Var.d & 2) == 0 && !tf2Var.h(lf2Var.c)) {
                qf2 qf2VarC = vf2.c();
                if (qf2VarC == null) {
                    z = false;
                } else {
                    bg2 bg2Var = qf2VarC.q;
                    if (bg2Var == null ? false : bg2Var.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                zD = (z && tf2Var.d() && i == 262 && i2 == 3 && tf2Var2 != null) ? true ^ tf2Var2.d() : false;
            }
            if (zD) {
                switch (i) {
                    case 257:
                        kf2Var.d(tf2Var);
                        break;
                    case 258:
                        kf2Var.f(tf2Var);
                        break;
                    case 259:
                        kf2Var.e(tf2Var);
                        break;
                    case 260:
                        kf2Var.k(tf2Var);
                        break;
                    case 261:
                        kf2Var.getClass();
                        break;
                    case 262:
                        kf2Var.h(vf2Var, tf2Var, i2);
                        break;
                    case 263:
                        kf2Var.j(vf2Var, tf2Var, i2);
                        break;
                    case 264:
                        kf2Var.h(vf2Var, tf2Var, i2);
                        break;
                }
            }
        }
    }

    public final void b(int i, Object obj) {
        obtainMessage(i, obj).sendToTarget();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int iL;
        ArrayList arrayList = this.a;
        qf2 qf2Var = this.c;
        ArrayList arrayList2 = qf2Var.g;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && qf2Var.e().c.equals(((tf2) obj).c)) {
            qf2Var.p(true);
        }
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            tf2 tf2Var = (tf2) ((rw2) obj).b;
            qf2Var.c.t(tf2Var);
            if (qf2Var.r != null && tf2Var.d()) {
                int size = arrayList3.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    qf2Var.c.s((tf2) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case 257:
                    qf2Var.c.r((tf2) obj);
                    break;
                case 258:
                    qf2Var.c.s((tf2) obj);
                    break;
                case 259:
                    x74 x74Var = qf2Var.c;
                    tf2 tf2Var2 = (tf2) obj;
                    x74Var.getClass();
                    if (tf2Var2.c() != x74Var && (iL = x74Var.l(tf2Var2)) >= 0) {
                        x74Var.y((a84) x74Var.i0.get(iL));
                    }
                    break;
            }
        } else {
            tf2 tf2Var3 = (tf2) ((rw2) obj).b;
            arrayList3.add(tf2Var3);
            qf2Var.c.r(tf2Var3);
            qf2Var.c.t(tf2Var3);
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    int size3 = arrayList.size();
                    for (int i4 = 0; i4 < size3; i4++) {
                        a((lf2) arrayList.get(i4), i, obj, i2);
                    }
                    return;
                }
                vf2 vf2Var = (vf2) ((WeakReference) arrayList2.get(size2)).get();
                if (vf2Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(vf2Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
