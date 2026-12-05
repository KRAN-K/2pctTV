package defpackage;

import org.clipbox.player.ui.DetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mu0 extends u02 implements bf1 {
    public final /* synthetic */ DetailActivity R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu0(DetailActivity detailActivity, int i, int i2, int i3) {
        super(0);
        this.R = detailActivity;
        this.S = i;
        this.T = i2;
        this.U = i3;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        DetailActivity.E(this.R, this.S, this.T, this.U);
        return pu4.a;
    }
}
