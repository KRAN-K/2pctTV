package defpackage;

import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.TotalCaptureResult;
import android.net.Uri;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.media3.ui.DefaultTimeBar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.clipbox.player.ClipBoxApplication;
import org.clipbox.player.ui.AboutActivity;
import org.clipbox.player.ui.CategoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ g(Object obj, Object obj2, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:258:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e1  */
    @Override // java.lang.Runnable
    public final void run() {
        View view;
        View view2;
        View view3 = null;
        int i = 0;
        int i2 = 0;
        int i3 = 1;
        switch (this.R) {
            case 0:
                u4 u4Var = (u4) this.S;
                AboutActivity aboutActivity = (AboutActivity) this.T;
                int i4 = AboutActivity.q0;
                ScrollView scrollView = (ScrollView) u4Var.d;
                boolean z = xn4.a;
                CoordinatorLayout coordinatorLayout = u4Var.a;
                xv1.e(coordinatorLayout, "getRoot(...)");
                xn4.h(coordinatorLayout, 0.0f, 6);
                if (c96.c(aboutActivity)) {
                    scrollView.setFocusable(false);
                    scrollView.setFocusableInTouchMode(false);
                    return;
                }
                return;
            case 1:
                v7 v7Var = (v7) this.S;
                String str = (String) this.T;
                xv1.f(str, "$why");
                if (v7Var.o || v7Var.H) {
                    return;
                }
                v7Var.o = true;
                if (!str.equals("waited long enough")) {
                    v7Var.g();
                }
                v7Var.c(false);
                r7 r7Var = v7Var.r;
                if (r7Var != null) {
                    r7Var.invoke();
                    return;
                }
                return;
            case 2:
                Socket socket = (Socket) this.S;
                Socket socket2 = (Socket) this.T;
                c8 c8Var = c8.a;
                try {
                    c8.c(socket, socket2);
                } catch (Throwable th) {
                    o56.a(th);
                }
                try {
                    socket2.close();
                } catch (Throwable th2) {
                    o56.a(th2);
                }
                try {
                    socket.close();
                    return;
                } catch (Throwable th3) {
                    o56.a(th3);
                    return;
                }
            case 3:
                th3 th3Var = (th3) this.S;
                s sVar = (s) this.T;
                if (th3Var.R) {
                    return;
                }
                th3Var.R = true;
                sVar.invoke();
                return;
            case 4:
                k65 k65Var = (k65) this.S;
                aj2 aj2Var = (aj2) this.T;
                u8 u8Var = (u8) k65Var.T;
                u8Var.U.handlePrepareComplete(u8Var, aj2Var.b, aj2Var.c);
                return;
            case 5:
                t8 t8Var = (t8) this.S;
                d7 d7Var = (d7) this.T;
                if (t8Var.b) {
                    return;
                }
                u8 u8Var2 = t8Var.c;
                d7 d7Var2 = u8Var2.c0;
                if (d7Var2 == null) {
                    s8[][] s8VarArr = new s8[d7Var.b][];
                    u8Var2.d0 = s8VarArr;
                    Arrays.fill(s8VarArr, new s8[0]);
                } else {
                    r26.g(d7Var.b == d7Var2.b);
                }
                u8Var2.c0 = d7Var;
                u8Var2.h();
                u8Var2.l();
                return;
            case 6:
                ea eaVar = (ea) this.S;
                ys1 ys1Var = (ys1) this.T;
                eaVar.getClass();
                ys1Var.h(eaVar);
                return;
            case 7:
                id idVar = (id) this.S;
                Runnable runnable = (Runnable) this.T;
                idVar.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    idVar.a();
                }
            case 8:
                t65 t65Var = (t65) this.S;
                synchronized (((fo0) this.T)) {
                }
                ck ckVar = (ck) t65Var.T;
                int i5 = lw4.a;
                g71 g71Var = ((d71) ckVar).R;
                ap0 ap0Var = g71Var.j0;
                ap0Var.q(ap0Var.h((aj2) ap0Var.U.e), 1013, new i2(28));
                g71Var.H0 = null;
                return;
            case 9:
                k00 k00Var = (k00) this.S;
                di5.g(true, f56.a(new g00(k00Var, k00Var.r())), (wz) this.T, a66.a());
                return;
            case 10:
                k00 k00Var2 = (k00) this.S;
                m10 m10Var = (m10) this.T;
                h00 h00Var = k00Var2.x;
                ((HashSet) h00Var.b).remove(m10Var);
                ((ArrayMap) h00Var.c).remove(m10Var);
                return;
            case 11:
                i00 i00Var = (i00) this.S;
                TotalCaptureResult totalCaptureResult = (TotalCaptureResult) this.T;
                HashSet hashSet = new HashSet();
                HashSet<j00> hashSet2 = (HashSet) i00Var.b;
                for (j00 j00Var : hashSet2) {
                    if (j00Var.a(totalCaptureResult)) {
                        hashSet.add(j00Var);
                    }
                }
                if (hashSet.isEmpty()) {
                    return;
                }
                hashSet2.removeAll(hashSet);
                return;
            case 12:
                Surface surface = (Surface) this.S;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.T;
                surface.release();
                surfaceTexture.release();
                return;
            case 13:
                x00 x00Var = (x00) this.S;
                wz wzVar = (wz) this.T;
                jl2 jl2Var = x00Var.n0;
                if (jl2Var == null) {
                    wzVar.a(Boolean.FALSE);
                    return;
                } else {
                    wzVar.a(Boolean.valueOf(x00Var.R.d(x00.w(jl2Var))));
                    return;
                }
            case 14:
                x00 x00Var2 = (x00) this.S;
                String str2 = (String) this.T;
                x00Var2.t("Use case " + str2 + " INACTIVE");
                LinkedHashMap linkedHashMap = x00Var2.R.R;
                if (linkedHashMap.containsKey(str2)) {
                    vv4 vv4Var = (vv4) linkedHashMap.get(str2);
                    vv4Var.f = false;
                    if (!vv4Var.e) {
                        linkedHashMap.remove(str2);
                    }
                }
                x00Var2.K();
                return;
            case 15:
                ((gt3) this.S).a((it3) this.T);
                return;
            case 16:
                GridLayoutManager gridLayoutManager = (GridLayoutManager) this.S;
                wh3 wh3Var = (wh3) this.T;
                ArrayList arrayList = CategoryActivity.Z0;
                View viewS = gridLayoutManager.s(wh3Var.R);
                if (viewS != null) {
                    viewS.requestFocus();
                    return;
                }
                return;
            case 17:
                Activity activity = (Activity) this.S;
                ClipBoxApplication clipBoxApplication = (ClipBoxApplication) this.T;
                if (activity.isFinishing()) {
                    return;
                }
                ClipBoxApplication clipBoxApplication2 = ClipBoxApplication.Z;
                clipBoxApplication.a(activity);
                return;
            case 18:
                zc zcVar = (zc) this.S;
                hu2 hu2Var = (hu2) this.T;
                int i6 = ye0.j0;
                zcVar.R.a(new re0(hu2Var, zcVar));
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                List list = (List) this.S;
                fi0 fi0Var = (fi0) this.T;
                xv1.f(list, "$listenersList");
                xv1.f(fi0Var, "this$0");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((qh0) it.next()).a(fi0Var.e);
                }
                return;
            case 20:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.S;
                s42 s42Var = (s42) this.T;
                synchronized (constraintTrackingWorker.W) {
                    try {
                        if (constraintTrackingWorker.X) {
                            eu3 eu3Var = constraintTrackingWorker.Y;
                            xv1.e(eu3Var, "future");
                            String str3 = hi0.a;
                            eu3Var.i(new u42());
                        } else {
                            constraintTrackingWorker.Y.k(s42Var);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return;
            case 21:
                ((fk) this.S).s((jv5) this.T);
                return;
            case 22:
                eq0 eq0Var = (eq0) this.S;
                mc1 mc1Var = (mc1) this.T;
                fq0 fq0Var = eq0Var.U;
                if (fq0Var.p == 0 || eq0Var.T) {
                    return;
                }
                Looper looper = fq0Var.t;
                looper.getClass();
                eq0Var.S = fq0Var.f(looper, eq0Var.R, mc1Var, false);
                fq0Var.n.add(eq0Var);
                return;
            case 23:
                rq0 rq0Var = (rq0) this.S;
                Uri uri = (Uri) this.T;
                rq0Var.Z = false;
                rq0Var.d(uri);
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                hs0 hs0Var = (hs0) this.S;
                l54 l54Var = (l54) this.T;
                Surface surfaceD = l54Var.d(hs0Var.T, new o30(hs0Var, l54Var, i3));
                hs0Var.R.g(surfaceD);
                hs0Var.Y.put(l54Var, surfaceD);
                return;
            case 25:
                final hs0 hs0Var2 = (hs0) this.S;
                final r54 r54Var = (r54) this.T;
                hs0Var2.Z++;
                av2 av2Var = hs0Var2.R;
                sg1.d(av2Var.a, true);
                sg1.c(av2Var.c);
                final SurfaceTexture surfaceTexture2 = new SurfaceTexture(av2Var.m);
                Size size = r54Var.b;
                surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                final Surface surface2 = new Surface(surfaceTexture2);
                zj1 zj1Var = hs0Var2.T;
                r54Var.b(zj1Var, new p00(hs0Var2, r54Var, 9));
                r54Var.a(surface2, zj1Var, new si0() { // from class: gs0
                    @Override // defpackage.si0
                    public final void accept(Object obj) {
                        hs0 hs0Var3 = hs0Var2;
                        r54 r54Var2 = r54Var;
                        SurfaceTexture surfaceTexture3 = surfaceTexture2;
                        Surface surface3 = surface2;
                        hs0Var3.getClass();
                        synchronized (r54Var2.a) {
                            r54Var2.m = null;
                            r54Var2.n = null;
                        }
                        surfaceTexture3.setOnFrameAvailableListener(null);
                        surfaceTexture3.release();
                        surface3.release();
                        hs0Var3.Z--;
                        hs0Var3.a();
                    }
                });
                surfaceTexture2.setOnFrameAvailableListener(hs0Var2, hs0Var2.U);
                return;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                zs0 zs0Var = (zs0) this.S;
                String str4 = (String) this.T;
                try {
                    zs0Var.e.get();
                    zs0Var.e(zs0.n.decrementAndGet(), zs0.m.get(), "Surface terminated");
                    return;
                } catch (Exception e) {
                    ej5.b("DeferrableSurface", "Unexpected surface termination for " + zs0Var + "\nStack Trace:\n" + str4);
                    synchronized (zs0Var.a) {
                        try {
                            throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", zs0Var, Boolean.valueOf(zs0Var.c), Integer.valueOf(zs0Var.b)), e);
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
            case 27:
                View view4 = (View) this.S;
                View view5 = (View) this.T;
                xv1.f(view4, "$v");
                xn4.h(view4, 8.0f, 4);
                int i7 = gv0.a;
                gv0.i(view4);
                ArrayList arrayList2 = new ArrayList();
                gv0.d(view4, arrayList2);
                int size2 = arrayList2.size();
                int i8 = 0;
                while (i8 < size2) {
                    Object obj = arrayList2.get(i8);
                    i8++;
                    ViewGroup viewGroup = (ViewGroup) obj;
                    viewGroup.setFocusable(false);
                    viewGroup.setFocusableInTouchMode(false);
                    viewGroup.setForeground(null);
                    viewGroup.setDescendantFocusability(262144);
                }
                ArrayList<View> arrayList3 = new ArrayList<>();
                if (view5 != null) {
                    view4 = view5;
                }
                view4.addFocusables(arrayList3, 130, 0);
                int size3 = arrayList3.size();
                int i9 = 0;
                while (true) {
                    if (i9 < size3) {
                        view = arrayList3.get(i9);
                        i9++;
                        View view6 = view;
                        if (!view6.isShown() || (view6 instanceof EditText)) {
                        }
                    } else {
                        view = null;
                    }
                }
                View view7 = view;
                if (view7 == null) {
                    int size4 = arrayList3.size();
                    while (i2 < size4) {
                        View view8 = arrayList3.get(i2);
                        i2++;
                        if (view8.isShown()) {
                            view3 = view8;
                            view7 = view3;
                        }
                    }
                    view7 = view3;
                }
                if (view7 != null) {
                    view7.setFocusableInTouchMode(true);
                    view7.requestFocus();
                    return;
                }
                return;
            case 28:
                zc zcVar2 = (zc) this.S;
                View view9 = (View) this.T;
                if (zcVar2.isFinishing() || zcVar2.isDestroyed()) {
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                int i10 = gv0.a;
                gv0.d(view9, arrayList4);
                int size5 = arrayList4.size();
                int i11 = 0;
                while (i11 < size5) {
                    Object obj2 = arrayList4.get(i11);
                    i11++;
                    ViewGroup viewGroup2 = (ViewGroup) obj2;
                    viewGroup2.setFocusable(false);
                    viewGroup2.setFocusableInTouchMode(false);
                    viewGroup2.setDescendantFocusability(262144);
                }
                View currentFocus = zcVar2.getCurrentFocus();
                if (currentFocus != null) {
                    if (arrayList4.isEmpty()) {
                        return;
                    }
                    int size6 = arrayList4.size();
                    int i12 = 0;
                    while (i12 < size6) {
                        Object obj3 = arrayList4.get(i12);
                        i12++;
                        if (((ViewGroup) obj3) == currentFocus) {
                        }
                    }
                    return;
                }
                ArrayList<View> arrayList5 = new ArrayList<>();
                view9.addFocusables(arrayList5, 130, 0);
                int size7 = arrayList5.size();
                while (i < size7) {
                    View view10 = arrayList5.get(i);
                    i++;
                    View view11 = view10;
                    if (view11.isShown() && view11.getWidth() > 0 && view11.getHeight() > 0) {
                        view3 = view10;
                        view2 = view3;
                        if (view2 != null) {
                            view2.requestFocus();
                            return;
                        }
                        return;
                    }
                }
                view2 = view3;
                if (view2 != null) {
                    view2.requestFocus();
                    return;
                }
                return;
            default:
                final oz0 oz0Var = (oz0) this.S;
                r54 r54Var2 = (r54) this.T;
                oz0Var.V++;
                lz0 lz0Var = oz0Var.R;
                boolean z2 = r54Var2.e;
                Size size8 = r54Var2.b;
                sg1.d(lz0Var.a, true);
                sg1.c(lz0Var.c);
                final SurfaceTexture surfaceTexture3 = new SurfaceTexture(z2 ? lz0Var.n : lz0Var.o);
                surfaceTexture3.setDefaultBufferSize(size8.getWidth(), size8.getHeight());
                final Surface surface3 = new Surface(surfaceTexture3);
                r54Var2.a(surface3, oz0Var.T, new si0() { // from class: nz0
                    @Override // defpackage.si0
                    public final void accept(Object obj4) {
                        oz0 oz0Var2 = oz0Var;
                        oz0Var2.getClass();
                        SurfaceTexture surfaceTexture4 = surfaceTexture3;
                        surfaceTexture4.setOnFrameAvailableListener(null);
                        surfaceTexture4.release();
                        surface3.release();
                        oz0Var2.V--;
                        oz0Var2.a();
                    }
                });
                if (z2) {
                    oz0Var.Z = surfaceTexture3;
                    return;
                } else {
                    oz0Var.a0 = surfaceTexture3;
                    surfaceTexture3.setOnFrameAvailableListener(oz0Var, oz0Var.U);
                    return;
                }
        }
    }
}
