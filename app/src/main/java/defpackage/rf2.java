package defpackage;

import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rf2 {
    public final gf2 a;
    public final int b;
    public final tf2 c;
    public final tf2 d;
    public final tf2 e;
    public final ArrayList f;
    public final WeakReference g;
    public zz h = null;
    public boolean i = false;
    public boolean j = false;

    public rf2(qf2 qf2Var, tf2 tf2Var, gf2 gf2Var, int i, tf2 tf2Var2, Collection collection) {
        this.g = new WeakReference(qf2Var);
        this.d = tf2Var;
        this.a = gf2Var;
        this.b = i;
        this.c = qf2Var.t;
        this.e = tf2Var2;
        this.f = collection != null ? new ArrayList(collection) : null;
        qf2Var.n.postDelayed(new dp0(this, 23), 15000L);
    }

    public final void a() {
        if (this.i || this.j) {
            return;
        }
        this.j = true;
        gf2 gf2Var = this.a;
        if (gf2Var != null) {
            gf2Var.h(0);
            gf2Var.d();
        }
    }

    public final void b() {
        zz zzVar;
        vf2.b();
        if (this.i || this.j) {
            return;
        }
        WeakReference weakReference = this.g;
        qf2 qf2Var = (qf2) weakReference.get();
        if (qf2Var == null || qf2Var.C != this || ((zzVar = this.h) != null && zzVar.isCancelled())) {
            a();
            return;
        }
        this.i = true;
        qf2Var.C = null;
        qf2 qf2Var2 = (qf2) weakReference.get();
        tf2 tf2Var = this.c;
        int i = this.b;
        if (qf2Var2 != null) {
            HashMap map = qf2Var2.x;
            if (qf2Var2.t == tf2Var) {
                Message messageObtainMessage = qf2Var2.n.obtainMessage(263, tf2Var);
                messageObtainMessage.arg1 = i;
                messageObtainMessage.sendToTarget();
                gf2 gf2Var = qf2Var2.u;
                if (gf2Var != null) {
                    gf2Var.h(i);
                    qf2Var2.u.d();
                }
                if (!map.isEmpty()) {
                    for (gf2 gf2Var2 : map.values()) {
                        gf2Var2.h(i);
                        gf2Var2.d();
                    }
                    map.clear();
                }
                qf2Var2.u = null;
            }
        }
        qf2 qf2Var3 = (qf2) weakReference.get();
        if (qf2Var3 == null) {
            return;
        }
        nf2 nf2Var = qf2Var3.n;
        tf2 tf2Var2 = this.d;
        qf2Var3.t = tf2Var2;
        qf2Var3.u = this.a;
        tf2 tf2Var3 = this.e;
        if (tf2Var3 == null) {
            Message messageObtainMessage2 = nf2Var.obtainMessage(262, new rw2(tf2Var, tf2Var2));
            messageObtainMessage2.arg1 = i;
            messageObtainMessage2.sendToTarget();
        } else {
            Message messageObtainMessage3 = nf2Var.obtainMessage(264, new rw2(tf2Var3, tf2Var2));
            messageObtainMessage3.arg1 = i;
            messageObtainMessage3.sendToTarget();
        }
        qf2Var3.x.clear();
        qf2Var3.g();
        qf2Var3.m();
        ArrayList arrayList = this.f;
        if (arrayList != null) {
            qf2Var3.t.n(arrayList);
        }
    }
}
