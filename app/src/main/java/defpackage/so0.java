package defpackage;

import android.content.Intent;
import android.hardware.camera2.CameraDevice;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class so0 implements b52, xz, kh, i5 {
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ so0(u9 u9Var, r52 r52Var, xc2 xc2Var, IOException iOException, boolean z) {
        this.R = u9Var;
        this.S = r52Var;
        this.T = xc2Var;
        this.U = iOException;
    }

    @Override // defpackage.xz
    public Object D(wz wzVar) {
        String str;
        e74 e74Var = (e74) this.R;
        List list = (List) this.S;
        m35 m35Var = (m35) this.T;
        mt3 mt3Var = (mt3) this.U;
        synchronized (e74Var.a) {
            synchronized (e74Var.a) {
                synchronized (e74Var.a) {
                    try {
                        List list2 = e74Var.k;
                        if (list2 != null) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                ((zs0) it.next()).b();
                            }
                            e74Var.k = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (!list.isEmpty()) {
                    int i = 0;
                    do {
                        try {
                            ((zs0) list.get(i)).d();
                            i++;
                        } catch (ys0 e) {
                            for (int i2 = i - 1; i2 >= 0; i2--) {
                                ((zs0) list.get(i2)).b();
                            }
                            throw e;
                        }
                    } while (i < list.size());
                }
                e74Var.k = list;
            }
            n26.f("The openCaptureSessionCompleter can only set once!", e74Var.i == null);
            e74Var.i = wzVar;
            ((n20) m35Var.S).l(mt3Var);
            str = "openCaptureSession[session=" + e74Var + "]";
        }
        return str;
    }

    @Override // defpackage.kh
    /* JADX INFO: renamed from: apply */
    public s42 mo0apply(Object obj) {
        e74 e74Var = (e74) this.R;
        CameraDevice cameraDevice = (CameraDevice) this.S;
        mt3 mt3Var = (mt3) this.T;
        List list = (List) this.U;
        if (e74Var.v.a) {
            ArrayList arrayListJ = e74Var.b.j();
            int size = arrayListJ.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayListJ.get(i);
                i++;
                ((e74) obj2).j();
            }
        }
        e74Var.l("start openCaptureSession");
        synchronized (e74Var.a) {
            try {
                if (e74Var.m) {
                    return new gt1(new CancellationException("Opener is disabled"), 1);
                }
                jl2 jl2Var = e74Var.b;
                synchronized (jl2Var.b) {
                    ((LinkedHashSet) jl2Var.e).add(e74Var);
                }
                zz zzVarA = f56.a(new so0(e74Var, list, new m35(cameraDevice, e74Var.c), mt3Var));
                e74Var.h = zzVarA;
                ze1 ze1Var = new ze1(e74Var, 24);
                zzVarA.a(new lg1(zzVarA, ze1Var, 0), a66.a());
                return di5.f(e74Var.h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.b52
    public void invoke(Object obj) {
        ((v9) obj).n((u9) this.R, (r52) this.S, (xc2) this.T, (IOException) this.U);
    }

    @Override // defpackage.i5
    public void l(Object obj) {
        yh3 yh3Var = (yh3) this.R;
        zc zcVar = (zc) this.S;
        String str = (String) this.T;
        bf1 bf1Var = (bf1) this.U;
        h5 h5Var = (h5) obj;
        xv1.f(str, "$token");
        xv1.f(bf1Var, "$onDone");
        xv1.f(h5Var, "r");
        q5 q5Var = (q5) yh3Var.R;
        if (q5Var != null) {
            q5Var.b();
        }
        Intent intent = h5Var.S;
        String stringExtra = intent != null ? intent.getStringExtra("code") : null;
        if (h5Var.R == -1 && stringExtra != null) {
            l46.c(pi5.a(zcVar), null, new q3(str, stringExtra, zcVar, bf1Var, (qj0) null, 24), 3);
        } else {
            if (zcVar.isFinishing() || zcVar.isDestroyed()) {
                return;
            }
            v01.f(zcVar, str, bf1Var);
        }
    }

    public /* synthetic */ so0(Object obj, Object obj2, Object obj3, Object obj4) {
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
        this.U = obj4;
    }
}
