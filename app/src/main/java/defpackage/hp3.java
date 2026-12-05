package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hp3 implements ky4, f30 {
    public int Z;
    public SurfaceTexture a0;
    public byte[] d0;
    public final AtomicBoolean R = new AtomicBoolean();
    public final AtomicBoolean S = new AtomicBoolean(true);
    public final yc3 T = new yc3();
    public final qa1 U = new qa1();
    public final di V = new di();
    public final di W = new di();
    public final float[] X = new float[16];
    public final float[] Y = new float[16];
    public volatile int b0 = 0;
    public int c0 = -1;

    @Override // defpackage.f30
    public final void a() {
        this.V.b();
        qa1 qa1Var = this.U;
        ((di) qa1Var.e).b();
        qa1Var.c = false;
        this.S.set(true);
    }

    @Override // defpackage.f30
    public final void b(float[] fArr, long j) {
        ((di) this.U.e).a(fArr, j);
    }

    public final SurfaceTexture c() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            mc6.b();
            this.T.a();
            mc6.b();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            mc6.b();
            int i = iArr[0];
            mc6.a(36197, i);
            this.Z = i;
        } catch (ph1 e) {
            qi5.e("SceneRenderer", "Failed to initialize the renderer", e);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.Z);
        this.a0 = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: gp3
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.R.R.set(true);
            }
        });
        return this.a0;
    }

    @Override // defpackage.ky4
    public final void d(long j, long j2, mc1 mc1Var, MediaFormat mediaFormat) {
        int i;
        ArrayList arrayListB;
        this.V.a(Long.valueOf(j), j2);
        byte[] bArr = mc1Var.x;
        int i2 = mc1Var.y;
        byte[] bArr2 = this.d0;
        int i3 = this.c0;
        this.d0 = bArr;
        if (i2 == -1) {
            i2 = this.b0;
        }
        this.c0 = i2;
        if (i3 == i2 && Arrays.equals(bArr2, this.d0)) {
            return;
        }
        byte[] bArr3 = this.d0;
        xc3 xc3Var = null;
        if (bArr3 != null) {
            int i4 = this.c0;
            jx2 jx2Var = new jx2(bArr3);
            try {
                jx2Var.H(4);
                int iG = jx2Var.g();
                jx2Var.G(0);
                if (iG == 1886547818) {
                    jx2Var.H(8);
                    int i5 = jx2Var.b;
                    int i6 = jx2Var.c;
                    while (true) {
                        if (i5 < i6) {
                            int iG2 = jx2Var.g() + i5;
                            if (iG2 > i5 && iG2 <= i6) {
                                int iG3 = jx2Var.g();
                                if (iG3 != 2037673328 && iG3 != 1836279920) {
                                    jx2Var.G(iG2);
                                    i5 = iG2;
                                }
                                jx2Var.F(iG2);
                                arrayListB = b36.b(jx2Var);
                            }
                        }
                        arrayListB = null;
                    }
                } else {
                    arrayListB = b36.b(jx2Var);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            if (arrayListB != null) {
                int size = arrayListB.size();
                if (size == 1) {
                    wc3 wc3Var = (wc3) arrayListB.get(0);
                    xc3Var = new xc3(wc3Var, wc3Var, i4);
                } else if (size == 2) {
                    xc3Var = new xc3((wc3) arrayListB.get(0), (wc3) arrayListB.get(1), i4);
                }
            }
        }
        if (xc3Var == null || !yc3.c(xc3Var)) {
            int i7 = this.c0;
            float radians = (float) Math.toRadians(180.0f);
            float radians2 = (float) Math.toRadians(360.0f);
            float f = radians / 36;
            float f2 = radians2 / 72;
            float[] fArr = new float[15984];
            float[] fArr2 = new float[10656];
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            for (int i11 = 36; i8 < i11; i11 = 36) {
                float f3 = radians / 2.0f;
                float f4 = (i8 * f) - f3;
                int i12 = i8 + 1;
                float f5 = (i12 * f) - f3;
                int i13 = 0;
                while (i13 < 73) {
                    int i14 = i12;
                    float f6 = f5;
                    float f7 = radians;
                    int i15 = i9;
                    int i16 = i10;
                    int i17 = 0;
                    int i18 = 2;
                    while (i17 < i18) {
                        float f8 = i17 == 0 ? f4 : f6;
                        float f9 = radians2;
                        float f10 = i13 * f2;
                        float f11 = f4;
                        float f12 = f;
                        double d = 50.0f;
                        double d2 = (f10 + 3.1415927f) - (f9 / 2.0f);
                        double d3 = f8;
                        fArr[i15] = -((float) (Math.cos(d3) * Math.sin(d2) * d));
                        fArr[i15 + 1] = (float) (Math.sin(d3) * d);
                        int i19 = i15 + 3;
                        fArr[i15 + 2] = (float) (Math.cos(d3) * Math.cos(d2) * d);
                        fArr2[i16] = f10 / f9;
                        int i20 = i16 + 2;
                        fArr2[i16 + 1] = ((i8 + i17) * f12) / f7;
                        if ((i13 == 0 && i17 == 0) || (i13 == 72 && i17 == 1)) {
                            System.arraycopy(fArr, i15, fArr, i19, 3);
                            i15 += 6;
                            i = 2;
                            System.arraycopy(fArr2, i16, fArr2, i20, 2);
                            i16 += 4;
                        } else {
                            i = 2;
                            i15 = i19;
                            i16 = i20;
                        }
                        i17++;
                        i18 = i;
                        radians2 = f9;
                        f4 = f11;
                        f = f12;
                    }
                    i13++;
                    i9 = i15;
                    i10 = i16;
                    i12 = i14;
                    f5 = f6;
                    radians = f7;
                    radians2 = radians2;
                    f = f;
                }
                i8 = i12;
            }
            wc3 wc3Var2 = new wc3(new di(0, fArr, fArr2, 1));
            xc3Var = new xc3(wc3Var2, wc3Var2, i7);
        }
        this.W.a(xc3Var, j2);
    }
}
