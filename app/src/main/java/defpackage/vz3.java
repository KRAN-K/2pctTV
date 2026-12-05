package defpackage;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vz3 {
    public int[] a;
    public final t65 c;
    public ByteBuffer d;
    public byte[] e;
    public short[] f;
    public byte[] g;
    public byte[] h;
    public byte[] i;
    public final int[] j;
    public int k;
    public mh1 l;
    public Bitmap m;
    public final boolean n;
    public int o;
    public final int p;
    public final int q;
    public final int r;
    public Boolean s;
    public final int[] b = new int[256];
    public Bitmap.Config t = Bitmap.Config.ARGB_8888;

    public vz3(t65 t65Var, mh1 mh1Var, ByteBuffer byteBuffer, int i) {
        this.c = t65Var;
        this.l = new mh1();
        synchronized (this) {
            try {
                if (i <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
                }
                int iHighestOneBit = Integer.highestOneBit(i);
                int i2 = 0;
                this.o = 0;
                this.l = mh1Var;
                this.k = -1;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.d = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.d.order(ByteOrder.LITTLE_ENDIAN);
                this.n = false;
                ArrayList arrayList = mh1Var.e;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((gh1) obj).g == 3) {
                        this.n = true;
                        break;
                    }
                }
                this.p = iHighestOneBit;
                int i3 = mh1Var.f;
                this.r = i3 / iHighestOneBit;
                int i4 = mh1Var.g;
                this.q = i4 / iHighestOneBit;
                this.i = (byte[]) ((b96) this.c.T).e(i3 * i4, byte[].class);
                this.j = (int[]) ((b96) this.c.T).e(this.r * this.q, int[].class);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Bitmap a() {
        Boolean bool = this.s;
        Bitmap bitmapC = ((ju) this.c.S).c(this.r, this.q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t);
        bitmapC.setHasAlpha(true);
        return bitmapC;
    }

    public final synchronized Bitmap b() {
        try {
            if (this.l.c <= 0 || this.k < 0) {
                if (Log.isLoggable("vz3", 3)) {
                    int i = this.l.c;
                }
                this.o = 1;
            }
            int i2 = this.o;
            if (i2 != 1 && i2 != 2) {
                this.o = 0;
                if (this.e == null) {
                    this.e = (byte[]) ((b96) this.c.T).e(255, byte[].class);
                }
                gh1 gh1Var = (gh1) this.l.e.get(this.k);
                int i3 = this.k - 1;
                gh1 gh1Var2 = i3 >= 0 ? (gh1) this.l.e.get(i3) : null;
                int[] iArr = gh1Var.k;
                if (iArr == null) {
                    iArr = this.l.a;
                }
                this.a = iArr;
                if (iArr == null) {
                    Log.isLoggable("vz3", 3);
                    this.o = 1;
                    return null;
                }
                if (gh1Var.f) {
                    System.arraycopy(iArr, 0, this.b, 0, iArr.length);
                    int[] iArr2 = this.b;
                    this.a = iArr2;
                    iArr2[gh1Var.h] = 0;
                    if (gh1Var.g == 2 && this.k == 0) {
                        this.s = Boolean.TRUE;
                    }
                }
                return d(gh1Var, gh1Var2);
            }
            Log.isLoggable("vz3", 3);
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d7 A[PHI: r5
  0x01d7: PHI (r5v44 int) = (r5v38 int), (r5v46 int), (r5v46 int) binds: [B:89:0x01c3, B:91:0x01ce, B:92:0x01d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v31, types: [short] */
    /* JADX WARN: Type inference failed for: r6v33 */
    public final Bitmap d(gh1 gh1Var, gh1 gh1Var2) {
        byte b;
        int i;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        short s;
        int i6;
        Bitmap bitmap;
        int i7;
        t65 t65Var = this.c;
        byte b2 = 0;
        int[] iArr2 = this.j;
        if (gh1Var2 == null) {
            Bitmap bitmap2 = this.m;
            if (bitmap2 != null) {
                ((ju) t65Var.S).d(bitmap2);
            }
            this.m = null;
            Arrays.fill(iArr2, 0);
        }
        if (gh1Var2 != null && gh1Var2.g == 3 && this.m == null) {
            Arrays.fill(iArr2, 0);
        }
        if (gh1Var2 != null && (i6 = gh1Var2.g) > 0) {
            if (i6 == 2) {
                if (gh1Var.f) {
                    i7 = 0;
                } else {
                    mh1 mh1Var = this.l;
                    i7 = mh1Var.k;
                    if (gh1Var.k != null && mh1Var.j == gh1Var.h) {
                        i7 = 0;
                    }
                }
                int i8 = gh1Var2.d;
                int i9 = this.p;
                int i10 = i8 / i9;
                int i11 = gh1Var2.b / i9;
                int i12 = gh1Var2.c / i9;
                int i13 = gh1Var2.a / i9;
                int i14 = this.r;
                int i15 = (i11 * i14) + i13;
                int i16 = (i10 * i14) + i15;
                while (i15 < i16) {
                    int i17 = i15 + i12;
                    for (int i18 = i15; i18 < i17; i18++) {
                        iArr2[i18] = i7;
                    }
                    i15 += this.r;
                }
            } else if (i6 == 3 && (bitmap = this.m) != null) {
                int i19 = this.q;
                int i20 = this.r;
                bitmap.getPixels(iArr2, 0, i20, 0, 0, i20, i19);
            }
        }
        this.d.position(gh1Var.j);
        int i21 = gh1Var.c * gh1Var.d;
        byte[] bArr = this.i;
        if (bArr == null || bArr.length < i21) {
            this.i = (byte[]) ((b96) t65Var.T).e(i21, byte[].class);
        }
        byte[] bArr2 = this.i;
        if (this.f == null) {
            this.f = new short[4096];
        }
        short[] sArr = this.f;
        if (this.g == null) {
            this.g = new byte[4096];
        }
        byte[] bArr3 = this.g;
        if (this.h == null) {
            this.h = new byte[4097];
        }
        byte[] bArr4 = this.h;
        int i22 = this.d.get() & 255;
        int i23 = 1;
        int i24 = 1 << i22;
        int i25 = i24 + 1;
        int i26 = i24 + 2;
        int i27 = i22 + 1;
        int i28 = (1 << i27) - 1;
        int i29 = 0;
        while (i29 < i24) {
            sArr[i29] = 0;
            bArr3[i29] = (byte) i29;
            i29++;
            i23 = i23;
        }
        int i30 = i23;
        byte[] bArr5 = this.e;
        int i31 = 0;
        int i32 = 0;
        int i33 = 0;
        int i34 = 0;
        int i35 = 0;
        int i36 = 0;
        int i37 = 0;
        int i38 = 0;
        int i39 = i27;
        int i40 = i26;
        int i41 = i28;
        int i42 = -1;
        while (true) {
            if (i31 >= i21) {
                iArr2 = iArr2;
                b = b2;
                break;
            }
            if (i32 == 0) {
                i5 = -1;
                int i43 = this.d.get() & 255;
                if (i43 > 0) {
                    ByteBuffer byteBuffer = this.d;
                    byteBuffer.get(this.e, 0, Math.min(i43, byteBuffer.remaining()));
                }
                if (i43 <= 0) {
                    this.o = 3;
                    b = 0;
                    break;
                }
                i32 = i43;
                i33 = 0;
            } else {
                sArr = sArr;
                iArr2 = iArr2;
                i5 = -1;
            }
            i35 += (bArr5[i33] & 255) << i34;
            i33++;
            i32--;
            i34 += 8;
            i40 = i40;
            int i44 = i39;
            i42 = i42;
            i37 = i37;
            while (true) {
                i34 = i34;
                if (i34 < i44) {
                    i39 = i44;
                    b2 = 0;
                    break;
                }
                int i45 = i35 & i41;
                i35 >>= i44;
                i34 -= i44;
                if (i45 == i24) {
                    i44 = i27;
                    i40 = i26;
                    i41 = i28;
                    i34 = i34;
                    i42 = i5;
                } else {
                    if (i45 == i25) {
                        i39 = i44;
                        b2 = 0;
                        break;
                    }
                    int i46 = i44;
                    if (i42 == i5) {
                        bArr2[i36] = bArr3[i45];
                        i36++;
                        i31++;
                        i42 = i45;
                        i37 = i42;
                        i44 = i46;
                    } else {
                        if (i45 >= i40) {
                            bArr4[i38] = (byte) i37;
                            i38++;
                            s = i42;
                        } else {
                            s = i45;
                        }
                        while (s >= i24) {
                            bArr4[i38] = bArr3[s];
                            i38++;
                            s = sArr[s];
                        }
                        i37 = bArr3[s] & 255;
                        byte b3 = (byte) i37;
                        bArr2[i36] = b3;
                        while (true) {
                            i36++;
                            i31++;
                            if (i38 <= 0) {
                                break;
                            }
                            i38--;
                            bArr2[i36] = bArr4[i38];
                        }
                        if (i40 < 4096) {
                            sArr[i40] = (short) i42;
                            bArr3[i40] = b3;
                            i40++;
                            if ((i40 & i41) != 0 || i40 >= 4096) {
                                i44 = i46;
                            } else {
                                i44 = i46 + 1;
                                i41 += i40;
                            }
                        } else {
                            i44 = i46;
                        }
                        i42 = i45;
                    }
                    i5 = -1;
                }
            }
        }
        Arrays.fill(bArr2, i36, i21, b);
        if (gh1Var.e || this.p != i30) {
            int i47 = gh1Var.d;
            int i48 = this.p;
            int i49 = i47 / i48;
            int i50 = gh1Var.b / i48;
            int i51 = gh1Var.c / i48;
            int i52 = gh1Var.a / i48;
            boolean z = this.k == 0;
            byte[] bArr6 = this.i;
            int[] iArr3 = this.a;
            Boolean bool = this.s;
            int i53 = 8;
            int i54 = 0;
            int i55 = 1;
            int i56 = 0;
            while (i56 < i49) {
                if (gh1Var.e) {
                    if (i54 >= i49) {
                        i55++;
                        if (i55 == 2) {
                            i54 = 4;
                        } else if (i55 == 3) {
                            i53 = 4;
                            i54 = 2;
                        } else if (i55 == 4) {
                            i54 = 1;
                            i53 = 2;
                        }
                    }
                    i = i54 + i53;
                } else {
                    i = i54;
                    i54 = i56;
                }
                int i57 = i54 + i50;
                int i58 = i49;
                boolean z2 = i48 == 1;
                if (i57 < this.q) {
                    int i59 = this.r;
                    int i60 = i57 * i59;
                    int i61 = i60 + i52;
                    int i62 = i61 + i51;
                    int i63 = i60 + i59;
                    if (i63 < i62) {
                        i62 = i63;
                    }
                    i2 = i48;
                    int i64 = i56 * i48 * gh1Var.c;
                    int[] iArr4 = this.j;
                    if (z2) {
                        int i65 = i61;
                        while (i65 < i62) {
                            int i66 = i65;
                            int i67 = iArr3[bArr6[i64] & 255];
                            if (i67 != 0) {
                                iArr4[i66] = i67;
                            } else if (z && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i64 += i2;
                            i65 = i66 + 1;
                        }
                    } else {
                        int i68 = ((i62 - i61) * i2) + i64;
                        int i69 = i61;
                        while (i69 < i62) {
                            int i70 = i62;
                            int i71 = gh1Var.c;
                            int i72 = i69;
                            int i73 = i64;
                            int i74 = 0;
                            int i75 = 0;
                            int i76 = 0;
                            int i77 = 0;
                            int i78 = 0;
                            while (true) {
                                if (i73 >= this.p + i64) {
                                    i3 = i51;
                                    break;
                                }
                                byte[] bArr7 = this.i;
                                i3 = i51;
                                if (i73 >= bArr7.length || i73 >= i68) {
                                    break;
                                }
                                int i79 = this.a[bArr7[i73] & 255];
                                if (i79 != 0) {
                                    i74 += (i79 >> 24) & 255;
                                    i75 += (i79 >> 16) & 255;
                                    i76 += (i79 >> 8) & 255;
                                    i77 += i79 & 255;
                                    i78++;
                                }
                                i73++;
                                i51 = i3;
                            }
                            int i80 = i64 + i71;
                            int i81 = i80;
                            while (i81 < this.p + i80) {
                                byte[] bArr8 = this.i;
                                int i82 = i80;
                                if (i81 >= bArr8.length || i81 >= i68) {
                                    break;
                                }
                                int i83 = this.a[bArr8[i81] & 255];
                                if (i83 != 0) {
                                    i74 += (i83 >> 24) & 255;
                                    i75 += (i83 >> 16) & 255;
                                    i76 += (i83 >> 8) & 255;
                                    i77 += i83 & 255;
                                    i78++;
                                }
                                i81++;
                                i80 = i82;
                            }
                            int i84 = i78 == 0 ? 0 : ((i74 / i78) << 24) | ((i75 / i78) << 16) | ((i76 / i78) << 8) | (i77 / i78);
                            if (i84 != 0) {
                                iArr4[i72] = i84;
                            } else if (z && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i64 += i2;
                            i69 = i72 + 1;
                            i62 = i70;
                            i51 = i3;
                        }
                    }
                    i56++;
                    i54 = i;
                    i49 = i58;
                    i50 = i50;
                    i48 = i2;
                    i51 = i51;
                } else {
                    i2 = i48;
                }
                i56++;
                i54 = i;
                i49 = i58;
                i50 = i50;
                i48 = i2;
                i51 = i51;
            }
            if (this.s == null) {
                this.s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
            }
        } else {
            int i85 = gh1Var.d;
            int i86 = gh1Var.b;
            int i87 = gh1Var.c;
            int i88 = gh1Var.a;
            byte b4 = this.k == 0 ? (byte) 1 : b;
            byte[] bArr9 = this.i;
            int[] iArr5 = this.a;
            byte b5 = -1;
            for (int i89 = b; i89 < i85; i89++) {
                int i90 = this.r;
                int i91 = (i89 + i86) * i90;
                int i92 = i91 + i88;
                int i93 = i92 + i87;
                int i94 = i91 + i90;
                if (i94 < i93) {
                    i93 = i94;
                }
                int i95 = gh1Var.c * i89;
                while (i92 < i93) {
                    byte b6 = bArr9[i95];
                    int i96 = b6 & 255;
                    if (i96 != b5) {
                        int i97 = iArr5[i96];
                        if (i97 != 0) {
                            this.j[i92] = i97;
                        } else {
                            b5 = b6;
                        }
                    }
                    i95++;
                    i92++;
                }
            }
            Boolean bool2 = this.s;
            this.s = Boolean.valueOf((bool2 != null && bool2.booleanValue()) || !(this.s != null || b4 == 0 || b5 == -1));
        }
        if (this.n && ((i4 = gh1Var.g) == 0 || i4 == 1)) {
            if (this.m == null) {
                this.m = a();
            }
            Bitmap bitmap3 = this.m;
            int i98 = this.q;
            int i99 = this.r;
            iArr = iArr2;
            bitmap3.setPixels(iArr, 0, i99, 0, 0, i99, i98);
        } else {
            iArr = iArr2;
        }
        Bitmap bitmapA = a();
        int i100 = this.q;
        int i101 = this.r;
        bitmapA.setPixels(iArr, 0, i101, 0, 0, i101, i100);
        return bitmapA;
    }
}
