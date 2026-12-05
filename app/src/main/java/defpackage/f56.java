package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class f56 {
    public static zz a(xz xzVar) {
        wz wzVar = new wz();
        wzVar.c = new zk3();
        zz zzVar = new zz(wzVar);
        wzVar.b = zzVar;
        wzVar.a = xzVar.getClass();
        try {
            Object objD = xzVar.D(wzVar);
            if (objD == null) {
                return zzVar;
            }
            wzVar.a = objD;
            return zzVar;
        } catch (Exception e) {
            zzVar.S.i(e);
            return zzVar;
        }
    }

    public static final Object b(d32 d32Var, rf1 rf1Var, v54 v54Var) {
        Object objB;
        r22 r22Var = r22.R;
        f32 f32VarE = d32Var.e();
        r22 r22Var2 = r22.R;
        r22 r22Var3 = f32VarE.d;
        r22 r22Var4 = r22.R;
        pu4 pu4Var = pu4.a;
        if (r22Var3 == r22Var4 || (objB = e86.b(new j3(f32VarE, rf1Var, (qj0) null), v54Var)) != tk0.R) {
            objB = pu4Var;
        }
        return objB == tk0.R ? objB : pu4Var;
    }
}
