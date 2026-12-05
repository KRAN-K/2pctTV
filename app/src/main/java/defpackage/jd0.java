package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jd0 extends u02 implements rf1 {
    public static final jd0 S;
    public static final jd0 T;
    public static final jd0 U;
    public static final jd0 V;
    public static final jd0 W;
    public static final jd0 X;
    public static final jd0 Y;
    public static final jd0 Z;
    public static final jd0 a0;
    public final /* synthetic */ int R;

    static {
        int i = 2;
        S = new jd0(i, 0);
        T = new jd0(i, 1);
        U = new jd0(i, 2);
        V = new jd0(i, 3);
        W = new jd0(i, 4);
        X = new jd0(i, 5);
        Y = new jd0(i, 6);
        Z = new jd0(i, 7);
        a0 = new jd0(i, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jd0(int i, int i2) {
        super(i);
        this.R = i2;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        kd0 kd0Var;
        int i = this.R;
        pu4 pu4Var = pu4.a;
        switch (i) {
            case 0:
                String str = (String) obj;
                ik0 ik0Var = (ik0) obj2;
                xv1.f(str, "acc");
                xv1.f(ik0Var, "element");
                if (str.length() == 0) {
                    return ik0Var.toString();
                }
                return str + ", " + ik0Var;
            case 1:
                kk0 kk0Var = (kk0) obj;
                ik0 ik0Var2 = (ik0) obj2;
                xv1.f(kk0Var, "acc");
                xv1.f(ik0Var2, "element");
                kk0 kk0VarR = kk0Var.r(ik0Var2.getKey());
                h21 h21Var = h21.R;
                if (kk0VarR == h21Var) {
                    return ik0Var2;
                }
                oi1 oi1Var = oi1.W;
                tj0 tj0Var = (tj0) kk0VarR.K(oi1Var);
                if (tj0Var == null) {
                    kd0Var = new kd0(ik0Var2, kk0VarR);
                } else {
                    kk0 kk0VarR2 = kk0VarR.r(oi1Var);
                    if (kk0VarR2 == h21Var) {
                        return new kd0(tj0Var, ik0Var2);
                    }
                    kd0Var = new kd0(tj0Var, new kd0(ik0Var2, kk0VarR2));
                }
                return kd0Var;
            case 2:
                return ((kk0) obj).J((ik0) obj2);
            case 3:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 4:
                Context context = (Context) obj;
                List list = (List) obj2;
                xv1.f(context, "c");
                xv1.f(list, "l");
                oo2 oo2Var = oo2.a;
                oo2.h(context, list);
                return pu4Var;
            case 5:
                Context context2 = (Context) obj;
                List list2 = (List) obj2;
                xv1.f(context2, "c");
                xv1.f(list2, "l");
                f91 f91Var = f91.a;
                f91.e(context2, list2);
                return pu4Var;
            case 6:
                ik0 ik0Var3 = (ik0) obj2;
                if (!(ik0Var3 instanceof wa4)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? ik0Var3 : Integer.valueOf(iIntValue + 1);
            case 7:
                wa4 wa4Var = (wa4) obj;
                ik0 ik0Var4 = (ik0) obj2;
                if (wa4Var != null) {
                    return wa4Var;
                }
                if (ik0Var4 instanceof wa4) {
                    return (wa4) ik0Var4;
                }
                return null;
            case 8:
                return (za4) obj;
            default:
                return ((kk0) obj).J((ik0) obj2);
        }
    }
}
