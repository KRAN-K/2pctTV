package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class q50 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ vw0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q50(int i, qj0 qj0Var, vw0 vw0Var) {
        super(2, qj0Var);
        this.R = i;
        this.T = vw0Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                q50 q50Var = new q50(0, qj0Var, this.T);
                q50Var.S = obj;
                return q50Var;
            case 1:
                q50 q50Var2 = new q50(1, qj0Var, this.T);
                q50Var2.S = obj;
                return q50Var2;
            case 2:
                q50 q50Var3 = new q50(2, qj0Var, this.T);
                q50Var3.S = obj;
                return q50Var3;
            case 3:
                q50 q50Var4 = new q50(3, qj0Var, this.T);
                q50Var4.S = obj;
                return q50Var4;
            case 4:
                q50 q50Var5 = new q50(4, qj0Var, this.T);
                q50Var5.S = obj;
                return q50Var5;
            default:
                q50 q50Var6 = new q50(5, qj0Var, this.T);
                q50Var6.S = obj;
                return q50Var6;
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
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((q50) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objA2;
        Object objA3;
        Object objA4;
        Object objA5;
        Object objA6;
        int i = this.R;
        boolean z = false;
        boolean zBooleanValue = true;
        vw0 vw0Var = this.T;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                if (vw0Var.c.length() == 0) {
                    return null;
                }
                try {
                    ConcurrentHashMap concurrentHashMap = u50.a;
                    objA = u50.h(vw0Var.c, "urn:schemas-upnp-org:service:AVTransport:1", "GetPositionInfo", "<u:GetPositionInfo xmlns:u=\"urn:schemas-upnp-org:service:AVTransport:1\"><InstanceID>0</InstanceID></u:GetPositionInfo>");
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                String str = (String) objA;
                if (str == null) {
                    return null;
                }
                ConcurrentHashMap concurrentHashMap2 = u50.a;
                long jB = u50.b(u50.j(str, "RelTime"));
                long jB2 = u50.b(u50.j(str, "TrackDuration"));
                if (jB < 0) {
                    return null;
                }
                Long l = new Long(jB);
                if (jB2 < 0) {
                    jB2 = 0;
                }
                return new qw2(l, new Long(jB2));
            case 1:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                if (vw0Var.c.length() == 0) {
                    return null;
                }
                try {
                    ConcurrentHashMap concurrentHashMap3 = u50.a;
                    objA2 = u50.h(vw0Var.c, "urn:schemas-upnp-org:service:AVTransport:1", "GetTransportInfo", "<u:GetTransportInfo xmlns:u=\"urn:schemas-upnp-org:service:AVTransport:1\"><InstanceID>0</InstanceID></u:GetTransportInfo>");
                    break;
                } catch (Throwable th2) {
                    objA2 = o56.a(th2);
                }
                if (objA2 instanceof dm3) {
                    objA2 = null;
                }
                String str2 = (String) objA2;
                if (str2 == null) {
                    return null;
                }
                ConcurrentHashMap concurrentHashMap4 = u50.a;
                return u50.j(str2, "CurrentTransportState");
            case 2:
                tk0 tk0Var3 = tk0.R;
                o56.d(obj);
                if (vw0Var.h.length() == 0) {
                    return null;
                }
                try {
                    ConcurrentHashMap concurrentHashMap5 = u50.a;
                    objA3 = u50.h(vw0Var.h, "urn:schemas-upnp-org:service:RenderingControl:1", "GetVolume", "<u:GetVolume xmlns:u=\"urn:schemas-upnp-org:service:RenderingControl:1\"><InstanceID>0</InstanceID><Channel>Master</Channel></u:GetVolume>");
                    break;
                } catch (Throwable th3) {
                    objA3 = o56.a(th3);
                }
                if (objA3 instanceof dm3) {
                    objA3 = null;
                }
                String str3 = (String) objA3;
                if (str3 == null) {
                    return null;
                }
                ConcurrentHashMap concurrentHashMap6 = u50.a;
                String strJ = u50.j(str3, "CurrentVolume");
                if (strJ != null) {
                    return j24.k(strJ);
                }
                return null;
            case 3:
                tk0 tk0Var4 = tk0.R;
                o56.d(obj);
                if (vw0Var.c.length() == 0) {
                    return Boolean.FALSE;
                }
                try {
                    ConcurrentHashMap concurrentHashMap7 = u50.a;
                    int iG = u50.g(vw0Var.c, "urn:schemas-upnp-org:service:AVTransport:1", "Pause", "<u:Pause xmlns:u=\"urn:schemas-upnp-org:service:AVTransport:1\"><InstanceID>0</InstanceID></u:Pause>");
                    if (200 <= iG && iG < 300) {
                        z = true;
                    }
                    objA4 = Boolean.valueOf(z);
                    break;
                } catch (Throwable th4) {
                    objA4 = o56.a(th4);
                }
                return objA4 instanceof dm3 ? Boolean.FALSE : objA4;
            case 4:
                tk0 tk0Var5 = tk0.R;
                o56.d(obj);
                if (vw0Var.c.length() == 0) {
                    return Boolean.FALSE;
                }
                try {
                    ConcurrentHashMap concurrentHashMap8 = u50.a;
                    int iG2 = u50.g(vw0Var.c, "urn:schemas-upnp-org:service:AVTransport:1", "Play", "<u:Play xmlns:u=\"urn:schemas-upnp-org:service:AVTransport:1\"><InstanceID>0</InstanceID><Speed>1</Speed></u:Play>");
                    if (200 <= iG2 && iG2 < 300) {
                        z = true;
                    }
                    objA5 = Boolean.valueOf(z);
                    break;
                } catch (Throwable th5) {
                    objA5 = o56.a(th5);
                }
                return objA5 instanceof dm3 ? Boolean.FALSE : objA5;
            default:
                tk0 tk0Var6 = tk0.R;
                o56.d(obj);
                if (vw0Var.c.length() > 0) {
                    try {
                        ConcurrentHashMap concurrentHashMap9 = u50.a;
                        String str4 = vw0Var.c;
                        String str5 = vw0Var.g;
                        u50.g(str4, str5, "Stop", "<u:Stop xmlns:u=\"" + str5 + "\"><InstanceID>0</InstanceID></u:Stop>");
                        objA6 = Boolean.TRUE;
                    } catch (Throwable th6) {
                        objA6 = o56.a(th6);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (objA6 instanceof dm3) {
                        objA6 = obj2;
                    }
                    zBooleanValue = ((Boolean) objA6).booleanValue();
                    break;
                }
                return Boolean.valueOf(zBooleanValue);
        }
    }
}
