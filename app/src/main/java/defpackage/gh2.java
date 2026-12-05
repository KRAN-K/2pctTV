package defpackage;

import android.os.RemoteException;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gh2 implements qz2 {
    public final WeakReference R;
    public final WeakReference S;

    public gh2(ih2 ih2Var, l73 l73Var) {
        this.R = new WeakReference(ih2Var);
        this.S = new WeakReference(l73Var);
    }

    public final ih2 a() {
        return (ih2) this.R.get();
    }

    @Override // defpackage.qz2
    public final void onAudioAttributesChanged(ui uiVar) {
        jj4 jj4Var;
        boolean z;
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        if (((l73) this.S.get()) == null) {
            return;
        }
        e73 e73Var = ih2VarA.r;
        ez2 ez2Var = e73Var.a;
        int i = e73Var.b;
        qt3 qt3Var = e73Var.c;
        rz2 rz2Var = e73Var.d;
        rz2 rz2Var2 = e73Var.e;
        int i2 = e73Var.f;
        gz2 gz2Var = e73Var.g;
        int i3 = e73Var.h;
        boolean z2 = e73Var.i;
        qb4 qb4Var = e73Var.j;
        int i4 = e73Var.k;
        bz4 bz4Var = e73Var.l;
        bd2 bd2Var = e73Var.m;
        float f = e73Var.n;
        il0 il0Var = e73Var.p;
        su0 su0Var = e73Var.q;
        int i5 = e73Var.r;
        boolean z3 = e73Var.s;
        boolean z4 = e73Var.t;
        int i6 = e73Var.u;
        boolean z5 = e73Var.v;
        boolean z6 = e73Var.w;
        int i7 = e73Var.x;
        int i8 = e73Var.y;
        bd2 bd2Var2 = e73Var.z;
        long j = e73Var.A;
        long j2 = e73Var.B;
        long j3 = e73Var.C;
        mj4 mj4Var = e73Var.D;
        jj4 jj4Var2 = e73Var.E;
        try {
            if (!qb4Var.isEmpty()) {
                jj4Var = jj4Var2;
                if (qt3Var.a.b >= qb4Var.getWindowCount()) {
                    z = false;
                }
                r26.g(z);
                ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z2, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var2, j, j2, j3, mj4Var, jj4Var);
                ih2VarA.c.a(true, true);
                ih2VarA.h.j.m(uiVar);
                return;
            }
            jj4Var = jj4Var2;
            ih2VarA.h.j.m(uiVar);
            return;
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
            return;
        }
        z = true;
        r26.g(z);
        ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z2, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var2, j, j2, j3, mj4Var, jj4Var);
        ih2VarA.c.a(true, true);
    }

    @Override // defpackage.qz2
    public final void onAvailableCommandsChanged(oz2 oz2Var) {
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        if (((l73) this.S.get()) == null) {
            return;
        }
        ih2VarA.e(oz2Var);
    }

    @Override // defpackage.qz2
    public final void onCues(il0 il0Var) {
        jj4 jj4Var;
        boolean z;
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        if (((l73) this.S.get()) == null) {
            return;
        }
        e73 e73Var = ih2VarA.r;
        ez2 ez2Var = e73Var.a;
        int i = e73Var.b;
        qt3 qt3Var = e73Var.c;
        rz2 rz2Var = e73Var.d;
        rz2 rz2Var2 = e73Var.e;
        int i2 = e73Var.f;
        gz2 gz2Var = e73Var.g;
        int i3 = e73Var.h;
        boolean z2 = e73Var.i;
        qb4 qb4Var = e73Var.j;
        int i4 = e73Var.k;
        bz4 bz4Var = e73Var.l;
        bd2 bd2Var = e73Var.m;
        float f = e73Var.n;
        ui uiVar = e73Var.o;
        su0 su0Var = e73Var.q;
        int i5 = e73Var.r;
        boolean z3 = e73Var.s;
        boolean z4 = e73Var.t;
        int i6 = e73Var.u;
        boolean z5 = e73Var.v;
        boolean z6 = e73Var.w;
        int i7 = e73Var.x;
        int i8 = e73Var.y;
        bd2 bd2Var2 = e73Var.z;
        long j = e73Var.A;
        long j2 = e73Var.B;
        long j3 = e73Var.C;
        mj4 mj4Var = e73Var.D;
        jj4 jj4Var2 = e73Var.E;
        if (!qb4Var.isEmpty()) {
            jj4Var = jj4Var2;
            if (qt3Var.a.b >= qb4Var.getWindowCount()) {
                z = false;
            }
            r26.g(z);
            ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z2, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var2, j, j2, j3, mj4Var, jj4Var);
            ih2VarA.c.a(true, true);
        }
        jj4Var = jj4Var2;
        z = true;
        r26.g(z);
        ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z2, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var2, j, j2, j3, mj4Var, jj4Var);
        ih2VarA.c.a(true, true);
    }

    @Override // defpackage.qz2
    public final void onIsLoadingChanged(boolean z) {
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        if (((l73) this.S.get()) == null) {
            return;
        }
        e73 e73Var = ih2VarA.r;
        ez2 ez2Var = e73Var.a;
        int i = e73Var.b;
        qt3 qt3Var = e73Var.c;
        rz2 rz2Var = e73Var.d;
        rz2 rz2Var2 = e73Var.e;
        int i2 = e73Var.f;
        gz2 gz2Var = e73Var.g;
        int i3 = e73Var.h;
        boolean z2 = e73Var.i;
        qb4 qb4Var = e73Var.j;
        int i4 = e73Var.k;
        bz4 bz4Var = e73Var.l;
        bd2 bd2Var = e73Var.m;
        float f = e73Var.n;
        ui uiVar = e73Var.o;
        il0 il0Var = e73Var.p;
        su0 su0Var = e73Var.q;
        int i5 = e73Var.r;
        boolean z3 = e73Var.s;
        boolean z4 = e73Var.t;
        int i6 = e73Var.u;
        boolean z5 = e73Var.v;
        int i7 = e73Var.x;
        int i8 = e73Var.y;
        bd2 bd2Var2 = e73Var.z;
        long j = e73Var.A;
        long j2 = e73Var.B;
        long j3 = e73Var.C;
        mj4 mj4Var = e73Var.D;
        jj4 jj4Var = e73Var.E;
        r26.g(qb4Var.isEmpty() || qt3Var.a.b < qb4Var.getWindowCount());
        ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z2, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z, bd2Var2, j, j2, j3, mj4Var, jj4Var);
        ih2VarA.c.a(true, true);
        try {
            ih2VarA.h.j.getClass();
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
        ih2VarA.r();
    }

    @Override // defpackage.qz2
    public final void onIsPlayingChanged(boolean z) {
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        if (((l73) this.S.get()) == null) {
            return;
        }
        e73 e73Var = ih2VarA.r;
        ez2 ez2Var = e73Var.a;
        int i = e73Var.b;
        qt3 qt3Var = e73Var.c;
        rz2 rz2Var = e73Var.d;
        rz2 rz2Var2 = e73Var.e;
        int i2 = e73Var.f;
        gz2 gz2Var = e73Var.g;
        int i3 = e73Var.h;
        boolean z2 = e73Var.i;
        qb4 qb4Var = e73Var.j;
        int i4 = e73Var.k;
        bz4 bz4Var = e73Var.l;
        bd2 bd2Var = e73Var.m;
        float f = e73Var.n;
        ui uiVar = e73Var.o;
        il0 il0Var = e73Var.p;
        su0 su0Var = e73Var.q;
        int i5 = e73Var.r;
        boolean z3 = e73Var.s;
        boolean z4 = e73Var.t;
        int i6 = e73Var.u;
        boolean z5 = e73Var.w;
        int i7 = e73Var.x;
        int i8 = e73Var.y;
        bd2 bd2Var2 = e73Var.z;
        long j = e73Var.A;
        long j2 = e73Var.B;
        long j3 = e73Var.C;
        mj4 mj4Var = e73Var.D;
        jj4 jj4Var = e73Var.E;
        r26.g(qb4Var.isEmpty() || qt3Var.a.b < qb4Var.getWindowCount());
        ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z2, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z, z5, bd2Var2, j, j2, j3, mj4Var, jj4Var);
        ih2VarA.c.a(true, true);
        try {
            uh2 uh2Var = (uh2) ih2VarA.h.j.V;
            uh2Var.Z(uh2Var.h.s);
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
        ih2VarA.r();
    }

    @Override // defpackage.qz2
    public final void onMediaItemTransition(tc2 tc2Var, int i) {
        jj4 jj4Var;
        boolean z;
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        if (((l73) this.S.get()) == null) {
            return;
        }
        e73 e73Var = ih2VarA.r;
        ez2 ez2Var = e73Var.a;
        qt3 qt3Var = e73Var.c;
        rz2 rz2Var = e73Var.d;
        rz2 rz2Var2 = e73Var.e;
        int i2 = e73Var.f;
        gz2 gz2Var = e73Var.g;
        int i3 = e73Var.h;
        boolean z2 = e73Var.i;
        qb4 qb4Var = e73Var.j;
        int i4 = e73Var.k;
        bz4 bz4Var = e73Var.l;
        bd2 bd2Var = e73Var.m;
        float f = e73Var.n;
        ui uiVar = e73Var.o;
        il0 il0Var = e73Var.p;
        su0 su0Var = e73Var.q;
        int i5 = e73Var.r;
        boolean z3 = e73Var.s;
        boolean z4 = e73Var.t;
        int i6 = e73Var.u;
        boolean z5 = e73Var.v;
        boolean z6 = e73Var.w;
        int i7 = e73Var.x;
        int i8 = e73Var.y;
        bd2 bd2Var2 = e73Var.z;
        long j = e73Var.A;
        long j2 = e73Var.B;
        long j3 = e73Var.C;
        mj4 mj4Var = e73Var.D;
        jj4 jj4Var2 = e73Var.E;
        try {
            if (!qb4Var.isEmpty()) {
                jj4Var = jj4Var2;
                if (qt3Var.a.b >= qb4Var.getWindowCount()) {
                    z = false;
                }
                r26.g(z);
                ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z2, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var2, j, j2, j3, mj4Var, jj4Var);
                ih2VarA.c.a(true, true);
                ih2VarA.h.j.o(tc2Var);
                return;
            }
            jj4Var = jj4Var2;
            ih2VarA.h.j.o(tc2Var);
            return;
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
            return;
        }
        z = true;
        r26.g(z);
        ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z2, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var2, j, j2, j3, mj4Var, jj4Var);
        ih2VarA.c.a(true, true);
    }

    @Override // defpackage.qz2
    public final void onMediaMetadataChanged(bd2 bd2Var) {
        jj4 jj4Var;
        boolean z;
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        if (((l73) this.S.get()) == null) {
            return;
        }
        e73 e73Var = ih2VarA.r;
        ez2 ez2Var = e73Var.a;
        int i = e73Var.b;
        qt3 qt3Var = e73Var.c;
        rz2 rz2Var = e73Var.d;
        rz2 rz2Var2 = e73Var.e;
        int i2 = e73Var.f;
        gz2 gz2Var = e73Var.g;
        int i3 = e73Var.h;
        boolean z2 = e73Var.i;
        qb4 qb4Var = e73Var.j;
        int i4 = e73Var.k;
        bz4 bz4Var = e73Var.l;
        bd2 bd2Var2 = e73Var.m;
        float f = e73Var.n;
        ui uiVar = e73Var.o;
        il0 il0Var = e73Var.p;
        su0 su0Var = e73Var.q;
        int i5 = e73Var.r;
        boolean z3 = e73Var.s;
        boolean z4 = e73Var.t;
        int i6 = e73Var.u;
        boolean z5 = e73Var.v;
        boolean z6 = e73Var.w;
        int i7 = e73Var.x;
        int i8 = e73Var.y;
        long j = e73Var.A;
        long j2 = e73Var.B;
        long j3 = e73Var.C;
        mj4 mj4Var = e73Var.D;
        jj4 jj4Var2 = e73Var.E;
        try {
            if (!qb4Var.isEmpty()) {
                jj4Var = jj4Var2;
                if (qt3Var.a.b >= qb4Var.getWindowCount()) {
                    z = false;
                }
                r26.g(z);
                ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z2, bz4Var, qb4Var, i4, bd2Var2, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var, j, j2, j3, mj4Var, jj4Var);
                ih2VarA.c.a(true, true);
                ih2VarA.h.j.v();
                return;
            }
            jj4Var = jj4Var2;
            ih2VarA.h.j.v();
            return;
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
            return;
        }
        z = true;
        r26.g(z);
        ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z2, bz4Var, qb4Var, i4, bd2Var2, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var, j, j2, j3, mj4Var, jj4Var);
        ih2VarA.c.a(true, true);
    }

    @Override // defpackage.qz2
    public final void onPlayWhenReadyChanged(boolean z, int i) {
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        if (((l73) this.S.get()) == null) {
            return;
        }
        e73 e73Var = ih2VarA.r;
        ih2VarA.r = e73Var.b(i, e73Var.x, z);
        ih2VarA.c.a(true, true);
        try {
            uh2 uh2Var = (uh2) ih2VarA.h.j.V;
            uh2Var.Z(uh2Var.h.s);
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.qz2
    public final void onPlaybackParametersChanged(gz2 gz2Var) {
        jj4 jj4Var;
        boolean z;
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        if (((l73) this.S.get()) == null) {
            return;
        }
        e73 e73Var = ih2VarA.r;
        ez2 ez2Var = e73Var.a;
        int i = e73Var.b;
        qt3 qt3Var = e73Var.c;
        rz2 rz2Var = e73Var.d;
        rz2 rz2Var2 = e73Var.e;
        int i2 = e73Var.f;
        int i3 = e73Var.h;
        boolean z2 = e73Var.i;
        qb4 qb4Var = e73Var.j;
        int i4 = e73Var.k;
        bz4 bz4Var = e73Var.l;
        bd2 bd2Var = e73Var.m;
        float f = e73Var.n;
        ui uiVar = e73Var.o;
        il0 il0Var = e73Var.p;
        su0 su0Var = e73Var.q;
        int i5 = e73Var.r;
        boolean z3 = e73Var.s;
        boolean z4 = e73Var.t;
        int i6 = e73Var.u;
        boolean z5 = e73Var.v;
        boolean z6 = e73Var.w;
        int i7 = e73Var.x;
        int i8 = e73Var.y;
        bd2 bd2Var2 = e73Var.z;
        long j = e73Var.A;
        long j2 = e73Var.B;
        long j3 = e73Var.C;
        mj4 mj4Var = e73Var.D;
        jj4 jj4Var2 = e73Var.E;
        try {
            if (!qb4Var.isEmpty()) {
                jj4Var = jj4Var2;
                if (qt3Var.a.b >= qb4Var.getWindowCount()) {
                    z = false;
                }
                r26.g(z);
                ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z2, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var2, j, j2, j3, mj4Var, jj4Var);
                ih2VarA.c.a(true, true);
                uh2 uh2Var = (uh2) ih2VarA.h.j.V;
                uh2Var.Z(uh2Var.h.s);
                return;
            }
            jj4Var = jj4Var2;
            uh2 uh2Var2 = (uh2) ih2VarA.h.j.V;
            uh2Var2.Z(uh2Var2.h.s);
            return;
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
            return;
        }
        z = true;
        r26.g(z);
        ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z2, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var2, j, j2, j3, mj4Var, jj4Var);
        ih2VarA.c.a(true, true);
    }

    @Override // defpackage.qz2
    public final void onPlaybackStateChanged(int i) {
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        l73 l73Var = (l73) this.S.get();
        if (l73Var == null) {
            return;
        }
        e73 e73Var = ih2VarA.r;
        ez2 ez2VarY = l73Var.Y();
        int i2 = e73Var.b;
        qt3 qt3Var = e73Var.c;
        rz2 rz2Var = e73Var.d;
        rz2 rz2Var2 = e73Var.e;
        int i3 = e73Var.f;
        gz2 gz2Var = e73Var.g;
        int i4 = e73Var.h;
        boolean z = e73Var.i;
        qb4 qb4Var = e73Var.j;
        int i5 = e73Var.k;
        bz4 bz4Var = e73Var.l;
        bd2 bd2Var = e73Var.m;
        float f = e73Var.n;
        ui uiVar = e73Var.o;
        il0 il0Var = e73Var.p;
        su0 su0Var = e73Var.q;
        int i6 = e73Var.r;
        boolean z2 = e73Var.s;
        boolean z3 = e73Var.t;
        int i7 = e73Var.u;
        boolean z4 = e73Var.w;
        int i8 = e73Var.x;
        bd2 bd2Var2 = e73Var.z;
        long j = e73Var.A;
        long j2 = e73Var.B;
        long j3 = e73Var.C;
        mj4 mj4Var = e73Var.D;
        jj4 jj4Var = e73Var.E;
        boolean z5 = i == 3 && z3 && i8 == 0;
        r26.g(qb4Var.isEmpty() || qt3Var.a.b < qb4Var.getWindowCount());
        ih2VarA.r = new e73(ez2VarY, i2, qt3Var, rz2Var, rz2Var2, i3, gz2Var, i4, z, bz4Var, qb4Var, i5, bd2Var, f, uiVar, il0Var, su0Var, i6, z2, z3, i7, i8, i, z5, z4, bd2Var2, j, j2, j3, mj4Var, jj4Var);
        ih2VarA.c.a(true, true);
        try {
            fw0 fw0Var = ih2VarA.h.j;
            l73Var.Y();
            uh2 uh2Var = (uh2) fw0Var.V;
            uh2Var.Z(uh2Var.h.s);
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.qz2
    public final void onPlaybackSuppressionReasonChanged(int i) {
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        if (((l73) this.S.get()) == null) {
            return;
        }
        e73 e73Var = ih2VarA.r;
        ih2VarA.r = e73Var.b(e73Var.u, i, e73Var.t);
        ih2VarA.c.a(true, true);
        try {
            uh2 uh2Var = (uh2) ih2VarA.h.j.V;
            uh2Var.Z(uh2Var.h.s);
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.qz2
    public final void onPlayerError(ez2 ez2Var) {
        jj4 jj4Var;
        boolean z;
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        if (((l73) this.S.get()) == null) {
            return;
        }
        e73 e73Var = ih2VarA.r;
        int i = e73Var.b;
        qt3 qt3Var = e73Var.c;
        rz2 rz2Var = e73Var.d;
        rz2 rz2Var2 = e73Var.e;
        int i2 = e73Var.f;
        gz2 gz2Var = e73Var.g;
        int i3 = e73Var.h;
        boolean z2 = e73Var.i;
        qb4 qb4Var = e73Var.j;
        int i4 = e73Var.k;
        bz4 bz4Var = e73Var.l;
        bd2 bd2Var = e73Var.m;
        float f = e73Var.n;
        ui uiVar = e73Var.o;
        il0 il0Var = e73Var.p;
        su0 su0Var = e73Var.q;
        int i5 = e73Var.r;
        boolean z3 = e73Var.s;
        boolean z4 = e73Var.t;
        int i6 = e73Var.u;
        boolean z5 = e73Var.v;
        boolean z6 = e73Var.w;
        int i7 = e73Var.x;
        int i8 = e73Var.y;
        bd2 bd2Var2 = e73Var.z;
        long j = e73Var.A;
        long j2 = e73Var.B;
        long j3 = e73Var.C;
        mj4 mj4Var = e73Var.D;
        jj4 jj4Var2 = e73Var.E;
        try {
            if (!qb4Var.isEmpty()) {
                jj4Var = jj4Var2;
                if (qt3Var.a.b >= qb4Var.getWindowCount()) {
                    z = false;
                }
                r26.g(z);
                ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z2, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var2, j, j2, j3, mj4Var, jj4Var);
                ih2VarA.c.a(true, true);
                uh2 uh2Var = (uh2) ih2VarA.h.j.V;
                uh2Var.Z(uh2Var.h.s);
                return;
            }
            jj4Var = jj4Var2;
            uh2 uh2Var2 = (uh2) ih2VarA.h.j.V;
            uh2Var2.Z(uh2Var2.h.s);
            return;
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
            return;
        }
        z = true;
        r26.g(z);
        ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z2, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var2, j, j2, j3, mj4Var, jj4Var);
        ih2VarA.c.a(true, true);
    }

    @Override // defpackage.qz2
    public final void onPlaylistMetadataChanged(bd2 bd2Var) {
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        e73 e73Var = ih2VarA.r;
        ez2 ez2Var = e73Var.a;
        int i = e73Var.b;
        qt3 qt3Var = e73Var.c;
        rz2 rz2Var = e73Var.d;
        rz2 rz2Var2 = e73Var.e;
        int i2 = e73Var.f;
        gz2 gz2Var = e73Var.g;
        int i3 = e73Var.h;
        boolean z = e73Var.i;
        qb4 qb4Var = e73Var.j;
        int i4 = e73Var.k;
        bz4 bz4Var = e73Var.l;
        float f = e73Var.n;
        ui uiVar = e73Var.o;
        il0 il0Var = e73Var.p;
        su0 su0Var = e73Var.q;
        int i5 = e73Var.r;
        boolean z2 = e73Var.s;
        boolean z3 = e73Var.t;
        int i6 = e73Var.u;
        boolean z4 = e73Var.v;
        boolean z5 = e73Var.w;
        int i7 = e73Var.x;
        int i8 = e73Var.y;
        bd2 bd2Var2 = e73Var.z;
        long j = e73Var.A;
        long j2 = e73Var.B;
        long j3 = e73Var.C;
        mj4 mj4Var = e73Var.D;
        jj4 jj4Var = e73Var.E;
        r26.g(qb4Var.isEmpty() || qt3Var.a.b < qb4Var.getWindowCount());
        ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z2, z3, i6, i7, i8, z4, z5, bd2Var2, j, j2, j3, mj4Var, jj4Var);
        ih2VarA.c.a(true, true);
        try {
            ih2VarA.h.j.q(bd2Var);
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.qz2
    public final void onPositionDiscontinuity(rz2 rz2Var, rz2 rz2Var2, int i) {
        jj4 jj4Var;
        boolean z;
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        if (((l73) this.S.get()) == null) {
            return;
        }
        e73 e73Var = ih2VarA.r;
        ez2 ez2Var = e73Var.a;
        int i2 = e73Var.b;
        qt3 qt3Var = e73Var.c;
        gz2 gz2Var = e73Var.g;
        int i3 = e73Var.h;
        boolean z2 = e73Var.i;
        qb4 qb4Var = e73Var.j;
        int i4 = e73Var.k;
        bz4 bz4Var = e73Var.l;
        bd2 bd2Var = e73Var.m;
        float f = e73Var.n;
        ui uiVar = e73Var.o;
        il0 il0Var = e73Var.p;
        su0 su0Var = e73Var.q;
        int i5 = e73Var.r;
        boolean z3 = e73Var.s;
        boolean z4 = e73Var.t;
        int i6 = e73Var.u;
        boolean z5 = e73Var.v;
        boolean z6 = e73Var.w;
        int i7 = e73Var.x;
        int i8 = e73Var.y;
        bd2 bd2Var2 = e73Var.z;
        long j = e73Var.A;
        long j2 = e73Var.B;
        long j3 = e73Var.C;
        mj4 mj4Var = e73Var.D;
        jj4 jj4Var2 = e73Var.E;
        try {
            if (!qb4Var.isEmpty()) {
                jj4Var = jj4Var2;
                if (qt3Var.a.b >= qb4Var.getWindowCount()) {
                    z = false;
                }
                r26.g(z);
                ih2VarA.r = new e73(ez2Var, i2, qt3Var, rz2Var, rz2Var2, i, gz2Var, i3, z2, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var2, j, j2, j3, mj4Var, jj4Var);
                ih2VarA.c.a(true, true);
                uh2 uh2Var = (uh2) ih2VarA.h.j.V;
                uh2Var.Z(uh2Var.h.s);
                return;
            }
            jj4Var = jj4Var2;
            uh2 uh2Var2 = (uh2) ih2VarA.h.j.V;
            uh2Var2.Z(uh2Var2.h.s);
            return;
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
            return;
        }
        z = true;
        r26.g(z);
        ih2VarA.r = new e73(ez2Var, i2, qt3Var, rz2Var, rz2Var2, i, gz2Var, i3, z2, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var2, j, j2, j3, mj4Var, jj4Var);
        ih2VarA.c.a(true, true);
    }

    @Override // defpackage.qz2
    public final void onRenderedFirstFrame() {
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        ih2VarA.c(new y61(18));
    }

    @Override // defpackage.qz2
    public final void onRepeatModeChanged(int i) {
        jj4 jj4Var;
        boolean z;
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        if (((l73) this.S.get()) == null) {
            return;
        }
        e73 e73Var = ih2VarA.r;
        ez2 ez2Var = e73Var.a;
        int i2 = e73Var.b;
        qt3 qt3Var = e73Var.c;
        rz2 rz2Var = e73Var.d;
        rz2 rz2Var2 = e73Var.e;
        int i3 = e73Var.f;
        gz2 gz2Var = e73Var.g;
        boolean z2 = e73Var.i;
        qb4 qb4Var = e73Var.j;
        int i4 = e73Var.k;
        bz4 bz4Var = e73Var.l;
        bd2 bd2Var = e73Var.m;
        float f = e73Var.n;
        ui uiVar = e73Var.o;
        il0 il0Var = e73Var.p;
        su0 su0Var = e73Var.q;
        int i5 = e73Var.r;
        boolean z3 = e73Var.s;
        boolean z4 = e73Var.t;
        int i6 = e73Var.u;
        boolean z5 = e73Var.v;
        boolean z6 = e73Var.w;
        int i7 = e73Var.x;
        int i8 = e73Var.y;
        bd2 bd2Var2 = e73Var.z;
        long j = e73Var.A;
        long j2 = e73Var.B;
        long j3 = e73Var.C;
        mj4 mj4Var = e73Var.D;
        jj4 jj4Var2 = e73Var.E;
        try {
            if (!qb4Var.isEmpty()) {
                jj4Var = jj4Var2;
                if (qt3Var.a.b >= qb4Var.getWindowCount()) {
                    z = false;
                }
                r26.g(z);
                ih2VarA.r = new e73(ez2Var, i2, qt3Var, rz2Var, rz2Var2, i3, gz2Var, i, z2, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var2, j, j2, j3, mj4Var, jj4Var);
                ih2VarA.c.a(true, true);
                ih2VarA.h.j.r(i);
                return;
            }
            jj4Var = jj4Var2;
            ih2VarA.h.j.r(i);
            return;
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
            return;
        }
        z = true;
        r26.g(z);
        ih2VarA.r = new e73(ez2Var, i2, qt3Var, rz2Var, rz2Var2, i3, gz2Var, i, z2, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var2, j, j2, j3, mj4Var, jj4Var);
        ih2VarA.c.a(true, true);
    }

    @Override // defpackage.qz2
    public final void onShuffleModeEnabledChanged(boolean z) {
        jj4 jj4Var;
        boolean z2;
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        if (((l73) this.S.get()) == null) {
            return;
        }
        e73 e73Var = ih2VarA.r;
        ez2 ez2Var = e73Var.a;
        int i = e73Var.b;
        qt3 qt3Var = e73Var.c;
        rz2 rz2Var = e73Var.d;
        rz2 rz2Var2 = e73Var.e;
        int i2 = e73Var.f;
        gz2 gz2Var = e73Var.g;
        int i3 = e73Var.h;
        qb4 qb4Var = e73Var.j;
        int i4 = e73Var.k;
        bz4 bz4Var = e73Var.l;
        bd2 bd2Var = e73Var.m;
        float f = e73Var.n;
        ui uiVar = e73Var.o;
        il0 il0Var = e73Var.p;
        su0 su0Var = e73Var.q;
        int i5 = e73Var.r;
        boolean z3 = e73Var.s;
        boolean z4 = e73Var.t;
        int i6 = e73Var.u;
        boolean z5 = e73Var.v;
        boolean z6 = e73Var.w;
        int i7 = e73Var.x;
        int i8 = e73Var.y;
        bd2 bd2Var2 = e73Var.z;
        long j = e73Var.A;
        long j2 = e73Var.B;
        long j3 = e73Var.C;
        mj4 mj4Var = e73Var.D;
        jj4 jj4Var2 = e73Var.E;
        try {
            if (!qb4Var.isEmpty()) {
                jj4Var = jj4Var2;
                if (qt3Var.a.b >= qb4Var.getWindowCount()) {
                    z2 = false;
                }
                r26.g(z2);
                ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var2, j, j2, j3, mj4Var, jj4Var);
                ih2VarA.c.a(true, true);
                ih2VarA.h.j.s(z);
                return;
            }
            jj4Var = jj4Var2;
            ih2VarA.h.j.s(z);
            return;
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
            return;
        }
        z2 = true;
        r26.g(z2);
        ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z3, z4, i6, i7, i8, z5, z6, bd2Var2, j, j2, j3, mj4Var, jj4Var);
        ih2VarA.c.a(true, true);
    }

    @Override // defpackage.qz2
    public final void onTimelineChanged(qb4 qb4Var, int i) {
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        l73 l73Var = (l73) this.S.get();
        if (l73Var == null) {
            return;
        }
        ih2VarA.r = ih2VarA.r.c(qb4Var, l73Var.h1(), i);
        ih2VarA.c.a(false, true);
        try {
            ih2VarA.h.j.t(qb4Var);
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.qz2
    public final void onTrackSelectionParametersChanged(jj4 jj4Var) {
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        if (((l73) this.S.get()) == null) {
            return;
        }
        ih2VarA.r = ih2VarA.r.d(jj4Var);
        ih2VarA.c.a(true, true);
        ih2VarA.c(new y61(16));
    }

    @Override // defpackage.qz2
    public final void onTracksChanged(mj4 mj4Var) {
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        if (((l73) this.S.get()) == null) {
            return;
        }
        ih2VarA.r = ih2VarA.r.a(mj4Var);
        ih2VarA.c.a(true, false);
        ih2VarA.c(new y61(17));
    }

    @Override // defpackage.qz2
    public final void onVideoSizeChanged(bz4 bz4Var) {
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        e73 e73Var = ih2VarA.r;
        ez2 ez2Var = e73Var.a;
        int i = e73Var.b;
        qt3 qt3Var = e73Var.c;
        rz2 rz2Var = e73Var.d;
        rz2 rz2Var2 = e73Var.e;
        int i2 = e73Var.f;
        gz2 gz2Var = e73Var.g;
        int i3 = e73Var.h;
        boolean z = e73Var.i;
        qb4 qb4Var = e73Var.j;
        int i4 = e73Var.k;
        bd2 bd2Var = e73Var.m;
        float f = e73Var.n;
        ui uiVar = e73Var.o;
        il0 il0Var = e73Var.p;
        su0 su0Var = e73Var.q;
        int i5 = e73Var.r;
        boolean z2 = e73Var.s;
        boolean z3 = e73Var.t;
        int i6 = e73Var.u;
        boolean z4 = e73Var.v;
        boolean z5 = e73Var.w;
        int i7 = e73Var.x;
        int i8 = e73Var.y;
        bd2 bd2Var2 = e73Var.z;
        long j = e73Var.A;
        long j2 = e73Var.B;
        long j3 = e73Var.C;
        mj4 mj4Var = e73Var.D;
        jj4 jj4Var = e73Var.E;
        r26.g(qb4Var.isEmpty() || qt3Var.a.b < qb4Var.getWindowCount());
        ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z2, z3, i6, i7, i8, z4, z5, bd2Var2, j, j2, j3, mj4Var, jj4Var);
        ih2VarA.c.a(true, true);
        try {
            ih2VarA.h.j.getClass();
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    @Override // defpackage.qz2
    public final void onVolumeChanged(float f) {
        ih2 ih2VarA = a();
        if (ih2VarA == null) {
            return;
        }
        ih2VarA.s();
        e73 e73Var = ih2VarA.r;
        ez2 ez2Var = e73Var.a;
        int i = e73Var.b;
        qt3 qt3Var = e73Var.c;
        rz2 rz2Var = e73Var.d;
        rz2 rz2Var2 = e73Var.e;
        int i2 = e73Var.f;
        gz2 gz2Var = e73Var.g;
        int i3 = e73Var.h;
        boolean z = e73Var.i;
        qb4 qb4Var = e73Var.j;
        int i4 = e73Var.k;
        bz4 bz4Var = e73Var.l;
        bd2 bd2Var = e73Var.m;
        ui uiVar = e73Var.o;
        il0 il0Var = e73Var.p;
        su0 su0Var = e73Var.q;
        int i5 = e73Var.r;
        boolean z2 = e73Var.s;
        boolean z3 = e73Var.t;
        int i6 = e73Var.u;
        boolean z4 = e73Var.v;
        boolean z5 = e73Var.w;
        int i7 = e73Var.x;
        int i8 = e73Var.y;
        bd2 bd2Var2 = e73Var.z;
        long j = e73Var.A;
        long j2 = e73Var.B;
        long j3 = e73Var.C;
        mj4 mj4Var = e73Var.D;
        jj4 jj4Var = e73Var.E;
        r26.g(qb4Var.isEmpty() || qt3Var.a.b < qb4Var.getWindowCount());
        ih2VarA.r = new e73(ez2Var, i, qt3Var, rz2Var, rz2Var2, i2, gz2Var, i3, z, bz4Var, qb4Var, i4, bd2Var, f, uiVar, il0Var, su0Var, i5, z2, z3, i6, i7, i8, z4, z5, bd2Var2, j, j2, j3, mj4Var, jj4Var);
        ih2VarA.c.a(true, true);
        try {
            ih2VarA.h.j.getClass();
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }
}
