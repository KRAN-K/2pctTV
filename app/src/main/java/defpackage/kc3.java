package defpackage;

import java.util.List;
import org.clipbox.player.ui.ProfilesActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kc3 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ ProfilesActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kc3(ProfilesActivity profilesActivity, int i) {
        super(0);
        this.R = i;
        this.S = profilesActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                ProfilesActivity profilesActivity = this.S;
                profilesActivity.s0 = true;
                profilesActivity.x();
                break;
            case 1:
                ProfilesActivity profilesActivity2 = this.S;
                profilesActivity2.s0 = true;
                profilesActivity2.x();
                break;
            case 2:
                ic3 ic3Var = ic3.a;
                ic3.c = true;
                ProfilesActivity profilesActivity3 = this.S;
                if (profilesActivity3.t0) {
                    profilesActivity3.w();
                } else {
                    profilesActivity3.finish();
                }
                break;
            case 3:
                ProfilesActivity profilesActivity4 = this.S;
                List list = tb3.a;
                profilesActivity4.startActivity(tb3.e(profilesActivity4, null));
                break;
            default:
                ProfilesActivity profilesActivity5 = this.S;
                v01.o(profilesActivity5, null, new kc3(profilesActivity5, 3), 2);
                break;
        }
        return pu4.a;
    }
}
