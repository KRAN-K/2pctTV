package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uc3 implements zi2 {
    public final an0 a;
    public final li2 b;
    public vy0 c;
    public q52 d;
    public final int e;

    public uc3(an0 an0Var, x71 x71Var) {
        li2 li2Var = new li2(x71Var, 8);
        l65 l65Var = new l65(11);
        im0 im0Var = new im0(2);
        this.a = an0Var;
        this.b = li2Var;
        this.c = l65Var;
        this.d = im0Var;
        this.e = 1048576;
    }

    @Override // defpackage.zi2
    public final cj2 createMediaSource(tc2 tc2Var) {
        tc2Var.b.getClass();
        return new vc3(tc2Var, this.a, this.b, ((l65) this.c).k(tc2Var), this.d, this.e);
    }

    @Override // defpackage.zi2
    public final int[] getSupportedTypes() {
        return new int[]{4};
    }

    @Override // defpackage.zi2
    public final zi2 setDrmSessionManagerProvider(vy0 vy0Var) {
        r26.e(vy0Var, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.c = vy0Var;
        return this;
    }

    @Override // defpackage.zi2
    public final zi2 setLoadErrorHandlingPolicy(q52 q52Var) {
        r26.e(q52Var, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.d = q52Var;
        return this;
    }
}
