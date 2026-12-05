package defpackage;

import org.clipbox.player.tv.TvMyListActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fo4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ lo4 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fo4(lo4 lo4Var, int i) {
        super(0);
        this.R = i;
        this.S = lo4Var;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                this.S.m0();
                return pu4.a;
            case 1:
                return Boolean.valueOf(this.S.H());
            case 2:
                this.S.w0();
                return pu4.a;
            case 3:
                this.S.w0();
                return pu4.a;
            default:
                lo4 lo4Var = this.S;
                lo4Var.getClass();
                if (lo4Var instanceof TvMyListActivity) {
                    lo4Var.h1 = Integer.valueOf(lo4Var.T());
                    lo4Var.w0();
                }
                return pu4.a;
        }
    }
}
