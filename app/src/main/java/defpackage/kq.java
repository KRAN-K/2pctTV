package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kq extends v54 implements rf1 {
    public final /* synthetic */ int R = 0;
    public final /* synthetic */ boolean S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq(vw0 vw0Var, boolean z, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = vw0Var;
        this.S = z;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new kq((b35) this.T, this.S, (String) this.U, qj0Var);
            default:
                kq kqVar = new kq((vw0) this.U, this.S, qj0Var);
                kqVar.T = obj;
                return kqVar;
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
        return ((kq) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        int i = this.R;
        boolean z = this.S;
        Object obj2 = this.U;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                tw1 tw1Var = new tw1();
                b35 b35Var = (b35) this.T;
                tw1Var.y(Integer.valueOf(b35Var.a), TranslateLanguage.INDONESIAN);
                tw1Var.y(b35Var.b, "type");
                tw1Var.z("removed", z);
                if (!z) {
                    tw1Var.y(b35Var.c, "title");
                    String str = b35Var.d;
                    if (str == null) {
                        str = "";
                    }
                    tw1Var.y(str, "posterPath");
                    tw1Var.y(b35Var.f, TMDb3.Params.Key.YEAR);
                    tw1Var.y(Long.valueOf(b35Var.g / ((long) 1000)), "watchedAt");
                }
                cr crVar = cr.a;
                return new em3(cr.g("/api/sync/history/item", (String) obj2, tw1Var, fq.U));
            default:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                vw0 vw0Var = (vw0) obj2;
                if (vw0Var.h.length() == 0) {
                    return Boolean.FALSE;
                }
                try {
                    ConcurrentHashMap concurrentHashMap = u50.a;
                    int iG = u50.g(vw0Var.h, "urn:schemas-upnp-org:service:RenderingControl:1", "SetMute", "<u:SetMute xmlns:u=\"urn:schemas-upnp-org:service:RenderingControl:1\"><InstanceID>0</InstanceID><Channel>Master</Channel><DesiredMute>" + (z ? 1 : 0) + "</DesiredMute></u:SetMute>");
                    boolean z2 = false;
                    if (200 <= iG && iG < 300) {
                        z2 = true;
                    }
                    objA = Boolean.valueOf(z2);
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                return objA instanceof dm3 ? Boolean.FALSE : objA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq(b35 b35Var, boolean z, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = b35Var;
        this.S = z;
        this.U = str;
    }
}
