package defpackage;

import com.google.android.material.slider.Slider;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class l53 implements hs {
    public final /* synthetic */ PlayerActivity a;
    public final /* synthetic */ th3 b;
    public final /* synthetic */ u02 c;
    public final /* synthetic */ u02 d;

    /* JADX WARN: Multi-variable type inference failed */
    public l53(PlayerActivity playerActivity, th3 th3Var, df1 df1Var, df1 df1Var2) {
        this.a = playerActivity;
        this.b = th3Var;
        this.c = (u02) df1Var;
        this.d = (u02) df1Var2;
    }

    @Override // defpackage.hs
    public final void a(ss ssVar) {
        this.a.F8 = true;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r0v3, types: [df1, u02] */
    @Override // defpackage.hs
    public final void b(ss ssVar) {
        Slider slider = (Slider) ssVar;
        this.a.F8 = false;
        th3 th3Var = this.b;
        if (th3Var.R && slider.getValue() > 0.0f) {
            th3Var.R = false;
            this.c.invoke(Boolean.FALSE);
        }
        this.d.invoke(Integer.valueOf((int) slider.getValue()));
    }
}
