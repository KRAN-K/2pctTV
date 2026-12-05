package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.content.res.AssetManager;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.media.AudioAttributes;
import android.media.Image;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import com.google.crypto.tink.subtle.Base64;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class qk5 implements xj2, im2, hh, xt2, fg1, y92, oz, aj0, t75, xq0, y71 {
    public static final int[] T = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};
    public static final fb5 U = new fb5(1);
    public final /* synthetic */ int R;
    public Object S;

    public /* synthetic */ qk5(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    public static qk5 u(e20 e20Var) {
        DynamicRangeProfiles dynamicRangeProfilesB;
        int i = Build.VERSION.SDK_INT;
        qk5 qk5Var = null;
        if (i >= 33 && (dynamicRangeProfilesB = u2.b(e20Var.a(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES))) != null) {
            n26.f("DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.", i >= 33);
            qk5Var = new qk5(new i01(dynamicRangeProfilesB), 25);
        }
        return qk5Var == null ? j01.a : qk5Var;
    }

    public synchronized void A(nh1 nh1Var) {
        nh1Var.b = null;
        nh1Var.c = null;
        ((ArrayDeque) this.S).offer(nh1Var);
    }

    public qk5 B(int i) {
        if (i == 16) {
            i = 12;
        }
        ((AudioAttributes.Builder) this.S).setUsage(i);
        return this;
    }

    @Override // defpackage.hh
    public qm0 C(AssetManager assetManager, String str) {
        return new x91(assetManager, str, 1);
    }

    public /* bridge */ qk5 D(int i) {
        return B(i);
    }

    @Override // defpackage.xt2
    public r55 E(View view, r55 r55Var) {
        dt dtVar = (dt) this.S;
        dtVar.m = r55Var.a();
        dtVar.n = r55Var.b();
        dtVar.o = r55Var.c();
        dtVar.e();
        return r55Var;
    }

    public float F(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        double dSqrt;
        int i11 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int iAbs = Math.abs(i7 - i5);
        int i12 = i8 - i6;
        int iAbs2 = Math.abs(i12);
        int i13 = 2;
        int i14 = (-iAbs) / 2;
        int i15 = i5 < i7 ? 1 : -1;
        int i16 = i6 < i8 ? 1 : -1;
        int i17 = i7 + i15;
        int i18 = i5;
        int i19 = i6;
        int i20 = 0;
        while (true) {
            if (i18 == i17) {
                i9 = i5;
                i10 = i13;
                break;
            }
            boolean z2 = z;
            i9 = i5;
            if ((i20 == i11 ? i11 : 0) == ((du) this.S).b(z ? i19 : i18, z ? i18 : i19)) {
                if (i20 == 2) {
                    double d = i18 - i9;
                    double d2 = i19 - i6;
                    dSqrt = Math.sqrt((d2 * d2) + (d * d));
                } else {
                    i20++;
                }
                return (float) dSqrt;
            }
            i14 += iAbs2;
            if (i14 > 0) {
                if (i19 == i8) {
                    i10 = 2;
                    break;
                }
                i19 += i16;
                i14 -= iAbs;
            }
            i18 += i15;
            i5 = i9;
            i6 = i6;
            z = z2;
            i11 = 1;
            i13 = 2;
        }
        if (i20 != i10) {
            return Float.NaN;
        }
        double d3 = i17 - i9;
        double d4 = i12;
        dSqrt = Math.sqrt((d4 * d4) + (d3 * d3));
        return (float) dSqrt;
    }

    public float G(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        du duVar = (du) this.S;
        float F = F(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = duVar.R;
            if (i5 >= i7) {
                float f3 = ((i7 - 1) - i) / (i5 - i);
                int i8 = i7 - 1;
                f = f3;
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f4 = i2;
        int i9 = (int) (f4 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f4 / (i2 - i9);
        } else {
            int i10 = duVar.S;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (F(i, i2, (int) (((i5 - i) * f2) + i), i6) + F) - 1.0f;
    }

    @Override // defpackage.xj2
    public void K(zj2 zj2Var) {
        xj2 xj2Var = ((ActionMenuView) this.S).p0;
        if (xj2Var != null) {
            xj2Var.K(zj2Var);
        }
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        switch (this.R) {
            case 6:
                return new ih((AssetManager) this.S, this, 0);
            default:
                return new iy((gl0) this.S, 1);
        }
    }

    @Override // defpackage.fg1
    public void b(Throwable th) {
        synchronized (((y40) this.S).a) {
            try {
                ((y40) this.S).d.q();
                int iB = t00.B(((y40) this.S).i);
                if ((iB == 3 || iB == 5 || iB == 6) && !(th instanceof CancellationException)) {
                    ej5.i("CaptureSession");
                    ((y40) this.S).d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.t75
    public float c() {
        Float f = (Float) ((e20) this.S).a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f != null && f.floatValue() >= 1.0f) {
            return f.floatValue();
        }
        return 1.0f;
    }

    @Override // defpackage.xq0
    public int d() {
        return (k() << 8) | k();
    }

    @Override // defpackage.oz
    public Type e() {
        return (Type) this.S;
    }

    @Override // defpackage.oz
    public Object f(st2 st2Var) {
        de0 de0Var = new de0(st2Var);
        st2Var.d(new m35(de0Var, 18));
        return de0Var;
    }

    @Override // defpackage.t75
    public float g() {
        return 1.0f;
    }

    @Override // defpackage.fd3
    public Object get() {
        String packageName = ((Context) ((fd3) this.S).get()).getPackageName();
        if (packageName != null) {
            return packageName;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.aj0
    public int h() {
        return ((ContentInfo) this.S).getFlags();
    }

    @Override // defpackage.aj0
    public ClipData i() {
        return ((ContentInfo) this.S).getClip();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c A[RETURN] */
    @Override // defpackage.xj2
    public boolean j(zj2 zj2Var, MenuItem menuItem) {
        boolean zOnMenuItemClick;
        n4 n4Var = ((ActionMenuView) this.S).u0;
        if (n4Var != null) {
            Toolbar toolbar = (Toolbar) ((f34) n4Var).S;
            Iterator it = ((CopyOnWriteArrayList) toolbar.A0.S).iterator();
            while (it.hasNext()) {
                if (((nd1) it.next()).a.p()) {
                    zOnMenuItemClick = true;
                    if (zOnMenuItemClick) {
                        return true;
                    }
                }
            }
            gi4 gi4Var = toolbar.C0;
            zOnMenuItemClick = gi4Var != null ? gi4Var.onMenuItemClick(menuItem) : false;
            if (zOnMenuItemClick) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.xq0
    public short k() throws wq0 {
        ByteBuffer byteBuffer = (ByteBuffer) this.S;
        if (byteBuffer.remaining() >= 1) {
            return (short) (byteBuffer.get() & 255);
        }
        throw new wq0();
    }

    @Override // defpackage.aj0
    public ContentInfo m() {
        return (ContentInfo) this.S;
    }

    @Override // defpackage.aj0
    public int n() {
        return ((ContentInfo) this.S).getSource();
    }

    @Override // defpackage.fg1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
    }

    public void p(int i, boolean z) {
        ka kaVar = (ka) this.S;
        if (z) {
            kaVar.b(i);
        } else {
            kaVar.getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x029c  */
    /* JADX WARN: Multi-variable type inference failed */
    public void q(int i, int i2, v71 v71Var) throws nx2 {
        int i3;
        int i4;
        int i5;
        long j;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        rb0 rb0Var = (rb0) this.S;
        uw4 uw4Var = rb0Var.b;
        SparseArray sparseArray = rb0Var.c;
        jx2 jx2Var = rb0Var.k;
        jx2 jx2Var2 = rb0Var.i;
        int i11 = 1;
        int i12 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (rb0Var.L != 2) {
                    return;
                }
                qb0 qb0Var = (qb0) sparseArray.get(rb0Var.R);
                int i13 = rb0Var.U;
                jx2 jx2Var3 = rb0Var.p;
                if (i13 != 4 || !"V_VP9".equals(qb0Var.b)) {
                    v71Var.s(i2);
                    return;
                } else {
                    jx2Var3.D(i2);
                    v71Var.readFully(jx2Var3.a, 0, i2);
                    return;
                }
            }
            if (i == 16877) {
                rb0Var.c(i);
                qb0 qb0Var2 = rb0Var.w;
                int i14 = qb0Var2.g;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    v71Var.s(i2);
                    return;
                }
                byte[] bArr = new byte[i2];
                qb0Var2.O = bArr;
                v71Var.readFully(bArr, 0, i2);
                return;
            }
            if (i == 16981) {
                rb0Var.c(i);
                byte[] bArr2 = new byte[i2];
                rb0Var.w.i = bArr2;
                v71Var.readFully(bArr2, 0, i2);
                return;
            }
            if (i == 18402) {
                byte[] bArr3 = new byte[i2];
                v71Var.readFully(bArr3, 0, i2);
                rb0Var.c(i);
                rb0Var.w.j = new cj4(1, bArr3, 0, 0);
                return;
            }
            if (i == 21419) {
                Arrays.fill(jx2Var.a, (byte) 0);
                v71Var.readFully(jx2Var.a, 4 - i2, i2);
                jx2Var.G(0);
                rb0Var.y = (int) jx2Var.w();
                return;
            }
            if (i == 25506) {
                rb0Var.c(i);
                byte[] bArr4 = new byte[i2];
                rb0Var.w.k = bArr4;
                v71Var.readFully(bArr4, 0, i2);
                return;
            }
            if (i != 30322) {
                throw nx2.a(null, "Unexpected id: " + i);
            }
            rb0Var.c(i);
            byte[] bArr5 = new byte[i2];
            rb0Var.w.w = bArr5;
            v71Var.readFully(bArr5, 0, i2);
            return;
        }
        if (rb0Var.L == 0) {
            rb0Var.R = (int) uw4Var.e(v71Var, false, true, 8);
            rb0Var.S = uw4Var.d;
            rb0Var.N = -9223372036854775807L;
            rb0Var.L = 1;
            jx2Var2.D(0);
        }
        qb0 qb0Var3 = (qb0) sparseArray.get(rb0Var.R);
        if (qb0Var3 == null) {
            v71Var.s(i2 - rb0Var.S);
            rb0Var.L = 0;
            return;
        }
        qb0Var3.Y.getClass();
        if (rb0Var.L == 1) {
            rb0Var.j(v71Var, 3);
            int i15 = (jx2Var2.a[2] & 6) >> 1;
            int i16 = 255;
            if (i15 == 0) {
                rb0Var.P = 1;
                int[] iArr = rb0Var.Q;
                if (iArr == null) {
                    iArr = new int[1];
                } else if (iArr.length < 1) {
                    iArr = new int[Math.max(iArr.length * 2, 1)];
                }
                rb0Var.Q = iArr;
                iArr[0] = (i2 - rb0Var.S) - 3;
            } else {
                rb0Var.j(v71Var, 4);
                int i17 = (jx2Var2.a[3] & 255) + 1;
                rb0Var.P = i17;
                int[] iArr2 = rb0Var.Q;
                if (iArr2 == null) {
                    iArr2 = new int[i17];
                } else if (iArr2.length < i17) {
                    iArr2 = new int[Math.max(iArr2.length * 2, i17)];
                }
                rb0Var.Q = iArr2;
                if (i15 == 2) {
                    int i18 = (i2 - rb0Var.S) - 4;
                    int i19 = rb0Var.P;
                    Arrays.fill(iArr2, 0, i19, i18 / i19);
                } else {
                    if (i15 == 1) {
                        int i20 = 0;
                        int i21 = 0;
                        int i22 = 4;
                        while (true) {
                            i7 = rb0Var.P - 1;
                            if (i20 >= i7) {
                                break;
                            }
                            rb0Var.Q[i20] = 0;
                            while (true) {
                                i8 = i22 + 1;
                                rb0Var.j(v71Var, i8);
                                int i23 = jx2Var2.a[i22] & 255;
                                int[] iArr3 = rb0Var.Q;
                                i9 = iArr3[i20] + i23;
                                iArr3[i20] = i9;
                                if (i23 != 255) {
                                    break;
                                } else {
                                    i22 = i8;
                                }
                            }
                            i21 += i9;
                            i20++;
                            i22 = i8;
                        }
                        rb0Var.Q[i7] = ((i2 - rb0Var.S) - i22) - i21;
                    } else {
                        if (i15 != 3) {
                            throw nx2.a(null, "Unexpected lacing value: " + i15);
                        }
                        int i24 = 0;
                        int i25 = 0;
                        int i26 = 4;
                        while (true) {
                            int i27 = rb0Var.P - i11;
                            if (i24 >= i27) {
                                i3 = i11;
                                i4 = i12;
                                rb0Var.Q[i27] = ((i2 - rb0Var.S) - i26) - i25;
                                break;
                            }
                            rb0Var.Q[i24] = i12;
                            int i28 = i26 + 1;
                            rb0Var.j(v71Var, i28);
                            if (jx2Var2.a[i26] == 0) {
                                throw nx2.a(null, "No valid varint length mask found");
                            }
                            int i29 = i11;
                            int i30 = i12;
                            while (true) {
                                if (i30 >= 8) {
                                    i5 = i12;
                                    j = 0;
                                    i6 = i28;
                                    break;
                                }
                                int i31 = i29 << (7 - i30);
                                i5 = i12;
                                if ((jx2Var2.a[i26] & i31) != 0) {
                                    i6 = i28 + i30;
                                    rb0Var.j(v71Var, i6);
                                    j = jx2Var2.a[i26] & i16 & (~i31);
                                    while (i28 < i6) {
                                        j = (j << 8) | ((long) (jx2Var2.a[i28] & i16));
                                        i28++;
                                        i16 = 255;
                                    }
                                    if (i24 <= 0) {
                                        break;
                                    }
                                    j -= (1 << ((i30 * 7) + 6)) - 1;
                                    break;
                                }
                                i30++;
                                i12 = i5;
                                i16 = 255;
                            }
                            if (j < -2147483648L || j > 2147483647L) {
                                throw nx2.a(null, "EBML lacing sample size out of range.");
                            }
                            int i32 = (int) j;
                            int[] iArr4 = rb0Var.Q;
                            if (i24 != 0) {
                                i32 += iArr4[i24 - 1];
                            }
                            iArr4[i24] = i32;
                            i25 += i32;
                            i24++;
                            i26 = i6;
                            i11 = i29;
                            i12 = i5;
                            i16 = 255;
                        }
                    }
                    byte[] bArr6 = jx2Var2.a;
                    rb0Var.M = rb0Var.m((bArr6[i3] & 255) | (bArr6[i4] << 8)) + rb0Var.G;
                    if (qb0Var3.d != 2 || (i == 163 && (jx2Var2.a[2] & 128) == 128)) {
                        i10 = i3;
                    } else {
                        i10 = i4;
                    }
                    rb0Var.T = i10;
                    rb0Var.L = 2;
                    rb0Var.O = i4;
                }
            }
            i3 = 1;
            i4 = 0;
            byte[] bArr7 = jx2Var2.a;
            rb0Var.M = rb0Var.m((bArr7[i3] & 255) | (bArr7[i4] << 8)) + rb0Var.G;
            if (qb0Var3.d != 2) {
                i10 = i3;
            } else {
                i10 = i3;
            }
            rb0Var.T = i10;
            rb0Var.L = 2;
            rb0Var.O = i4;
        } else {
            i3 = 1;
        }
        if (i == 163) {
            while (true) {
                int i33 = rb0Var.O;
                if (i33 >= rb0Var.P) {
                    rb0Var.L = 0;
                    return;
                }
                rb0Var.e(qb0Var3, ((long) ((rb0Var.O * qb0Var3.e) / 1000)) + rb0Var.M, rb0Var.T, rb0Var.n(v71Var, qb0Var3, rb0Var.Q[i33], false), 0);
                rb0Var.O++;
            }
        } else {
            while (true) {
                int i34 = rb0Var.O;
                if (i34 >= rb0Var.P) {
                    return;
                }
                int[] iArr5 = rb0Var.Q;
                boolean z = i3;
                iArr5[i34] = rb0Var.n(v71Var, qb0Var3, iArr5[i34], z);
                rb0Var.O += z ? 1 : 0;
            }
        }
    }

    public vi r() {
        return new vi(((AudioAttributes.Builder) this.S).build());
    }

    public float s(oa1 oa1Var, oa1 oa1Var2) {
        int i = (int) oa1Var.a;
        int i2 = (int) oa1Var.b;
        int i3 = (int) oa1Var2.a;
        int i4 = (int) oa1Var2.b;
        float fG = G(i, i2, i3, i4);
        float fG2 = G((int) oa1Var2.a, i4, (int) oa1Var.a, i2);
        if (Float.isNaN(fG)) {
            return fG2 / 7.0f;
        }
        return Float.isNaN(fG2) ? fG / 7.0f : (fG + fG2) / 14.0f;
    }

    @Override // defpackage.xq0
    public long skip(long j) {
        ByteBuffer byteBuffer = (ByteBuffer) this.S;
        int iMin = (int) Math.min(byteBuffer.remaining(), j);
        byteBuffer.position(byteBuffer.position() + iMin);
        return iMin;
    }

    public l9 t(float f, float f2, int i, int i2) throws zq2 {
        l9 l9VarB;
        l9 l9VarB2;
        int i3 = (int) (f2 * f);
        int iMax = Math.max(0, i - i3);
        du duVar = (du) this.S;
        int iMin = Math.min(duVar.R - 1, i + i3) - iMax;
        float f3 = 3.0f * f;
        if (iMin < f3) {
            throw zq2.a();
        }
        int iMax2 = Math.max(0, i2 - i3);
        int iMin2 = Math.min(duVar.S - 1, i2 + i3) - iMax2;
        if (iMin2 < f3) {
            throw zq2.a();
        }
        du duVar2 = (du) this.S;
        m9 m9Var = new m9(duVar2, iMax, iMax2, iMin, iMin2, f);
        int i4 = m9Var.e;
        int i5 = m9Var.c;
        int i6 = i4 + i5;
        int i7 = m9Var.f;
        int i8 = (i7 / 2) + m9Var.d;
        int[] iArr = new int[3];
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = ((i9 & 1) == 0 ? (i9 + 1) / 2 : -((i9 + 1) / 2)) + i8;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i11 = i5;
            while (i11 < i6 && !duVar2.b(i11, i10)) {
                i11++;
            }
            int i12 = 0;
            while (i11 < i6) {
                if (!duVar2.b(i11, i10)) {
                    if (i12 == 1) {
                        i12++;
                    }
                    iArr[i12] = iArr[i12] + 1;
                } else if (i12 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i12 != 2) {
                    i12++;
                    iArr[i12] = iArr[i12] + 1;
                } else {
                    if (m9Var.a(iArr) && (l9VarB2 = m9Var.b(i10, i11, iArr)) != null) {
                        return l9VarB2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i12 = 1;
                }
                i11++;
            }
            if (m9Var.a(iArr) && (l9VarB = m9Var.b(i10, i6, iArr)) != null) {
                return l9VarB;
            }
        }
        ArrayList arrayList = m9Var.b;
        if (arrayList.isEmpty()) {
            throw zq2.a();
        }
        return (l9) arrayList.get(0);
    }

    public String toString() {
        switch (this.R) {
            case 17:
                return "ContentInfoCompat{" + ((ContentInfo) this.S) + "}";
            default:
                return super.toString();
        }
    }

    public ByteBuffer v() {
        return ((Image.Plane) this.S).getBuffer();
    }

    public int w() {
        return ((Image.Plane) this.S).getPixelStride();
    }

    public int x() {
        return ((Image.Plane) this.S).getRowStride();
    }

    public void y(int i, long j) throws nx2 {
        rb0 rb0Var = (rb0) this.S;
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            throw nx2.a(null, "ContentEncodingOrder " + j + " not supported");
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw nx2.a(null, "ContentEncodingScope " + j + " not supported");
        }
        switch (i) {
            case 131:
                rb0Var.c(i);
                rb0Var.w.d = (int) j;
                return;
            case 136:
                rb0Var.c(i);
                rb0Var.w.W = j == 1;
                return;
            case 155:
                rb0Var.N = rb0Var.m(j);
                return;
            case 159:
                rb0Var.c(i);
                rb0Var.w.P = (int) j;
                return;
            case 176:
                rb0Var.c(i);
                rb0Var.w.m = (int) j;
                return;
            case 179:
                rb0Var.a(i);
                rb0Var.H.e(rb0Var.m(j));
                return;
            case 186:
                rb0Var.c(i);
                rb0Var.w.n = (int) j;
                return;
            case 215:
                rb0Var.c(i);
                rb0Var.w.c = (int) j;
                return;
            case 231:
                rb0Var.G = rb0Var.m(j);
                return;
            case 238:
                rb0Var.U = (int) j;
                return;
            case 241:
                if (rb0Var.J) {
                    return;
                }
                rb0Var.a(i);
                rb0Var.I.e(j);
                rb0Var.J = true;
                return;
            case 251:
                rb0Var.V = true;
                return;
            case 16871:
                rb0Var.c(i);
                rb0Var.w.g = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw nx2.a(null, "ContentCompAlgo " + j + " not supported");
            case 17029:
                if (j < 1 || j > 2) {
                    throw nx2.a(null, "DocTypeReadVersion " + j + " not supported");
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw nx2.a(null, "EBMLReadVersion " + j + " not supported");
            case 18401:
                if (j == 5) {
                    return;
                }
                throw nx2.a(null, "ContentEncAlgo " + j + " not supported");
            case 18408:
                if (j == 1) {
                    return;
                }
                throw nx2.a(null, "AESSettingsCipherMode " + j + " not supported");
            case 21420:
                rb0Var.z = j + rb0Var.s;
                return;
            case 21432:
                int i2 = (int) j;
                rb0Var.c(i);
                if (i2 == 0) {
                    rb0Var.w.x = 0;
                    return;
                }
                if (i2 == 1) {
                    rb0Var.w.x = 2;
                    return;
                } else if (i2 == 3) {
                    rb0Var.w.x = 1;
                    return;
                } else {
                    if (i2 != 15) {
                        return;
                    }
                    rb0Var.w.x = 3;
                    return;
                }
            case 21680:
                rb0Var.c(i);
                rb0Var.w.p = (int) j;
                return;
            case 21682:
                rb0Var.c(i);
                rb0Var.w.r = (int) j;
                return;
            case 21690:
                rb0Var.c(i);
                rb0Var.w.q = (int) j;
                return;
            case 21930:
                rb0Var.c(i);
                rb0Var.w.V = j == 1;
                return;
            case 21938:
                rb0Var.c(i);
                qb0 qb0Var = rb0Var.w;
                qb0Var.y = true;
                qb0Var.o = (int) j;
                return;
            case 21998:
                rb0Var.c(i);
                rb0Var.w.f = (int) j;
                return;
            case 22186:
                rb0Var.c(i);
                rb0Var.w.S = j;
                return;
            case 22203:
                rb0Var.c(i);
                rb0Var.w.T = j;
                return;
            case 25188:
                rb0Var.c(i);
                rb0Var.w.Q = (int) j;
                return;
            case 30114:
                rb0Var.W = j;
                return;
            case 30321:
                rb0Var.c(i);
                int i3 = (int) j;
                if (i3 == 0) {
                    rb0Var.w.s = 0;
                    return;
                }
                if (i3 == 1) {
                    rb0Var.w.s = 1;
                    return;
                } else if (i3 == 2) {
                    rb0Var.w.s = 2;
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    rb0Var.w.s = 3;
                    return;
                }
            case 2352003:
                rb0Var.c(i);
                rb0Var.w.e = (int) j;
                return;
            case 2807729:
                rb0Var.t = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        rb0Var.c(i);
                        int i4 = (int) j;
                        if (i4 == 1) {
                            rb0Var.w.B = 2;
                            return;
                        } else {
                            if (i4 != 2) {
                                return;
                            }
                            rb0Var.w.B = 1;
                            return;
                        }
                    case 21946:
                        rb0Var.c(i);
                        int iG = rc0.g((int) j);
                        if (iG != -1) {
                            rb0Var.w.A = iG;
                            return;
                        }
                        return;
                    case 21947:
                        rb0Var.c(i);
                        rb0Var.w.y = true;
                        int iF = rc0.f((int) j);
                        if (iF != -1) {
                            rb0Var.w.z = iF;
                            return;
                        }
                        return;
                    case 21948:
                        rb0Var.c(i);
                        rb0Var.w.C = (int) j;
                        return;
                    case 21949:
                        rb0Var.c(i);
                        rb0Var.w.D = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public void z() {
        ((gd1) this.S).U.L();
    }

    public qk5(int i, byte b) {
        hc5 hc5Var;
        this.R = i;
        int i2 = 1;
        switch (i) {
            case 1:
                this.S = new ka(4);
                break;
            case 2:
                try {
                    hc5Var = (hc5) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    hc5Var = U;
                }
                ac5 ac5Var = new ac5(fb5.b, hc5Var);
                Charset charset = rb5.a;
                this.S = ac5Var;
                break;
            case 7:
                this.S = new AudioAttributes.Builder();
                break;
            case 9:
                char[] cArr = jw4.a;
                this.S = new ArrayDeque(0);
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.S = new gl0(i2);
                break;
            case 22:
                this.S = sc6.a(Looper.getMainLooper());
                break;
            case 28:
                this.S = (ExtraSupportedSurfaceCombinationsQuirk) vu0.a.h(ExtraSupportedSurfaceCombinationsQuirk.class);
                break;
        }
    }

    @Override // defpackage.t75
    public void o() {
    }

    public qk5(int i) {
        this.R = 16;
        xv1.f(TimeUnit.MINUTES, "timeUnit");
        this.S = new jg3(m94.i, i);
    }

    @Override // defpackage.t75
    public void a(TotalCaptureResult totalCaptureResult) {
    }

    @Override // defpackage.t75
    public void l(g10 g10Var) {
    }

    public qk5(CameraCaptureSession cameraCaptureSession, Handler handler) {
        this.R = 11;
        if (Build.VERSION.SDK_INT >= 28) {
            this.S = new z10(cameraCaptureSession, null);
        } else {
            this.S = new sp5(cameraCaptureSession, new a20(handler));
        }
    }

    public qk5(EditText editText) {
        this.R = 26;
        this.S = new sp5(editText);
    }

    public qk5(ContentInfo contentInfo) {
        this.R = 17;
        contentInfo.getClass();
        this.S = aj.m(contentInfo);
    }

    public qk5(ByteBuffer byteBuffer) {
        this.R = 21;
        this.S = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }
}
