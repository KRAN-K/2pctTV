package defpackage;

import android.media.VolumeProvider;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class f25 extends VolumeProvider {
    public final /* synthetic */ z11 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f25(z11 z11Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = z11Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        z11 z11Var = this.a;
        ((qf2) ((l65) z11Var.f).U).n.post(new of2(z11Var, i, 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        z11 z11Var = this.a;
        ((qf2) ((l65) z11Var.f).U).n.post(new of2(z11Var, i, 0));
    }
}
