package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fo0 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public long k;
    public int l;

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        int i5 = this.e;
        int i6 = this.f;
        int i7 = this.g;
        int i8 = this.h;
        int i9 = this.i;
        int i10 = this.j;
        long j = this.k;
        int i11 = this.l;
        int i12 = lw4.a;
        Locale locale = Locale.US;
        StringBuilder sbK = sc0.k(i, i2, "DecoderCounters {\n decoderInits=", ",\n decoderReleases=", "\n queuedInputBuffers=");
        sc0.t(sbK, i3, "\n skippedInputBuffers=", i4, "\n renderedOutputBuffers=");
        sc0.t(sbK, i5, "\n skippedOutputBuffers=", i6, "\n droppedBuffers=");
        sc0.t(sbK, i7, "\n droppedInputBuffers=", i8, "\n maxConsecutiveDroppedBuffers=");
        sc0.t(sbK, i9, "\n droppedToKeyframeEvents=", i10, "\n totalVideoFrameProcessingOffsetUs=");
        sbK.append(j);
        sbK.append("\n videoFrameProcessingOffsetCount=");
        sbK.append(i11);
        sbK.append("\n}");
        return sbK.toString();
    }
}
