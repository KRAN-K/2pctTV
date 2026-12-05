package defpackage;

import android.app.ActivityManager;
import android.content.DialogInterface;
import org.clipbox.player.R;
import org.clipbox.player.ui.SettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mu3 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ SettingsActivity S;

    public /* synthetic */ mu3(SettingsActivity settingsActivity, int i) {
        this.R = i;
        this.S = settingsActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.R;
        SettingsActivity settingsActivity = this.S;
        switch (i2) {
            case 0:
                int i3 = SettingsActivity.z0;
                j93 j93Var = j93.a;
                j93.v(settingsActivity).edit().putFloat("subtitle_scale", ((Number) ((qw2) settingsActivity.t0.get(i)).R).floatValue()).apply();
                settingsActivity.F();
                dialogInterface.dismiss();
                return;
            case 1:
                int i4 = SettingsActivity.z0;
                settingsActivity.w(new pu3(settingsActivity, 2));
                return;
            case 2:
                int i5 = SettingsActivity.z0;
                j93 j93Var2 = j93.a;
                j93.k(settingsActivity, true);
                r5 r5Var = settingsActivity.s0;
                if (r5Var != null) {
                    cx3.f(r5Var.a, R.string.settings_clear_resume_done, -1).h();
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            case 3:
                int i6 = SettingsActivity.z0;
                j93 j93Var3 = j93.a;
                j93.v(settingsActivity).edit().putInt("preferred_resolution", ((Number) settingsActivity.y0.get(i)).intValue()).apply();
                r5 r5Var2 = settingsActivity.s0;
                if (r5Var2 == null) {
                    xv1.q("binding");
                    throw null;
                }
                r5Var2.m.setText(settingsActivity.G(j93.I(settingsActivity)));
                dialogInterface.dismiss();
                return;
            case 4:
                int i7 = SettingsActivity.z0;
                oo2 oo2Var = oo2.a;
                j21 j21Var = j21.R;
                oo2.h(settingsActivity, j21Var);
                oo2.f();
                d35 d35Var = d35.a;
                d35.d(settingsActivity, true);
                f91 f91Var = f91.a;
                f91.e(settingsActivity, j21Var);
                j93 j93Var4 = j93.a;
                j93.l(settingsActivity);
                r5 r5Var3 = settingsActivity.s0;
                if (r5Var3 != null) {
                    cx3.f(r5Var3.a, R.string.settings_reset_tips_done, -1).h();
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            default:
                xv1.f(settingsActivity, "this$0");
                Object systemService = settingsActivity.getSystemService("activity");
                xv1.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                ((ActivityManager) systemService).clearApplicationUserData();
                return;
        }
    }
}
