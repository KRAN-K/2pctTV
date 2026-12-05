package defpackage;

import org.clipbox.player.R;
import org.clipbox.player.tv.TvProfileEditActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ar4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvProfileEditActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ar4(TvProfileEditActivity tvProfileEditActivity, int i) {
        super(0);
        this.R = i;
        this.S = tvProfileEditActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        TvProfileEditActivity tvProfileEditActivity = this.S;
        switch (i) {
            case 0:
                tvProfileEditActivity.finish();
                break;
            case 1:
                tvProfileEditActivity.u0 = true;
                break;
            case 2:
                tvProfileEditActivity.findViewById(R.id.tvProfileEditSave).requestFocus();
                break;
            default:
                int i2 = TvProfileEditActivity.F0;
                tvProfileEditActivity.x();
                break;
        }
        return pu4Var;
    }
}
