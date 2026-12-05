package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class n95 extends ei1 implements q94 {
    public static final mc a = new mc("ClientTelemetry.API", new c85(2), new ic());
    public static final mc b = new mc("ModuleInstall.API", new c85(3), new ic());
    public static final mc c = new mc("SignalSdk.API", new c85(6), new ic());
    public static final mc d = new mc("CastApi.API", new c85(7), new ic());

    public g94 b(iv2... iv2VarArr) {
        k26.a("Please provide at least one OptionalModuleApi.", iv2VarArr.length > 0);
        for (iv2 iv2Var : iv2VarArr) {
            k26.i(iv2Var, "Requested API must not be null.");
        }
        rc rcVarD = rc.d(Arrays.asList(iv2VarArr), false);
        if (rcVarD.R.isEmpty()) {
            return q86.e(new km2(0, true));
        }
        cv cvVarA = h94.a();
        cvVarA.e = new g91[]{p06.a};
        cvVarA.b = 27301;
        cvVarA.c = false;
        cvVarA.d = new j85(this, rcVarD);
        return doRead(cvVarA.a());
    }

    public g94 c(p94 p94Var) {
        cv cvVarA = h94.a();
        cvVarA.e = new g91[]{o06.a};
        cvVarA.c = false;
        cvVarA.d = new yb4(p94Var, 6);
        return doBestEffortWrite(cvVarA.a());
    }

    public g94 d(String[] strArr) {
        cv cvVarA = h94.a();
        cvVarA.d = new l25(this, strArr);
        cvVarA.e = new g91[]{u06.b};
        cvVarA.c = false;
        cvVarA.b = 8425;
        return doRead(cvVarA.a());
    }
}
