package defpackage;

import org.clipbox.player.ui.ProfileEditActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kb3 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ ProfileEditActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kb3(ProfileEditActivity profileEditActivity, int i) {
        super(0);
        this.R = i;
        this.S = profileEditActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        ProfileEditActivity profileEditActivity = this.S;
        switch (i) {
            case 0:
                profileEditActivity.finish();
                break;
            case 1:
                profileEditActivity.v0 = true;
                break;
            case 2:
                int i2 = ProfileEditActivity.G0;
                profileEditActivity.x();
                break;
            default:
                profileEditActivity.finish();
                break;
        }
        return pu4Var;
    }
}
