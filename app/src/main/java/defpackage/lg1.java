package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.g;
import androidx.work.Worker;
import com.google.crypto.tink.subtle.Base64;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lg1 implements Runnable {
    public final /* synthetic */ int R;
    public Object S;
    public final Object T;

    public /* synthetic */ lg1(int i, Object obj, Object obj2, boolean z) {
        this.R = i;
        this.T = obj;
        this.S = obj2;
    }

    private final void a() {
        q65 q65Var;
        eb3 eb3Var = ((j74) this.T).R.h;
        String str = (String) this.S;
        synchronized (eb3Var.k) {
            try {
                y65 y65VarC = eb3Var.c(str);
                q65Var = y65VarC != null ? y65VarC.T : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (q65Var == null || !q65Var.b()) {
            return;
        }
        synchronized (((j74) this.T).T) {
            ((j74) this.T).W.put(wv1.a(q65Var), q65Var);
            j74 j74Var = (j74) this.T;
            ((j74) this.T).X.put(wv1.a(q65Var), w55.a(j74Var.Y, q65Var, (a61) j74Var.S.b, j74Var));
        }
    }

    private final void b() {
        synchronized (((zt5) this.T).T) {
            ((uu2) ((zt5) this.T).U).onSuccess(((g94) this.S).j());
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        gq1 oi6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i = 0;
        boolean z5 = true;
        try {
            switch (this.R) {
                case 0:
                    fg1 fg1Var = (fg1) this.T;
                    try {
                        fg1Var.onSuccess(di5.a((Future) this.S));
                        return;
                    } catch (Error e) {
                        e = e;
                        fg1Var.b(e);
                        return;
                    } catch (RuntimeException e2) {
                        e = e2;
                        fg1Var.b(e);
                        return;
                    } catch (ExecutionException e3) {
                        Throwable cause = e3.getCause();
                        if (cause == null) {
                            fg1Var.b(e3);
                            return;
                        } else {
                            fg1Var.b(cause);
                            return;
                        }
                    }
                case 1:
                    ((e5) this.S).R = this.T;
                    return;
                case 2:
                    Object obj = this.T;
                    Object obj2 = this.S;
                    try {
                        Method method = f5.d;
                        if (method != null) {
                            method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                        } else {
                            f5.e.invoke(obj2, obj, Boolean.FALSE);
                        }
                        return;
                    } catch (RuntimeException e4) {
                        if (e4.getClass() == RuntimeException.class && e4.getMessage() != null && e4.getMessage().startsWith("Unable to stop")) {
                            throw e4;
                        }
                        return;
                    } catch (Throwable th) {
                        Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                        return;
                    }
                case 3:
                    try {
                        s70 s70Var = (s70) this.T;
                        Object objB = di5.b((s42) this.S);
                        wz wzVar = s70Var.S;
                        if (wzVar != null) {
                            wzVar.a(objB);
                        }
                        break;
                    } catch (CancellationException unused) {
                        ((s70) this.T).cancel(false);
                    } catch (ExecutionException e5) {
                        s70 s70Var2 = (s70) this.T;
                        Throwable cause2 = e5.getCause();
                        wz wzVar2 = s70Var2.S;
                        if (wzVar2 != null) {
                            wzVar2.b(cause2);
                        }
                    }
                    return;
                case 4:
                    d22 d22Var = (d22) this.S;
                    gd3 gd3Var = (gd3) this.T;
                    synchronized (d22Var) {
                        try {
                            if (d22Var.b == null) {
                                d22Var.a.add(gd3Var);
                            } else {
                                d22Var.b.add(gd3Var.get());
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                case 5:
                    gr0 gr0Var = (gr0) this.T;
                    ArrayList arrayList = (ArrayList) this.S;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        er0 er0Var = (er0) obj3;
                        ArrayList arrayList2 = gr0Var.r;
                        long j = gr0Var.f;
                        g gVar = er0Var.a;
                        View view = gVar == null ? null : gVar.itemView;
                        g gVar2 = er0Var.b;
                        View view2 = gVar2 != null ? gVar2.itemView : null;
                        if (view != null) {
                            ViewPropertyAnimator duration = view.animate().setDuration(j);
                            arrayList2.add(er0Var.a);
                            duration.translationX(er0Var.e - er0Var.c);
                            duration.translationY(er0Var.f - er0Var.d);
                            duration.alpha(0.0f).setListener(new dr0(gr0Var, er0Var, duration, view, 0)).start();
                        }
                        if (view2 != null) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                            arrayList2.add(er0Var.b);
                            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(j).alpha(1.0f).setListener(new dr0(gr0Var, er0Var, viewPropertyAnimatorAnimate, view2, 1)).start();
                        }
                    }
                    arrayList.clear();
                    gr0Var.n.remove(arrayList);
                    return;
                case 6:
                    ArrayList arrayList3 = (ArrayList) this.S;
                    yx3 yx3Var = (yx3) this.T;
                    if (arrayList3.contains(yx3Var)) {
                        arrayList3.remove(yx3Var);
                        cd2.a(yx3Var.a, yx3Var.c.v0);
                        return;
                    }
                    return;
                case 7:
                    aw3 aw3Var = (aw3) this.S;
                    aw3Var.a.a();
                    synchronized (aw3Var.b) {
                        synchronized (((w31) this.T)) {
                            if (((w31) this.T).R.R.contains(new u31((aw3) this.S, b61.b))) {
                                w31 w31Var = (w31) this.T;
                                aw3 aw3Var2 = (aw3) this.S;
                                w31Var.getClass();
                                try {
                                    aw3Var2.g(w31Var.h0, 5);
                                } catch (Throwable th3) {
                                    throw new tz(th3);
                                }
                            }
                            ((w31) this.T).d();
                            break;
                        }
                    }
                    return;
                case 8:
                    ((f40) this.S).D((vj1) this.T, pu4.a);
                    return;
                case 9:
                    i32 i32Var = (i32) this.T;
                    mk0 mk0Var = i32Var.T;
                    while (true) {
                        try {
                            ((Runnable) this.S).run();
                        } catch (Throwable th4) {
                            d86.b(h21.R, th4);
                        }
                        Runnable runnableX = i32Var.X();
                        if (runnableX == null) {
                            return;
                        }
                        this.S = runnableX;
                        i++;
                        if (i >= 16 && mk0Var.V()) {
                            mk0Var.T(i32Var, this);
                            return;
                        }
                        break;
                    }
                    break;
                case 10:
                    ((f40) this.T).D((a61) this.S, pu4.a);
                    return;
                case 11:
                    ArrayList arrayList4 = ((es0) this.T).b;
                    yx3 yx3Var2 = (yx3) this.S;
                    if (arrayList4.contains(yx3Var2)) {
                        cd2.a(yx3Var2.a, yx3Var2.c.v0);
                        return;
                    }
                    return;
                case 12:
                    a();
                    return;
                case 13:
                    try {
                        ((Worker) this.T).getClass();
                        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
                    } catch (Throwable th5) {
                        ((eu3) this.S).j(th5);
                        return;
                    }
                case 14:
                    y65 y65Var = (y65) this.T;
                    try {
                        try {
                            w42 w42Var = (w42) y65Var.g0.get();
                            if (w42Var == null) {
                                z62.d().a(y65.i0, y65Var.T.c + " returned a null result. Treating it as a failure.");
                            } else {
                                z62 z62VarD = z62.d();
                                String str = y65.i0;
                                String str2 = y65Var.T.c;
                                w42Var.toString();
                                z62VarD.getClass();
                                y65Var.W = w42Var;
                            }
                        } catch (Throwable th6) {
                            y65Var.b();
                            throw th6;
                        }
                        break;
                    } catch (InterruptedException e6) {
                        e = e6;
                        z62.d().b(y65.i0, ((String) this.S) + " failed because it threw an exception/error", e);
                    } catch (CancellationException unused2) {
                        z62 z62VarD2 = z62.d();
                        String str3 = y65.i0;
                        z62VarD2.getClass();
                    } catch (ExecutionException e7) {
                        e = e7;
                        z62.d().b(y65.i0, ((String) this.S) + " failed because it threw an exception/error", e);
                    }
                    y65Var.b();
                    return;
                case 15:
                    z85 z85Var = (z85) this.T;
                    m95 m95Var = (m95) this.S;
                    yg0 yg0Var = m95Var.S;
                    if (yg0Var.S == 0) {
                        s95 s95Var = m95Var.T;
                        k26.h(s95Var);
                        yg0 yg0Var2 = s95Var.T;
                        if (yg0Var2.S != 0) {
                            Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(yg0Var2)), new Exception());
                            z85Var.l.c(yg0Var2);
                            z85Var.k.disconnect();
                            return;
                        }
                        pf0 pf0Var = z85Var.l;
                        IBinder iBinder = s95Var.S;
                        if (iBinder == null) {
                            oi6Var = null;
                        } else {
                            int i2 = v2.f;
                            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            oi6Var = iInterfaceQueryLocalInterface instanceof gq1 ? (gq1) iInterfaceQueryLocalInterface : new oi6(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                        }
                        Set set = z85Var.i;
                        pf0Var.getClass();
                        if (oi6Var == null || set == null) {
                            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                            pf0Var.c(new yg0(4));
                        } else {
                            pf0Var.U = oi6Var;
                            pf0Var.V = set;
                            if (pf0Var.R) {
                                ((hc) pf0Var.S).getRemoteService(oi6Var, set);
                            }
                        }
                    } else {
                        z85Var.l.c(yg0Var);
                    }
                    z85Var.k.disconnect();
                    return;
                case 16:
                    mi5 mi5Var = ((ii5) this.S).f;
                    la5 la5Var = (la5) this.T;
                    a72 a72Var = mi5.w;
                    bg bgVar = la5Var.U;
                    qf5 qf5Var = la5Var.W;
                    bg bgVar2 = mi5Var.j;
                    bk6 bk6Var = mi5Var.t;
                    if (!z50.d(bgVar, bgVar2)) {
                        mi5Var.j = bgVar;
                        bk6Var.c();
                    }
                    double d = la5Var.R;
                    if (Double.isNaN(d) || Math.abs(d - mi5Var.l) <= 1.0E-7d) {
                        z = false;
                    } else {
                        mi5Var.l = d;
                        z = true;
                    }
                    boolean z6 = la5Var.S;
                    if (z6 != mi5Var.m) {
                        mi5Var.m = z6;
                        z = true;
                    }
                    a72 a72Var2 = mi5.w;
                    a72Var2.a("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(mi5Var.c));
                    if (bk6Var != null && (z || mi5Var.c)) {
                        bk6Var.f();
                    }
                    Double.isNaN(la5Var.X);
                    int i3 = la5Var.T;
                    if (i3 != mi5Var.n) {
                        mi5Var.n = i3;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    a72Var2.a("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(mi5Var.c));
                    if (bk6Var != null && (z2 || mi5Var.c)) {
                        bk6Var.a();
                    }
                    int i4 = la5Var.V;
                    if (i4 != mi5Var.o) {
                        mi5Var.o = i4;
                    } else {
                        z5 = false;
                    }
                    a72Var2.a("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(mi5Var.c));
                    if (bk6Var != null && (z5 || mi5Var.c)) {
                        bk6Var.e();
                    }
                    if (!z50.d(mi5Var.p, qf5Var)) {
                        mi5Var.p = qf5Var;
                    }
                    mi5Var.c = false;
                    return;
                case 17:
                    if (((pi6) ((g94) this.S)).d) {
                        ((uk5) this.T).U.o();
                        return;
                    }
                    try {
                        ((uk5) this.T).U.n(((uk5) this.T).T.then((g94) this.S));
                        return;
                    } catch (xn3 e8) {
                        if (e8.getCause() instanceof Exception) {
                            ((uk5) this.T).U.m((Exception) e8.getCause());
                            return;
                        } else {
                            ((uk5) this.T).U.m(e8);
                            return;
                        }
                    } catch (Exception e9) {
                        ((uk5) this.T).U.m(e9);
                        return;
                    }
                case 18:
                    i94 i94Var = (i94) this.S;
                    Context context = (Context) this.T;
                    try {
                        i94Var.b(qw4.p(context));
                        return;
                    } catch (RuntimeException e10) {
                        sp5 sp5VarQ = sp5.q(context);
                        mk6 mk6VarL = da5.l();
                        mk6VarL.c();
                        da5.m((da5) mk6VarL.S);
                        da5 da5Var = (da5) mk6VarL.a();
                        ha5 ha5VarO = qw4.o((Context) sp5VarQ.S);
                        ha5VarO.c();
                        xa5.n((xa5) ha5VarO.S, da5Var);
                        sp5VarQ.s((xa5) ha5VarO.a());
                        i94Var.a(e10);
                        return;
                    }
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    synchronized (((zt5) this.T).T) {
                        ((mu2) ((zt5) this.T).U).onComplete((g94) this.S);
                        break;
                    }
                    return;
                case 20:
                    b();
                    return;
                case 21:
                    ni6 ni6Var = (ni6) this.S;
                    la5 la5Var2 = (la5) this.T;
                    a72 a72Var3 = ni6.k0;
                    bg bgVar3 = la5Var2.U;
                    qf5 qf5Var2 = la5Var2.W;
                    bg bgVar4 = ni6Var.R;
                    bk6 bk6Var2 = ni6Var.T;
                    if (!z50.d(bgVar3, bgVar4)) {
                        ni6Var.R = bgVar3;
                        bk6Var2.c();
                    }
                    double d2 = la5Var2.R;
                    if (Double.isNaN(d2) || Math.abs(d2 - ni6Var.c0) <= 1.0E-7d) {
                        z3 = false;
                    } else {
                        ni6Var.c0 = d2;
                        z3 = true;
                    }
                    boolean z7 = la5Var2.S;
                    if (z7 != ni6Var.Z) {
                        ni6Var.Z = z7;
                        z3 = true;
                    }
                    Double.isNaN(la5Var2.X);
                    a72 a72Var4 = ni6.k0;
                    a72Var4.a("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(ni6Var.b0));
                    if (bk6Var2 != null && (z3 || ni6Var.b0)) {
                        bk6Var2.f();
                    }
                    int i5 = la5Var2.T;
                    if (i5 != ni6Var.e0) {
                        ni6Var.e0 = i5;
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    a72Var4.a("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(ni6Var.b0));
                    if (bk6Var2 != null && (z4 || ni6Var.b0)) {
                        bk6Var2.a();
                    }
                    int i6 = la5Var2.V;
                    if (i6 != ni6Var.f0) {
                        ni6Var.f0 = i6;
                    } else {
                        z5 = false;
                    }
                    a72Var4.a("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(ni6Var.b0));
                    if (bk6Var2 != null && (z5 || ni6Var.b0)) {
                        bk6Var2.e();
                    }
                    if (!z50.d(ni6Var.d0, qf5Var2)) {
                        ni6Var.d0 = qf5Var2;
                    }
                    ni6Var.b0 = false;
                    return;
                default:
                    pi6 pi6Var = (pi6) this.S;
                    try {
                        pi6Var.n(((Callable) this.T).call());
                        return;
                    } catch (Exception e11) {
                        pi6Var.m(e11);
                        return;
                    } catch (Throwable th7) {
                        pi6Var.m(new RuntimeException(th7));
                        return;
                    }
            }
        } finally {
            ((s70) this.T).X = null;
        }
        ((s70) this.T).X = null;
    }

    public String toString() {
        switch (this.R) {
            case 0:
                return lg1.class.getSimpleName() + "," + ((fg1) this.T);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ lg1(Object obj, Object obj2, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    public lg1(es0 es0Var, ArrayList arrayList, yx3 yx3Var) {
        this.R = 6;
        this.S = arrayList;
        this.T = yx3Var;
    }
}
