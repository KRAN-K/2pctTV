package defpackage;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ln2 implements e11 {
    public String e;
    public dj4 f;
    public boolean i;
    public int k;
    public int l;
    public int n;
    public int o;
    public int s;
    public boolean u;
    public int d = 0;
    public final jx2 a = new jx2(new byte[15], 2);
    public final j70 b = new j70();
    public final jx2 c = new jx2();
    public final mn2 p = new mn2();
    public int q = -2147483647;
    public int r = -1;
    public long t = -1;
    public boolean j = true;
    public boolean m = true;
    public double g = -9.223372036854776E18d;
    public double h = -9.223372036854776E18d;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:155:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:159:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:162:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:189:0x03b2  */
    /* JADX WARN: Instruction removed from duplicated block: B:155:0x02c1, please report this as an issue */
    @Override // defpackage.e11
    public final void b(jx2 jx2Var) throws nx2 {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        char c;
        byte[] bArr;
        long j;
        long j2;
        dj3 dj3VarR;
        int i6;
        long j3;
        boolean z;
        int i7;
        r26.h(this.f);
        while (jx2Var.a() > 0) {
            int i8 = this.d;
            int i9 = 8;
            int i10 = 3;
            int i11 = 1;
            if (i8 != 0) {
                jx2 jx2Var2 = this.c;
                mn2 mn2Var = this.p;
                if (i8 == 1) {
                    int iA = jx2Var.a();
                    jx2 jx2Var3 = this.a;
                    int iMin = Math.min(iA, jx2Var3.a());
                    jx2Var.e(jx2Var3.b, jx2Var3.a, iMin);
                    jx2Var3.H(iMin);
                    if (jx2Var3.a() == 0) {
                        int i12 = jx2Var3.c;
                        byte[] bArr2 = jx2Var3.a;
                        j70 j70Var = this.b;
                        j70Var.o(i12, bArr2);
                        j70Var.f();
                        int iA2 = p06.a(j70Var, 3, 8, 8);
                        mn2Var.a = iA2;
                        if (iA2 != -1) {
                            r26.c(Math.max(Math.max(2, 8), 32) <= 63);
                            jj5.a(jj5.a(3L, 255L), 4294967296L);
                            if (j70Var.b() < 2) {
                                j3 = -1;
                            } else {
                                long jK = j70Var.k(2);
                                if (jK == 3) {
                                    if (j70Var.b() >= 8) {
                                        long jK2 = j70Var.k(8);
                                        jK += jK2;
                                        if (jK2 == 255) {
                                            if (j70Var.b() >= 32) {
                                                jK = j70Var.k(32) + jK;
                                            }
                                        }
                                    }
                                    j3 = -1;
                                }
                                j3 = jK;
                            }
                            mn2Var.b = j3;
                            if (j3 == -1) {
                                z = false;
                            } else {
                                if (j3 > 16) {
                                    throw nx2.c("Contains sub-stream with an invalid packet label " + mn2Var.b);
                                }
                                if (j3 == 0) {
                                    int i13 = mn2Var.a;
                                    if (i13 == 1) {
                                        throw nx2.a(null, "Mpegh3daConfig packet with invalid packet label 0");
                                    }
                                    if (i13 == 2) {
                                        throw nx2.a(null, "Mpegh3daFrame packet with invalid packet label 0");
                                    }
                                    if (i13 == 17) {
                                        throw nx2.a(null, "AudioTruncation packet with invalid packet label 0");
                                    }
                                }
                                int iA3 = p06.a(j70Var, 11, 24, 24);
                                mn2Var.c = iA3;
                                if (iA3 != -1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            }
                        } else {
                            z = false;
                        }
                        if (z) {
                            i7 = 0;
                            this.n = 0;
                            this.o = mn2Var.c + i12 + this.o;
                        } else {
                            i7 = 0;
                        }
                        if (z) {
                            jx2Var3.G(i7);
                            this.f.b(jx2Var3, jx2Var3.c, i7);
                            jx2Var3.D(2);
                            jx2Var2.D(mn2Var.c);
                            this.m = true;
                            this.d = 2;
                        } else {
                            int i14 = jx2Var3.c;
                            if (i14 < 15) {
                                jx2Var3.F(i14 + 1);
                                this.m = false;
                            }
                        }
                    } else {
                        this.m = false;
                    }
                } else {
                    if (i8 != 2) {
                        throw new IllegalStateException();
                    }
                    int i15 = mn2Var.a;
                    if (i15 == 1 || i15 == 17) {
                        int i16 = jx2Var.b;
                        int iMin2 = Math.min(jx2Var.a(), jx2Var2.a());
                        jx2Var.e(jx2Var2.b, jx2Var2.a, iMin2);
                        jx2Var2.H(iMin2);
                        jx2Var.G(i16);
                    }
                    int iMin3 = Math.min(jx2Var.a(), mn2Var.c - this.n);
                    this.f.b(jx2Var, iMin3, 0);
                    int i17 = this.n + iMin3;
                    this.n = i17;
                    if (i17 != mn2Var.c) {
                        continue;
                    } else {
                        int i18 = mn2Var.a;
                        if (i18 == 1) {
                            byte[] bArr3 = jx2Var2.a;
                            j70 j70Var2 = new j70(bArr3, bArr3.length);
                            int i19 = j70Var2.i(8);
                            int i20 = j70Var2.i(5);
                            if (i20 != 31) {
                                switch (i20) {
                                    case 0:
                                        i4 = 96000;
                                        break;
                                    case 1:
                                        i4 = 88200;
                                        break;
                                    case 2:
                                        i4 = 64000;
                                        break;
                                    case 3:
                                        i4 = 48000;
                                        break;
                                    case 4:
                                        i4 = 44100;
                                        break;
                                    case 5:
                                        i4 = 32000;
                                        break;
                                    case 6:
                                        i4 = 24000;
                                        break;
                                    case 7:
                                        i4 = 22050;
                                        break;
                                    case 8:
                                        i4 = 16000;
                                        break;
                                    case 9:
                                        i4 = 12000;
                                        break;
                                    case 10:
                                        i4 = 11025;
                                        break;
                                    case 11:
                                        i4 = 8000;
                                        break;
                                    case 12:
                                        i4 = 7350;
                                        break;
                                    case 13:
                                    case 14:
                                    default:
                                        throw nx2.c("Unsupported sampling rate index " + i20);
                                    case 15:
                                        i4 = 57600;
                                        break;
                                    case 16:
                                        i4 = 51200;
                                        break;
                                    case 17:
                                        i4 = 40000;
                                        break;
                                    case 18:
                                        i4 = 38400;
                                        break;
                                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                                        i4 = 34150;
                                        break;
                                    case 20:
                                        i4 = 28800;
                                        break;
                                    case 21:
                                        i4 = 25600;
                                        break;
                                    case 22:
                                        i4 = AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;
                                        break;
                                    case 23:
                                        i4 = 19200;
                                        break;
                                    case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                                        i4 = 17075;
                                        break;
                                    case 25:
                                        i4 = 14400;
                                        break;
                                    case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                                        i4 = 12800;
                                        break;
                                    case 27:
                                        i4 = 9600;
                                        break;
                                }
                            } else {
                                i4 = j70Var2.i(24);
                            }
                            int i21 = j70Var2.i(3);
                            if (i21 == 0) {
                                i5 = 768;
                            } else if (i21 == 1) {
                                i5 = 1024;
                            } else if (i21 == 2 || i21 == 3) {
                                i5 = 2048;
                            } else {
                                if (i21 != 4) {
                                    throw nx2.c("Unsupported coreSbrFrameLengthIndex " + i21);
                                }
                                i5 = 4096;
                            }
                            int i22 = i5;
                            if (i21 == 0 || i21 == 1) {
                                c = 0;
                            } else if (i21 == 2) {
                                c = 2;
                            } else if (i21 == 3) {
                                c = 3;
                            } else {
                                if (i21 != 4) {
                                    throw nx2.c("Unsupported coreSbrFrameLengthIndex " + i21);
                                }
                                c = 1;
                            }
                            j70Var2.t(2);
                            p06.c(j70Var2);
                            int i23 = j70Var2.i(5);
                            int i24 = 0;
                            int iA4 = 0;
                            while (true) {
                                int i25 = i11;
                                int i26 = 16;
                                if (i24 < i23 + 1) {
                                    int i27 = j70Var2.i(3);
                                    iA4 = p06.a(j70Var2, 5, 8, 16) + 1 + iA4;
                                    if ((i27 == 0 || i27 == 2) && j70Var2.h()) {
                                        p06.c(j70Var2);
                                    }
                                    i24++;
                                    i11 = i25;
                                } else {
                                    int iA5 = p06.a(j70Var2, 4, 8, 16) + 1;
                                    j70Var2.s();
                                    int i28 = 0;
                                    while (true) {
                                        double d = 2.0d;
                                        if (i28 < iA5) {
                                            int i29 = j70Var2.i(2);
                                            if (i29 == 0) {
                                                j70Var2.t(i10);
                                                if (j70Var2.h()) {
                                                    j70Var2.t(13);
                                                }
                                                if (c > 0) {
                                                    p06.b(j70Var2);
                                                }
                                            } else if (i29 == i25) {
                                                j70Var2.t(i10);
                                                boolean zH = j70Var2.h();
                                                if (zH) {
                                                    j70Var2.t(13);
                                                }
                                                if (zH) {
                                                    j70Var2.s();
                                                }
                                                if (c > 0) {
                                                    p06.b(j70Var2);
                                                    i6 = j70Var2.i(2);
                                                } else {
                                                    i6 = 0;
                                                }
                                                if (i6 > 0) {
                                                    j70Var2.t(6);
                                                    int i30 = j70Var2.i(2);
                                                    j70Var2.t(4);
                                                    if (j70Var2.h()) {
                                                        j70Var2.t(5);
                                                    }
                                                    if (i6 == 2 || i6 == i10) {
                                                        j70Var2.t(6);
                                                    }
                                                    if (i30 == 2) {
                                                        j70Var2.s();
                                                    }
                                                }
                                                int iFloor = ((int) Math.floor(Math.log(iA4 - 1) / Math.log(2.0d))) + 1;
                                                int i31 = j70Var2.i(2);
                                                if (i31 > 0 && j70Var2.h()) {
                                                    j70Var2.t(iFloor);
                                                }
                                                if (j70Var2.h()) {
                                                    j70Var2.t(iFloor);
                                                }
                                                if (c == 0 && i31 == 0) {
                                                    j70Var2.s();
                                                }
                                            } else if (i29 == i10) {
                                                p06.a(j70Var2, 4, i9, i26);
                                                int iA6 = p06.a(j70Var2, 4, i9, i26);
                                                if (j70Var2.h()) {
                                                    p06.a(j70Var2, i9, i26, 0);
                                                }
                                                j70Var2.s();
                                                if (iA6 > 0) {
                                                    j70Var2.t(iA6 * 8);
                                                }
                                            }
                                            i28++;
                                            i9 = 8;
                                            i10 = 3;
                                            i26 = 16;
                                            i25 = 1;
                                        } else {
                                            if (j70Var2.h()) {
                                                int i32 = 8;
                                                int iA7 = p06.a(j70Var2, 2, 4, 8) + 1;
                                                int i33 = 0;
                                                bArr = null;
                                                while (i33 < iA7) {
                                                    int iA8 = p06.a(j70Var2, 4, i32, 16);
                                                    int iA9 = p06.a(j70Var2, 4, i32, 16);
                                                    if (iA8 == 7) {
                                                        int i34 = j70Var2.i(4) + 1;
                                                        j70Var2.t(4);
                                                        byte[] bArr4 = new byte[i34];
                                                        for (int i35 = 0; i35 < i34; i35++) {
                                                            bArr4[i35] = (byte) j70Var2.i(i32);
                                                        }
                                                        bArr = bArr4;
                                                    } else {
                                                        j70Var2.t(iA9 * i32);
                                                    }
                                                    i33++;
                                                    i32 = 8;
                                                }
                                            } else {
                                                bArr = null;
                                            }
                                            switch (i4) {
                                                case 14700:
                                                case 16000:
                                                    d = 3.0d;
                                                    this.q = (int) (((double) i4) * d);
                                                    this.r = (int) (((double) i22) * d);
                                                    j = this.t;
                                                    j2 = mn2Var.b;
                                                    if (j != j2) {
                                                        this.t = j2;
                                                        String strConcat = i19 != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(i19))) : "mhm1";
                                                        if (bArr != null || bArr.length <= 0) {
                                                            dj3VarR = null;
                                                        } else {
                                                            dj3VarR = st1.r(lw4.f, bArr);
                                                        }
                                                        lc1 lc1Var = new lc1();
                                                        lc1Var.a = this.e;
                                                        lc1Var.l = nl2.n("audio/mhm1");
                                                        lc1Var.A = this.q;
                                                        lc1Var.i = strConcat;
                                                        lc1Var.o = dj3VarR;
                                                        this.f.d(new mc1(lc1Var));
                                                    }
                                                    i2 = 1;
                                                    this.u = true;
                                                    break;
                                                case 22050:
                                                case 24000:
                                                    this.q = (int) (((double) i4) * d);
                                                    this.r = (int) (((double) i22) * d);
                                                    j = this.t;
                                                    j2 = mn2Var.b;
                                                    if (j != j2) {
                                                        this.t = j2;
                                                        if (i19 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            dj3VarR = null;
                                                        } else {
                                                            dj3VarR = null;
                                                        }
                                                        lc1 lc1Var2 = new lc1();
                                                        lc1Var2.a = this.e;
                                                        lc1Var2.l = nl2.n("audio/mhm1");
                                                        lc1Var2.A = this.q;
                                                        lc1Var2.i = strConcat;
                                                        lc1Var2.o = dj3VarR;
                                                        this.f.d(new mc1(lc1Var2));
                                                    }
                                                    i2 = 1;
                                                    this.u = true;
                                                    break;
                                                case 29400:
                                                case 32000:
                                                case 58800:
                                                case 64000:
                                                    d = 1.5d;
                                                    this.q = (int) (((double) i4) * d);
                                                    this.r = (int) (((double) i22) * d);
                                                    j = this.t;
                                                    j2 = mn2Var.b;
                                                    if (j != j2) {
                                                        this.t = j2;
                                                        if (i19 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            dj3VarR = null;
                                                        } else {
                                                            dj3VarR = null;
                                                        }
                                                        lc1 lc1Var3 = new lc1();
                                                        lc1Var3.a = this.e;
                                                        lc1Var3.l = nl2.n("audio/mhm1");
                                                        lc1Var3.A = this.q;
                                                        lc1Var3.i = strConcat;
                                                        lc1Var3.o = dj3VarR;
                                                        this.f.d(new mc1(lc1Var3));
                                                    }
                                                    i2 = 1;
                                                    this.u = true;
                                                    break;
                                                case 44100:
                                                case 48000:
                                                case 88200:
                                                case 96000:
                                                    d = 1.0d;
                                                    this.q = (int) (((double) i4) * d);
                                                    this.r = (int) (((double) i22) * d);
                                                    j = this.t;
                                                    j2 = mn2Var.b;
                                                    if (j != j2) {
                                                        this.t = j2;
                                                        if (i19 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            dj3VarR = null;
                                                        } else {
                                                            dj3VarR = null;
                                                        }
                                                        lc1 lc1Var4 = new lc1();
                                                        lc1Var4.a = this.e;
                                                        lc1Var4.l = nl2.n("audio/mhm1");
                                                        lc1Var4.A = this.q;
                                                        lc1Var4.i = strConcat;
                                                        lc1Var4.o = dj3VarR;
                                                        this.f.d(new mc1(lc1Var4));
                                                    }
                                                    i2 = 1;
                                                    this.u = true;
                                                    break;
                                                default:
                                                    throw nx2.c("Unsupported sampling rate " + i4);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            if (i18 == 17) {
                                byte[] bArr5 = jx2Var2.a;
                                j70 j70Var3 = new j70(bArr5, bArr5.length);
                                if (j70Var3.h()) {
                                    j70Var3.t(2);
                                    i3 = j70Var3.i(13);
                                } else {
                                    i3 = 0;
                                }
                                this.s = i3;
                            } else if (i18 == 2) {
                                if (this.u) {
                                    this.j = false;
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                double d2 = (((double) (this.r - this.s)) * 1000000.0d) / ((double) this.q);
                                long jRound = Math.round(this.g);
                                if (this.i) {
                                    this.i = false;
                                    this.g = this.h;
                                } else {
                                    this.g += d2;
                                }
                                this.f.a(jRound, i, this.o, 0, null);
                                this.u = false;
                                this.s = 0;
                                this.o = 0;
                            }
                            i2 = 1;
                        }
                        this.d = i2;
                    }
                }
            } else {
                int i36 = this.k;
                if ((i36 & 2) == 0) {
                    jx2Var.G(jx2Var.c);
                } else {
                    if ((i36 & 4) == 0) {
                        while (true) {
                            if (jx2Var.a() > 0) {
                                int i37 = this.l << 8;
                                this.l = i37;
                                int iU = i37 | jx2Var.u();
                                this.l = iU;
                                if ((iU & 16777215) == 12583333) {
                                    jx2Var.G(jx2Var.b - 3);
                                    this.l = 0;
                                }
                            }
                        }
                    }
                    this.d = 1;
                }
            }
        }
    }

    @Override // defpackage.e11
    public final void d() {
        this.d = 0;
        this.l = 0;
        this.a.D(2);
        this.n = 0;
        this.o = 0;
        this.q = -2147483647;
        this.r = -1;
        this.s = 0;
        this.t = -1L;
        this.u = false;
        this.i = false;
        this.m = true;
        this.j = true;
        this.g = -9.223372036854776E18d;
        this.h = -9.223372036854776E18d;
    }

    @Override // defpackage.e11
    public final void f(int i, long j) {
        this.k = i;
        if (!this.j && (this.o != 0 || !this.m)) {
            this.i = true;
        }
        if (j != -9223372036854775807L) {
            if (this.i) {
                this.h = j;
            } else {
                this.g = j;
            }
        }
    }

    @Override // defpackage.e11
    public final void g(w71 w71Var, cl4 cl4Var) {
        cl4Var.a();
        cl4Var.b();
        this.e = cl4Var.e;
        cl4Var.b();
        this.f = w71Var.z(cl4Var.d, 1);
    }

    @Override // defpackage.e11
    public final void e(boolean z) {
    }
}
