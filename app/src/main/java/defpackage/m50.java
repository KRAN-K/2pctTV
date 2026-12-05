package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class m50 extends v54 implements rf1 {
    public final /* synthetic */ int R = 1;
    public int S;
    public final /* synthetic */ Context T;
    public long U;
    public Object V;
    public Object W;
    public Object X;
    public Object Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m50(vw0 vw0Var, Context context, String str, String str2, String str3, long j, qj0 qj0Var) {
        super(2, qj0Var);
        this.W = vw0Var;
        this.T = context;
        this.X = str;
        this.Y = str2;
        this.Z = str3;
        this.U = j;
    }

    public static final void d(Map map, Set set, df1 df1Var, String str) {
        Object objA;
        try {
            ConcurrentHashMap concurrentHashMap = u50.a;
            objA = u50.f(str);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        vw0 vw0Var = (vw0) objA;
        if (vw0Var == null) {
            return;
        }
        synchronized (map) {
            vw0 vw0Var2 = (vw0) map.get(vw0Var.f);
            if (vw0Var2 == null || (vw0Var2.c.length() == 0 && vw0Var.c.length() > 0)) {
                map.put(vw0Var.f, vw0Var);
                if (vw0Var.c.length() <= 0 || !set.add(vw0Var.f) || df1Var == null) {
                    return;
                }
                df1Var.invoke(vw0Var);
            }
        }
    }

    public static final ArrayList f(vf2 vf2Var, jf2 jf2Var) {
        vf2Var.getClass();
        List listF = vf2.f();
        xv1.e(listF, "getRoutes(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            tf2 tf2Var = (tf2) obj;
            tf2Var.getClass();
            vf2.b();
            tf2 tf2Var2 = vf2.c().r;
            if (tf2Var2 == null) {
                throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
            }
            if (tf2Var2 != tf2Var && tf2Var.h(jf2Var)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            tf2 tf2Var3 = (tf2) obj2;
            String str = tf2Var3.c;
            xv1.e(str, "getId(...)");
            String str2 = tf2Var3.d;
            xv1.e(str2, "getName(...)");
            arrayList2.add(new m90(str, str2));
        }
        return arrayList2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new m50((vw0) this.W, this.T, (String) this.X, (String) this.Y, (String) this.Z, this.U, qj0Var);
            case 1:
                m50 m50Var = new m50(this.T, (df1) this.Z, this.U, qj0Var);
                m50Var.Y = obj;
                return m50Var;
            default:
                return new m50(this.T, (j63) this.Z, qj0Var);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((m50) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:132:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:134:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:135:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:140:0x0309  */
    /* JADX WARN: Code duplicated, block: B:142:0x0311  */
    /* JADX WARN: Code duplicated, block: B:146:0x0325  */
    /* JADX WARN: Code duplicated, block: B:147:0x0328  */
    /* JADX WARN: Code duplicated, block: B:157:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0087 A[Catch: all -> 0x002f, TryCatch #2 {all -> 0x002f, blocks: (B:8:0x002b, B:26:0x009c, B:21:0x007f, B:23:0x0087, B:31:0x00bb, B:28:0x00a7, B:30:0x00b7, B:20:0x0070), top: B:154:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x009b  */
    /* JADX WARN: Code duplicated, block: B:26:0x009c A[Catch: all -> 0x002f, PHI: r3 r7 r8 r9 r10
  0x009c: PHI (r3v27 long) = (r3v26 long), (r3v28 long) binds: [B:24:0x0099, B:8:0x002b] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r7v11 java.util.HashSet) = (r7v10 java.util.HashSet), (r7v13 java.util.HashSet) binds: [B:24:0x0099, B:8:0x002b] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r8v6 n90) = (r8v5 n90), (r8v8 n90) binds: [B:24:0x0099, B:8:0x002b] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r9v7 jf2) = (r9v6 jf2), (r9v9 jf2) binds: [B:24:0x0099, B:8:0x002b] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r10v4 vf2) = (r10v3 vf2), (r10v6 vf2) binds: [B:24:0x0099, B:8:0x002b] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x002f, blocks: (B:8:0x002b, B:26:0x009c, B:21:0x007f, B:23:0x0087, B:31:0x00bb, B:28:0x00a7, B:30:0x00b7, B:20:0x0070), top: B:154:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a7 A[Catch: all -> 0x002f, TryCatch #2 {all -> 0x002f, blocks: (B:8:0x002b, B:26:0x009c, B:21:0x007f, B:23:0x0087, B:31:0x00bb, B:28:0x00a7, B:30:0x00b7, B:20:0x0070), top: B:154:0x0015 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v13, types: [android.net.wifi.WifiManager$MulticastLock] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0099 -> B:26:0x009c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 842
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m50.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m50(Context context, df1 df1Var, long j, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = context;
        this.Z = df1Var;
        this.U = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m50(Context context, j63 j63Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = context;
        this.Z = j63Var;
    }
}
