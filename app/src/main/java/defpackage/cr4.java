package defpackage;

import org.clipbox.player.tv.TvProfilesActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cr4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvProfilesActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cr4(TvProfilesActivity tvProfilesActivity, int i) {
        super(0);
        this.R = i;
        this.S = tvProfilesActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                TvProfilesActivity tvProfilesActivity = this.S;
                tvProfilesActivity.s0 = true;
                tvProfilesActivity.y(tvProfilesActivity.w());
                break;
            case 1:
                TvProfilesActivity tvProfilesActivity2 = this.S;
                tvProfilesActivity2.s0 = true;
                tvProfilesActivity2.y(tvProfilesActivity2.w());
                break;
            default:
                ic3 ic3Var = ic3.a;
                ic3.c = true;
                TvProfilesActivity tvProfilesActivity3 = this.S;
                if (tvProfilesActivity3.t0) {
                    tvProfilesActivity3.x();
                } else {
                    tvProfilesActivity3.finish();
                }
                break;
        }
        return pu4.a;
    }
}
