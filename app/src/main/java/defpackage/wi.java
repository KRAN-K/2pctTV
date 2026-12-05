package defpackage;

import android.media.AudioAttributes;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wi extends qk5 {
    @Override // defpackage.qk5
    public final qk5 B(int i) {
        ((AudioAttributes.Builder) this.S).setUsage(i);
        return this;
    }

    @Override // defpackage.qk5
    public final qk5 D(int i) {
        ((AudioAttributes.Builder) this.S).setUsage(i);
        return this;
    }

    @Override // defpackage.qk5
    public final vi r() {
        return new xi(((AudioAttributes.Builder) this.S).build());
    }
}
