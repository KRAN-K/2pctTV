package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.b;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class sp5 implements pt3, an0, kx0, sq3, xt2, x95 {
    public static sp5 T;
    public Object R;
    public final Object S;

    public sp5(Context context, int i) {
        v06 v06Var;
        switch (i) {
            case 21:
                this.R = new p76(context, gi1.b);
                synchronized (v06.class) {
                    try {
                        if (v06.U == null) {
                            v06.U = new v06(context.getApplicationContext());
                        }
                        v06Var = v06.U;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.S = v06Var;
                return;
            default:
                this.S = context;
                return;
        }
    }

    public static synchronized sp5 q(Context context) {
        try {
            if (T == null) {
                qk4.b(context.getApplicationContext());
                T = new sp5(context.getApplicationContext(), qk4.a().c(xy.e));
            }
        } catch (Throwable th) {
            throw th;
        }
        return T;
    }

    @Override // defpackage.pt3
    public void B(at3 at3Var, boolean z) {
        y50 y50Var = (y50) at3Var;
        xv1.f(y50Var, "s");
        f40 f40Var = (f40) this.R;
        if (f40Var.a()) {
            f40Var.resumeWith(y50Var);
        }
        ((ot3) this.S).e(this);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    @Override // defpackage.xt2
    public r55 E(View view, r55 r55Var) {
        boolean z;
        ka kaVar = (ka) this.R;
        m2 m2Var = (m2) this.S;
        int i = m2Var.a;
        int i2 = m2Var.b;
        int i3 = m2Var.c;
        p55 p55Var = r55Var.a;
        bv1 bv1VarF = p55Var.f(7);
        bv1 bv1VarF2 = p55Var.f(32);
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) kaVar.S;
        int i4 = bv1VarF.b;
        int i5 = bv1VarF.c;
        int i6 = bv1VarF.a;
        bottomSheetBehavior.n0 = i4;
        boolean zD = sc6.d(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        boolean z2 = bottomSheetBehavior.f0;
        if (z2) {
            int iA = r55Var.a();
            bottomSheetBehavior.m0 = iA;
            paddingBottom = iA + i3;
        }
        if (bottomSheetBehavior.g0) {
            paddingLeft = (zD ? i2 : i) + i6;
        }
        if (bottomSheetBehavior.h0) {
            if (!zD) {
                i = i2;
            }
            paddingRight = i + i5;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z3 = true;
        if (!bottomSheetBehavior.j0 || marginLayoutParams.leftMargin == i6) {
            z = false;
        } else {
            marginLayoutParams.leftMargin = i6;
            z = true;
        }
        if (bottomSheetBehavior.k0 && marginLayoutParams.rightMargin != i5) {
            marginLayoutParams.rightMargin = i5;
            z = true;
        }
        if (bottomSheetBehavior.l0) {
            int i7 = marginLayoutParams.topMargin;
            int i8 = bv1VarF.b;
            if (i7 != i8) {
                marginLayoutParams.topMargin = i8;
            } else {
                z3 = z;
            }
        } else {
            z3 = z;
        }
        if (z3) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z4 = kaVar.R;
        if (z4) {
            bottomSheetBehavior.d0 = bv1VarF2.d;
        }
        if (!z2 && !z4) {
            return r55Var;
        }
        bottomSheetBehavior.R();
        return r55Var;
    }

    @Override // defpackage.pt3
    public void G(at3 at3Var, String str) {
        y50 y50Var = (y50) at3Var;
        xv1.f(y50Var, "s");
        xv1.f(str, "sid");
        f40 f40Var = (f40) this.R;
        if (f40Var.a()) {
            f40Var.resumeWith(y50Var);
        }
        ((ot3) this.S).e(this);
    }

    @Override // defpackage.pt3
    public void H(at3 at3Var) {
        xv1.f((y50) at3Var, "s");
    }

    @Override // defpackage.an0
    public bn0 I() {
        return new xp0((Context) this.S, ((an0) this.R).I());
    }

    @Override // defpackage.pt3
    public void L(at3 at3Var, String str) {
        xv1.f((y50) at3Var, "s");
        xv1.f(str, "sid");
    }

    @Override // defpackage.pt3
    public void Q(at3 at3Var, int i) {
        xv1.f((y50) at3Var, "s");
    }

    public int a(ArrayList arrayList, ds3 ds3Var, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.R).captureBurst(arrayList, new i00(ds3Var, captureCallback), ((a20) this.S).a);
    }

    @Override // defpackage.sq3
    public void b(jx2 jx2Var) {
        al4 al4Var = (al4) this.S;
        SparseArray sparseArray = al4Var.h;
        j70 j70Var = (j70) this.R;
        if (jx2Var.u() == 0 && (jx2Var.u() & 128) != 0) {
            jx2Var.H(6);
            int iA = jx2Var.a() / 4;
            for (int i = 0; i < iA; i++) {
                jx2Var.e(0, j70Var.b, 4);
                j70Var.q(0);
                int i2 = j70Var.i(16);
                j70Var.t(3);
                if (i2 == 0) {
                    j70Var.t(13);
                } else {
                    int i3 = j70Var.i(13);
                    if (sparseArray.get(i3) == null) {
                        sparseArray.put(i3, new tq3(new kj4(al4Var, i3)));
                        al4Var.n++;
                    }
                }
            }
            if (al4Var.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override // defpackage.x95
    public void d(Bitmap bitmap) {
        h93 h93Var = (h93) this.R;
        h93Var.T = bitmap;
        p56 p56Var = (p56) this.S;
        p56Var.l = h93Var;
        p56Var.b();
    }

    @Override // defpackage.kx0
    public void e() {
        tg3 tg3Var = (tg3) this.R;
        synchronized (tg3Var) {
            tg3Var.T = tg3Var.R.length;
        }
    }

    public wb2 f() {
        MediaController.TransportControls transportControls = ((b) this.R).a.getTransportControls();
        return Build.VERSION.SDK_INT >= 29 ? new xb2(transportControls) : new wb2(transportControls);
    }

    @Override // defpackage.pt3
    public void g(at3 at3Var, int i) {
        xv1.f((y50) at3Var, "s");
        Log.e("ChromecastAdapter", "onSessionStartFailed: " + i);
        f40 f40Var = (f40) this.R;
        if (f40Var.a()) {
            f40Var.resumeWith(null);
        }
        ((ot3) this.S).e(this);
    }

    @Override // defpackage.kx0
    public void h(ju juVar, Bitmap bitmap) throws IOException {
        IOException iOException = ((r51) this.S).S;
        if (iOException != null) {
            if (bitmap == null) {
                throw iOException;
            }
            juVar.d(bitmap);
            throw iOException;
        }
    }

    public void i(vb1 vb1Var) {
        Handler handler = (Handler) this.S;
        ze1 ze1Var = (ze1) this.R;
        int i = vb1Var.b;
        if (i == 0) {
            handler.post(new kg1(ze1Var, vb1Var.a, 3));
        } else {
            handler.post(new ps(ze1Var, i, 2));
        }
    }

    public void j(Bundle bundle) {
        kc2 kc2Var = (kc2) this.R;
        wo3 wo3Var = (wo3) kc2Var.d;
        if (!kc2Var.a) {
            kc2Var.a();
        }
        if (wo3Var.e().d.compareTo(r22.U) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + wo3Var.e().d).toString());
        }
        if (kc2Var.b) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundleB = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundleB = d66.b("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
        }
        kc2Var.h = bundleB;
        kc2Var.b = true;
    }

    public void k(Bundle bundle) {
        kc2 kc2Var = (kc2) this.R;
        Bundle bundleB = t46.b((qw2[]) Arrays.copyOf(new qw2[0], 0));
        Bundle bundle2 = (Bundle) kc2Var.h;
        if (bundle2 != null) {
            bundleB.putAll(bundle2);
        }
        synchronized (((t14) kc2Var.f)) {
            for (Map.Entry entry : ((LinkedHashMap) kc2Var.g).entrySet()) {
                String str = (String) entry.getKey();
                Bundle bundleA = ((vo3) entry.getValue()).a();
                xv1.f(str, "key");
                xv1.f(bundleA, "value");
                bundleB.putBundle(str, bundleA);
            }
        }
        if (bundleB.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleB);
    }

    public void l(ke2 ke2Var) {
        if (ke2Var == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        if (((Set) this.S).add(ke2Var)) {
            Handler handler = new Handler();
            ke2Var.f(handler);
            b bVar = (b) this.R;
            bVar.a.registerCallback(ke2Var.a, handler);
            synchronized (bVar.b) {
                if (bVar.e.d() != null) {
                    rb2 rb2Var = new rb2(ke2Var);
                    bVar.d.put(ke2Var, rb2Var);
                    ke2Var.c = rb2Var;
                    try {
                        bVar.e.d().q0(rb2Var);
                        ke2Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    ke2Var.c = null;
                    bVar.c.add(ke2Var);
                }
            }
        }
    }

    public int m(CaptureRequest captureRequest, ds3 ds3Var, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.R).setRepeatingRequest(captureRequest, new i00(ds3Var, captureCallback), ((a20) this.S).a);
    }

    public dj4 n(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.R;
            if (i2 >= iArr.length) {
                qi5.d("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new sv0();
            }
            if (i == iArr[i2]) {
                return ((mo3[]) this.S)[i2];
            }
            i2++;
        }
    }

    public void o(ke2 ke2Var) {
        if (ke2Var == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        if (((Set) this.S).remove(ke2Var)) {
            try {
                ((b) this.R).b(ke2Var);
            } finally {
                ke2Var.f(null);
            }
        }
    }

    public void p(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (((Map) this.R)) {
            map = new HashMap((Map) this.R);
        }
        synchronized (((Map) this.S)) {
            map2 = new HashMap((Map) this.S);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).j(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((i94) entry2.getKey()).c(new nc(status));
            }
        }
    }

    public void r(n36 n36Var) {
        ha5 ha5VarO = qw4.o((Context) this.S);
        ha5VarO.c();
        xa5.o((xa5) ha5VarO.S, n36Var);
        s((xa5) ha5VarO.a());
    }

    public void s(xa5 xa5Var) {
        ((ah2) this.R).M("TV_ADS_LIB", new n31("proto"), v01.o0).a(new ul(null, xa5Var, ra3.R));
    }

    @Override // defpackage.pt3
    public void t(at3 at3Var, int i) {
        xv1.f((y50) at3Var, "s");
    }

    @Override // defpackage.pt3
    public void x(at3 at3Var) {
        xv1.f((y50) at3Var, "s");
    }

    @Override // defpackage.pt3
    public void y(at3 at3Var, int i) {
        xv1.f((y50) at3Var, "s");
        Log.e("ChromecastAdapter", "onSessionResumeFailed: " + i);
        f40 f40Var = (f40) this.R;
        if (f40Var.a()) {
            f40Var.resumeWith(null);
        }
        ((ot3) this.S).e(this);
    }

    public /* synthetic */ sp5(Object obj, Object obj2) {
        this.R = obj;
        this.S = obj2;
    }

    public /* synthetic */ sp5(Object obj, Object obj2, boolean z) {
        this.S = obj;
        this.R = obj2;
    }

    public sp5(Context context, ah2 ah2Var) {
        context.getClass();
        this.S = context;
        this.R = ah2Var;
    }

    public sp5(kc2 kc2Var) {
        this.R = kc2Var;
        this.S = new t65(kc2Var);
    }

    public sp5(l65 l65Var) {
        r74 r74Var = new r74(l65Var);
        this.S = new lm0(1);
        this.R = r74Var;
    }

    public sp5(CameraCaptureSession cameraCaptureSession, a20 a20Var) {
        cameraCaptureSession.getClass();
        this.R = cameraCaptureSession;
        this.S = a20Var;
    }

    public sp5(String str) {
        this.R = (ExtraSupportedOutputSizeQuirk) vu0.a.h(ExtraSupportedOutputSizeQuirk.class);
        this.S = new y11(str, 1);
    }

    public sp5(PlayerActivity playerActivity) {
        this(playerActivity, (an0) new lt2(4));
    }

    public sp5(PlayerActivity playerActivity, an0 an0Var) {
        this.S = playerActivity.getApplicationContext();
        this.R = an0Var;
    }

    public sp5(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.R = new int[size];
        this.S = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.R)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.S)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public sp5(int i, int i2) {
        this.R = new int[]{i, i2};
        this.S = new float[]{0.0f, 1.0f};
    }

    public sp5(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        if (mediaSessionCompat$Token != null) {
            this.S = Collections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.R = new ub2(context, mediaSessionCompat$Token);
                return;
            } else {
                this.R = new b(context, mediaSessionCompat$Token);
                return;
            }
        }
        throw new IllegalArgumentException("sessionToken must not be null");
    }

    public sp5(int i, int i2, int i3) {
        this.R = new int[]{i, i2, i3};
        this.S = new float[]{0.0f, 0.5f, 1.0f};
    }

    public sp5(EditText editText) {
        this.R = editText;
        d21 d21Var = new d21(editText);
        this.S = d21Var;
        editText.addTextChangedListener(d21Var);
        if (r11.b == null) {
            synchronized (r11.a) {
                try {
                    if (r11.b == null) {
                        r11 r11Var = new r11();
                        try {
                            r11.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, r11.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        r11.b = r11Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(r11.b);
    }

    public sp5(al4 al4Var) {
        this.S = al4Var;
        this.R = new j70(new byte[4], 4);
    }

    public sp5(int i) {
        switch (i) {
            case 18:
                this.R = Collections.synchronizedMap(new WeakHashMap());
                this.S = Collections.synchronizedMap(new WeakHashMap());
                break;
            default:
                this.R = new Rect();
                this.S = new Rect();
                break;
        }
    }

    @Override // defpackage.sq3
    public void c(xb4 xb4Var, w71 w71Var, cl4 cl4Var) {
    }
}
