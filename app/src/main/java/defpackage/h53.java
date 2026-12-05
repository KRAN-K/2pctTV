package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class h53 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ ArrayList S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h53(int i, ArrayList arrayList) {
        super(1);
        this.R = i;
        this.S = arrayList;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                ((bf1) this.S.get(((Number) obj).intValue())).invoke();
                return pu4.a;
            default:
                return c24.p0(k24.r((String) this.S.get(((Number) obj).intValue()), '\n', ' ')).toString();
        }
    }
}
