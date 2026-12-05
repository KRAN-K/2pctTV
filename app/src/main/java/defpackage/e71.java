package defpackage;

import android.media.MediaFormat;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class e71 implements ky4, f30, g73 {
    public ky4 R;
    public f30 S;
    public ky4 T;
    public f30 U;

    @Override // defpackage.f30
    public final void a() {
        f30 f30Var = this.U;
        if (f30Var != null) {
            f30Var.a();
        }
        f30 f30Var2 = this.S;
        if (f30Var2 != null) {
            f30Var2.a();
        }
    }

    @Override // defpackage.f30
    public final void b(float[] fArr, long j) {
        f30 f30Var = this.U;
        if (f30Var != null) {
            f30Var.b(fArr, j);
        }
        f30 f30Var2 = this.S;
        if (f30Var2 != null) {
            f30Var2.b(fArr, j);
        }
    }

    @Override // defpackage.g73
    public final void c(int i, Object obj) {
        if (i == 7) {
            this.R = (ky4) obj;
            return;
        }
        if (i == 8) {
            this.S = (f30) obj;
            return;
        }
        if (i != 10000) {
            return;
        }
        oy3 oy3Var = (oy3) obj;
        if (oy3Var == null) {
            this.T = null;
            this.U = null;
        } else {
            this.T = oy3Var.getVideoFrameMetadataListener();
            this.U = oy3Var.getCameraMotionListener();
        }
    }

    @Override // defpackage.ky4
    public final void d(long j, long j2, mc1 mc1Var, MediaFormat mediaFormat) {
        long j3;
        long j4;
        mc1 mc1Var2;
        MediaFormat mediaFormat2;
        ky4 ky4Var = this.T;
        if (ky4Var != null) {
            ky4Var.d(j, j2, mc1Var, mediaFormat);
            mediaFormat2 = mediaFormat;
            mc1Var2 = mc1Var;
            j4 = j2;
            j3 = j;
        } else {
            j3 = j;
            j4 = j2;
            mc1Var2 = mc1Var;
            mediaFormat2 = mediaFormat;
        }
        ky4 ky4Var2 = this.R;
        if (ky4Var2 != null) {
            ky4Var2.d(j3, j4, mc1Var2, mediaFormat2);
        }
    }
}
