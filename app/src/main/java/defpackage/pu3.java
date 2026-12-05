package defpackage;

import android.content.Context;
import org.clipbox.player.R;
import org.clipbox.player.ui.SettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pu3 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ SettingsActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pu3(SettingsActivity settingsActivity, int i) {
        super(0);
        this.R = i;
        this.S = settingsActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        SettingsActivity settingsActivity = this.S;
        switch (i) {
            case 0:
                j9 j9Var = new j9(settingsActivity);
                j9Var.c(R.string.settings_reset_app_confirm);
                k9 k9VarCreate = j9Var.setPositiveButton(android.R.string.ok, new mu3(settingsActivity, 5)).setNegativeButton(android.R.string.cancel, null).create();
                xv1.c(k9VarCreate);
                Context context = k9VarCreate.getContext();
                xv1.e(context, "getContext(...)");
                if (c96.c(context)) {
                    k9VarCreate.setOnShowListener(new vg0(k9VarCreate, 1));
                }
                k9VarCreate.show();
                break;
            case 1:
                int i2 = SettingsActivity.z0;
                settingsActivity.I();
                break;
            default:
                int i3 = SettingsActivity.z0;
                settingsActivity.A();
                break;
        }
        return pu4Var;
    }
}
