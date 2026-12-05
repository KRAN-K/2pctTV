package defpackage;

import android.app.Activity;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.ClipBoxApplication;
import org.clipbox.player.R;
import org.clipbox.player.ui.VpnActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y7 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ String S;

    public /* synthetic */ y7(String str, int i) {
        this.R = i;
        this.S = str;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    @Override // java.lang.Runnable
    public final void run() {
        Object objA;
        Object objA2;
        Activity activity;
        switch (this.R) {
            case 0:
                String str = this.S;
                try {
                    ck3 ck3Var = new ck3();
                    ck3Var.h(str);
                    ck3Var.d("User-Agent", "Mozilla/5.0 (Linux; Android) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0 Mobile Safari/537.36");
                    dk3 dk3VarB = ck3Var.b();
                    ConcurrentHashMap concurrentHashMap = v04.a;
                    ul3 ul3VarG = v04.c().b(dk3VarB).g();
                    try {
                        wl3 wl3Var = ul3VarG.X;
                        String strQ = wl3Var != null ? wl3Var.q() : null;
                        if (strQ == null) {
                            strQ = "";
                        }
                        if (ul3VarG.f() && c24.w(strQ, "<html", true)) {
                            c8.g = new b8(str, System.currentTimeMillis(), strQ);
                            break;
                        }
                        ul3VarG.close();
                        objA = pu4.a;
                        Throwable thA = em3.a(objA);
                        if (thA != null) {
                            thA.getMessage();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            s66.a(ul3VarG, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    objA = o56.a(th3);
                }
                break;
            case 1:
                String str2 = this.S;
                xv1.f(str2, "$h");
                try {
                    ConcurrentHashMap concurrentHashMap2 = v04.a;
                    v04.d().lookup(str2);
                    return;
                } catch (Throwable th4) {
                    o56.a(th4);
                    return;
                }
            case 2:
                String str3 = this.S;
                xv1.f(str3, "$js");
                WebView webView = y73.d;
                if (webView != null) {
                    webView.evaluateJavascript(str3, null);
                    return;
                }
                return;
            case 3:
                String str4 = this.S;
                try {
                    ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
                    WeakReference weakReference = r66.c().Y;
                    if (weakReference == null || (activity = (Activity) weakReference.get()) == null || activity.isFinishing()) {
                        objA2 = null;
                    } else {
                        boolean zIsDestroyed = activity.isDestroyed();
                        objA2 = activity;
                        if (zIsDestroyed) {
                            objA2 = null;
                        }
                    }
                } catch (Throwable th5) {
                    objA2 = o56.a(th5);
                }
                Activity activity2 = (Activity) (objA2 instanceof dm3 ? null : objA2);
                if (activity2 == null) {
                    return;
                }
                df6.o(activity2, str4.equals("founders") ? R.string.premium_now_founders : R.string.premium_now_vip, true);
                return;
            default:
                String str5 = this.S;
                xv1.f(str5, "$ua");
                try {
                    ut2 ut2Var = (ut2) VpnActivity.u0.getValue();
                    ck3 ck3Var2 = new ck3();
                    ck3Var2.h("https://clipbox.mov/api/go/zoog/app-settings?ev=view");
                    ck3Var2.d("User-Agent", str5);
                    ut2Var.b(ck3Var2.b()).g().close();
                    return;
                } catch (Throwable th6) {
                    o56.a(th6);
                    return;
                }
        }
    }
}
