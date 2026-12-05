package androidx.media3.exoplayer.dash;

import defpackage.an0;
import defpackage.cj2;
import defpackage.gl0;
import defpackage.hl0;
import defpackage.im0;
import defpackage.jm0;
import defpackage.l65;
import defpackage.ne1;
import defpackage.o34;
import defpackage.pq0;
import defpackage.q52;
import defpackage.r26;
import defpackage.t65;
import defpackage.tc2;
import defpackage.vy0;
import defpackage.zi2;
import defpackage.zl0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class DashMediaSource$Factory implements zi2 {
    public final ne1 a;
    public final an0 b;
    public vy0 c;
    public final hl0 d;
    public q52 e;
    public final long f;
    public final long g;

    public DashMediaSource$Factory(an0 an0Var) {
        ne1 ne1Var = new ne1(an0Var);
        this.a = ne1Var;
        this.b = an0Var;
        this.c = new l65(11);
        this.e = new im0(2);
        this.f = 30000L;
        this.g = 5000000L;
        this.d = new hl0(1);
        ((pq0) ne1Var.U).c = true;
    }

    @Override // defpackage.zi2
    public final cj2 createMediaSource(tc2 tc2Var) {
        tc2Var.b.getClass();
        zl0 zl0Var = new zl0();
        List list = tc2Var.b.e;
        return new jm0(tc2Var, this.b, !list.isEmpty() ? new t65(8, zl0Var, list, false) : zl0Var, this.a, this.d, ((l65) this.c).k(tc2Var), this.e, this.f, this.g);
    }

    @Override // defpackage.zi2
    public final zi2 experimentalParseSubtitlesDuringExtraction(boolean z) {
        ((pq0) this.a.U).c = z;
        return this;
    }

    @Override // defpackage.zi2
    public final int[] getSupportedTypes() {
        return new int[]{0};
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
        this.e = q52Var;
        return this;
    }

    @Override // defpackage.zi2
    public final zi2 setSubtitleParserFactory(o34 o34Var) {
        pq0 pq0Var = (pq0) this.a.U;
        pq0Var.getClass();
        pq0Var.b = (gl0) o34Var;
        return this;
    }
}
