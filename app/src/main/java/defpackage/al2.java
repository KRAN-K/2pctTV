package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class al2 {
    public final h93 a;
    public final ah2 b;
    public final HashMap c;

    public al2(Context context, ah2 ah2Var) {
        h93 h93Var = new h93(11, (Object) context, false);
        this.c = new HashMap();
        this.a = h93Var;
        this.b = ah2Var;
    }

    public final synchronized nk4 a(String str) {
        if (this.c.containsKey(str)) {
            return (nk4) this.c.get(str);
        }
        CctBackendFactory cctBackendFactoryD = this.a.d(str);
        if (cctBackendFactoryD == null) {
            return null;
        }
        ah2 ah2Var = this.b;
        nk4 nk4VarCreate = cctBackendFactoryD.create(new ql((Context) ah2Var.R, (xb0) ah2Var.S, (xb0) ah2Var.T, str));
        this.c.put(str, nk4VarCreate);
        return nk4VarCreate;
    }
}
