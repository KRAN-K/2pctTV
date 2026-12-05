package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import fi.iki.elonen.NanoHTTPD;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.clipbox.player.ClipBoxApplication;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.tv.TvAccountActivity;
import org.clipbox.player.ui.AccountActivity;
import org.clipbox.player.ui.DevicesActivity;
import org.clipbox.player.ui.ForceUpdateActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.PremiumActivity;
import org.clipbox.player.ui.RegisterActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public s(df1 df1Var, ArrayList arrayList) {
        super(0);
        this.R = 29;
        this.S = (u02) df1Var;
        this.T = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0297  */
    /* JADX WARN: Code duplicated, block: B:136:0x030a  */
    /* JADX WARN: Code duplicated, block: B:52:0x016b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v184, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r0v76, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v0, types: [qj0] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.webkit.WebView] */
    @Override // defpackage.bf1
    public final Object invoke() {
        String str;
        String strS0;
        Object objA;
        String string;
        wl3 wl3Var;
        rx rxVarN;
        String[] strArrNames;
        long jP0;
        Object obj;
        h81 h81Var;
        StreamSource streamSource;
        String string2;
        String string3;
        Object objA2;
        ?? r5 = 0;
        pu4 pu4Var = null;
        r5 = 0;
        int i = 0;
        switch (this.R) {
            case 0:
                ImageView imageView = (ImageView) this.T;
                if (((ScrollView) this.S).canScrollVertically(1)) {
                    if (imageView.getVisibility() == 8) {
                        imageView.setVisibility(0);
                        imageView.setAlpha(0.0f);
                        ViewPropertyAnimator viewPropertyAnimatorAlpha = imageView.animate().alpha(0.85f);
                        xv1.e(viewPropertyAnimatorAlpha, "alpha(...)");
                        e26.a(viewPropertyAnimatorAlpha, 200L).start();
                    }
                } else if (imageView.getVisibility() == 0) {
                    ViewPropertyAnimator viewPropertyAnimatorAlpha2 = imageView.animate().alpha(0.0f);
                    xv1.e(viewPropertyAnimatorAlpha2, "alpha(...)");
                    e26.a(viewPropertyAnimatorAlpha2, 200L).withEndAction(new q(imageView, 1)).start();
                }
                return pu4.a;
            case 1:
                AccountActivity accountActivity = (AccountActivity) this.S;
                Object systemService = accountActivity.getSystemService("clipboard");
                xv1.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("ClipBox recovery code", (String) this.T));
                df6.o(accountActivity, R.string.msg_copied, false);
                return pu4.a;
            case 2:
                Dialog dialog = (Dialog) this.S;
                zc zcVar = (zc) this.T;
                try {
                    Window window = dialog.getWindow();
                    if (window != null) {
                        window.setLayout((int) (((double) zcVar.getResources().getDisplayMetrics().widthPixels) * 0.92d), -2);
                    }
                    break;
                } catch (Throwable th) {
                    o56.a(th);
                }
                return pu4.a;
            case 3:
                v7 v7Var = (v7) this.S;
                if (v7Var.m == ((WebView) this.T)) {
                    c8 c8Var = c8.a;
                    String str2 = v7Var.b;
                    b8 b8Var = c8.g;
                    if (b8Var != null) {
                        if (!((String) b8Var.R).equals(str2) || System.currentTimeMillis() - b8Var.S >= 300000) {
                            b8Var = null;
                        }
                        if (b8Var != null) {
                            r5 = (String) b8Var.T;
                        }
                    }
                    ?? r10 = r5;
                    String path = Uri.parse(((v7) this.S).b).getPath();
                    if (path == null || (strS0 = c24.s0(path, '/')) == null || !k24.m(strS0, "/ads/popup", false)) {
                        str = ((v7) this.S).b;
                    } else {
                        try {
                            objA = Uri.parse(((v7) this.S).b).buildUpon().appendQueryParameter("cbs", "1").build().toString();
                        } catch (Throwable th2) {
                            objA = o56.a(th2);
                        }
                        String str3 = ((v7) this.S).b;
                        boolean z = objA instanceof dm3;
                        Object obj2 = objA;
                        if (z) {
                            obj2 = str3;
                        }
                        str = (String) obj2;
                    }
                    String str4 = str;
                    xv1.c(str4);
                    if (r10 != 0) {
                        ((WebView) this.T).loadDataWithBaseURL(str4, r10, NanoHTTPD.MIME_HTML, "utf-8", str4);
                    } else {
                        ((WebView) this.T).loadUrl(str4);
                    }
                    c8 c8Var2 = c8.a;
                    c8.d(((v7) this.S).b);
                    break;
                }
                return pu4.a;
            case 4:
                ClipBoxApplication clipBoxApplication = (ClipBoxApplication) this.S;
                clipBoxApplication.R.post(new g((Activity) this.T, clipBoxApplication, 17));
                return pu4.a;
            case 5:
                fi0 fi0Var = ((rh0) this.S).a;
                qh0 qh0Var = (qh0) this.T;
                fi0Var.getClass();
                synchronized (fi0Var.c) {
                    if (fi0Var.d.remove(qh0Var) && fi0Var.d.isEmpty()) {
                        fi0Var.d();
                    }
                    break;
                }
                return pu4.a;
            case 6:
                DevicesActivity devicesActivity = (DevicesActivity) this.S;
                xn xnVar = (xn) this.T;
                int i2 = DevicesActivity.s0;
                String strD = j93.a.d(devicesActivity);
                if (strD != null) {
                    String string4 = devicesActivity.getString(R.string.devices_sign_out_title);
                    if (xnVar.f) {
                        string = devicesActivity.getString(R.string.devices_sign_out_self);
                    } else {
                        String string5 = xnVar.b;
                        if (c24.J(string5)) {
                            String str5 = xnVar.c;
                            string5 = str5.equals("tv") ? devicesActivity.getString(R.string.devices_tv) : str5.equals("phone") ? devicesActivity.getString(R.string.devices_phone) : devicesActivity.getString(R.string.devices_unnamed);
                            xv1.c(string5);
                        }
                        string = devicesActivity.getString(R.string.devices_sign_out_body_fmt, string5);
                    }
                    String string6 = devicesActivity.getString(R.string.devices_sign_out);
                    String string7 = devicesActivity.getString(android.R.string.cancel);
                    xv1.c(string4);
                    xv1.c(string6);
                    df6.u(devicesActivity, string4, string, null, string6, new m3(xnVar, devicesActivity, strD, 5), false, string7, null, null, null, false, 3912).show();
                }
                return pu4.a;
            case 7:
                bf1 bf1Var = (bf1) this.S;
                if (bf1Var != null) {
                    bf1Var.invoke();
                }
                ((Dialog) this.T).dismiss();
                return pu4.a;
            case 8:
                nb6.c((ForceUpdateActivity) this.S, (File) this.T);
                return pu4.a;
            case 9:
                ((en1) this.S).c.invoke((TmdbMovie) this.T);
                return pu4.a;
            case 10:
                fn1 fn1Var = (fn1) this.S;
                Context context = fn1Var.itemView.getContext();
                fn1Var.itemView.performHapticFeedback(3);
                j93 j93Var = j93.a;
                xv1.c(context);
                j93.E(context);
                df6.s(context, (TmdbMovie) this.T, false, 12);
                return pu4.a;
            case 11:
                kn1 kn1Var = kn1.a;
                String str6 = (String) this.S;
                List list = (List) this.T;
                try {
                    ut2 ut2Var = (ut2) kn1.c.getValue();
                    ck3 ck3Var = new ck3();
                    ck3Var.h(str6);
                    ck3Var.d("User-Agent", "Mozilla/5.0");
                    ul3 ul3VarG = ut2Var.b(ck3Var.b()).g();
                    try {
                        if (ul3VarG.f() && (wl3Var = ul3VarG.X) != null && (rxVarN = wl3Var.n()) != null) {
                            rxVarN.F(1048576L);
                            xv1.c(list);
                            oc0.F(as3.o(as3.l(mi3.c(new mi3(kn1.g("J9oSEXDi7LI__EbXIujh2sG-z4uRHMxTMlRjN2-kT1CxWa3w01VLng==")), rxVarN.b().clone().K(Math.min(rxVarN.b().S, 1048576L), u80.a)), jn1.S)), list);
                        }
                        ul3VarG.close();
                        break;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            s66.a(ul3VarG, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    o56.a(th5);
                }
                return pu4.a;
            case 12:
                es3 es3Var = (es3) this.S;
                qx1 qx1Var = (qx1) this.T;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                zx1 zx1Var = qx1Var.a;
                ni5.c(es3Var, qx1Var);
                int iE = es3Var.e();
                for (int i3 = 0; i3 < iE; i3++) {
                    List listG = es3Var.g(i3);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : listG) {
                        if (obj3 instanceof vy1) {
                            arrayList.add(obj3);
                        }
                    }
                    vy1 vy1Var = (vy1) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (vy1Var != null && (strArrNames = vy1Var.names()) != null) {
                        for (String str7 : strArrNames) {
                            String str8 = xv1.a(es3Var.getKind(), hs3.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str7)) {
                                String str9 = "The suggested name '" + str7 + "' for " + str8 + ' ' + es3Var.f(i3) + " is already one of the names for " + str8 + ' ' + es3Var.f(((Number) q82.a(linkedHashMap, str7)).intValue()) + " in " + es3Var;
                                xv1.f(str9, "message");
                                throw new qy1(str9);
                            }
                            linkedHashMap.put(str7, Integer.valueOf(i3));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? k21.R : linkedHashMap;
            case 13:
                PlayerActivity playerActivity = (PlayerActivity) this.S;
                String str10 = ((w90) this.T).a;
                MovieInfo movieInfo = playerActivity.c3;
                if (movieInfo != null) {
                    if (playerActivity.r3() == null) {
                        if (playerActivity.d1 == null) {
                            streamSource = null;
                        } else {
                            ArrayList arrayList2 = playerActivity.a1;
                            int size = arrayList2.size();
                            int i4 = 0;
                            do {
                                if (i4 < size) {
                                    obj = arrayList2.get(i4);
                                    i4++;
                                } else {
                                    obj = null;
                                }
                                h81Var = (h81) obj;
                                if ((h81Var != null || (streamSource = h81Var.a) == null) && ((streamSource = playerActivity.D0) == null || k24.u(streamSource.getUrl(), "pending:", false))) {
                                    streamSource = null;
                                }
                            } while (!xv1.a(((h81) obj).a.getUrl(), playerActivity.d1));
                            h81Var = (h81) obj;
                            if (h81Var != null) {
                                streamSource = null;
                            } else {
                                streamSource = null;
                            }
                        }
                        playerActivity.S6 = streamSource;
                        playerActivity.R6 = (streamSource != null || (!playerActivity.p2 && playerActivity.D0 == null)) ? -1 : playerActivity.D1;
                        playerActivity.V6 = playerActivity.Y0;
                    }
                    playerActivity.W6 = false;
                    if (playerActivity.g2 != null) {
                        jP0 = playerActivity.t7;
                    } else if (playerActivity.q2()) {
                        y50 y50VarG1 = playerActivity.g1();
                        if (y50VarG1 != null) {
                            k26.c();
                            sj3 sj3Var = y50VarG1.j;
                            if (sj3Var != null) {
                                jP0 = sj3Var.a();
                            } else {
                                jP0 = 0;
                            }
                        } else {
                            jP0 = 0;
                        }
                    } else {
                        g71 g71Var = playerActivity.t0;
                        if (g71Var != null) {
                            jP0 = g71Var.P0();
                        } else {
                            jP0 = 0;
                        }
                    }
                    Long lValueOf = jP0 > 1000 ? Long.valueOf(jP0) : null;
                    playerActivity.T6 = lValueOf != null ? lValueOf.longValue() : 0L;
                    playerActivity.j4(str10, movieInfo, false);
                    long j = playerActivity.T6 / ((long) 1000);
                    playerActivity.w4(playerActivity.q1(str10));
                }
                return pu4.a;
            case 14:
                return Boolean.valueOf(((PlayerActivity) this.S).Q8 && ((k9) this.T).isShowing());
            case 15:
                dx1 dx1Var = (dx1) ((yh3) this.S).R;
                if (dx1Var != null) {
                    dx1Var.d(null);
                }
                ((PlayerActivity) this.T).I0 = null;
                return pu4.a;
            case 16:
                g71 g71Var2 = (g71) ((ExoPlayer) this.S);
                qs0 qs0Var = (qs0) g71Var2.G0();
                qs0Var.getClass();
                ps0 ps0Var = new ps0(qs0Var);
                ps0Var.m(3, true);
                g71Var2.O(new qs0(ps0Var));
                PlayerActivity playerActivity2 = (PlayerActivity) this.T;
                b34 b34Var = playerActivity2.K7;
                if (b34Var != null) {
                    b34Var.b();
                }
                playerActivity2.Y5 = null;
                playerActivity2.Z5 = true;
                playerActivity2.R3(true);
                playerActivity2.F7 = null;
                playerActivity2.G7 = null;
                playerActivity2.H7 = null;
                playerActivity2.N7.c(false);
                playerActivity2.Z7 = null;
                playerActivity2.a8 = null;
                if (playerActivity2.q2()) {
                    playerActivity2.N2 = null;
                    playerActivity2.z7 = null;
                    playerActivity2.A7 = null;
                    vw0 vw0Var = playerActivity2.g2;
                    if (vw0Var != null) {
                        StreamSource streamSource2 = playerActivity2.D0;
                        if (streamSource2 != null) {
                            playerActivity2.Z0(vw0Var, streamSource2, playerActivity2.t7);
                        }
                    } else {
                        y50 y50VarG2 = playerActivity2.g1();
                        if (y50VarG2 != null) {
                            k26.c();
                            sj3 sj3Var2 = y50VarG2.j;
                            playerActivity2.C2(y50VarG2, sj3Var2 != null ? sj3Var2.a() : 0L);
                        }
                    }
                }
                return pu4.a;
            case 17:
                int[] iArr = cd0.a;
                PlayerActivity playerActivity3 = (PlayerActivity) this.S;
                j93 j93Var2 = j93.a;
                cd0.b(playerActivity3, j93.j0(playerActivity3), new z5(playerActivity3, (ImageView) this.T, 13));
                return pu4.a;
            case 18:
                TextView textView = (TextView) this.S;
                PlayerActivity playerActivity4 = (PlayerActivity) this.T;
                textView.setText(playerActivity4.getString(R.string.subtitle_sync_offset_fmt, Double.valueOf(playerActivity4.I7 / 1000.0d)));
                return pu4.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                PlayerActivity playerActivity5 = (PlayerActivity) this.S;
                m90 m90Var = (m90) this.T;
                mi3 mi3Var = PlayerActivity.b9;
                l46.c(pi5.a(playerActivity5), null, new rq(playerActivity5, m90Var, (qj0) r5, 16), 3);
                return pu4.a;
            case 20:
                pu4 pu4Var2 = pu4.a;
                PremiumActivity premiumActivity = (PremiumActivity) this.S;
                int i5 = PremiumActivity.G0;
                CharSequence charSequenceH = premiumActivity.H();
                if (charSequenceH == null || (string3 = charSequenceH.toString()) == null || (string2 = c24.p0(string3).toString()) == null) {
                    string2 = null;
                } else {
                    b92 b92VarA = b56.a(t00.x("(?i)lnurl1[0-9a-z]{20,}", "compile(...)", string2, "matcher(...)"), 0, string2);
                    if (b92VarA != null) {
                        string2 = b92VarA.c();
                    } else if (!k24.u(string2, "lnurlw://", true)) {
                        string2 = null;
                    }
                }
                if (string2 != null) {
                    ((EditText) this.T).setText(string2);
                    pu4Var = pu4Var2;
                }
                if (pu4Var == null) {
                    df6.o(premiumActivity, R.string.voucher_ln_bad, false);
                }
                return pu4Var2;
            case 21:
                return ((mi3) this.S).b((CharSequence) this.T);
            case 22:
                th3 th3Var = (th3) this.S;
                if (!th3Var.R) {
                    th3Var.R = true;
                    ((a7) this.T).invoke();
                }
                return pu4.a;
            case 23:
                RegisterActivity registerActivity = (RegisterActivity) this.S;
                Object systemService2 = registerActivity.getSystemService("clipboard");
                xv1.d(systemService2, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService2).setPrimaryClip(ClipData.newPlainText("ClipBox recovery code", (String) this.T));
                df6.o(registerActivity, R.string.msg_copied, false);
                return pu4.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                ((sn3) this.S).b.invoke((TmdbMovie) this.T);
                return pu4.a;
            case 25:
                ((kq3) this.S).b.invoke((TmdbMovie) this.T);
                return pu4.a;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                SharedPreferences.Editor editorEdit = ((zc) this.S).getSharedPreferences("clipbox_alert_prefs", 0).edit();
                nj3 nj3Var = (nj3) this.T;
                editorEdit.putString("alert_dismissed_fp", String.valueOf(yg.w(62, new String[]{nj3Var.l, nj3Var.k, nj3Var.q, nj3Var.s}).hashCode())).apply();
                return pu4.a;
            case 27:
                Context context2 = (Context) this.S;
                try {
                    context2.startActivity((Intent) this.T);
                    objA2 = Boolean.TRUE;
                    break;
                } catch (Throwable th6) {
                    objA2 = o56.a(th6);
                }
                Boolean bool = Boolean.FALSE;
                boolean z2 = objA2 instanceof dm3;
                Object obj4 = objA2;
                if (z2) {
                    obj4 = bool;
                }
                if (!((Boolean) obj4).booleanValue()) {
                    df6.o(context2, R.string.error_no_browser, false);
                }
                return pu4.a;
            case 28:
                TvAccountActivity tvAccountActivity = (TvAccountActivity) this.S;
                Object systemService3 = tvAccountActivity.getSystemService("clipboard");
                xv1.d(systemService3, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService3).setPrimaryClip(ClipData.newPlainText("ClipBox recovery code", (String) this.T));
                df6.m(tvAccountActivity, R.string.msg_copied, false);
                return pu4.a;
            default:
                ?? r0 = (u02) this.S;
                ArrayList arrayList3 = (ArrayList) this.T;
                ArrayList arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                int size2 = arrayList3.size();
                while (i < size2) {
                    Object obj5 = arrayList3.get(i);
                    i++;
                    arrayList4.add(((EditText) obj5).getText().toString());
                }
                r0.invoke(arrayList4);
                return pu4.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(Object obj, Object obj2, int i) {
        super(0);
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(PlayerActivity playerActivity, m90 m90Var, StreamSource streamSource) {
        super(0);
        this.R = 19;
        this.S = playerActivity;
        this.T = m90Var;
    }
}
