package defpackage;

import android.content.Context;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xa3 {
    public static final xa3 g = new xa3();
    public zz b;
    public w30 d;
    public Context e;
    public final Object a = new Object();
    public final qc0 c = new qc0();
    public final HashMap f = new HashMap();

    public static final h20 a(xa3 xa3Var, k30 k30Var) {
        for (Object obj : k30Var.a) {
            xv1.e(obj, "cameraSelector.cameraFilterSet");
            yl ylVar = l22.b;
            if (!xv1.a(ylVar, ylVar)) {
                synchronized (t71.a) {
                }
                xv1.c(xa3Var.e);
            }
        }
        return i20.a;
    }

    public static final void b(xa3 xa3Var, int i) {
        w30 w30Var = xa3Var.d;
        if (w30Var == null) {
            return;
        }
        l00 l00Var = w30Var.f;
        if (l00Var == null) {
            throw new IllegalStateException("CameraX not initialized yet.");
        }
        kj4 kj4Var = l00Var.b;
        if (i != kj4Var.S) {
            ArrayList arrayList = (ArrayList) kj4Var.T;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                m30 m30Var = (m30) obj;
                int i3 = kj4Var.S;
                synchronized (m30Var.b) {
                    boolean z = true;
                    m30Var.c = i == 2 ? 2 : 1;
                    boolean z2 = i3 != 2 && i == 2;
                    if (i3 != 2 || i == 2) {
                        z = false;
                    }
                    if (z2 || z) {
                        m30Var.b();
                    }
                }
            }
        }
        if (kj4Var.S == 2 && i != 2) {
            ((ArrayList) kj4Var.V).clear();
        }
        kj4Var.S = i;
    }

    public final u22 c(d32 d32Var, k30 k30Var, uv4... uv4VarArr) {
        int i;
        xv1.f(k30Var, "cameraSelector");
        Trace.beginSection(j96.d("CX:bindToLifecycle"));
        try {
            w30 w30Var = this.d;
            if (w30Var == null) {
                i = 0;
            } else {
                l00 l00Var = w30Var.f;
                if (l00Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                i = l00Var.b.S;
            }
            if (i == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
            }
            b(this, 1);
            u22 u22VarD = d(d32Var, k30Var, (uv4[]) Arrays.copyOf(uv4VarArr, uv4VarArr.length));
            Trace.endSection();
            return u22VarD;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r18v1, types: [x20, yl3] */
    public final u22 d(d32 d32Var, k30 k30Var, uv4... uv4VarArr) {
        u22 u22VarE;
        Collection collectionUnmodifiableCollection;
        Object obj;
        boolean zContains;
        xv1.f(k30Var, "primaryCameraSelector");
        xv1.f(uv4VarArr, "useCases");
        Trace.beginSection(j96.d("CX:bindToLifecycle-internal"));
        try {
            a96.a();
            w30 w30Var = this.d;
            xv1.c(w30Var);
            x20 x20VarC = k30Var.c(w30Var.a.s());
            xv1.e(x20VarC, "primaryCameraSelector.se…cameraRepository.cameras)");
            x20VarC.m(true);
            yl3 yl3VarE = e(k30Var);
            qc0 qc0Var = this.c;
            Object obj2 = null;
            ml mlVarT = r30.t(yl3VarE, null);
            synchronized (qc0Var.S) {
                u22VarE = (u22) ((HashMap) qc0Var.T).get(new bm(d32Var, mlVarT));
            }
            qc0 qc0Var2 = this.c;
            synchronized (qc0Var2.S) {
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(((HashMap) qc0Var2.T).values());
            }
            ArrayList arrayList = (ArrayList) yg.v(uv4VarArr);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList.get(i);
                i++;
                uv4 uv4Var = (uv4) obj3;
                for (Object obj4 : collectionUnmodifiableCollection) {
                    xv1.e(obj4, "lifecycleCameras");
                    u22 u22Var = (u22) obj4;
                    synchronized (u22Var.R) {
                        obj = obj2;
                        zContains = ((ArrayList) u22Var.T.w()).contains(uv4Var);
                    }
                    if (zContains && !u22Var.equals(u22VarE)) {
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{uv4Var}, 1)));
                    }
                    obj2 = obj;
                }
            }
            ?? r18 = obj2;
            if (u22VarE == null) {
                qc0 qc0Var3 = this.c;
                w30 w30Var2 = this.d;
                xv1.c(w30Var2);
                l00 l00Var = w30Var2.f;
                if (l00Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                kj4 kj4Var = l00Var.b;
                w30 w30Var3 = this.d;
                xv1.c(w30Var3);
                t65 t65Var = w30Var3.g;
                if (t65Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                w30 w30Var4 = this.d;
                xv1.c(w30Var4);
                j10 j10Var = w30Var4.h;
                if (j10Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                u22VarE = qc0Var3.e(d32Var, new r30(x20VarC, r18, yl3VarE, r18, kj4Var, t65Var, j10Var));
            }
            if (uv4VarArr.length != 0) {
                qc0 qc0Var4 = this.c;
                List listV = jc0.v(Arrays.copyOf(uv4VarArr, uv4VarArr.length));
                w30 w30Var5 = this.d;
                xv1.c(w30Var5);
                l00 l00Var2 = w30Var5.f;
                if (l00Var2 == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                qc0Var4.a(u22VarE, listV, l00Var2.b);
            }
            Trace.endSection();
            return u22VarE;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final yl3 e(k30 k30Var) {
        Object yl3Var;
        xv1.f(k30Var, "cameraSelector");
        Trace.beginSection(j96.d("CX:getCameraInfo"));
        try {
            w30 w30Var = this.d;
            xv1.c(w30Var);
            v20 v20VarN = k30Var.c(w30Var.a.s()).n();
            xv1.e(v20VarN, "cameraSelector.select(mC…meras).cameraInfoInternal");
            h20 h20VarA = a(this, k30Var);
            ml mlVar = new ml(v20VarN.b(), h20VarA.R);
            synchronized (this.a) {
                yl3Var = this.f.get(mlVar);
                if (yl3Var == null) {
                    yl3Var = new yl3(v20VarN, h20VarA);
                    this.f.put(mlVar, yl3Var);
                }
            }
            yl3 yl3Var2 = (yl3) yl3Var;
            Trace.endSection();
            return yl3Var2;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
