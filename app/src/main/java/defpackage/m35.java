package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.content.res.AssetManager;
import android.hardware.camera2.CameraDevice;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.ContentInfo;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.reflect.InvocationHandler;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class m35 implements WebMessageListenerBoundaryInterface, pk2, xt2, im2, hh, rr, zf3, x24, k90, rz, yi0, y71, qa2, z71, i5 {
    public static final ny T = new ny(1);
    public final /* synthetic */ int R;
    public Object S;

    public /* synthetic */ m35(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.rr
    public void A(yg0 yg0Var) {
        tr trVar = (tr) this.S;
        if (yg0Var.S == 0) {
            trVar.getRemoteService(null, trVar.getScopes());
        } else if (trVar.zzx != null) {
            trVar.zzx.onConnectionFailed(yg0Var);
        }
    }

    @Override // defpackage.hh
    public qm0 C(AssetManager assetManager, String str) {
        return new x91(assetManager, str, 0);
    }

    @Override // defpackage.xt2
    public r55 E(View view, r55 r55Var) {
        switch (this.R) {
            case 6:
                AppBarLayout appBarLayout = (AppBarLayout) this.S;
                WeakHashMap weakHashMap = zz4.a;
                r55 r55Var2 = appBarLayout.getFitsSystemWindows() ? r55Var : null;
                if (!Objects.equals(appBarLayout.a0, r55Var2)) {
                    appBarLayout.a0 = r55Var2;
                    appBarLayout.setWillNotDraw(!(appBarLayout.o0 != null && appBarLayout.getTopInset() > 0));
                    appBarLayout.requestLayout();
                }
                break;
            default:
                fv fvVar = (fv) this.S;
                ev evVar = fvVar.d0;
                if (evVar != null) {
                    fvVar.W.N0.remove(evVar);
                }
                ev evVar2 = new ev(fvVar.Z, r55Var);
                fvVar.d0 = evVar2;
                evVar2.e(fvVar.getWindow());
                BottomSheetBehavior bottomSheetBehavior = fvVar.W;
                ev evVar3 = fvVar.d0;
                ArrayList arrayList = bottomSheetBehavior.N0;
                if (!arrayList.contains(evVar3)) {
                    arrayList.add(evVar3);
                }
                break;
        }
        return r55Var;
    }

    @Override // defpackage.pk2
    public boolean F(zj2 zj2Var) {
        switch (this.R) {
            case 3:
                k4 k4Var = (k4) this.S;
                if (zj2Var == k4Var.T) {
                    return false;
                }
                k4Var.p0 = ((t24) zj2Var).r0.R;
                pk2 pk2Var = k4Var.V;
                if (pk2Var != null) {
                    return pk2Var.F(zj2Var);
                }
                return false;
            default:
                Window.Callback callback = ((xd) this.S).c0.getCallback();
                if (callback == null) {
                    return true;
                }
                callback.onMenuOpened(108, zj2Var);
                return true;
        }
    }

    public void G(int i, int i2) {
        ab5 ab5Var = (ab5) this.S;
        ab5Var.u(i << 3);
        ab5Var.u((i2 >> 31) ^ (i2 + i2));
    }

    public void H(int i, long j) {
        ((ab5) this.S).v(i, (j >> 63) ^ (j + j));
    }

    public void I(int i, va5 va5Var) {
        ((ab5) this.S).n(i, va5Var);
    }

    public void J(int i, Object obj, qc5 qc5Var) {
        ab5 ab5Var = (ab5) this.S;
        ab5Var.t(i, 3);
        qc5Var.e((qa5) obj, ab5Var.b);
        ab5Var.t(i, 4);
    }

    public void K(int i, Object obj, qc5 qc5Var) {
        ab5 ab5Var = (ab5) this.S;
        qa5 qa5Var = (qa5) obj;
        ab5Var.u((i << 3) | 2);
        hb5 hb5Var = (hb5) qa5Var;
        int iZza = hb5Var.zzd;
        if (iZza == -1) {
            iZza = qc5Var.zza(qa5Var);
            hb5Var.zzd = iZza;
        }
        ab5Var.u(iZza);
        qc5Var.e(qa5Var, ab5Var.b);
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        return new ih((AssetManager) this.S, this, 0);
    }

    @Override // defpackage.yi0
    public bj0 build() {
        return new bj0(new qk5(((ContentInfo.Builder) this.S).build()));
    }

    @Override // defpackage.z71
    public Object create() {
        qi4 qi4Var = (qi4) this.S;
        return new w31((vh1) qi4Var.R, (vh1) qi4Var.S, (vh1) qi4Var.T, (vh1) qi4Var.U, (t31) qi4Var.V, (t31) qi4Var.W, (l65) qi4Var.X);
    }

    @Override // defpackage.pk2
    public void d(zj2 zj2Var, boolean z) {
        switch (this.R) {
            case 3:
                if (zj2Var instanceof t24) {
                    ((t24) zj2Var).q0.k().c(false);
                }
                pk2 pk2Var = ((k4) this.S).V;
                if (pk2Var != null) {
                    pk2Var.d(zj2Var, z);
                }
                break;
            default:
                ((xd) this.S).t(zj2Var);
                break;
        }
    }

    @Override // defpackage.fd3
    public Object get() {
        return new ah2((Context) ((le0) this.S).R, new s14(10), new t14(5));
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // defpackage.x24
    public int j(long j) {
        return j < 0 ? 0 : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (r1.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen") != false) goto L11;
     */
    @Override // defpackage.qa2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.ra2 k(defpackage.pa2 r4) {
        /*
            r3 = this;
            int r0 = defpackage.lw4.a
            r1 = 23
            if (r0 < r1) goto L46
            r1 = 31
            if (r0 < r1) goto Lb
            goto L1f
        Lb:
            java.lang.Object r1 = r3.S
            org.clipbox.player.ui.PlayerActivity r1 = (org.clipbox.player.ui.PlayerActivity) r1
            r2 = 28
            if (r0 < r2) goto L46
            android.content.pm.PackageManager r0 = r1.getPackageManager()
            java.lang.String r1 = "com.amazon.hardware.tv_screen"
            boolean r0 = r0.hasSystemFeature(r1)
            if (r0 == 0) goto L46
        L1f:
            mc1 r0 = r4.c
            java.lang.String r0 = r0.m
            int r0 = defpackage.nl2.h(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Creating an asynchronous MediaCodec adapter for track type "
            r1.<init>(r2)
            java.lang.String r2 = defpackage.lw4.F(r0)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            defpackage.qi5.f(r1)
            k65 r1 = new k65
            r1.<init>(r0)
            rh r4 = r1.k(r4)
            return r4
        L46:
            s14 r0 = new s14
            r1 = 2
            r0.<init>(r1)
            ra2 r4 = r0.k(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m35.k(pa2):ra2");
    }

    @Override // defpackage.i5
    public void l(Object obj) {
        h5 h5Var = (h5) obj;
        ud1 ud1Var = (ud1) this.S;
        rd1 rd1Var = (rd1) ud1Var.D.pollFirst();
        if (rd1Var == null) {
            return;
        }
        String str = rd1Var.R;
        int i = rd1Var.S;
        ed1 ed1VarH = ud1Var.c.H(str);
        if (ed1VarH == null) {
            return;
        }
        ed1VarH.q(i, h5Var.R, h5Var.S);
    }

    @Override // defpackage.x24
    public long m(int i) {
        r26.c(i == 0);
        return 0L;
    }

    @Override // defpackage.zf3
    public gg0 n() {
        return (gg0) this.S;
    }

    @Override // defpackage.rz
    public void o(mz mzVar, Throwable th) {
        ((de0) this.S).completeExceptionally(th);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006c  */
    /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        l35 l35Var;
        l35 l35Var2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) kv.b(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        yb4[] yb4VarArr = new yb4[ports.length];
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            yb4 yb4Var = new yb4(3, false);
            yb4Var.S = (WebMessagePortBoundaryInterface) kv.b(WebMessagePortBoundaryInterface.class, invocationHandler3);
            yb4VarArr[i] = yb4Var;
        }
        if (r35.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) kv.b(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type != 0) {
                if (type != 1) {
                    l35Var2 = null;
                } else {
                    l35Var = new l35(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
                }
                if (l35Var2 != null) {
                    JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) kv.b(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                    ((n35) this.S).onPostMessage(webView, l35Var2, uri, z, (yw1) jsReplyProxyBoundaryInterface.getOrCreatePeer(new cn0(jsReplyProxyBoundaryInterface, 2)));
                }
            }
            l35Var = new l35(webMessagePayloadBoundaryInterface.getAsString());
        } else {
            l35Var = new l35(webMessageBoundaryInterface.getData());
        }
        l35Var2 = l35Var;
        if (l35Var2 != null) {
            JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface2 = (JsReplyProxyBoundaryInterface) kv.b(JsReplyProxyBoundaryInterface.class, invocationHandler2);
            ((n35) this.S).onPostMessage(webView, l35Var2, uri, z, (yw1) jsReplyProxyBoundaryInterface2.getOrCreatePeer(new cn0(jsReplyProxyBoundaryInterface2, 2)));
        }
    }

    @Override // defpackage.x24
    public List q(long j) {
        return j >= 0 ? (List) this.S : Collections.EMPTY_LIST;
    }

    @Override // defpackage.yi0
    public void s(Uri uri) {
        ((ContentInfo.Builder) this.S).setLinkUri(uri);
    }

    @Override // defpackage.yi0
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.S).setExtras(bundle);
    }

    @Override // defpackage.x24
    public int u() {
        return 1;
    }

    @Override // defpackage.yi0
    public void v(int i) {
        ((ContentInfo.Builder) this.S).setFlags(i);
    }

    @Override // defpackage.rz
    public void z(mz mzVar, tl3 tl3Var) {
        de0 de0Var = (de0) this.S;
        if (tl3Var.a.f()) {
            de0Var.complete(tl3Var.b);
        } else {
            de0Var.completeExceptionally(new sp1(tl3Var));
        }
    }

    public m35(ab5 ab5Var) {
        this.R = 2;
        Charset charset = rb5.a;
        this.S = ab5Var;
        ab5Var.b = this;
    }

    public m35(int i) {
        this.R = i;
        switch (i) {
            case 11:
                break;
            case 25:
                this.S = new ArrayDeque();
                break;
            default:
                this.S = new HashMap();
                break;
        }
    }

    public m35(rk1 rk1Var, int i) {
        this.R = i;
        switch (i) {
            case 28:
                this.S = (CaptureSessionOnClosedNotCalledQuirk) rk1Var.h(CaptureSessionOnClosedNotCalledQuirk.class);
                break;
            default:
                AeFpsRangeLegacyQuirk aeFpsRangeLegacyQuirk = (AeFpsRangeLegacyQuirk) rk1Var.h(AeFpsRangeLegacyQuirk.class);
                if (aeFpsRangeLegacyQuirk == null) {
                    this.S = null;
                } else {
                    this.S = aeFpsRangeLegacyQuirk.a;
                }
                break;
        }
    }

    public m35(ui uiVar) {
        this.R = 9;
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(uiVar.a).setFlags(uiVar.b).setUsage(uiVar.c);
        int i = lw4.a;
        if (i >= 29) {
            si.a(usage, uiVar.d);
        }
        if (i >= 32) {
            ti.a(usage, uiVar.e);
        }
        this.S = usage.build();
    }

    public m35(CameraDevice cameraDevice, Handler handler) {
        this.R = 14;
        if (Build.VERSION.SDK_INT >= 28) {
            cameraDevice.getClass();
            this.S = new o20(cameraDevice, null);
        } else {
            this.S = new n20(cameraDevice, new p20(handler));
        }
    }

    public m35(TextView textView) {
        this.R = 26;
        this.S = new b21(textView);
    }

    public m35(ClipData clipData, int i) {
        this.R = 20;
        this.S = aj.k(clipData, i);
    }
}
