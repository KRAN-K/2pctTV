package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class e74 extends b74 {
    public final jl2 b;
    public final Handler c;
    public final ds3 d;
    public final zj1 e;
    public x40 f;
    public qk5 g;
    public zz h;
    public wz i;
    public gg1 j;
    public final zj1 o;
    public ArrayList q;
    public c42 r;
    public final rj s;
    public final m35 t;
    public final if2 u;
    public final st3 v;
    public final Object a = new Object();
    public List k = null;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;
    public final Object p = new Object();
    public final AtomicBoolean w = new AtomicBoolean(false);

    public e74(rk1 rk1Var, rk1 rk1Var2, jl2 jl2Var, ds3 ds3Var, zj1 zj1Var, Handler handler) {
        this.b = jl2Var;
        this.c = handler;
        this.d = ds3Var;
        this.e = zj1Var;
        rj rjVar = new rj();
        rjVar.a = rk1Var2.g(TextureViewIsClosedQuirk.class);
        rjVar.b = rk1Var.g(PreviewOrientationIncorrectQuirk.class);
        rjVar.c = rk1Var.g(ConfigureSurfaceToSecondarySessionFailQuirk.class);
        this.s = rjVar;
        this.u = new if2(rk1Var.g(CaptureSessionStuckQuirk.class) || rk1Var.g(IncorrectCaptureStateQuirk.class));
        this.t = new m35(rk1Var2, 28);
        this.v = new st3(rk1Var2);
        this.o = zj1Var;
    }

    @Override // defpackage.b74
    public final void a(e74 e74Var) {
        Objects.requireNonNull(this.f);
        this.f.a(e74Var);
    }

    @Override // defpackage.b74
    public final void b(e74 e74Var) {
        Objects.requireNonNull(this.f);
        this.f.b(e74Var);
    }

    @Override // defpackage.b74
    public final void c(e74 e74Var) {
        zz zzVar;
        synchronized (this.p) {
            this.s.c(this.q);
        }
        l("onClosed()");
        synchronized (this.a) {
            try {
                if (this.l) {
                    zzVar = null;
                } else {
                    this.l = true;
                    n26.e(this.h, "Need to call openCaptureSession before using this API.");
                    zzVar = this.h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.a) {
            try {
                List list = this.k;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((zs0) it.next()).b();
                    }
                    this.k = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.u.d();
        if (zzVar != null) {
            zzVar.S.a(new c74(this, e74Var, 0), a66.a());
        }
    }

    @Override // defpackage.b74
    public final void d(e74 e74Var) {
        Objects.requireNonNull(this.f);
        synchronized (this.a) {
            try {
                List list = this.k;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((zs0) it.next()).b();
                    }
                    this.k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.u.d();
        jl2 jl2Var = this.b;
        jl2Var.i(this);
        synchronized (jl2Var.b) {
            ((LinkedHashSet) jl2Var.e).remove(this);
        }
        this.f.d(e74Var);
    }

    @Override // defpackage.b74
    public final void e(e74 e74Var) {
        ArrayList arrayList;
        l("Session onConfigured()");
        m35 m35Var = this.t;
        jl2 jl2Var = this.b;
        synchronized (jl2Var.b) {
            arrayList = new ArrayList((LinkedHashSet) jl2Var.e);
        }
        ArrayList arrayListJ = this.b.j();
        int i = 0;
        if (((CaptureSessionOnClosedNotCalledQuirk) m35Var.S) != null) {
            LinkedHashSet<e74> linkedHashSet = new LinkedHashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e74 e74Var2 = (e74) obj;
                if (e74Var2 == e74Var) {
                    break;
                } else {
                    linkedHashSet.add(e74Var2);
                }
            }
            for (e74 e74Var3 : linkedHashSet) {
                e74Var3.getClass();
                e74Var3.d(e74Var3);
            }
        }
        Objects.requireNonNull(this.f);
        jl2 jl2Var2 = this.b;
        synchronized (jl2Var2.b) {
            ((LinkedHashSet) jl2Var2.c).add(this);
            ((LinkedHashSet) jl2Var2.e).remove(this);
        }
        jl2Var2.i(this);
        this.f.e(e74Var);
        if (((CaptureSessionOnClosedNotCalledQuirk) m35Var.S) != null) {
            LinkedHashSet<e74> linkedHashSet2 = new LinkedHashSet();
            int size2 = arrayListJ.size();
            while (i < size2) {
                Object obj2 = arrayListJ.get(i);
                i++;
                e74 e74Var4 = (e74) obj2;
                if (e74Var4 == e74Var) {
                    break;
                } else {
                    linkedHashSet2.add(e74Var4);
                }
            }
            for (e74 e74Var5 : linkedHashSet2) {
                e74Var5.getClass();
                e74Var5.c(e74Var5);
            }
        }
    }

    @Override // defpackage.b74
    public final void f(e74 e74Var) {
        Objects.requireNonNull(this.f);
        this.f.f(e74Var);
    }

    @Override // defpackage.b74
    public final void g(e74 e74Var) {
        zz zzVar;
        synchronized (this.a) {
            try {
                if (this.n) {
                    zzVar = null;
                } else {
                    this.n = true;
                    n26.e(this.h, "Need to call openCaptureSession before using this API.");
                    zzVar = this.h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zzVar != null) {
            zzVar.S.a(new c74(this, e74Var, 1), a66.a());
        }
    }

    @Override // defpackage.b74
    public final void h(e74 e74Var, Surface surface) {
        Objects.requireNonNull(this.f);
        this.f.h(e74Var, surface);
    }

    public final int i(ArrayList arrayList, i00 i00Var) {
        CameraCaptureSession.CaptureCallback captureCallbackA = this.u.a(i00Var);
        n26.e(this.g, "Need to call openCaptureSession before using this API.");
        return ((sp5) this.g.S).a(arrayList, this.d, captureCallbackA);
    }

    public final void j() {
        if (!this.w.compareAndSet(false, true)) {
            l("close() has been called. Skip this invocation.");
            return;
        }
        if (this.v.a) {
            try {
                l("Call abortCaptures() before closing session.");
                n26.e(this.g, "Need to call openCaptureSession before using this API.");
                ((CameraCaptureSession) ((sp5) this.g.S).R).abortCaptures();
            } catch (Exception e) {
                l("Exception when calling abortCaptures()" + e);
            }
        }
        l("Session call close()");
        this.u.c().a(new d74(this, 1), this.d);
    }

    public final void k(CameraCaptureSession cameraCaptureSession) {
        if (this.g == null) {
            this.g = new qk5(cameraCaptureSession, this.c);
        }
    }

    public final void l(String str) {
        ej5.a("SyncCaptureSessionImpl");
    }

    public final boolean m() {
        boolean z;
        synchronized (this.a) {
            z = this.h != null;
        }
        return z;
    }

    public final s42 n(CameraDevice cameraDevice, mt3 mt3Var, List list) {
        s42 s42VarF;
        synchronized (this.p) {
            try {
                ArrayList arrayListJ = this.b.j();
                ArrayList arrayList = new ArrayList();
                int size = arrayListJ.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListJ.get(i);
                    i++;
                    e74 e74Var = (e74) obj;
                    arrayList.add(f56.a(new jg1(e74Var.u.c(), 1500L, e74Var.o)));
                }
                c42 c42Var = new c42(new ArrayList(arrayList), false, a66.a());
                this.r = c42Var;
                s42VarF = di5.f(di5.h(gg1.b(c42Var), new so0(this, cameraDevice, mt3Var, list), this.d));
            } catch (Throwable th) {
                throw th;
            }
        }
        return s42VarF;
    }

    public final int o(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        CameraCaptureSession.CaptureCallback captureCallbackA = this.u.a(captureCallback);
        n26.e(this.g, "Need to call openCaptureSession before using this API.");
        return ((sp5) this.g.S).m(captureRequest, this.d, captureCallbackA);
    }

    public final s42 p(ArrayList arrayList) {
        synchronized (this.a) {
            try {
                if (this.m) {
                    return new gt1(new CancellationException("Opener is disabled"), 1);
                }
                s70 s70VarH = di5.h(gg1.b(v86.c(arrayList, this.d, this.e)), new li2(this, arrayList), this.d);
                this.j = s70VarH;
                return di5.f(s70VarH);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean q() {
        boolean z;
        synchronized (this.p) {
            try {
                if (m()) {
                    this.s.c(this.q);
                } else {
                    c42 c42Var = this.r;
                    if (c42Var != null) {
                        c42Var.cancel(true);
                    }
                }
                gg1 gg1Var = null;
                try {
                    synchronized (this.a) {
                        try {
                            if (!this.m) {
                                gg1 gg1Var2 = this.j;
                                gg1Var = gg1Var2 != null ? gg1Var2 : null;
                                this.m = true;
                            }
                            z = !m();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (gg1Var != null) {
                        gg1Var.cancel(true);
                    }
                } catch (Throwable th2) {
                    if (gg1Var != null) {
                        gg1Var.cancel(true);
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return z;
    }

    public final qk5 r() {
        this.g.getClass();
        return this.g;
    }
}
