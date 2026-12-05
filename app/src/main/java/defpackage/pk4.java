package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pk4 {
    public final wm a;
    public final String b;
    public final n31 c;
    public final vj4 d;
    public final qk4 e;

    public pk4(wm wmVar, String str, n31 n31Var, vj4 vj4Var, qk4 qk4Var) {
        this.a = wmVar;
        this.b = str;
        this.c = n31Var;
        this.d = vj4Var;
        this.e = qk4Var;
    }

    public final void a(f51 f51Var) {
        ca4 ca4Var = new ca4(12);
        if (f51Var == null) {
            throw new NullPointerException("Null event");
        }
        qk4 qk4Var = this.e;
        ip3 ip3Var = qk4Var.c;
        ul ulVar = (ul) f51Var;
        ra3 ra3Var = ulVar.c;
        l65 l65VarA = wm.a();
        wm wmVar = this.a;
        l65VarA.H(wmVar.a);
        l65VarA.U = ra3Var;
        l65VarA.T = wmVar.b;
        wm wmVarD = l65VarA.d();
        jl2 jl2Var = new jl2();
        jl2Var.f = new HashMap();
        jl2Var.d = Long.valueOf(qk4Var.a.e());
        jl2Var.e = Long.valueOf(qk4Var.b.e());
        jl2Var.a = this.b;
        jl2Var.c = new f31(this.c, (byte[]) this.d.apply(ulVar.b));
        jl2Var.b = ulVar.a;
        zr0 zr0Var = (zr0) ip3Var;
        zr0Var.b.execute(new q7(zr0Var, wmVarD, ca4Var, jl2Var.e()));
    }
}
