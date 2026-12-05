package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.ui.SettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ru3 extends u02 implements bf1 {
    public final /* synthetic */ int R = 1;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru3(int i, ArrayList arrayList) {
        super(0);
        this.T = arrayList;
        this.S = i;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        int i2 = this.S;
        Object obj = this.T;
        switch (i) {
            case 0:
                List list = ix2.a;
                SettingsActivity settingsActivity = (SettingsActivity) obj;
                ix2.l(settingsActivity, i2);
                int i3 = SettingsActivity.z0;
                settingsActivity.A();
                try {
                    j93.j(settingsActivity);
                    break;
                } catch (Throwable th) {
                    o56.a(th);
                }
                return pu4.a;
            default:
                return (View) ic0.W(i2 + 1, (ArrayList) obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru3(SettingsActivity settingsActivity, int i) {
        super(0);
        List list = ix2.a;
        this.T = settingsActivity;
        this.S = i;
    }
}
