package defpackage;

import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionUriBuilder;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import org.clipbox.player.util.NativeGuard;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ki extends v54 implements rf1 {
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki() {
        super(2, null);
        this.R = 7;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new ki(2, 0, qj0Var);
            case 1:
                return new ki(2, 1, qj0Var);
            case 2:
                return new ki(2, 2, qj0Var);
            case 3:
                return new ki(2, 3, qj0Var);
            case 4:
                return new ki(2, 4, qj0Var);
            case 5:
                return new ki(2, 5, qj0Var);
            case 6:
                return new ki(2, 6, qj0Var);
            case 7:
                return new ki(2, 7, qj0Var);
            case 8:
                return new ki(2, 8, qj0Var);
            case 9:
                return new ki(2, 9, qj0Var);
            case 10:
                return new ki(2, 10, qj0Var);
            case 11:
                return new ki(2, 11, qj0Var);
            default:
                return new ki(2, 12, qj0Var);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((ki) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((ki) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 2:
                ((ki) create(Integer.valueOf(((Number) obj).intValue()), (qj0) obj2)).invokeSuspend(pu4.a);
                return j21.R;
            case 3:
                ((ki) create(Integer.valueOf(((Number) obj).intValue()), (qj0) obj2)).invokeSuspend(pu4.a);
                return j21.R;
            case 4:
                ki kiVar = (ki) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var = pu4.a;
                kiVar.invokeSuspend(pu4Var);
                return pu4Var;
            case 5:
                ((ki) create(Integer.valueOf(((Number) obj).intValue()), (qj0) obj2)).invokeSuspend(pu4.a);
                return j21.R;
            case 6:
                ki kiVar2 = (ki) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var2 = pu4.a;
                kiVar2.invokeSuspend(pu4Var2);
                return pu4Var2;
            case 7:
                ki kiVar3 = (ki) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var3 = pu4.a;
                kiVar3.invokeSuspend(pu4Var3);
                return pu4Var3;
            case 8:
                ki kiVar4 = (ki) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var4 = pu4.a;
                kiVar4.invokeSuspend(pu4Var4);
                return pu4Var4;
            case 9:
                ki kiVar5 = (ki) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var5 = pu4.a;
                kiVar5.invokeSuspend(pu4Var5);
                return pu4Var5;
            case 10:
                ki kiVar6 = (ki) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var6 = pu4.a;
                kiVar6.invokeSuspend(pu4Var6);
                return pu4Var6;
            case 11:
                ((ki) create(Integer.valueOf(((Number) obj).intValue()), (qj0) obj2)).invokeSuspend(pu4.a);
                return j21.R;
            default:
                return ((ki) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        int iR;
        switch (this.R) {
            case 0:
                sn snVar = sn.a;
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                cr crVar = cr.a;
                Object qnVar = rn.a;
                Object objH0 = cr.h0(new z5("/api/attest/challenge", o.X));
                Throwable thA = em3.a(objH0);
                if (thA == null) {
                    String str = (String) objH0;
                    xv1.c(str);
                    if (c24.J(str)) {
                        objH0 = null;
                    }
                    String str2 = (String) objH0;
                    if (str2 != null) {
                        CompletableFuture completableFutureSupplyAsync = CompletableFuture.supplyAsync(new on(str2, 0));
                        String strA = NativeGuard.a(str2);
                        try {
                            objA = (i02) completableFutureSupplyAsync.get(3500L, TimeUnit.MILLISECONDS);
                        } catch (Throwable th) {
                            objA = o56.a(th);
                        }
                        if (em3.a(objA) != null) {
                            objA = new i02("timeout", null);
                        }
                        i02 i02Var = (i02) objA;
                        tw1 tw1Var = new tw1();
                        tw1Var.y(str2, "nonce");
                        tw1Var.y(1632, "version");
                        if (strA != null) {
                            tw1Var.y(strA, "proof");
                        }
                        List list = i02Var.a;
                        if (list != null) {
                            tw1Var.y(new rw1((Collection) list), TranslateLanguage.GEORGIAN);
                        }
                        String str3 = i02Var.b;
                        if (str3 != null) {
                            tw1Var.y(str3, "ka_err");
                        }
                        Object objD = cr.D("/api/attest", tw1Var, o.W);
                        Throwable thA2 = em3.a(objD);
                        if (thA2 == null) {
                            qw2 qw2Var = (qw2) objD;
                            String str4 = (String) qw2Var.R;
                            long jLongValue = ((Number) qw2Var.S).longValue();
                            xv1.c(str4);
                            if (!c24.J(str4) && jLongValue > 0) {
                                qnVar = new qn(jLongValue, str4);
                            }
                        } else if (!(thA2 instanceof pn)) {
                            return snVar;
                        }
                    }
                    break;
                } else if (!(thA instanceof pn)) {
                    return snVar;
                }
                return qnVar;
            case 1:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                cr crVar2 = cr.a;
                tw1 tw1Var2 = new tw1();
                String str5 = cr.h;
                if (str5 != null) {
                    if (c24.J(str5)) {
                        str5 = null;
                    }
                    if (str5 != null) {
                        tw1Var2.y(str5, "deviceId");
                    }
                }
                cr.Z(tw1Var2, null);
                return new em3(cr.D("/api/auth/pair/start", tw1Var2, o.l0));
            case 2:
                tk0 tk0Var3 = tk0.R;
                o56.d(obj);
                return j21.R;
            case 3:
                tk0 tk0Var4 = tk0.R;
                o56.d(obj);
                return j21.R;
            case 4:
                tk0 tk0Var5 = tk0.R;
                o56.d(obj);
                return pu4.a;
            case 5:
                tk0 tk0Var6 = tk0.R;
                o56.d(obj);
                return j21.R;
            case 6:
                tk0 tk0Var7 = tk0.R;
                o56.d(obj);
                y73 y73Var = y73.a;
                y73.c();
                return pu4.a;
            case 7:
                tk0 tk0Var8 = tk0.R;
                o56.d(obj);
                CopyOnWriteArraySet copyOnWriteArraySet = q42.a;
                Iterator it = q42.a.iterator();
                while (it.hasNext()) {
                    ((bf1) it.next()).invoke();
                }
                return pu4.a;
            case 8:
                tk0 tk0Var9 = tk0.R;
                o56.d(obj);
                me4 me4Var = me4.a;
                me4.a0();
                return pu4.a;
            case 9:
                tk0 tk0Var10 = tk0.R;
                o56.d(obj);
                me4 me4Var2 = me4.a;
                me4.s0();
                return pu4.a;
            case 10:
                tk0 tk0Var11 = tk0.R;
                o56.d(obj);
                me4 me4Var3 = me4.a;
                me4.a0();
                return pu4.a;
            case 11:
                tk0 tk0Var12 = tk0.R;
                o56.d(obj);
                return j21.R;
            default:
                gv4 gv4Var = gv4.b;
                gv4 gv4Var2 = gv4.a;
                tk0 tk0Var13 = tk0.R;
                o56.d(obj);
                try {
                    cr crVar3 = cr.a;
                    String strC = kn1.a.c();
                    if (strC == null) {
                        strC = cr.e;
                    }
                    URLConnection uRLConnectionOpenConnection = new URL(strC + "/api/update").openConnection();
                    xv1.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS);
                    httpURLConnection.setReadTimeout(ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS);
                    if (httpURLConnection.getResponseCode() != 200) {
                        httpURLConnection.getResponseCode();
                        return gv4Var2;
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    xv1.e(inputStream, "getInputStream(...)");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, u80.a), 8192);
                    try {
                        String strC2 = x86.c(bufferedReader);
                        bufferedReader.close();
                        tw1 tw1Var3 = new tw1(strC2);
                        if (tw1Var3.p("available", false) && (iR = tw1Var3.r(0, "versionCode")) > 1632) {
                            String strW = tw1Var3.w("versionName", String.valueOf(iR));
                            xv1.e(strW, "optString(...)");
                            String strW2 = tw1Var3.w("apkUrl", "");
                            xv1.e(strW2, "optString(...)");
                            String strW3 = tw1Var3.w("notes", "");
                            xv1.e(strW3, "optString(...)");
                            return new fv4(new iv4(iR, strW, strW2, strW3));
                        }
                        return gv4Var;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            s66.a(bufferedReader, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th4.getMessage();
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ki(int i, int i2, qj0 qj0Var) {
        super(i, qj0Var);
        this.R = i2;
    }
}
