package defpackage;

import android.content.DialogInterface;
import android.content.Intent;
import android.widget.TextView;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.ui.SettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ou3 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int R = 1;
    public final /* synthetic */ List S;
    public final /* synthetic */ SettingsActivity T;

    public /* synthetic */ ou3(List list, SettingsActivity settingsActivity) {
        this.S = list;
        this.T = settingsActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.R;
        SettingsActivity settingsActivity = this.T;
        List list = this.S;
        switch (i2) {
            case 0:
                int i3 = SettingsActivity.z0;
                xv1.f(list, "$steps");
                j93 j93Var = j93.a;
                j93.v(settingsActivity).edit().putInt("credits_countdown", ((Number) list.get(i)).intValue()).apply();
                r5 r5Var = settingsActivity.s0;
                if (r5Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                TextView textView = r5Var.l0;
                int iQ = j93.q(settingsActivity);
                String string = iQ <= 0 ? settingsActivity.getString(R.string.settings_skip_credits_never) : settingsActivity.getString(R.string.settings_skip_credits_after, Integer.valueOf(iQ));
                xv1.c(string);
                textView.setText(string);
                dialogInterface.dismiss();
                return;
            default:
                int i4 = SettingsActivity.z0;
                dialogInterface.dismiss();
                if (list.get(i) != wa6.f(settingsActivity)) {
                    wa6.h(settingsActivity, (ws4) list.get(i));
                    Intent launchIntentForPackage = settingsActivity.getPackageManager().getLaunchIntentForPackage(settingsActivity.getPackageName());
                    if (launchIntentForPackage == null) {
                        settingsActivity.recreate();
                        return;
                    }
                    launchIntentForPackage.setFlags(launchIntentForPackage.getFlags() & (-268468225));
                    settingsActivity.startActivity(launchIntentForPackage);
                    settingsActivity.finishAffinity();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ou3(SettingsActivity settingsActivity, List list) {
        this.T = settingsActivity;
        this.S = list;
    }
}
