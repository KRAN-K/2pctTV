package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ni {
    public static volatile String b;
    public static volatile long c;
    public static volatile Context d;
    public static volatile boolean e;
    public static volatile long h;
    public static volatile long i;
    public static volatile boolean j;
    public static volatile long k;
    public static volatile boolean l;
    public static volatile bt0 n;
    public static final ni a = new ni();
    public static final jo2 f = new jo2();
    public static final nj0 g = e86.a(y76.c(new l44(), jw0.b));
    public static final Object m = new Object();

    public static void a() {
        if (d == null) {
            l = true;
            j = true;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - k < 300000) {
            return;
        }
        k = jCurrentTimeMillis;
        j = true;
        l46.c(g, null, new hi(2, 0, null), 3);
    }

    public static Object b(boolean z, v54 v54Var) throws Throwable {
        bt0 bt0VarA;
        synchronized (m) {
            try {
                bt0VarA = n;
                if (bt0VarA == null) {
                    bt0VarA = l46.a(g, null, new ii(z, null), 3);
                    n = bt0VarA;
                } else {
                    if (!bt0VarA.a()) {
                        bt0VarA = null;
                    }
                    if (bt0VarA == null) {
                        bt0VarA = l46.a(g, null, new ii(z, null), 3);
                        n = bt0VarA;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objT = bt0VarA.t(v54Var);
        return objT == tk0.R ? objT : pu4.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object c(boolean z, boolean z2, sj0 sj0Var) {
        ji jiVar;
        pu4 pu4Var = pu4.a;
        if (sj0Var instanceof ji) {
            jiVar = (ji) sj0Var;
            int i2 = jiVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jiVar.T = i2 - Integer.MIN_VALUE;
            } else {
                jiVar = new ji(this, sj0Var);
            }
        } else {
            jiVar = new ji(this, sj0Var);
        }
        Object objG = jiVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = jiVar.T;
        if (i3 == 0) {
            o56.d(objG);
            if ((z2 || c - System.currentTimeMillis() < 7200000 || b == null) && (z || b != null || System.currentTimeMillis() - h >= 600000)) {
                zq0 zq0Var = jw0.b;
                ki kiVar = new ki(2, 0, null);
                jiVar.T = 1;
                objG = l46.g(zq0Var, kiVar, jiVar);
                if (objG == tk0Var) {
                    return tk0Var;
                }
            }
            return pu4Var;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        o56.d(objG);
        tn tnVar = (tn) objG;
        if (tnVar instanceof qn) {
            h = 0L;
            qn qnVar = (qn) tnVar;
            b = qnVar.a;
            c = ((qnVar.b * 1000) + System.currentTimeMillis()) - 60000;
            Context context = d;
            if (context != null) {
                try {
                    context.getSharedPreferences("clipbox_attest", 0).edit().putInt("v", 1632).putString("t", b).putLong("e", c).apply();
                } catch (Throwable th) {
                    o56.a(th);
                }
            }
        } else if (tnVar instanceof rn) {
            h = System.currentTimeMillis();
            return pu4Var;
        }
        return pu4Var;
    }

    public final String d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        qj0 qj0Var = null;
        if (c - jCurrentTimeMillis < 7200000 && !e) {
            e = true;
            l46.c(g, null, new li(2, 0, qj0Var), 3);
        }
        String str = b;
        if (str == null || jCurrentTimeMillis >= c) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        if (System.currentTimeMillis() - h < 600000) {
            return null;
        }
        try {
        } catch (Throwable th) {
            o56.a(th);
        }
        String str2 = b;
        if (str2 == null || System.currentTimeMillis() >= c) {
            return null;
        }
        return str2;
    }
}
