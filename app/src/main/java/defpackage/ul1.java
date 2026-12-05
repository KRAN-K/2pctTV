package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ul1 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ String S;
    public final /* synthetic */ Map T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ul1(String str, Map map, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.S = str;
        this.T = map;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new ul1(this.S, this.T, qj0Var, 0);
            default:
                return new ul1(this.S, this.T, qj0Var, 1);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((ul1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9 A[Catch: all -> 0x00bf, LOOP:1: B:34:0x00a3->B:36:0x00a9, LOOP_END, TryCatch #2 {all -> 0x00bf, blocks: (B:33:0x0093, B:34:0x00a3, B:36:0x00a9, B:39:0x00c1, B:46:0x00e6, B:55:0x00fe, B:56:0x0106, B:60:0x010c, B:61:0x010f, B:58:0x010a, B:40:0x00d3, B:44:0x00de, B:48:0x00ea, B:50:0x00f2), top: B:75:0x0093, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0079 A[SYNTHETIC] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        String strK0;
        String strConcat;
        String strQ;
        Object objA;
        boolean zBooleanValue;
        ck3 ck3Var;
        ul3 ul3VarG;
        int i;
        String strF;
        int i2 = this.R;
        Map map = this.T;
        String str = this.S;
        switch (i2) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                String strJ0 = c24.j0(c24.g0(str, '/'), '?');
                if (c24.w(strJ0, ".m3u8", true)) {
                    List list = vl1.a;
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (k24.n((String) it.next(), strJ0)) {
                            }
                        }
                        strK0 = c24.k0(str, '/', "");
                        if (strK0.length() != 0) {
                            String strE0 = c24.e0(str, '?', "");
                            strConcat = strE0.length() != 0 ? "?".concat(strE0) : "";
                            for (String str2 : vl1.a) {
                                if (!xv1.a(str2, strJ0)) {
                                    strQ = cd2.q(strK0, "/", str2, strConcat);
                                    List list2 = vl1.a;
                                    try {
                                        ck3Var = new ck3();
                                        ck3Var.h(strQ);
                                        for (Map.Entry entry : map.entrySet()) {
                                            ck3Var.d((String) entry.getKey(), (String) entry.getValue());
                                        }
                                        ConcurrentHashMap concurrentHashMap = v04.a;
                                        ul3VarG = v04.c().b(ck3Var.b()).g();
                                        try {
                                            i = ul3VarG.U;
                                            zBooleanValue = false;
                                            if (200 <= i || i >= 300 || (strF = v04.f(ul3VarG.X)) == null) {
                                                ul3VarG.close();
                                            } else {
                                                if (c24.w(strF, "#EXTM3U", false) && c24.w(strF, "#EXT-X-STREAM-INF", false)) {
                                                    zBooleanValue = true;
                                                }
                                                ul3VarG.close();
                                                objA = Boolean.valueOf(zBooleanValue);
                                                Object obj2 = Boolean.FALSE;
                                                if (objA instanceof dm3) {
                                                    objA = obj2;
                                                }
                                                zBooleanValue = ((Boolean) objA).booleanValue();
                                            }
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
                                    if (zBooleanValue) {
                                        return strQ;
                                    }
                                }
                            }
                        }
                    } else {
                        strK0 = c24.k0(str, '/', "");
                        if (strK0.length() != 0) {
                            String strE1 = c24.e0(str, '?', "");
                            if (strE1.length() != 0) {
                            }
                            while (r2.hasNext()) {
                                if (!xv1.a(str2, strJ0)) {
                                    strQ = cd2.q(strK0, "/", str2, strConcat);
                                    List list3 = vl1.a;
                                    ck3Var = new ck3();
                                    ck3Var.h(strQ);
                                    while (r7.hasNext()) {
                                        ck3Var.d((String) entry.getKey(), (String) entry.getValue());
                                    }
                                    ConcurrentHashMap concurrentHashMap2 = v04.a;
                                    ul3VarG = v04.c().b(ck3Var.b()).g();
                                    i = ul3VarG.U;
                                    zBooleanValue = false;
                                    if (200 <= i) {
                                        ul3VarG.close();
                                    } else {
                                        ul3VarG.close();
                                    }
                                    if (zBooleanValue) {
                                        return strQ;
                                    }
                                }
                            }
                        }
                    }
                }
                return null;
            default:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                mi3 mi3Var = an1.a;
                return an1.b(str, map);
        }
    }
}
