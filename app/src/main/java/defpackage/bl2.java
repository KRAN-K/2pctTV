package defpackage;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bl2 implements zs1, rc1 {
    public final Object R;
    public final u40 S;
    public int T;
    public final li2 U;
    public boolean V;
    public final ea W;
    public ys1 X;
    public Executor Y;
    public final LongSparseArray Z;
    public final LongSparseArray a0;
    public int b0;
    public final ArrayList c0;
    public final ArrayList d0;

    public bl2(int i, int i2, int i3, int i4) {
        ea eaVar = new ea(ImageReader.newInstance(i, i2, i3, i4));
        this.R = new Object();
        this.S = new u40(this, 1);
        this.T = 0;
        this.U = new li2(this, 3);
        this.V = false;
        this.Z = new LongSparseArray();
        this.a0 = new LongSparseArray();
        this.d0 = new ArrayList();
        this.W = eaVar;
        this.b0 = 0;
        this.c0 = new ArrayList(M());
    }

    @Override // defpackage.zs1
    public final void E(ys1 ys1Var, Executor executor) {
        synchronized (this.R) {
            ys1Var.getClass();
            this.X = ys1Var;
            executor.getClass();
            this.Y = executor;
            this.W.E(this.U, executor);
        }
    }

    @Override // defpackage.zs1
    public final int M() {
        int iM;
        synchronized (this.R) {
            iM = this.W.M();
        }
        return iM;
    }

    @Override // defpackage.zs1
    public final ws1 P() {
        synchronized (this.R) {
            try {
                if (this.c0.isEmpty()) {
                    return null;
                }
                if (this.b0 >= this.c0.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = this.c0;
                int i = this.b0;
                this.b0 = i + 1;
                ws1 ws1Var = (ws1) arrayList.get(i);
                this.d0.add(ws1Var);
                return ws1Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rc1
    public final void a(sc1 sc1Var) {
        synchronized (this.R) {
            b(sc1Var);
        }
    }

    public final void b(sc1 sc1Var) {
        synchronized (this.R) {
            try {
                int iIndexOf = this.c0.indexOf(sc1Var);
                if (iIndexOf >= 0) {
                    this.c0.remove(iIndexOf);
                    int i = this.b0;
                    if (iIndexOf <= i) {
                        this.b0 = i - 1;
                    }
                }
                this.d0.remove(sc1Var);
                if (this.T > 0) {
                    d(this.W);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(fu3 fu3Var) {
        ys1 ys1Var;
        Executor executor;
        synchronized (this.R) {
            try {
                if (this.c0.size() < M()) {
                    fu3Var.a(this);
                    this.c0.add(fu3Var);
                    ys1Var = this.X;
                    executor = this.Y;
                } else {
                    ej5.a("TAG");
                    fu3Var.close();
                    ys1Var = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ys1Var != null) {
            if (executor != null) {
                executor.execute(new mz0(this, ys1Var, 16));
            } else {
                ys1Var.h(this);
            }
        }
    }

    @Override // defpackage.zs1
    public final void close() {
        synchronized (this.R) {
            try {
                if (this.V) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.c0);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ws1) obj).close();
                }
                this.c0.clear();
                this.W.close();
                this.V = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(zs1 zs1Var) {
        ws1 ws1VarP;
        synchronized (this.R) {
            try {
                if (this.V) {
                    return;
                }
                int size = this.a0.size() + this.c0.size();
                if (size >= zs1Var.M()) {
                    ej5.a("MetadataImageReader");
                    return;
                }
                do {
                    try {
                        ws1VarP = zs1Var.P();
                        if (ws1VarP != null) {
                            this.T--;
                            size++;
                            this.a0.put(ws1VarP.D().b(), ws1VarP);
                            e();
                        }
                    } catch (IllegalStateException unused) {
                        ej5.f(3, ej5.g("MetadataImageReader"));
                        ws1VarP = null;
                    }
                    if (ws1VarP == null || this.T <= 0) {
                        break;
                    }
                } while (size < zs1Var.M());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        synchronized (this.R) {
            try {
                for (int size = this.Z.size() - 1; size >= 0; size--) {
                    rs1 rs1Var = (rs1) this.Z.valueAt(size);
                    long jB = rs1Var.b();
                    ws1 ws1Var = (ws1) this.a0.get(jB);
                    if (ws1Var != null) {
                        this.a0.remove(jB);
                        this.Z.removeAt(size);
                        c(new fu3(ws1Var, null, rs1Var));
                    }
                }
                f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        synchronized (this.R) {
            try {
                if (this.a0.size() != 0 && this.Z.size() != 0) {
                    long jKeyAt = this.a0.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.Z.keyAt(0);
                    n26.b(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.a0.size() - 1; size >= 0; size--) {
                            if (this.a0.keyAt(size) < jKeyAt2) {
                                ((ws1) this.a0.valueAt(size)).close();
                                this.a0.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.Z.size() - 1; size2 >= 0; size2--) {
                            if (this.Z.keyAt(size2) < jKeyAt) {
                                this.Z.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.zs1
    public final int getHeight() {
        int height;
        synchronized (this.R) {
            height = this.W.getHeight();
        }
        return height;
    }

    @Override // defpackage.zs1
    public final Surface getSurface() {
        Surface surface;
        synchronized (this.R) {
            surface = this.W.getSurface();
        }
        return surface;
    }

    @Override // defpackage.zs1
    public final int getWidth() {
        int width;
        synchronized (this.R) {
            width = this.W.getWidth();
        }
        return width;
    }

    @Override // defpackage.zs1
    public final ws1 h() {
        synchronized (this.R) {
            try {
                if (this.c0.isEmpty()) {
                    return null;
                }
                if (this.b0 >= this.c0.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (int i2 = 0; i2 < this.c0.size() - 1; i2++) {
                    if (!this.d0.contains(this.c0.get(i2))) {
                        arrayList.add((ws1) this.c0.get(i2));
                    }
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ws1) obj).close();
                }
                int size2 = this.c0.size();
                ArrayList arrayList2 = this.c0;
                this.b0 = size2;
                ws1 ws1Var = (ws1) arrayList2.get(size2 - 1);
                this.d0.add(ws1Var);
                return ws1Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.zs1
    public final int i() {
        int i;
        synchronized (this.R) {
            i = this.W.i();
        }
        return i;
    }

    @Override // defpackage.zs1
    public final void n() {
        synchronized (this.R) {
            this.W.n();
            this.X = null;
            this.Y = null;
            this.T = 0;
        }
    }
}
