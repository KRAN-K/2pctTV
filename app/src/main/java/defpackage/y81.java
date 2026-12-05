package defpackage;

import java.util.Map;
import java.util.Set;
import org.clipbox.player.scraper.StreamSource;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class y81 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ StreamSource S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y81(int i, qj0 qj0Var, StreamSource streamSource) {
        super(2, qj0Var);
        this.R = i;
        this.S = streamSource;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new y81(0, qj0Var, this.S);
            case 1:
                return new y81(1, qj0Var, this.S);
            default:
                return new y81(2, qj0Var, this.S);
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
        return ((y81) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        StreamSource streamSource = this.S;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                Set set = q21.a;
                String url = streamSource.getUrl();
                Map<String, String> headers = streamSource.getHeaders();
                xv1.f(url, "url");
                xv1.f(headers, "headers");
                p21 p21VarA = q21.a();
                if (p21VarA != null) {
                    return p21VarA.d(url, headers, false);
                }
                return null;
            case 1:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                Set set2 = q21.a;
                String url2 = streamSource.getUrl();
                Map<String, String> headers2 = streamSource.getHeaders();
                xv1.f(url2, "url");
                xv1.f(headers2, "headers");
                p21 p21VarA2 = q21.a();
                if (p21VarA2 != null) {
                    return p21VarA2.d(url2, headers2, true);
                }
                return null;
            default:
                tk0 tk0Var3 = tk0.R;
                o56.d(obj);
                Set set3 = q21.a;
                String url3 = streamSource.getUrl();
                Map<String, String> headers3 = streamSource.getHeaders();
                xv1.f(url3, "url");
                xv1.f(headers3, "headers");
                p21 p21VarA3 = q21.a();
                Integer numE = p21VarA3 != null ? p21VarA3.e(url3, headers3) : null;
                return new Integer(numE != null ? numE.intValue() : 0);
        }
    }
}
