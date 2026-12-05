package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class q73 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ r73 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q73(r73 r73Var, int i) {
        super(0);
        this.R = i;
        this.S = r73Var;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, x12] */
    @Override // defpackage.bf1
    public final Object invoke() {
        e02[] e02VarArrChildSerializers;
        ArrayList arrayList;
        e02[] e02VarArrTypeParametersSerializers;
        switch (this.R) {
            case 0:
                r73 r73Var = this.S;
                return Integer.valueOf(a26.b(r73Var, (es3[]) r73Var.j.getValue()));
            case 1:
                wg1 wg1Var = this.S.b;
                return (wg1Var == null || (e02VarArrChildSerializers = wg1Var.childSerializers()) == null) ? q82.a : e02VarArrChildSerializers;
            default:
                wg1 wg1Var2 = this.S.b;
                if (wg1Var2 == null || (e02VarArrTypeParametersSerializers = wg1Var2.typeParametersSerializers()) == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(e02VarArrTypeParametersSerializers.length);
                    for (e02 e02Var : e02VarArrTypeParametersSerializers) {
                        arrayList.add(e02Var.getDescriptor());
                    }
                }
                return mj5.b(arrayList);
        }
    }
}
