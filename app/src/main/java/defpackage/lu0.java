package defpackage;

import java.util.List;
import org.clipbox.player.ui.DetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lu0 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ DetailActivity S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ List W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lu0(DetailActivity detailActivity, int i, int i2, int i3, List list, int i4) {
        super(1);
        this.R = i4;
        this.S = detailActivity;
        this.T = i;
        this.U = i2;
        this.V = i3;
        this.W = list;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        List list = this.W;
        int i2 = this.V;
        int i3 = this.U;
        int i4 = this.T;
        DetailActivity detailActivity = this.S;
        switch (i) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                j93 j93Var = j93.a;
                j93.X(detailActivity, i4, i3, i2, zBooleanValue);
                int i5 = DetailActivity.P0;
                detailActivity.C(list, i4, i3);
                break;
            default:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                j93 j93Var2 = j93.a;
                j93.X(detailActivity, i4, i3, i2, zBooleanValue2);
                int i6 = DetailActivity.P0;
                detailActivity.C(list, i4, i3);
                break;
        }
        return pu4Var;
    }
}
