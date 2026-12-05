package defpackage;

import java.io.Serializable;
import java.util.List;
import org.clipbox.player.ui.DetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ou0 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ ye0 T;
    public final /* synthetic */ Serializable U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ou0(ye0 ye0Var, int i, Serializable serializable, int i2) {
        super(0);
        this.R = i2;
        this.T = ye0Var;
        this.S = i;
        this.U = serializable;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        Serializable serializable = this.U;
        int i2 = this.S;
        ye0 ye0Var = this.T;
        switch (i) {
            case 0:
                int i3 = DetailActivity.P0;
                ((DetailActivity) ye0Var).L(i2, (String) serializable);
                break;
            default:
                List list = ix2.a;
                ix2.l(ye0Var, i2);
                oi1.a(ye0Var, (ls4) serializable);
                break;
        }
        return pu4Var;
    }
}
