package defpackage;

import android.view.KeyEvent;
import android.widget.CompoundButton;
import com.google.android.material.chip.Chip;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.PluginsActivity;
import org.clipbox.player.ui.ProfileEditActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d90 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ d90(KeyEvent.Callback callback, int i) {
        this.a = i;
        this.b = callback;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (this.a) {
            case 0:
                Chip chip = (Chip) this.b;
                y92 y92Var = chip.d0;
                if (y92Var != null) {
                    w80 w80Var = (w80) ((qk5) y92Var).S;
                    if (!z ? w80Var.e(chip, w80Var.b) : w80Var.a(chip)) {
                        w80Var.d();
                    }
                }
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.c0;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z);
                }
                break;
            case 1:
                PlayerActivity playerActivity = (PlayerActivity) this.b;
                mi3 mi3Var = PlayerActivity.b9;
                j93 j93Var = j93.a;
                j93.v(playerActivity).edit().putBoolean("subtitle_bg", z).apply();
                playerActivity.D0();
                break;
            case 2:
                PluginsActivity pluginsActivity = (PluginsActivity) this.b;
                int i = PluginsActivity.r0;
                pluginsActivity.getSharedPreferences("clipbox_eng", 0).edit().putBoolean("enabled", z).apply();
                if (!z) {
                    c41.b = null;
                } else {
                    new Thread(new z8(6)).start();
                }
                break;
            default:
                ProfileEditActivity profileEditActivity = (ProfileEditActivity) this.b;
                int i2 = ProfileEditActivity.G0;
                xv1.f(profileEditActivity, "this$0");
                profileEditActivity.E0 = z;
                profileEditActivity.F0 = true;
                break;
        }
    }
}
