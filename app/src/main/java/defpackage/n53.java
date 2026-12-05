package defpackage;

import com.google.android.material.slider.Slider;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class n53 implements hs {
    public final /* synthetic */ PlayerActivity a;

    public n53(PlayerActivity playerActivity) {
        this.a = playerActivity;
    }

    @Override // defpackage.hs
    public final void a(ss ssVar) {
        this.a.e2 = true;
    }

    @Override // defpackage.hs
    public final void b(ss ssVar) {
        Slider slider = (Slider) ssVar;
        PlayerActivity playerActivity = this.a;
        playerActivity.e2 = false;
        vw0 vw0Var = playerActivity.g2;
        if (vw0Var == null) {
            return;
        }
        long value = (long) slider.getValue();
        playerActivity.t7 = value;
        l46.c(pi5.a(playerActivity), null, new m53(value, null, vw0Var), 3);
    }
}
