package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.webkit.WebView;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class d26 {
    public static final void a(View view) {
        xv1.f(view, "<this>");
        i05 i05Var = new i05(view, null);
        wr3 wr3Var = new wr3();
        wr3Var.U = bv2.a(wr3Var, wr3Var, i05Var);
        while (wr3Var.hasNext()) {
            View view2 = (View) wr3Var.next();
            k83 k83Var = (k83) view2.getTag(R.id.pooling_container_listener_holder_tag);
            if (k83Var == null) {
                k83Var = new k83();
                view2.setTag(R.id.pooling_container_listener_holder_tag, k83Var);
            }
            ArrayList arrayList = k83Var.a;
            int iU = jc0.u(arrayList);
            if (-1 < iU) {
                arrayList.get(iU).getClass();
                throw new ClassCastException();
            }
        }
    }

    public static boolean b(Context context, Message message, df1 df1Var) {
        Object objA;
        Object obj = message != null ? message.obj : null;
        WebView.WebViewTransport webViewTransport = obj instanceof WebView.WebViewTransport ? (WebView.WebViewTransport) obj : null;
        if (webViewTransport == null) {
            return false;
        }
        try {
            objA = new WebView(context);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        WebView webView = (WebView) (objA instanceof dm3 ? null : objA);
        if (webView == null) {
            return false;
        }
        th3 th3Var = new th3();
        webView.setWebViewClient(new d8(th3Var, webView, df1Var));
        webViewTransport.setWebView(webView);
        message.sendToTarget();
        webView.postDelayed(new q7(th3Var, webView, df1Var), ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS);
        return true;
    }

    public static final void c(th3 th3Var, WebView webView, df1 df1Var, Uri uri) {
        if (th3Var.R) {
            return;
        }
        th3Var.R = true;
        webView.post(new d3(webView, 5));
        if (uri != null) {
            if (uri.getScheme() == null || xv1.a(uri.toString(), "about:blank")) {
                uri = null;
            }
            if (uri != null) {
                df1Var.invoke(uri);
            }
        }
    }

    public static final boolean d(tw1 tw1Var, String str, boolean z) {
        return tw1Var.a.containsKey(str) ? tw1Var.p(str, z) : z;
    }

    public static final int e(tw1 tw1Var, String str, int i, int i2, int i3) {
        return tw1Var.a.containsKey(str) ? q46.d(tw1Var.r(i, str), i2, i3) : i;
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Object, java.util.Map] */
    public static f8 f(Context context, e8 e8Var) {
        Object objA;
        Object obj;
        e8[] e8VarArr;
        String str;
        f8 f8Var;
        String str2 = mj3.d(context).V;
        if (!str2.equals(f8.y)) {
            try {
                objA = new tw1(c24.J(str2) ? "{}" : str2);
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            tw1 tw1Var = (tw1) objA;
            if (tw1Var == null) {
                obj = k21.R;
            } else {
                e8[] e8VarArrValues = e8.values();
                int iC = q82.c(e8VarArrValues.length);
                if (iC < 16) {
                    iC = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
                int length = e8VarArrValues.length;
                boolean z = false;
                int i = 0;
                while (i < length) {
                    e8 e8Var2 = e8VarArrValues[i];
                    tw1 tw1VarT = tw1Var.t(e8Var2.R);
                    if (tw1VarT != null) {
                        f8 f8Var2 = new f8();
                        boolean zD = d(tw1VarT, "phone", true);
                        boolean zD2 = d(tw1VarT, "tv", true);
                        boolean zD3 = d(tw1VarT, "javaScript", true);
                        boolean zD4 = d(tw1VarT, "storage", true);
                        boolean zD5 = d(tw1VarT, "thirdPartyCookies", z);
                        boolean zD6 = d(tw1VarT, "autoplay", z);
                        Set setI = cu3.i("block", "external", "inapp");
                        String strW = tw1VarT.w("popups", "block");
                        if (!setI.contains(strW)) {
                            strW = null;
                        }
                        if (strW == null) {
                            strW = "block";
                        }
                        Set setI2 = cu3.i("external", "inapp", "block");
                        String strW2 = tw1VarT.w("clicks", "external");
                        if (!setI2.contains(strW2)) {
                            strW2 = null;
                        }
                        String str3 = strW2 == null ? "external" : strW2;
                        boolean zD7 = d(tw1VarT, "needGesture", true);
                        boolean zD8 = d(tw1VarT, "appLinks", false);
                        boolean zD9 = d(tw1VarT, "downloads", false);
                        boolean zD10 = d(tw1VarT, "fullscreenVideo", false);
                        boolean zD11 = d(tw1VarT, "mixedContent", false);
                        String strW3 = tw1VarT.w("userAgent", "");
                        xv1.e(strW3, "optString(...)");
                        String strM0 = c24.m0(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, c24.p0(strW3).toString());
                        StringBuilder sb = new StringBuilder();
                        int length2 = strM0.length();
                        int i2 = 0;
                        while (i2 < length2) {
                            e8[] e8VarArr2 = e8VarArrValues;
                            char cCharAt = strM0.charAt(i2);
                            String str4 = str2;
                            if (' ' <= cCharAt && cCharAt < 127) {
                                sb.append(cCharAt);
                            }
                            i2++;
                            e8VarArrValues = e8VarArr2;
                            str2 = str4;
                        }
                        e8VarArr = e8VarArrValues;
                        str = str2;
                        String string = sb.toString();
                        xv1.e(string, "toString(...)");
                        z = false;
                        f8Var = new f8(zD, zD2, zD3, zD4, zD5, zD6, strW, str3, zD7, zD8, zD9, zD10, zD11, string, d(tw1VarT, "safeBrowsing", f8Var2.o), d(tw1VarT, "noCache", f8Var2.p), e(tw1VarT, "maxPerDay", f8Var2.q, 0, 100), e(tw1VarT, "minGapMin", f8Var2.r, 0, 1440), e(tw1VarT, "noFillS", f8Var2.s, 2, 30), e(tw1VarT, "gateMaxS", f8Var2.t, 3, 60), d(tw1VarT, "middle", f8Var2.u), d(tw1VarT, "bottom", f8Var2.v), e(tw1VarT, "fillWaitS", f8Var2.w, 5, 120), e(tw1VarT, "retryEmptyMin", f8Var2.x, 0, 60));
                    } else {
                        e8VarArr = e8VarArrValues;
                        str = str2;
                        f8Var = new f8();
                    }
                    linkedHashMap.put(e8Var2, f8Var);
                    i++;
                    e8VarArrValues = e8VarArr;
                    str2 = str;
                }
                obj = linkedHashMap;
            }
            String str5 = str2;
            f8.z = obj;
            f8.y = str5;
        }
        f8 f8Var3 = (f8) f8.z.get(e8Var);
        return f8Var3 == null ? new f8() : f8Var3;
    }
}
