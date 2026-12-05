package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class a26 {
    public static String a(m5 m5Var) {
        if (m5Var instanceof l5) {
            return "image/*";
        }
        if (m5Var instanceof k5) {
            return null;
        }
        throw new ke0();
    }

    public static final int b(es3 es3Var, es3[] es3VarArr) {
        xv1.f(es3VarArr, "typeParams");
        int iHashCode = (es3Var.a().hashCode() * 31) + Arrays.hashCode(es3VarArr);
        int iE = es3Var.e();
        int i = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(iE > 0)) {
                break;
            }
            int i2 = iE - 1;
            int i3 = i * 31;
            String strA = es3Var.h(es3Var.e() - iE).a();
            if (strA != null) {
                iHashCode2 = strA.hashCode();
            }
            i = i3 + iHashCode2;
            iE = i2;
        }
        int iE2 = es3Var.e();
        int iHashCode3 = 1;
        while (true) {
            if (!(iE2 > 0)) {
                return (((iHashCode * 31) + i) * 31) + iHashCode3;
            }
            int i4 = iE2 - 1;
            int i5 = iHashCode3 * 31;
            p66 kind = es3Var.h(es3Var.e() - iE2).getKind();
            iHashCode3 = i5 + (kind != null ? kind.hashCode() : 0);
            iE2 = i4;
        }
    }
}
