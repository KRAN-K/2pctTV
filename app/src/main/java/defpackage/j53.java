package defpackage;

import com.google.android.material.slider.Slider;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class j53 implements hs {
    public final /* synthetic */ PlayerActivity a;
    public final /* synthetic */ y50 b;

    public j53(y50 y50Var, PlayerActivity playerActivity) {
        this.a = playerActivity;
        this.b = y50Var;
    }

    @Override // defpackage.hs
    public final void a(ss ssVar) {
        this.a.e2 = true;
    }

    @Override // defpackage.hs
    public final void b(ss ssVar) {
        long value = (long) ((Slider) ssVar).getValue();
        PlayerActivity playerActivity = this.a;
        playerActivity.B2 = value;
        playerActivity.e2 = false;
        y50 y50Var = this.b;
        y50Var.getClass();
        k26.c();
        sj3 sj3Var = y50Var.j;
        if (sj3Var != null) {
            sj3Var.s(new cg2(value));
        }
        playerActivity.l4(8000L);
    }
}
