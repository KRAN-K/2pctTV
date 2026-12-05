package defpackage;

import java.math.BigDecimal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class xe4 {
    public static final te4 R;
    public static final ue4 S;
    public static final /* synthetic */ xe4[] T;

    static {
        te4 te4Var = new te4();
        R = te4Var;
        ue4 ue4Var = new ue4();
        S = ue4Var;
        T = new xe4[]{te4Var, ue4Var, new xe4() { // from class: ve4
            @Override // defpackage.xe4
            public final Number a(jz1 jz1Var) throws u72 {
                String strZ = jz1Var.Z();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(strZ));
                    } catch (NumberFormatException unused) {
                        Double dValueOf = Double.valueOf(strZ);
                        if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                            if (!jz1Var.S) {
                                throw new u72("JSON forbids NaN and infinities: " + dValueOf + "; at path " + jz1Var.E());
                            }
                        }
                        return dValueOf;
                    }
                } catch (NumberFormatException e) {
                    StringBuilder sbS = t00.s("Cannot parse ", strZ, "; at path ");
                    sbS.append(jz1Var.E());
                    throw new ez1(sbS.toString(), e);
                }
            }
        }, new xe4() { // from class: we4
            @Override // defpackage.xe4
            public final Number a(jz1 jz1Var) {
                String strZ = jz1Var.Z();
                try {
                    return new BigDecimal(strZ);
                } catch (NumberFormatException e) {
                    StringBuilder sbS = t00.s("Cannot parse ", strZ, "; at path ");
                    sbS.append(jz1Var.E());
                    throw new ez1(sbS.toString(), e);
                }
            }
        }};
    }

    public static xe4 valueOf(String str) {
        return (xe4) Enum.valueOf(xe4.class, str);
    }

    public static xe4[] values() {
        return (xe4[]) T.clone();
    }

    public abstract Number a(jz1 jz1Var);
}
