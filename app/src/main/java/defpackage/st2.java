package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class st2 implements mz {
    public final mk3 R;
    public final Object S;
    public final Object[] T;
    public final lz U;
    public final xj0 V;
    public volatile boolean W;
    public gg3 X;
    public Throwable Y;
    public boolean Z;

    public st2(mk3 mk3Var, Object obj, Object[] objArr, lz lzVar, xj0 xj0Var) {
        this.R = mk3Var;
        this.S = obj;
        this.T = objArr;
        this.U = lzVar;
        this.V = xj0Var;
    }

    public final gg3 a() {
        cq1 cq1VarJ;
        mk3 mk3Var = this.R;
        l16[] l16VarArr = mk3Var.k;
        Object[] objArr = this.T;
        int length = objArr.length;
        if (length != l16VarArr.length) {
            throw new IllegalArgumentException(sc0.h(sc0.l(length, "Argument count (", ") doesn't match expected count ("), l16VarArr.length, ")"));
        }
        ik3 ik3Var = new ik3(mk3Var.d, mk3Var.c, mk3Var.e, mk3Var.f, mk3Var.g, mk3Var.h, mk3Var.i, mk3Var.j);
        if (mk3Var.l) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            l16VarArr[i].e(ik3Var, objArr[i]);
        }
        bq1 bq1Var = ik3Var.d;
        if (bq1Var != null) {
            cq1VarJ = bq1Var.c();
        } else {
            String str = ik3Var.c;
            cq1 cq1Var = ik3Var.b;
            cq1VarJ = cq1Var.j(str);
            if (cq1VarJ == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + cq1Var + ", Relative: " + ik3Var.c);
            }
        }
        hk3 fk3Var = ik3Var.k;
        if (fk3Var == null) {
            v06 v06Var = ik3Var.j;
            if (v06Var != null) {
                fk3Var = new ic1((ArrayList) v06Var.S, (ArrayList) v06Var.T);
            } else {
                ah2 ah2Var = ik3Var.i;
                if (ah2Var != null) {
                    ArrayList arrayList2 = (ArrayList) ah2Var.T;
                    if (arrayList2.isEmpty()) {
                        throw new IllegalStateException("Multipart body must have at least one part.");
                    }
                    fk3Var = new xn2((uy) ah2Var.R, (tj2) ah2Var.S, kw4.w(arrayList2));
                } else if (ik3Var.h) {
                    long j = 0;
                    kw4.c(j, j, j);
                    fk3Var = new gk3(null, 0, new byte[0]);
                }
            }
        }
        tj2 tj2Var = ik3Var.g;
        rk1 rk1Var = ik3Var.f;
        if (tj2Var != null) {
            if (fk3Var != null) {
                fk3Var = new fk3(fk3Var, tj2Var);
            } else {
                rk1Var.a("Content-Type", tj2Var.a);
            }
        }
        ck3 ck3Var = ik3Var.e;
        ck3Var.getClass();
        ck3Var.a = cq1VarJ;
        ck3Var.e(rk1Var.e());
        ck3Var.f(ik3Var.a, fk3Var);
        ck3Var.g(gw1.class, new gw1(mk3Var.a, this.S, mk3Var.b, arrayList));
        return ((ut2) this.U).b(ck3Var.b());
    }

    public final gg3 b() throws IOException {
        gg3 gg3Var = this.X;
        if (gg3Var != null) {
            return gg3Var;
        }
        Throwable th = this.Y;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            gg3 gg3VarA = a();
            this.X = gg3VarA;
            return gg3VarA;
        } catch (IOException | Error | RuntimeException e) {
            k06.o(e);
            this.Y = e;
            throw e;
        }
    }

    public final tl3 c(ul3 ul3Var) throws IOException {
        wl3 wl3Var = ul3Var.X;
        sl3 sl3VarK = ul3Var.k();
        sl3VarK.g = new rt2(wl3Var.k(), wl3Var.f());
        ul3 ul3VarA = sl3VarK.a();
        int i = ul3VarA.U;
        if (i < 200 || i >= 300) {
            try {
                wl3Var.n().N(new hx());
                wl3Var.k();
                wl3Var.f();
                if (ul3VarA.f()) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                tl3 tl3Var = new tl3(ul3VarA, null);
                wl3Var.close();
                return tl3Var;
            } catch (Throwable th) {
                wl3Var.close();
                throw th;
            }
        }
        if (i == 204 || i == 205) {
            wl3Var.close();
            if (ul3VarA.f()) {
                return new tl3(ul3VarA, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        qt2 qt2Var = new qt2(wl3Var);
        try {
            Object objConvert = this.V.convert(qt2Var);
            if (ul3VarA.f()) {
                return new tl3(ul3VarA, objConvert);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e) {
            IOException iOException = qt2Var.U;
            if (iOException == null) {
                throw e;
            }
            throw iOException;
        }
    }

    @Override // defpackage.mz
    public final void cancel() {
        gg3 gg3Var;
        this.W = true;
        synchronized (this) {
            gg3Var = this.X;
        }
        if (gg3Var != null) {
            gg3Var.cancel();
        }
    }

    @Override // defpackage.mz
    /* JADX INFO: renamed from: clone */
    public final mz mo4clone() {
        return new st2(this.R, this.S, this.T, this.U, this.V);
    }

    @Override // defpackage.mz
    public final void d(rz rzVar) {
        gg3 gg3Var;
        Throwable th;
        synchronized (this) {
            try {
                if (this.Z) {
                    throw new IllegalStateException("Already executed.");
                }
                this.Z = true;
                gg3Var = this.X;
                th = this.Y;
                if (gg3Var == null && th == null) {
                    try {
                        gg3 gg3VarA = a();
                        this.X = gg3VarA;
                        gg3Var = gg3VarA;
                    } catch (Throwable th2) {
                        th = th2;
                        k06.o(th);
                        this.Y = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            rzVar.o(this, th);
            return;
        }
        if (this.W) {
            gg3Var.cancel();
        }
        gg3Var.e(new t65(this, rzVar, 12));
    }

    @Override // defpackage.mz
    public final boolean f() {
        boolean z = true;
        if (this.W) {
            return true;
        }
        synchronized (this) {
            try {
                gg3 gg3Var = this.X;
                if (gg3Var == null || !gg3Var.d0) {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.mz
    public final synchronized dk3 k() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return b().S;
    }

    public final Object clone() {
        return new st2(this.R, this.S, this.T, this.U, this.V);
    }
}
