package androidx.media3.exoplayer.hls;

import defpackage.an0;
import defpackage.cj2;
import defpackage.em1;
import defpackage.gl0;
import defpackage.hl0;
import defpackage.im0;
import defpackage.k65;
import defpackage.l65;
import defpackage.lm1;
import defpackage.m35;
import defpackage.o34;
import defpackage.pq0;
import defpackage.q52;
import defpackage.r26;
import defpackage.sq0;
import defpackage.tc2;
import defpackage.tl1;
import defpackage.uy0;
import defpackage.vy0;
import defpackage.wo0;
import defpackage.zi2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class HlsMediaSource$Factory implements zi2 {
    public final m35 a;
    public final pq0 b;
    public final hl0 e;
    public q52 g;
    public final boolean h;
    public final int i;
    public final long j;
    public vy0 f = new l65(11);
    public final hl0 c = new hl0(2);
    public final wo0 d = sq0.f0;

    public HlsMediaSource$Factory(an0 an0Var) {
        this.a = new m35(an0Var, 23);
        pq0 pq0Var = tl1.a;
        this.b = pq0Var;
        this.g = new im0(2);
        this.e = new hl0(1);
        this.i = 1;
        this.j = -9223372036854775807L;
        this.h = true;
        pq0Var.c = true;
    }

    @Override // defpackage.zi2
    public final cj2 createMediaSource(tc2 tc2Var) {
        tc2Var.b.getClass();
        List list = tc2Var.b.e;
        boolean zIsEmpty = list.isEmpty();
        lm1 k65Var = this.c;
        if (!zIsEmpty) {
            k65Var = new k65(8, k65Var, list, false);
        }
        uy0 uy0VarK = ((l65) this.f).k(tc2Var);
        q52 q52Var = this.g;
        this.d.getClass();
        m35 m35Var = this.a;
        return new em1(tc2Var, m35Var, this.b, this.e, uy0VarK, q52Var, new sq0(m35Var, q52Var, k65Var), this.j, this.h, this.i);
    }

    @Override // defpackage.zi2
    public final zi2 experimentalParseSubtitlesDuringExtraction(boolean z) {
        this.b.c = z;
        return this;
    }

    @Override // defpackage.zi2
    public final int[] getSupportedTypes() {
        return new int[]{2};
    }

    @Override // defpackage.zi2
    public final zi2 setDrmSessionManagerProvider(vy0 vy0Var) {
        r26.e(vy0Var, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f = vy0Var;
        return this;
    }

    @Override // defpackage.zi2
    public final zi2 setLoadErrorHandlingPolicy(q52 q52Var) {
        r26.e(q52Var, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.g = q52Var;
        return this;
    }

    @Override // defpackage.zi2
    public final zi2 setSubtitleParserFactory(o34 o34Var) {
        this.b.b = (gl0) o34Var;
        return this;
    }
}
