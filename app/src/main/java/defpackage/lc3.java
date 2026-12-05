package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.ui.ProfilesActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lc3 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ ProfilesActivity S;
    public final /* synthetic */ xb3 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lc3(ProfilesActivity profilesActivity, xb3 xb3Var, int i) {
        super(0);
        this.R = i;
        this.S = profilesActivity;
        this.T = xb3Var;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = 0;
        int i2 = 1;
        switch (this.R) {
            case 0:
                ProfilesActivity profilesActivity = this.S;
                xb3 xb3Var = this.T;
                if (!profilesActivity.u0) {
                    profilesActivity.u0 = true;
                    View viewFindViewById = profilesActivity.findViewById(R.id.profilesSwitching);
                    List list = tb3.a;
                    View viewFindViewById2 = profilesActivity.findViewById(R.id.profilesSwitchingAvatar);
                    xv1.e(viewFindViewById2, "findViewById(...)");
                    tb3.k((ImageView) viewFindViewById2, xb3Var);
                    ((TextView) profilesActivity.findViewById(R.id.profilesSwitchingText)).setText(profilesActivity.getString(R.string.profile_switching, xb3Var.b));
                    viewFindViewById.setAlpha(0.0f);
                    viewFindViewById.setVisibility(0);
                    viewFindViewById.animate().alpha(1.0f).setDuration(180L).start();
                    View viewFindViewById3 = profilesActivity.findViewById(R.id.profilesSwitchingAvatar);
                    viewFindViewById3.setScaleX(0.8f);
                    viewFindViewById3.setScaleY(0.8f);
                    viewFindViewById3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).start();
                    l46.c(pi5.a(profilesActivity), null, new s81(profilesActivity, xb3Var, (qj0) null, 3), 3);
                }
                break;
            case 1:
                ProfilesActivity profilesActivity2 = this.S;
                List list2 = tb3.a;
                profilesActivity2.startActivity(tb3.e(profilesActivity2, Integer.valueOf(this.T.a)));
                break;
            default:
                ProfilesActivity profilesActivity3 = this.S;
                if (profilesActivity3.s0) {
                    v01.o(profilesActivity3, null, new lc3(profilesActivity3, this.T, i2), 2);
                } else {
                    xb3 xb3Var2 = this.T;
                    if (!profilesActivity3.u0) {
                        int i3 = xb3Var2.a;
                        ic3 ic3Var = ic3.a;
                        if (i3 == ic3.c(profilesActivity3)) {
                            kc3 kc3Var = new kc3(profilesActivity3, 2);
                            if ((profilesActivity3.t0 || !ic3.c) && ic3.j(profilesActivity3, xb3Var2)) {
                                v01.i(new a7(kc3Var, 11), xb3Var2, profilesActivity3);
                            } else {
                                kc3Var.invoke();
                            }
                        } else {
                            v01.i(new lc3(profilesActivity3, xb3Var2, i), xb3Var2, profilesActivity3);
                        }
                    }
                }
                break;
        }
        return pu4.a;
    }
}
