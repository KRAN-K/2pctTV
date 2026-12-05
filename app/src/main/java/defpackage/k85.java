package defpackage;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k85 implements hi1, ii1 {
    public final hc f;
    public final sc g;
    public final sp5 h;
    public final int k;
    public final z85 l;
    public boolean m;
    public final /* synthetic */ ki1 q;
    public final LinkedList e = new LinkedList();
    public final HashSet i = new HashSet();
    public final HashMap j = new HashMap();
    public final ArrayList n = new ArrayList();
    public yg0 o = null;
    public int p = 0;

    public k85(ki1 ki1Var, ei1 ei1Var) {
        this.q = ki1Var;
        ui3 ui3Var = ki1Var.d0;
        hc hcVarZab = ei1Var.zab(ui3Var.getLooper(), this);
        this.f = hcVarZab;
        this.g = ei1Var.getApiKey();
        this.h = new sp5(18);
        this.k = ei1Var.zaa();
        if (hcVarZab.requiresSignIn()) {
            this.l = ei1Var.zac(ki1Var.V, ui3Var);
        } else {
            this.l = null;
        }
    }

    public final g91 a(g91[] g91VarArr) {
        if (g91VarArr != null && g91VarArr.length != 0) {
            g91[] availableFeatures = this.f.getAvailableFeatures();
            if (availableFeatures == null) {
                availableFeatures = new g91[0];
            }
            int length = availableFeatures.length;
            tg tgVar = new tg();
            if (length == 0) {
                tgVar.R = ex2.a;
                tgVar.S = ex2.b;
            } else {
                tgVar.a(length);
            }
            tgVar.T = 0;
            for (g91 g91Var : availableFeatures) {
                tgVar.put(g91Var.R, Long.valueOf(g91Var.d()));
            }
            for (g91 g91Var2 : g91VarArr) {
                Long l = (Long) tgVar.getOrDefault(g91Var2.R, null);
                if (l == null || l.longValue() < g91Var2.d()) {
                    return g91Var2;
                }
            }
        }
        return null;
    }

    public final void b(yg0 yg0Var) {
        HashSet hashSet = this.i;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (ga5.a(yg0Var, yg0.V)) {
                this.f.getEndpointPackageName();
            }
            throw null;
        }
    }

    public final void c(Status status) {
        k26.b(this.q.d0);
        d(status, null, false);
    }

    public final void d(Status status, Exception exc, boolean z) {
        k26.b(this.q.d0);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            r85 r85Var = (r85) it.next();
            if (!z || r85Var.a == 2) {
                if (status != null) {
                    r85Var.c(status);
                } else {
                    r85Var.d(exc);
                }
                it.remove();
            }
        }
    }

    public final void e() {
        LinkedList linkedList = this.e;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            r85 r85Var = (r85) arrayList.get(i);
            if (!this.f.isConnected()) {
                return;
            }
            if (i(r85Var)) {
                linkedList.remove(r85Var);
            }
        }
    }

    public final void f() {
        hc hcVar = this.f;
        ki1 ki1Var = this.q;
        k26.b(ki1Var.d0);
        this.o = null;
        b(yg0.V);
        ui3 ui3Var = ki1Var.d0;
        if (this.m) {
            sc scVar = this.g;
            ui3Var.removeMessages(11, scVar);
            ui3Var.removeMessages(9, scVar);
            this.m = false;
        }
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            v85 v85Var = (v85) it.next();
            if (a(v85Var.a.b) != null) {
                it.remove();
            } else {
                try {
                    qi3 qi3Var = v85Var.a;
                    pi6 pi6Var = new pi6();
                    j85 j85Var = (j85) ((x85) qi3Var).e.T;
                    j85Var.getClass();
                    nj6 nj6Var = (nj6) hcVar;
                    md5 md5Var = (md5) nj6Var.getService();
                    ii5 ii5Var = ((mi5) j85Var.S).a;
                    Parcel parcelA0 = md5Var.A0();
                    bj5.d(parcelA0, ii5Var);
                    md5Var.D0(18, parcelA0);
                    md5 md5Var2 = (md5) nj6Var.getService();
                    md5Var2.D0(17, md5Var2.A0());
                    pi6Var.n(null);
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    hcVar.disconnect("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                    it.remove();
                }
            }
        }
        e();
        h();
    }

    public final void g(int i) {
        ki1 ki1Var = this.q;
        ui3 ui3Var = ki1Var.d0;
        k26.b(ki1Var.d0);
        this.o = null;
        this.m = true;
        String lastDisconnectMessage = this.f.getLastDisconnectMessage();
        sp5 sp5Var = this.h;
        sp5Var.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (lastDisconnectMessage != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(lastDisconnectMessage);
        }
        sp5Var.p(true, new Status(20, sb.toString(), null, null));
        sc scVar = this.g;
        ui3Var.sendMessageDelayed(Message.obtain(ui3Var, 9, scVar), 5000L);
        ui3Var.sendMessageDelayed(Message.obtain(ui3Var, 11, scVar), 120000L);
        ((SparseIntArray) ki1Var.X.S).clear();
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            ((v85) it.next()).c.run();
        }
    }

    public final void h() {
        ki1 ki1Var = this.q;
        ui3 ui3Var = ki1Var.d0;
        sc scVar = this.g;
        ui3Var.removeMessages(12, scVar);
        ui3Var.sendMessageDelayed(ui3Var.obtainMessage(12, scVar), ki1Var.R);
    }

    public final boolean i(r85 r85Var) {
        if (!(r85Var instanceof r85)) {
            sp5 sp5Var = this.h;
            hc hcVar = this.f;
            r85Var.f(sp5Var, hcVar.requiresSignIn());
            try {
                r85Var.e(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                hcVar.disconnect("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        g91 g91VarA = a(r85Var.b(this));
        if (g91VarA == null) {
            sp5 sp5Var2 = this.h;
            hc hcVar2 = this.f;
            r85Var.f(sp5Var2, hcVar2.requiresSignIn());
            try {
                r85Var.e(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                hcVar2.disconnect("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        this.f.getClass();
        if (!this.q.e0 || !r85Var.a(this)) {
            r85Var.d(new dv4(g91VarA));
            return true;
        }
        l85 l85Var = new l85(this.g, g91VarA);
        int iIndexOf = this.n.indexOf(l85Var);
        if (iIndexOf >= 0) {
            l85 l85Var2 = (l85) this.n.get(iIndexOf);
            this.q.d0.removeMessages(15, l85Var2);
            ui3 ui3Var = this.q.d0;
            ui3Var.sendMessageDelayed(Message.obtain(ui3Var, 15, l85Var2), 5000L);
            return false;
        }
        this.n.add(l85Var);
        ui3 ui3Var2 = this.q.d0;
        ui3Var2.sendMessageDelayed(Message.obtain(ui3Var2, 15, l85Var), 5000L);
        ui3 ui3Var3 = this.q.d0;
        ui3Var3.sendMessageDelayed(Message.obtain(ui3Var3, 16, l85Var), 120000L);
        yg0 yg0Var = new yg0(2, null);
        if (j(yg0Var)) {
            return false;
        }
        this.q.b(yg0Var, this.k);
        return false;
    }

    public final boolean j(yg0 yg0Var) {
        synchronized (ki1.h0) {
        }
        return false;
    }

    public final boolean k(boolean z) {
        k26.b(this.q.d0);
        hc hcVar = this.f;
        if (!hcVar.isConnected() || !this.j.isEmpty()) {
            return false;
        }
        sp5 sp5Var = this.h;
        if (((Map) sp5Var.R).isEmpty() && ((Map) sp5Var.S).isEmpty()) {
            hcVar.disconnect("Timing out service connection.");
            return true;
        }
        if (!z) {
            return false;
        }
        h();
        return false;
    }

    public final void l() {
        ki1 ki1Var = this.q;
        k26.b(ki1Var.d0);
        hc hcVar = this.f;
        if (hcVar.isConnected() || hcVar.isConnecting()) {
            return;
        }
        try {
            v06 v06Var = ki1Var.X;
            Context context = ki1Var.V;
            SparseIntArray sparseIntArray = (SparseIntArray) v06Var.S;
            k26.h(context);
            int iC = 0;
            if (hcVar.requiresGooglePlayServices()) {
                int minApkVersion = hcVar.getMinApkVersion();
                int i = ((SparseIntArray) v06Var.S).get(minApkVersion, -1);
                if (i != -1) {
                    iC = i;
                } else {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= sparseIntArray.size()) {
                            iC = -1;
                            break;
                        }
                        int iKeyAt = sparseIntArray.keyAt(i2);
                        if (iKeyAt > minApkVersion && sparseIntArray.get(iKeyAt) == 0) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (iC == -1) {
                        iC = ((fi1) v06Var.T).c(context, minApkVersion);
                    }
                    sparseIntArray.put(minApkVersion, iC);
                }
            }
            if (iC != 0) {
                yg0 yg0Var = new yg0(iC, null);
                yg0Var.toString();
                n(yg0Var, null);
                return;
            }
            pf0 pf0Var = new pf0(ki1Var, hcVar, this.g);
            if (hcVar.requiresSignIn()) {
                z85 z85Var = this.l;
                k26.h(z85Var);
                Handler handler = z85Var.g;
                mb0 mb0Var = z85Var.j;
                rv3 rv3Var = z85Var.k;
                if (rv3Var != null) {
                    rv3Var.disconnect();
                }
                mb0Var.g = Integer.valueOf(System.identityHashCode(z85Var));
                z85Var.k = (rv3) z85Var.h.buildClient(z85Var.f, handler.getLooper(), mb0Var, (Object) mb0Var.f, (hi1) z85Var, (ii1) z85Var);
                z85Var.l = pf0Var;
                Set set = z85Var.i;
                if (set == null || set.isEmpty()) {
                    handler.post(new ii4(z85Var, 6));
                } else {
                    rv3 rv3Var2 = z85Var.k;
                    rv3Var2.getClass();
                    rv3Var2.connect(new m35(rv3Var2, 10));
                }
            }
            try {
                hcVar.connect(pf0Var);
            } catch (SecurityException e) {
                n(new yg0(10), e);
            }
        } catch (IllegalStateException e2) {
            n(new yg0(10), e2);
        }
    }

    public final void m(r85 r85Var) {
        k26.b(this.q.d0);
        boolean zIsConnected = this.f.isConnected();
        LinkedList linkedList = this.e;
        if (zIsConnected) {
            if (i(r85Var)) {
                h();
                return;
            } else {
                linkedList.add(r85Var);
                return;
            }
        }
        linkedList.add(r85Var);
        yg0 yg0Var = this.o;
        if (yg0Var == null || yg0Var.S == 0 || yg0Var.T == null) {
            l();
        } else {
            n(yg0Var, null);
        }
    }

    @Override // defpackage.sg0
    public final void m0() {
        Looper looperMyLooper = Looper.myLooper();
        ui3 ui3Var = this.q.d0;
        if (looperMyLooper == ui3Var.getLooper()) {
            f();
        } else {
            ui3Var.post(new ii4(this, 4));
        }
    }

    public final void n(yg0 yg0Var, RuntimeException runtimeException) {
        rv3 rv3Var;
        k26.b(this.q.d0);
        z85 z85Var = this.l;
        if (z85Var != null && (rv3Var = z85Var.k) != null) {
            rv3Var.disconnect();
        }
        k26.b(this.q.d0);
        this.o = null;
        ((SparseIntArray) this.q.X.S).clear();
        b(yg0Var);
        if ((this.f instanceof p95) && yg0Var.S != 24) {
            ki1 ki1Var = this.q;
            ki1Var.S = true;
            ui3 ui3Var = ki1Var.d0;
            ui3Var.sendMessageDelayed(ui3Var.obtainMessage(19), 300000L);
        }
        if (yg0Var.S == 4) {
            c(ki1.g0);
            return;
        }
        if (this.e.isEmpty()) {
            this.o = yg0Var;
            return;
        }
        if (runtimeException != null) {
            k26.b(this.q.d0);
            d(null, runtimeException, false);
            return;
        }
        if (!this.q.e0) {
            c(ki1.c(this.g, yg0Var));
            return;
        }
        d(ki1.c(this.g, yg0Var), null, true);
        if (this.e.isEmpty() || j(yg0Var) || this.q.b(yg0Var, this.k)) {
            return;
        }
        if (yg0Var.S == 18) {
            this.m = true;
        }
        if (!this.m) {
            c(ki1.c(this.g, yg0Var));
            return;
        }
        ki1 ki1Var2 = this.q;
        sc scVar = this.g;
        ui3 ui3Var2 = ki1Var2.d0;
        ui3Var2.sendMessageDelayed(Message.obtain(ui3Var2, 9, scVar), 5000L);
    }

    public final void o(yg0 yg0Var) {
        k26.b(this.q.d0);
        hc hcVar = this.f;
        hcVar.disconnect("onSignInFailed for " + hcVar.getClass().getName() + " with " + String.valueOf(yg0Var));
        n(yg0Var, null);
    }

    @Override // defpackage.nu2
    public final void onConnectionFailed(yg0 yg0Var) {
        n(yg0Var, null);
    }

    @Override // defpackage.sg0
    public final void onConnectionSuspended(int i) {
        Looper looperMyLooper = Looper.myLooper();
        ui3 ui3Var = this.q.d0;
        if (looperMyLooper == ui3Var.getLooper()) {
            g(i);
        } else {
            ui3Var.post(new ps(this, i, 7));
        }
    }

    public final void p() {
        k26.b(this.q.d0);
        Status status = ki1.f0;
        c(status);
        this.h.p(false, status);
        for (y42 y42Var : (y42[]) this.j.keySet().toArray(new y42[0])) {
            m(new h95(y42Var, new i94()));
        }
        b(new yg0(4));
        hc hcVar = this.f;
        if (hcVar.isConnected()) {
            hcVar.onUserSignOut(new j85(this, 0));
        }
    }
}
