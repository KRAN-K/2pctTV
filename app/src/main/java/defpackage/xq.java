package defpackage;

import fi.iki.elonen.NanoHTTPD;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvSearchActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xq extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xq(Object obj, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new xq((tw1) this.S, qj0Var, 0);
            case 1:
                return new xq((ArrayList) this.S, qj0Var, 1);
            case 2:
                return new xq((w02) this.S, qj0Var, 2);
            default:
                return new xq((TvSearchActivity) this.S, qj0Var, 3);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((xq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((xq) create(Integer.valueOf(((Number) obj).intValue()), (qj0) obj2)).invokeSuspend(pu4.a);
            case 2:
                return ((xq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            default:
                xq xqVar = (xq) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var = pu4.a;
                xqVar.invokeSuspend(pu4Var);
                return pu4Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        String message;
        Long l;
        int i = this.R;
        Object obj2 = this.S;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                cr crVar = cr.a;
                Object objD = cr.D("/api/devices/report", (tw1) obj2, fq.e0);
                return objD instanceof dm3 ? Boolean.FALSE : objD;
            case 1:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                return (ArrayList) obj2;
            case 2:
                tk0 tk0Var3 = tk0.R;
                o56.d(obj);
                z81 z81Var = z81.a;
                w02 w02Var = (w02) obj2;
                String str = w02Var.a;
                long j = w02Var.g;
                try {
                    ck3 ck3Var = new ck3();
                    ck3Var.h(str);
                    ck3Var.d("Range", "bytes=0-0");
                    dk3 dk3VarB = ck3Var.b();
                    ConcurrentHashMap concurrentHashMap = v04.a;
                    gg3 gg3VarB = v04.c().b(dk3VarB);
                    gg3VarB.U.g(8000L, TimeUnit.MILLISECONDS);
                    ul3 ul3VarG = gg3VarB.g();
                    try {
                        sk1 sk1Var = ul3VarG.W;
                        boolean z = false;
                        if (ul3VarG.U == 206) {
                            String strD = sk1Var.d("Content-Type");
                            String str2 = null;
                            if (strD == null) {
                                strD = null;
                            }
                            if (strD == null) {
                                strD = "";
                            }
                            if (!c24.w(strD, NanoHTTPD.MIME_HTML, true)) {
                                String strD2 = sk1Var.d("Content-Range");
                                if (strD2 != null) {
                                    str2 = strD2;
                                }
                                if (str2 == null || (l = j24.l(c24.e0(str2, '/', str2))) == null) {
                                    z = true;
                                } else {
                                    long jLongValue = l.longValue();
                                    if (j <= 0 || Math.abs(jLongValue - j) <= j / ((long) 20)) {
                                        z = true;
                                    }
                                }
                            }
                        }
                        ul3VarG.close();
                        objA = Boolean.valueOf(z);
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
                Throwable thA = em3.a(objA);
                if (thA != null && (message = thA.getMessage()) != null) {
                    c24.m0(80, message);
                }
                Boolean bool = Boolean.FALSE;
                if (objA instanceof dm3) {
                    objA = bool;
                }
                return (Boolean) objA;
            default:
                tk0 tk0Var4 = tk0.R;
                o56.d(obj);
                TvSearchActivity tvSearchActivity = (TvSearchActivity) obj2;
                tvSearchActivity.R0(tvSearchActivity.getString(R.string.tv_search_searching));
                return pu4.a;
        }
    }
}
