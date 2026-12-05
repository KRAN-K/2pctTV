package defpackage;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ej1 implements xj0 {
    public static final tj2 T;
    public final jj R;
    public final ys4 S;

    static {
        Pattern pattern = tj2.d;
        T = ok5.a("application/json; charset=UTF-8");
    }

    public ej1(jj jjVar, ys4 ys4Var) {
        this.R = jjVar;
        this.S = ys4Var;
    }

    @Override // defpackage.xj0
    public final Object convert(Object obj) throws IOException {
        hx hxVar = new hx();
        tz1 tz1Var = new tz1(new OutputStreamWriter(new gx(hxVar), StandardCharsets.UTF_8));
        tz1Var.W = this.R.b;
        tz1Var.V = false;
        tz1Var.Y = false;
        this.S.write(tz1Var, obj);
        tz1Var.close();
        uy uyVarG = hxVar.g(hxVar.S);
        xv1.f(uyVarG, "content");
        return new fk3(T, uyVarG);
    }
}
