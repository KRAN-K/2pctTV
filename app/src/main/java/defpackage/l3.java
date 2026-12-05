package defpackage;

import android.animation.ValueAnimator;
import android.webkit.WebSettings;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class l3 extends u02 implements bf1 {
    public static final l3 S;
    public static final l3 T;
    public static final l3 U;
    public static final l3 V;
    public static final l3 W;
    public static final l3 X;
    public static final l3 Y;
    public static final l3 Z;
    public static final l3 a0;
    public static final l3 b0;
    public static final l3 c0;
    public static final l3 d0;
    public static final l3 e0;
    public static final l3 f0;
    public static final l3 g0;
    public static final l3 h0;
    public static final l3 i0;
    public static final l3 j0;
    public static final l3 k0;
    public static final l3 l0;
    public static final l3 m0;
    public static final l3 n0;
    public static final l3 o0;
    public static final l3 p0;
    public static final l3 q0;
    public static final l3 r0;
    public static final l3 s0;
    public static final l3 t0;
    public static final l3 u0;
    public static final l3 v0;
    public final /* synthetic */ int R;

    static {
        int i = 0;
        S = new l3(i, 0);
        T = new l3(i, 1);
        U = new l3(i, 2);
        V = new l3(i, 3);
        W = new l3(i, 4);
        X = new l3(i, 5);
        Y = new l3(i, 6);
        Z = new l3(i, 7);
        a0 = new l3(i, 8);
        b0 = new l3(i, 9);
        c0 = new l3(i, 10);
        d0 = new l3(i, 11);
        e0 = new l3(i, 12);
        f0 = new l3(i, 13);
        g0 = new l3(i, 14);
        h0 = new l3(i, 15);
        i0 = new l3(i, 16);
        j0 = new l3(i, 17);
        k0 = new l3(i, 18);
        l0 = new l3(i, 19);
        m0 = new l3(i, 20);
        n0 = new l3(i, 21);
        o0 = new l3(i, 22);
        p0 = new l3(i, 23);
        q0 = new l3(i, 24);
        r0 = new l3(i, 25);
        s0 = new l3(i, 26);
        t0 = new l3(i, 27);
        u0 = new l3(i, 28);
        v0 = new l3(i, 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l3(int i, int i2) {
        super(i);
        this.R = i2;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0247  */
    @Override // defpackage.bf1
    public final Object invoke() {
        Object objA;
        Object objA2;
        Object objA3;
        boolean z;
        Object objA4;
        Object objA5;
        switch (this.R) {
            case 0:
                return pu4.a;
            case 1:
                return Integer.valueOf(of3.R.c(2147418112) + 65536);
            case 2:
                f74 f74Var = pa.a;
                try {
                    Method declaredMethod = ValueAnimator.class.getDeclaredMethod("getDurationScale", null);
                    declaredMethod.setAccessible(true);
                    objA = declaredMethod;
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                return (Method) (objA instanceof dm3 ? null : objA);
            case 3:
                f74 f74Var2 = pa.a;
                try {
                    Method declaredMethod2 = ValueAnimator.class.getDeclaredMethod("setDurationScale", Float.TYPE);
                    declaredMethod2.setAccessible(true);
                    objA2 = declaredMethod2;
                    break;
                } catch (Throwable th2) {
                    objA2 = o56.a(th2);
                }
                return (Method) (objA2 instanceof dm3 ? null : objA2);
            case 4:
                for (String str : cr.b) {
                    try {
                        ut2 ut2Var = cr.f;
                        ck3 ck3Var = new ck3();
                        ck3Var.h(str + "/api/config");
                        ck3Var.c();
                        ul3 ul3VarG = ut2Var.b(ck3Var.b()).g();
                        try {
                            if (ul3VarG.f()) {
                                wl3 wl3Var = ul3VarG.X;
                                String strQ = wl3Var != null ? wl3Var.q() : null;
                                if (strQ == null) {
                                    strQ = "";
                                }
                                if (new tw1(strQ).a.size() > 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            ul3VarG.close();
                            objA3 = Boolean.valueOf(z);
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                s66.a(ul3VarG, th3);
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        objA3 = o56.a(th5);
                    }
                    Boolean bool = Boolean.FALSE;
                    boolean z2 = objA3 instanceof dm3;
                    Object obj = objA3;
                    if (z2) {
                        obj = bool;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        cr crVar = cr.a;
                        cr.e = str;
                        kn1.a.e();
                        kn1.b();
                        return pu4.a;
                    }
                }
                return pu4.a;
            case 5:
                return pu4.a;
            case 6:
                return pu4.a;
            case 7:
                return pu4.a;
            case 8:
                tt2 tt2Var = new tt2();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2Var.b(5L, timeUnit);
                tt2Var.e(5L, timeUnit);
                return new ut2(tt2Var);
            case 9:
                try {
                    kn1.a.d();
                    break;
                } catch (Throwable th6) {
                    o56.a(th6);
                }
                return pu4.a;
            case 10:
                return pu4.a;
            case 11:
                return iz1.b;
            case 12:
                return yy1.b;
            case 13:
                return uy1.a;
            case 14:
                return dz1.b;
            case 15:
                return wx1.b;
            case 16:
                return yy1.a;
            case 17:
                HashMap map = new HashMap();
                String[] iSOLanguages = Locale.getISOLanguages();
                xv1.e(iSOLanguages, "getISOLanguages(...)");
                for (String str2 : iSOLanguages) {
                    String displayLanguage = new Locale(str2).getDisplayLanguage(Locale.ENGLISH);
                    xv1.e(displayLanguage, "getDisplayLanguage(...)");
                    String lowerCase = displayLanguage.toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase, "toLowerCase(...)");
                    map.put(lowerCase, str2);
                }
                return map;
            case 18:
                return pu4.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return pu4.a;
            case 20:
                ConcurrentHashMap concurrentHashMap = v04.a;
                tt2 tt2VarA = v04.c().a();
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                tt2VarA.b(5L, timeUnit2);
                tt2VarA.e(5L, timeUnit2);
                tt2VarA.a(8L, timeUnit2);
                return new ut2(tt2VarA);
            case 21:
                return pu4.a;
            case 22:
                tt2 tt2Var2 = new tt2();
                tt2Var2.c(y73.j);
                wt0 wt0Var = y73.k;
                xv1.f(wt0Var, "cookieJar");
                tt2Var2.j = wt0Var;
                TimeUnit timeUnit3 = TimeUnit.SECONDS;
                tt2Var2.b(15L, timeUnit3);
                tt2Var2.e(30L, timeUnit3);
                tt2Var2.a(35L, timeUnit3);
                return new ut2(tt2Var2);
            case 23:
                tt2 tt2Var3 = new tt2();
                TimeUnit timeUnit4 = TimeUnit.SECONDS;
                tt2Var3.b(15L, timeUnit4);
                tt2Var3.e(30L, timeUnit4);
                return new ut2(tt2Var3);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                f74 f74Var3 = ae3.a;
                try {
                    ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
                    objA4 = WebSettings.getDefaultUserAgent(r66.c());
                    break;
                } catch (Throwable th7) {
                    objA4 = o56.a(th7);
                }
                boolean z3 = objA4 instanceof dm3;
                Object obj2 = objA4;
                if (z3) {
                    obj2 = null;
                }
                String str3 = (String) obj2;
                if (str3 != null) {
                    String str4 = c24.J(str3) ? null : str3;
                    if (str4 != null) {
                        return str4;
                    }
                }
                return "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";
            case 25:
                tt2 tt2Var4 = new tt2();
                TimeUnit timeUnit5 = TimeUnit.SECONDS;
                tt2Var4.b(8L, timeUnit5);
                tt2Var4.e(12L, timeUnit5);
                tt2Var4.c.add(new mg0(4));
                return new ut2(tt2Var4);
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                tt2 tt2Var5 = new tt2();
                TimeUnit timeUnit6 = TimeUnit.SECONDS;
                tt2Var5.b(15L, timeUnit6);
                tt2Var5.e(20L, timeUnit6);
                ConcurrentHashMap concurrentHashMap2 = v04.a;
                tt2Var5.c(v04.d());
                return new ut2(tt2Var5);
            case 27:
                tt2 tt2Var6 = new tt2();
                TimeUnit timeUnit7 = TimeUnit.SECONDS;
                tt2Var6.b(2L, timeUnit7);
                tt2Var6.a(3L, timeUnit7);
                ut2 ut2Var2 = new ut2(tt2Var6);
                ConcurrentHashMap concurrentHashMap3 = v04.a;
                try {
                    bq1 bq1Var = new bq1();
                    bq1Var.f(null, "https://cloudflare-dns.com/dns-query");
                    cq1 cq1VarC = bq1Var.c();
                    InetAddress byName = InetAddress.getByName("1.1.1.1");
                    xv1.e(byName, "getByName(...)");
                    InetAddress byName2 = InetAddress.getByName("1.0.0.1");
                    xv1.e(byName2, "getByName(...)");
                    List listC = yg.C(new InetAddress[]{byName, byName2});
                    tt2 tt2VarA2 = ut2Var2.a();
                    tj2 tj2Var = yw0.e;
                    tt2VarA2.c(new wu(cq1VarC.d, listC));
                    objA5 = new yw0(new ut2(tt2VarA2), cq1VarC, false);
                    break;
                } catch (Throwable th8) {
                    objA5 = o56.a(th8);
                }
                return new u04((yw0) (objA5 instanceof dm3 ? null : objA5));
            case 28:
                ConcurrentHashMap concurrentHashMap4 = v04.a;
                tt2 tt2VarA3 = v04.c().a();
                TimeUnit timeUnit8 = TimeUnit.SECONDS;
                tt2VarA3.b(8L, timeUnit8);
                tt2VarA3.e(10L, timeUnit8);
                return new ut2(tt2VarA3);
            default:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new x7(2));
                xv1.e(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
                return new a61(executorServiceNewSingleThreadExecutor);
        }
    }
}
