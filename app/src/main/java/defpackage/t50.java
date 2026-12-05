package defpackage;

import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class t50 extends v54 implements rf1 {
    public final /* synthetic */ int R = 0;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ vw0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t50(int i, qj0 qj0Var, vw0 vw0Var) {
        super(2, qj0Var);
        this.U = vw0Var;
        this.S = i;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                t50 t50Var = new t50(this.S, qj0Var, this.U);
                t50Var.T = obj;
                return t50Var;
            default:
                t50 t50Var2 = new t50(this.U, qj0Var);
                t50Var2.T = obj;
                return t50Var2;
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
        return ((t50) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        int i = this.R;
        vw0 vw0Var = this.U;
        boolean z = true;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                if (vw0Var.h.length() == 0) {
                    return Boolean.FALSE;
                }
                int iD = q46.d(this.S, 0, 100);
                try {
                    ConcurrentHashMap concurrentHashMap = u50.a;
                    int iG = u50.g(vw0Var.h, "urn:schemas-upnp-org:service:RenderingControl:1", "SetVolume", "<u:SetVolume xmlns:u=\"urn:schemas-upnp-org:service:RenderingControl:1\"><InstanceID>0</InstanceID><Channel>Master</Channel><DesiredVolume>" + iD + "</DesiredVolume></u:SetVolume>");
                    if (200 > iG || iG >= 300) {
                        z = false;
                    }
                    objA = Boolean.valueOf(z);
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                return objA instanceof dm3 ? Boolean.FALSE : objA;
            default:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                try {
                    if (i2 == 0) {
                        o56.d(obj);
                        ConcurrentHashMap concurrentHashMap2 = u50.a;
                        this.S = 1;
                        obj = l46.g(jw0.b, new q50(5, null, vw0Var), this);
                        if (obj == tk0Var2) {
                            return tk0Var2;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    ((Boolean) obj).getClass();
                    break;
                } catch (Throwable th2) {
                    try {
                        o56.a(th2);
                    } catch (Throwable th3) {
                        Log.e("PlayerActivity", "coroutine crashed", th3);
                    }
                    break;
                }
                return pu4.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t50(vw0 vw0Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = vw0Var;
    }
}
