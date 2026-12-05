package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.widget.CompoundButton;
import org.clipbox.player.ui.PluginsActivity;
import org.clipbox.player.ui.SettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f83 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f83(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (this.a) {
            case 0:
                PluginsActivity pluginsActivity = (PluginsActivity) this.b;
                a83 a83Var = (a83) this.c;
                b83 b83Var = (b83) this.d;
                int i = PluginsActivity.r0;
                f74 f74Var = c83.a;
                c83.i(pluginsActivity, a83Var.a, b83Var.a, z);
                break;
            default:
                th3 th3Var = (th3) this.b;
                SettingsActivity settingsActivity = (SettingsActivity) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                int i2 = SettingsActivity.z0;
                if (!th3Var.R) {
                    if (z) {
                        ic3 ic3Var = ic3.a;
                        if (ic3.b(settingsActivity) >= 0 && SystemClock.elapsedRealtime() >= s26.a) {
                            th3Var.R = true;
                            compoundButton.setChecked(false);
                            th3Var.R = false;
                            v01.o(settingsActivity, null, new m3(th3Var, compoundButton, sharedPreferences, 17), 6);
                        }
                    }
                    sharedPreferences.edit().putBoolean("show_adult", z).apply();
                    break;
                }
                break;
        }
    }
}
