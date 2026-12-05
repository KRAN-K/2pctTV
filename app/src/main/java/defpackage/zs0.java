package defpackage;

import android.util.Log;
import android.util.Size;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zs0 {
    public static final Size k = new Size(0, 0);
    public static final boolean l = ej5.e("DeferrableSurface");
    public static final AtomicInteger m = new AtomicInteger(0);
    public static final AtomicInteger n = new AtomicInteger(0);
    public final Object a = new Object();
    public int b = 0;
    public boolean c = false;
    public wz d;
    public final zz e;
    public wz f;
    public final zz g;
    public final Size h;
    public final int i;
    public Class j;

    public zs0(Size size, int i) {
        this.h = size;
        this.i = i;
        final int i2 = 0;
        zz zzVarA = f56.a(new xz(this) { // from class: xs0
            public final /* synthetic */ zs0 S;

            {
                this.S = this;
            }

            @Override // defpackage.xz
            public final Object D(wz wzVar) {
                switch (i2) {
                    case 0:
                        zs0 zs0Var = this.S;
                        synchronized (zs0Var.a) {
                            zs0Var.d = wzVar;
                            break;
                        }
                        return "DeferrableSurface-termination(" + zs0Var + ")";
                    default:
                        zs0 zs0Var2 = this.S;
                        synchronized (zs0Var2.a) {
                            zs0Var2.f = wzVar;
                            break;
                        }
                        return "DeferrableSurface-close(" + zs0Var2 + ")";
                }
            }
        });
        this.e = zzVarA;
        final int i3 = 1;
        this.g = f56.a(new xz(this) { // from class: xs0
            public final /* synthetic */ zs0 S;

            {
                this.S = this;
            }

            @Override // defpackage.xz
            public final Object D(wz wzVar) {
                switch (i3) {
                    case 0:
                        zs0 zs0Var = this.S;
                        synchronized (zs0Var.a) {
                            zs0Var.d = wzVar;
                            break;
                        }
                        return "DeferrableSurface-termination(" + zs0Var + ")";
                    default:
                        zs0 zs0Var2 = this.S;
                        synchronized (zs0Var2.a) {
                            zs0Var2.f = wzVar;
                            break;
                        }
                        return "DeferrableSurface-close(" + zs0Var2 + ")";
                }
            }
        });
        if (ej5.e("DeferrableSurface")) {
            e(n.incrementAndGet(), m.get(), "Surface created");
            zzVarA.S.a(new g(this, Log.getStackTraceString(new Exception()), 26), a66.a());
        }
    }

    public void a() {
        wz wzVar;
        synchronized (this.a) {
            try {
                if (this.c) {
                    wzVar = null;
                } else {
                    this.c = true;
                    this.f.a(null);
                    if (this.b == 0) {
                        wzVar = this.d;
                        this.d = null;
                    } else {
                        wzVar = null;
                    }
                    if (ej5.e("DeferrableSurface")) {
                        toString();
                        ej5.a("DeferrableSurface");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (wzVar != null) {
            wzVar.a(null);
        }
    }

    public final void b() {
        wz wzVar;
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i2 = i - 1;
                this.b = i2;
                if (i2 == 0 && this.c) {
                    wzVar = this.d;
                    this.d = null;
                } else {
                    wzVar = null;
                }
                if (ej5.e("DeferrableSurface")) {
                    toString();
                    ej5.a("DeferrableSurface");
                    if (this.b == 0) {
                        e(n.get(), m.decrementAndGet(), "Surface no longer in use");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (wzVar != null) {
            wzVar.a(null);
        }
    }

    public final s42 c() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return new gt1(new ys0("DeferrableSurface already closed.", this), 1);
                }
                return f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0 && this.c) {
                    throw new ys0("Cannot begin use on a closed surface.", this);
                }
                this.b = i + 1;
                if (ej5.e("DeferrableSurface")) {
                    if (this.b == 1) {
                        e(n.get(), m.incrementAndGet(), "New surface in use");
                    }
                    toString();
                    ej5.a("DeferrableSurface");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i, int i2, String str) {
        if (!l && ej5.e("DeferrableSurface")) {
            ej5.a("DeferrableSurface");
        }
        toString();
        ej5.a("DeferrableSurface");
    }

    public abstract s42 f();
}
