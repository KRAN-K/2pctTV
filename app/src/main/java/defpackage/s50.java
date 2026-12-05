package defpackage;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s50 extends v54 implements rf1 {
    public /* synthetic */ Object R;
    public final /* synthetic */ vw0 S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s50(long j, qj0 qj0Var, vw0 vw0Var) {
        super(2, qj0Var);
        this.S = vw0Var;
        this.T = j;
    }

    public static final boolean d(vw0 vw0Var, String str, String str2) {
        Object objA;
        try {
            ConcurrentHashMap concurrentHashMap = u50.a;
            int iG = u50.g(vw0Var.c, "urn:schemas-upnp-org:service:AVTransport:1", "Seek", "<u:Seek xmlns:u=\"urn:schemas-upnp-org:service:AVTransport:1\"><InstanceID>0</InstanceID><Unit>" + str2 + "</Unit><Target>" + str + "</Target></u:Seek>");
            boolean z = false;
            if (200 <= iG && iG < 300) {
                z = true;
            }
            objA = Boolean.valueOf(z);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = Boolean.FALSE;
        if (objA instanceof dm3) {
            objA = obj;
        }
        return ((Boolean) objA).booleanValue();
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        s50 s50Var = new s50(this.T, qj0Var, this.S);
        s50Var.R = obj;
        return s50Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((s50) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        o56.d(obj);
        vw0 vw0Var = this.S;
        String str = vw0Var.c;
        String str2 = vw0Var.c;
        if (str.length() == 0) {
            return Boolean.FALSE;
        }
        ConcurrentHashMap concurrentHashMap = u50.a;
        long j = this.T / ((long) 1000);
        if (j < 0) {
            j = 0;
        }
        long j2 = 3600;
        long j3 = 60;
        String str3 = String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / j2), Long.valueOf((j % j2) / j3), Long.valueOf(j % j3)}, 3));
        String str4 = (String) u50.a.get(str2);
        if (str4 != null) {
            return Boolean.valueOf(d(vw0Var, str3, str4));
        }
        for (String str5 : jc0.v("REL_TIME", "ABS_TIME")) {
            if (d(vw0Var, str3, str5)) {
                u50.a.put(str2, str5);
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }
}
