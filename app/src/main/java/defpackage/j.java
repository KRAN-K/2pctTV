package defpackage;

import android.view.View;
import org.clipbox.player.ui.AboutActivity;
import org.clipbox.player.ui.SettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements View.OnScrollChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        Object obj = this.b;
        switch (i5) {
            case 0:
                int i6 = AboutActivity.q0;
                ((s) obj).invoke();
                break;
            case 1:
                int i7 = AboutActivity.q0;
                ((r) obj).invoke();
                break;
            default:
                SettingsActivity settingsActivity = (SettingsActivity) obj;
                int i8 = SettingsActivity.z0;
                xv1.f(settingsActivity, "this$0");
                settingsActivity.K();
                break;
        }
    }
}
