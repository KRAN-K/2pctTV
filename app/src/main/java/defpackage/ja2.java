package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ja2 implements u71 {
    public static final byte[] e0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] f0;
    public static final byte[] g0;
    public static final byte[] h0;
    public static final UUID i0;
    public static final Map j0;
    public boolean A;
    public long B;
    public long C;
    public long D;
    public jf4 E;
    public jf4 F;
    public boolean G;
    public boolean H;
    public int I;
    public long J;
    public long K;
    public int L;
    public int M;
    public int[] N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public long T;
    public int U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final iq0 a;
    public int a0;
    public final uw4 b;
    public byte b0;
    public final SparseArray c;
    public boolean c0;
    public final boolean d;
    public w71 d0;
    public final boolean e;
    public final o34 f;
    public final jx2 g;
    public final jx2 h;
    public final jx2 i;
    public final jx2 j;
    public final jx2 k;
    public final jx2 l;
    public final jx2 m;
    public final jx2 n;
    public final jx2 o;
    public final jx2 p;
    public ByteBuffer q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public ia2 w;
    public boolean x;
    public int y;
    public long z;

    static {
        int i = lw4.a;
        f0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(v80.c);
        g0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        h0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        i0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        sc0.p(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        sc0.p(180, map, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        j0 = Collections.unmodifiableMap(map);
    }

    public ja2(o34 o34Var, int i) {
        iq0 iq0Var = new iq0(1);
        this.s = -1L;
        this.t = -9223372036854775807L;
        this.u = -9223372036854775807L;
        this.v = -9223372036854775807L;
        this.B = -1L;
        this.C = -1L;
        this.D = -9223372036854775807L;
        this.a = iq0Var;
        iq0Var.h = new b11(this, 12);
        this.f = o34Var;
        this.d = (i & 1) == 0;
        this.e = (i & 2) == 0;
        this.b = new uw4(1);
        this.c = new SparseArray();
        this.i = new jx2(4);
        this.j = new jx2(ByteBuffer.allocate(4).putInt(-1).array());
        this.k = new jx2(4);
        this.g = new jx2(jj5.a);
        this.h = new jx2(4);
        this.l = new jx2();
        this.m = new jx2();
        this.n = new jx2(8);
        this.o = new jx2();
        this.p = new jx2();
        this.N = new int[1];
    }

    public static byte[] i(long j, long j2, String str) {
        r26.c(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (((long) i) * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (((long) i2) * 60000000);
        int i3 = (int) (j4 / 1000000);
        String str2 = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2)));
        int i4 = lw4.a;
        return str2.getBytes(v80.c);
    }

    public final void a(int i) {
        if (this.E == null || this.F == null) {
            throw nx2.a(null, "Element " + i + " must be in a Cues");
        }
    }

    public final void c(int i) {
        if (this.w != null) {
            return;
        }
        throw nx2.a(null, "Element " + i + " must be in a TrackEntry");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:227:0x0388  */
    /* JADX WARN: Code duplicated, block: B:515:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:520:0x08da  */
    /* JADX WARN: Code duplicated, block: B:521:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:524:0x08ed  */
    /* JADX WARN: Code duplicated, block: B:525:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:527:0x0900  */
    /* JADX WARN: Code duplicated, block: B:529:0x0904  */
    /* JADX WARN: Code duplicated, block: B:531:0x0909  */
    /* JADX WARN: Code duplicated, block: B:534:0x0911  */
    /* JADX WARN: Code duplicated, block: B:536:0x0916  */
    /* JADX WARN: Code duplicated, block: B:539:0x091b  */
    /* JADX WARN: Code duplicated, block: B:542:0x0929  */
    /* JADX WARN: Code duplicated, block: B:545:0x092f  */
    /* JADX WARN: Code duplicated, block: B:547:0x0935  */
    /* JADX WARN: Code duplicated, block: B:567:0x09eb  */
    /* JADX WARN: Code duplicated, block: B:569:0x0a07  */
    /* JADX WARN: Code duplicated, block: B:572:0x0a0c  */
    /* JADX WARN: Code duplicated, block: B:575:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:578:0x0a27  */
    /* JADX WARN: Code duplicated, block: B:597:0x0a74  */
    /* JADX WARN: Code duplicated, block: B:599:0x0a8e  */
    /* JADX WARN: Code duplicated, block: B:601:0x0a94  */
    /* JADX WARN: Code duplicated, block: B:617:0x0ac0  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v48, types: [ia2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53, types: [java.lang.RuntimeException] */
    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) throws nx2 {
        v71 v71Var2;
        boolean z;
        int i;
        boolean z2;
        String str;
        long j;
        int i2;
        char c;
        int iB;
        boolean z3;
        byte b;
        ja2 ja2Var;
        List listSingletonList;
        int iY;
        int i3;
        List list;
        RuntimeException runtimeException;
        Pair pair;
        String str2;
        List list2;
        String str3;
        List list3;
        ja2 ja2Var2;
        List list4;
        List list5;
        int i4;
        lc1 lc1Var;
        boolean zJ;
        int i5;
        int i6;
        int i7;
        float f;
        rc0 rc0Var;
        String str4;
        int iIntValue;
        int i8;
        byte[] bArr;
        int i9;
        int i10;
        int i11;
        String str5;
        yz5 yz5VarA;
        vq3 cnVar;
        int i12;
        ja2 ja2Var3 = this;
        ja2Var3.H = false;
        boolean z4 = true;
        while (true) {
            int i13 = -1;
            if (z4 && !ja2Var3.H) {
                iq0 iq0Var = ja2Var3.a;
                uw4 uw4Var = (uw4) iq0Var.g;
                ArrayDeque arrayDeque = iq0Var.c;
                r26.h((b11) iq0Var.h);
                while (true) {
                    hq0 hq0Var = (hq0) arrayDeque.peek();
                    if (hq0Var == null || v71Var.getPosition() < hq0Var.b) {
                        int i14 = 0;
                        if (iq0Var.d == 0) {
                            v71Var2 = v71Var;
                            int i15 = 4;
                            long jE = uw4Var.e(v71Var2, true, false, 4);
                            if (jE == -2) {
                                byte[] bArr2 = iq0Var.b;
                                v71Var2.q();
                                while (true) {
                                    v71Var2.d(i14, bArr2, i15);
                                    byte b2 = bArr2[i14];
                                    int i16 = 0;
                                    while (true) {
                                        long[] jArr = uw4.f;
                                        if (i16 >= 8) {
                                            i2 = -1;
                                        } else if ((jArr[i16] & ((long) b2)) != 0) {
                                            i2 = i16 + 1;
                                        } else {
                                            i16++;
                                        }
                                    }
                                    if (i2 == -1 || i2 > 4) {
                                        c = 44651;
                                    } else {
                                        iB = (int) uw4.b(i2, false, bArr2);
                                        Object obj = ((b11) iq0Var.h).S;
                                        if (iB != 357149030 && iB != 524531317 && iB != 475249515) {
                                            c = 44651;
                                            if (iB == 374648427) {
                                            }
                                        }
                                    }
                                    v71Var2.s(1);
                                    i14 = 0;
                                    i15 = 4;
                                }
                                v71Var2.s(i2);
                                j = iB;
                            } else {
                                j = jE;
                            }
                            z = true;
                            if (j == -1) {
                                z4 = false;
                                z2 = false;
                            } else {
                                iq0Var.e = (int) j;
                                iq0Var.d = 1;
                            }
                        } else {
                            v71Var2 = v71Var;
                            z = true;
                        }
                        if (iq0Var.d == z) {
                            iq0Var.f = uw4Var.e(v71Var2, false, z, 8);
                            iq0Var.d = 2;
                        }
                        b11 b11Var = (b11) iq0Var.h;
                        int i17 = iq0Var.e;
                        Object obj2 = b11Var.S;
                        switch (i17) {
                            case 131:
                            case 136:
                            case 155:
                            case 159:
                            case 176:
                            case 179:
                            case 186:
                            case 215:
                            case 231:
                            case 238:
                            case 241:
                            case 251:
                            case 16871:
                            case 16980:
                            case 17029:
                            case 17143:
                            case 18401:
                            case 18408:
                            case 20529:
                            case 20530:
                            case 21420:
                            case 21432:
                            case 21680:
                            case 21682:
                            case 21690:
                            case 21930:
                            case 21938:
                            case 21945:
                            case 21946:
                            case 21947:
                            case 21948:
                            case 21949:
                            case 21998:
                            case 22186:
                            case 22203:
                            case 25188:
                            case 30114:
                            case 30321:
                            case 2352003:
                            case 2807729:
                                i = 2;
                                break;
                            case 134:
                            case 17026:
                            case 21358:
                            case 2274716:
                                i = 3;
                                break;
                            case 160:
                            case 166:
                            case 174:
                            case 183:
                            case 187:
                            case 224:
                            case 225:
                            case 16868:
                            case 18407:
                            case 19899:
                            case 20532:
                            case 20533:
                            case 21936:
                            case 21968:
                            case 25152:
                            case 28032:
                            case 30113:
                            case 30320:
                            case 290298740:
                            case 357149030:
                            case 374648427:
                            case 408125543:
                            case 440786851:
                            case 475249515:
                            case 524531317:
                                i = 1;
                                break;
                            case 161:
                            case 163:
                            case 165:
                            case 16877:
                            case 16981:
                            case 18402:
                            case 21419:
                            case 25506:
                            case 30322:
                                i = 4;
                                break;
                            case 181:
                            case 17545:
                            case 21969:
                            case 21970:
                            case 21971:
                            case 21972:
                            case 21973:
                            case 21974:
                            case 21975:
                            case 21976:
                            case 21977:
                            case 21978:
                            case 30323:
                            case 30324:
                            case 30325:
                                i = 5;
                                break;
                            default:
                                i = 0;
                                break;
                        }
                        if (i == 0) {
                            v71Var2.s((int) iq0Var.f);
                            iq0Var.d = 0;
                            i13 = -1;
                        } else if (i == 1) {
                            long position = v71Var2.getPosition();
                            arrayDeque.push(new hq0(iq0Var.e, iq0Var.f + position));
                            b11 b11Var2 = (b11) iq0Var.h;
                            int i18 = iq0Var.e;
                            long j2 = iq0Var.f;
                            ja2 ja2Var4 = (ja2) b11Var2.S;
                            r26.h(ja2Var4.d0);
                            if (i18 != 160) {
                                if (i18 == 174) {
                                    ia2 ia2Var = new ia2();
                                    ia2Var.m = -1;
                                    ia2Var.n = -1;
                                    ia2Var.o = -1;
                                    ia2Var.p = -1;
                                    ia2Var.q = -1;
                                    ia2Var.r = 0;
                                    ia2Var.s = -1;
                                    ia2Var.t = 0.0f;
                                    ia2Var.u = 0.0f;
                                    ia2Var.v = 0.0f;
                                    ia2Var.w = null;
                                    ia2Var.x = -1;
                                    ia2Var.y = false;
                                    ia2Var.z = -1;
                                    ia2Var.A = -1;
                                    ia2Var.B = -1;
                                    ia2Var.C = 1000;
                                    ia2Var.D = 200;
                                    ia2Var.E = -1.0f;
                                    ia2Var.F = -1.0f;
                                    ia2Var.G = -1.0f;
                                    ia2Var.H = -1.0f;
                                    ia2Var.I = -1.0f;
                                    ia2Var.J = -1.0f;
                                    ia2Var.K = -1.0f;
                                    ia2Var.L = -1.0f;
                                    ia2Var.M = -1.0f;
                                    ia2Var.N = -1.0f;
                                    ia2Var.P = 1;
                                    ia2Var.Q = -1;
                                    ia2Var.R = 8000;
                                    ia2Var.S = 0L;
                                    ia2Var.T = 0L;
                                    ia2Var.W = true;
                                    ia2Var.X = "eng";
                                    ja2Var4.w = ia2Var;
                                } else if (i18 == 187) {
                                    z2 = false;
                                    ja2Var4.G = false;
                                } else if (i18 == 19899) {
                                    ja2Var4.y = -1;
                                    ja2Var4.z = -1L;
                                } else if (i18 == 20533) {
                                    ja2Var4.c(i18);
                                    ja2Var4.w.h = true;
                                } else if (i18 == 21968) {
                                    ja2Var4.c(i18);
                                    ja2Var4.w.y = true;
                                } else if (i18 == 408125543) {
                                    long j3 = ja2Var4.s;
                                    if (j3 != -1 && j3 != position) {
                                        throw nx2.a(null, "Multiple Segment elements not supported");
                                    }
                                    ja2Var4.s = position;
                                    ja2Var4.r = j2;
                                } else if (i18 == 475249515) {
                                    ja2Var4.E = new jf4(8);
                                    ja2Var4.F = new jf4(8);
                                } else if (i18 == 524531317 && !ja2Var4.x) {
                                    if (!ja2Var4.d || ja2Var4.B == -1) {
                                        ja2Var4.d0.A(new cn(ja2Var4.v));
                                        ja2Var4.x = true;
                                    } else {
                                        ja2Var4.A = true;
                                    }
                                }
                                z2 = false;
                            } else {
                                z2 = false;
                                ja2Var4.S = false;
                                ja2Var4.T = 0L;
                            }
                            iq0Var.d = z2 ? 1 : 0;
                        } else if (i == 2) {
                            long j4 = iq0Var.f;
                            if (j4 > 8) {
                                throw nx2.a(null, "Invalid integer size: " + iq0Var.f);
                            }
                            b11Var.C(i17, iq0Var.a(v71Var2, (int) j4));
                            z2 = false;
                            iq0Var.d = 0;
                        } else if (i == 3) {
                            long j5 = iq0Var.f;
                            if (j5 > 2147483647L) {
                                throw nx2.a(null, "String element size: " + iq0Var.f);
                            }
                            int i19 = (int) j5;
                            if (i19 == 0) {
                                str = "";
                            } else {
                                byte[] bArr3 = new byte[i19];
                                v71Var2.readFully(bArr3, 0, i19);
                                while (i19 > 0 && bArr3[i19 - 1] == 0) {
                                    i19--;
                                }
                                str = new String(bArr3, 0, i19);
                            }
                            ja2 ja2Var5 = (ja2) b11Var.S;
                            if (i17 == 134) {
                                ja2Var5.c(i17);
                                ja2Var5.w.b = str;
                            } else if (i17 != 17026) {
                                if (i17 == 21358) {
                                    ja2Var5.c(i17);
                                    ja2Var5.w.a = str;
                                } else if (i17 == 2274716) {
                                    ja2Var5.c(i17);
                                    ja2Var5.w.X = str;
                                }
                            } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                                throw nx2.a(null, "DocType " + str + " not supported");
                            }
                            z2 = false;
                            iq0Var.d = 0;
                        } else if (i == 4) {
                            b11Var.A(i17, (int) iq0Var.f, v71Var2);
                            z2 = false;
                            iq0Var.d = 0;
                        } else {
                            if (i != 5) {
                                throw nx2.a(null, "Invalid element type " + i);
                            }
                            long j6 = iq0Var.f;
                            if (j6 != 4 && j6 != 8) {
                                throw nx2.a(null, "Invalid float size: " + iq0Var.f);
                            }
                            int i20 = (int) j6;
                            long jA = iq0Var.a(v71Var2, i20);
                            double dIntBitsToFloat = i20 == 4 ? Float.intBitsToFloat((int) jA) : Double.longBitsToDouble(jA);
                            ja2 ja2Var6 = (ja2) b11Var.S;
                            if (i17 == 181) {
                                ja2Var6.c(i17);
                                ja2Var6.w.R = (int) dIntBitsToFloat;
                            } else if (i17 != 17545) {
                                switch (i17) {
                                    case 21969:
                                        ja2Var6.c(i17);
                                        ja2Var6.w.E = (float) dIntBitsToFloat;
                                        break;
                                    case 21970:
                                        ja2Var6.c(i17);
                                        ja2Var6.w.F = (float) dIntBitsToFloat;
                                        break;
                                    case 21971:
                                        ja2Var6.c(i17);
                                        ja2Var6.w.G = (float) dIntBitsToFloat;
                                        break;
                                    case 21972:
                                        ja2Var6.c(i17);
                                        ja2Var6.w.H = (float) dIntBitsToFloat;
                                        break;
                                    case 21973:
                                        ja2Var6.c(i17);
                                        ja2Var6.w.I = (float) dIntBitsToFloat;
                                        break;
                                    case 21974:
                                        ja2Var6.c(i17);
                                        ja2Var6.w.J = (float) dIntBitsToFloat;
                                        break;
                                    case 21975:
                                        ja2Var6.c(i17);
                                        ja2Var6.w.K = (float) dIntBitsToFloat;
                                        break;
                                    case 21976:
                                        ja2Var6.c(i17);
                                        ja2Var6.w.L = (float) dIntBitsToFloat;
                                        break;
                                    case 21977:
                                        ja2Var6.c(i17);
                                        ja2Var6.w.M = (float) dIntBitsToFloat;
                                        break;
                                    case 21978:
                                        ja2Var6.c(i17);
                                        ja2Var6.w.N = (float) dIntBitsToFloat;
                                        break;
                                    default:
                                        switch (i17) {
                                            case 30323:
                                                ja2Var6.c(i17);
                                                ja2Var6.w.t = (float) dIntBitsToFloat;
                                                break;
                                            case 30324:
                                                ja2Var6.c(i17);
                                                ja2Var6.w.u = (float) dIntBitsToFloat;
                                                break;
                                            case 30325:
                                                ja2Var6.c(i17);
                                                ja2Var6.w.v = (float) dIntBitsToFloat;
                                                break;
                                        }
                                        break;
                                }
                            } else {
                                ja2Var6.u = (long) dIntBitsToFloat;
                            }
                            z2 = false;
                            iq0Var.d = 0;
                        }
                    } else {
                        b11 b11Var3 = (b11) iq0Var.h;
                        int i21 = ((hq0) arrayDeque.pop()).a;
                        ja2 ja2Var7 = (ja2) b11Var3.S;
                        SparseArray sparseArray = ja2Var7.c;
                        r26.h(ja2Var7.d0);
                        if (i21 == 160) {
                            if (ja2Var7.I == 2) {
                                ia2 ia2Var2 = (ia2) sparseArray.get(ja2Var7.O);
                                ia2Var2.Y.getClass();
                                if (ja2Var7.T > 0 && "A_OPUS".equals(ia2Var2.b)) {
                                    jx2 jx2Var = ja2Var7.p;
                                    byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(ja2Var7.T).array();
                                    jx2Var.getClass();
                                    jx2Var.E(bArrArray.length, bArrArray);
                                }
                                int i22 = 0;
                                for (int i23 = 0; i23 < ja2Var7.M; i23++) {
                                    i22 += ja2Var7.N[i23];
                                }
                                int i24 = 0;
                                while (i24 < ja2Var7.M) {
                                    long j7 = ja2Var7.J + ((long) ((ia2Var2.e * i24) / 1000));
                                    int i25 = ja2Var7.Q;
                                    if (i24 == 0 && !ja2Var7.S) {
                                        i25 |= 1;
                                    }
                                    int i26 = ja2Var7.N[i24];
                                    int i27 = i22 - i26;
                                    ja2Var7.e(ia2Var2, j7, i25, i26, i27);
                                    i24++;
                                    i22 = i27;
                                }
                                z3 = false;
                                ja2Var7.I = 0;
                            }
                            v71Var2 = v71Var;
                            z2 = z3;
                        } else if (i21 == 174) {
                            ?? r3 = ja2Var7.w;
                            r26.h(r3);
                            String str6 = r3.b;
                            if (str6 == null) {
                                throw nx2.a(null, "CodecId is missing in TrackEntry element");
                            }
                            switch (str6) {
                                case "V_MPEG4/ISO/AP":
                                case "V_MPEG4/ISO/SP":
                                case "A_MS/ACM":
                                case "A_TRUEHD":
                                case "A_VORBIS":
                                case "A_MPEG/L2":
                                case "A_MPEG/L3":
                                case "V_MS/VFW/FOURCC":
                                case "S_DVBSUB":
                                case "V_MPEG4/ISO/ASP":
                                case "V_MPEG4/ISO/AVC":
                                case "S_VOBSUB":
                                case "A_DTS/LOSSLESS":
                                case "A_AAC":
                                case "A_AC3":
                                case "A_DTS":
                                case "V_AV1":
                                case "V_VP8":
                                case "V_VP9":
                                case "S_HDMV/PGS":
                                case "V_THEORA":
                                case "A_DTS/EXPRESS":
                                case "A_PCM/FLOAT/IEEE":
                                case "A_PCM/INT/BIG":
                                case "A_PCM/INT/LIT":
                                case "S_TEXT/ASS":
                                case "V_MPEGH/ISO/HEVC":
                                case "S_TEXT/WEBVTT":
                                case "S_TEXT/UTF8":
                                case "V_MPEG2":
                                case "A_EAC3":
                                case "A_FLAC":
                                case "A_OPUS":
                                    w71 w71Var = ja2Var7.d0;
                                    int i28 = r3.c;
                                    switch (str6) {
                                        case "V_MPEG4/ISO/AP":
                                            b = 0;
                                            break;
                                        case "V_MPEG4/ISO/SP":
                                            b = 1;
                                            break;
                                        case "A_MS/ACM":
                                            b = 2;
                                            break;
                                        case "A_TRUEHD":
                                            b = 3;
                                            break;
                                        case "A_VORBIS":
                                            b = 4;
                                            break;
                                        case "A_MPEG/L2":
                                            b = 5;
                                            break;
                                        case "A_MPEG/L3":
                                            b = 6;
                                            break;
                                        case "V_MS/VFW/FOURCC":
                                            b = 7;
                                            break;
                                        case "S_DVBSUB":
                                            b = 8;
                                            break;
                                        case "V_MPEG4/ISO/ASP":
                                            b = 9;
                                            break;
                                        case "V_MPEG4/ISO/AVC":
                                            b = 10;
                                            break;
                                        case "S_VOBSUB":
                                            b = 11;
                                            break;
                                        case "A_DTS/LOSSLESS":
                                            b = 12;
                                            break;
                                        case "A_AAC":
                                            b = 13;
                                            break;
                                        case "A_AC3":
                                            b = 14;
                                            break;
                                        case "A_DTS":
                                            b = 15;
                                            break;
                                        case "V_AV1":
                                            b = 16;
                                            break;
                                        case "V_VP8":
                                            b = 17;
                                            break;
                                        case "V_VP9":
                                            b = 18;
                                            break;
                                        case "S_HDMV/PGS":
                                            b = 19;
                                            break;
                                        case "V_THEORA":
                                            b = 20;
                                            break;
                                        case "A_DTS/EXPRESS":
                                            b = 21;
                                            break;
                                        case "A_PCM/FLOAT/IEEE":
                                            b = 22;
                                            break;
                                        case "A_PCM/INT/BIG":
                                            b = 23;
                                            break;
                                        case "A_PCM/INT/LIT":
                                            b = 24;
                                            break;
                                        case "S_TEXT/ASS":
                                            b = 25;
                                            break;
                                        case "V_MPEGH/ISO/HEVC":
                                            b = 26;
                                            break;
                                        case "S_TEXT/WEBVTT":
                                            b = 27;
                                            break;
                                        case "S_TEXT/UTF8":
                                            b = 28;
                                            break;
                                        case "V_MPEG2":
                                            b = 29;
                                            break;
                                        case "A_EAC3":
                                            b = 30;
                                            break;
                                        case "A_FLAC":
                                            b = 31;
                                            break;
                                        case "A_OPUS":
                                            b = 32;
                                            break;
                                        default:
                                            b = -1;
                                            break;
                                    }
                                    String str7 = "video/x-unknown";
                                    switch (b) {
                                        case 0:
                                        case 1:
                                        case 9:
                                            ja2Var = ja2Var7;
                                            byte[] bArr4 = r3.k;
                                            str7 = "video/mp4v-es";
                                            listSingletonList = bArr4 == null ? null : Collections.singletonList(bArr4);
                                            iY = -1;
                                            i3 = -1;
                                            list = listSingletonList;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null && (yz5VarA = yz5.a(new jx2(r3.O))) != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z5 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i29 = (z5 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6 || (i9 = r3.q) == i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = (r3.n * i7) / (r3.m * i9);
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f || r3.F == -1.0f || r3.G == -1.0f || r3.H == -1.0f || r3.I == -1.0f || r3.J == -1.0f || r3.K == -1.0f || r3.L == -1.0f || r3.M == -1.0f || r3.N == -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        byte[] bArr5 = new byte[25];
                                                        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr5).order(ByteOrder.LITTLE_ENDIAN);
                                                        byteBufferOrder.put((byte) 0);
                                                        byteBufferOrder.putShort((short) ((r3.E * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((r3.F * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((r3.G * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((r3.H * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((r3.I * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((r3.J * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((r3.K * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((r3.L * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) (r3.M + 0.5f));
                                                        byteBufferOrder.putShort((short) (r3.N + 0.5f));
                                                        byteBufferOrder.putShort((short) r3.C);
                                                        byteBufferOrder.putShort((short) r3.D);
                                                        bArr = bArr5;
                                                    }
                                                    int i30 = r3.z;
                                                    int i31 = r3.B;
                                                    int i32 = r3.A;
                                                    int i33 = r3.o;
                                                    rc0Var = new rc0(i30, i31, i32, i33, i33, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null && map.containsKey(str4)) {
                                                    iIntValue = ((Integer) map.get(r3.a)).intValue();
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0 || Float.compare(r3.t, 0.0f) != 0 || Float.compare(r3.u, 0.0f) != 0) {
                                                    i8 = iIntValue;
                                                } else if (Float.compare(r3.v, 0.0f) == 0) {
                                                    i8 = 0;
                                                } else if (Float.compare(r3.v, 90.0f) == 0) {
                                                    i8 = 90;
                                                } else if (Float.compare(r3.v, -180.0f) == 0 || Float.compare(r3.v, 180.0f) == 0) {
                                                    i8 = 180;
                                                } else if (Float.compare(r3.v, -90.0f) == 0) {
                                                    i8 = 270;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7) && !"text/x-ssa".equals(str7) && !"text/vtt".equals(str7) && !"application/vobsub".equals(str7) && !"application/pgs".equals(str7) && !"application/dvbsubs".equals(str7)) {
                                                    throw nx2.a(null, "Unexpected MIME type.");
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null && !map.containsKey(str5)) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i29;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var = new mc1(lc1Var);
                                            dj4 dj4VarZ = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ;
                                            dj4VarZ.d(mc1Var);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 2:
                                            ja2Var = ja2Var7;
                                            jx2 jx2Var2 = new jx2(r3.a(r3.b));
                                            try {
                                                int iN = jx2Var2.n();
                                                if (iN != 1) {
                                                    if (iN == 65534) {
                                                        jx2Var2.G(24);
                                                        long jO = jx2Var2.o();
                                                        UUID uuid = i0;
                                                        if (jO != uuid.getMostSignificantBits() || jx2Var2.o() != uuid.getLeastSignificantBits()) {
                                                        }
                                                        str7 = "audio/x-unknown";
                                                        iY = -1;
                                                        i3 = -1;
                                                        list = null;
                                                        str2 = null;
                                                        list5 = list;
                                                        if (r3.O != null) {
                                                            str2 = yz5VarA.S;
                                                            str7 = "video/dolby-vision";
                                                        }
                                                        boolean z6 = r3.W;
                                                        if (r3.V) {
                                                            i4 = 2;
                                                        } else {
                                                            i4 = 0;
                                                        }
                                                        int i210 = (z6 ? 1 : 0) | i4;
                                                        lc1Var = new lc1();
                                                        zJ = nl2.j(str7);
                                                        Map map2 = j0;
                                                        if (zJ) {
                                                            lc1Var.z = r3.P;
                                                            lc1Var.A = r3.R;
                                                            lc1Var.B = iY;
                                                            i5 = 1;
                                                        } else if (nl2.m(str7)) {
                                                            if (r3.r == 0) {
                                                                i10 = r3.p;
                                                                i6 = -1;
                                                                if (i10 == -1) {
                                                                    i10 = r3.m;
                                                                }
                                                                r3.p = i10;
                                                                i11 = r3.q;
                                                                if (i11 == -1) {
                                                                    i11 = r3.n;
                                                                }
                                                                r3.q = i11;
                                                            } else {
                                                                i6 = -1;
                                                            }
                                                            i7 = r3.p;
                                                            if (i7 != i6) {
                                                                f = -1.0f;
                                                            } else {
                                                                f = -1.0f;
                                                            }
                                                            if (r3.y) {
                                                                if (r3.E != -1.0f) {
                                                                    bArr = null;
                                                                } else {
                                                                    bArr = null;
                                                                }
                                                                int i34 = r3.z;
                                                                int i35 = r3.B;
                                                                int i36 = r3.A;
                                                                int i37 = r3.o;
                                                                rc0Var = new rc0(i34, i35, i36, i37, i37, bArr);
                                                            } else {
                                                                rc0Var = null;
                                                            }
                                                            str4 = r3.a;
                                                            if (str4 == null) {
                                                                iIntValue = -1;
                                                            } else {
                                                                iIntValue = -1;
                                                            }
                                                            if (r3.s == 0) {
                                                                i8 = iIntValue;
                                                            } else {
                                                                i8 = iIntValue;
                                                            }
                                                            lc1Var.r = r3.m;
                                                            lc1Var.s = r3.n;
                                                            lc1Var.v = f;
                                                            lc1Var.u = i8;
                                                            lc1Var.w = r3.w;
                                                            lc1Var.x = r3.x;
                                                            lc1Var.y = rc0Var;
                                                            i5 = 2;
                                                        } else {
                                                            if ("application/x-subrip".equals(str7)) {
                                                            }
                                                            i5 = 3;
                                                        }
                                                        str5 = r3.a;
                                                        if (str5 != null) {
                                                            lc1Var.b = r3.a;
                                                        }
                                                        lc1Var.a = Integer.toString(i28);
                                                        lc1Var.l = nl2.n(str7);
                                                        lc1Var.m = i3;
                                                        lc1Var.d = r3.X;
                                                        lc1Var.e = i210;
                                                        lc1Var.o = list5;
                                                        lc1Var.i = str2;
                                                        lc1Var.p = r3.l;
                                                        mc1 mc1Var2 = new mc1(lc1Var);
                                                        dj4 dj4VarZ2 = w71Var.z(r3.c, i5);
                                                        r3.Y = dj4VarZ2;
                                                        dj4VarZ2.d(mc1Var2);
                                                        sparseArray.put(r3.c, r3);
                                                        ja2Var7 = ja2Var;
                                                    }
                                                    qi5.g("Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                                    str7 = "audio/x-unknown";
                                                    iY = -1;
                                                    i3 = -1;
                                                    list = null;
                                                    str2 = null;
                                                    list5 = list;
                                                    if (r3.O != null) {
                                                        str2 = yz5VarA.S;
                                                        str7 = "video/dolby-vision";
                                                    }
                                                    boolean z7 = r3.W;
                                                    if (r3.V) {
                                                        i4 = 2;
                                                    } else {
                                                        i4 = 0;
                                                    }
                                                    int i211 = (z7 ? 1 : 0) | i4;
                                                    lc1Var = new lc1();
                                                    zJ = nl2.j(str7);
                                                    Map map3 = j0;
                                                    if (zJ) {
                                                        lc1Var.z = r3.P;
                                                        lc1Var.A = r3.R;
                                                        lc1Var.B = iY;
                                                        i5 = 1;
                                                    } else if (nl2.m(str7)) {
                                                        if (r3.r == 0) {
                                                            i10 = r3.p;
                                                            i6 = -1;
                                                            if (i10 == -1) {
                                                                i10 = r3.m;
                                                            }
                                                            r3.p = i10;
                                                            i11 = r3.q;
                                                            if (i11 == -1) {
                                                                i11 = r3.n;
                                                            }
                                                            r3.q = i11;
                                                        } else {
                                                            i6 = -1;
                                                        }
                                                        i7 = r3.p;
                                                        if (i7 != i6) {
                                                            f = -1.0f;
                                                        } else {
                                                            f = -1.0f;
                                                        }
                                                        if (r3.y) {
                                                            if (r3.E != -1.0f) {
                                                                bArr = null;
                                                            } else {
                                                                bArr = null;
                                                            }
                                                            int i38 = r3.z;
                                                            int i39 = r3.B;
                                                            int i310 = r3.A;
                                                            int i311 = r3.o;
                                                            rc0Var = new rc0(i38, i39, i310, i311, i311, bArr);
                                                        } else {
                                                            rc0Var = null;
                                                        }
                                                        str4 = r3.a;
                                                        if (str4 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (r3.s == 0) {
                                                            i8 = iIntValue;
                                                        } else {
                                                            i8 = iIntValue;
                                                        }
                                                        lc1Var.r = r3.m;
                                                        lc1Var.s = r3.n;
                                                        lc1Var.v = f;
                                                        lc1Var.u = i8;
                                                        lc1Var.w = r3.w;
                                                        lc1Var.x = r3.x;
                                                        lc1Var.y = rc0Var;
                                                        i5 = 2;
                                                    } else {
                                                        if ("application/x-subrip".equals(str7)) {
                                                        }
                                                        i5 = 3;
                                                    }
                                                    str5 = r3.a;
                                                    if (str5 != null) {
                                                        lc1Var.b = r3.a;
                                                    }
                                                    lc1Var.a = Integer.toString(i28);
                                                    lc1Var.l = nl2.n(str7);
                                                    lc1Var.m = i3;
                                                    lc1Var.d = r3.X;
                                                    lc1Var.e = i211;
                                                    lc1Var.o = list5;
                                                    lc1Var.i = str2;
                                                    lc1Var.p = r3.l;
                                                    mc1 mc1Var3 = new mc1(lc1Var);
                                                    dj4 dj4VarZ3 = w71Var.z(r3.c, i5);
                                                    r3.Y = dj4VarZ3;
                                                    dj4VarZ3.d(mc1Var3);
                                                    sparseArray.put(r3.c, r3);
                                                    ja2Var7 = ja2Var;
                                                    break;
                                                }
                                                iY = lw4.y(r3.Q);
                                                if (iY == 0) {
                                                    qi5.g("Unsupported PCM bit depth: " + r3.Q + ". Setting mimeType to audio/x-unknown");
                                                    str7 = "audio/x-unknown";
                                                    iY = -1;
                                                } else {
                                                    str7 = "audio/raw";
                                                }
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (r3.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z8 = r3.W;
                                                if (r3.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i212 = (z8 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map4 = j0;
                                                if (zJ) {
                                                    lc1Var.z = r3.P;
                                                    lc1Var.A = r3.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (r3.r == 0) {
                                                        i10 = r3.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = r3.m;
                                                        }
                                                        r3.p = i10;
                                                        i11 = r3.q;
                                                        if (i11 == -1) {
                                                            i11 = r3.n;
                                                        }
                                                        r3.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = r3.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (r3.y) {
                                                        if (r3.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i312 = r3.z;
                                                        int i313 = r3.B;
                                                        int i314 = r3.A;
                                                        int i315 = r3.o;
                                                        rc0Var = new rc0(i312, i313, i314, i315, i315, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = r3.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r3.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = r3.m;
                                                    lc1Var.s = r3.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = r3.w;
                                                    lc1Var.x = r3.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = r3.a;
                                                if (str5 != null) {
                                                    lc1Var.b = r3.a;
                                                }
                                                lc1Var.a = Integer.toString(i28);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = r3.X;
                                                lc1Var.e = i212;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = r3.l;
                                                mc1 mc1Var4 = new mc1(lc1Var);
                                                dj4 dj4VarZ4 = w71Var.z(r3.c, i5);
                                                r3.Y = dj4VarZ4;
                                                dj4VarZ4.d(mc1Var4);
                                                sparseArray.put(r3.c, r3);
                                                ja2Var7 = ja2Var;
                                            } catch (ArrayIndexOutOfBoundsException unused) {
                                                throw nx2.a(null, "Error parsing MS/ACM codec private");
                                            }
                                            break;
                                        case 3:
                                            ja2Var = ja2Var7;
                                            r3.U = new wk4();
                                            str7 = "audio/true-hd";
                                            iY = -1;
                                            i3 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z9 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i213 = (z9 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map5 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i316 = r3.z;
                                                    int i317 = r3.B;
                                                    int i318 = r3.A;
                                                    int i319 = r3.o;
                                                    rc0Var = new rc0(i316, i317, i318, i319, i319, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i213;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var5 = new mc1(lc1Var);
                                            dj4 dj4VarZ5 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ5;
                                            dj4VarZ5.d(mc1Var5);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 4:
                                            byte[] bArrA = r3.a(str6);
                                            try {
                                                try {
                                                    if (bArrA[0] != 2) {
                                                        throw nx2.a(null, "Error parsing vorbis codec private");
                                                    }
                                                    int i40 = 0;
                                                    int i41 = 1;
                                                    while (true) {
                                                        int i42 = bArrA[i41] & 255;
                                                        if (i42 != 255) {
                                                            int i43 = i41 + 1;
                                                            int i44 = i40 + i42;
                                                            ja2Var = ja2Var7;
                                                            int i45 = 0;
                                                            while (true) {
                                                                int i46 = bArrA[i43] & 255;
                                                                if (i46 != 255) {
                                                                    int i47 = i43 + 1;
                                                                    int i48 = i45 + i46;
                                                                    if (bArrA[i47] != 1) {
                                                                        throw nx2.a(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    byte[] bArr6 = new byte[i44];
                                                                    System.arraycopy(bArrA, i47, bArr6, 0, i44);
                                                                    int i49 = i47 + i44;
                                                                    if (bArrA[i49] != 3) {
                                                                        throw nx2.a(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    int i50 = i49 + i48;
                                                                    if (bArrA[i50] != 5) {
                                                                        throw nx2.a(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    byte[] bArr7 = new byte[bArrA.length - i50];
                                                                    System.arraycopy(bArrA, i50, bArr7, 0, bArrA.length - i50);
                                                                    ArrayList arrayList = new ArrayList(2);
                                                                    arrayList.add(bArr6);
                                                                    arrayList.add(bArr7);
                                                                    str7 = "audio/vorbis";
                                                                    i3 = 8192;
                                                                    list = arrayList;
                                                                    iY = -1;
                                                                    str2 = null;
                                                                    list5 = list;
                                                                    if (r3.O != null) {
                                                                        str2 = yz5VarA.S;
                                                                        str7 = "video/dolby-vision";
                                                                    }
                                                                    boolean z10 = r3.W;
                                                                    if (r3.V) {
                                                                        i4 = 2;
                                                                    } else {
                                                                        i4 = 0;
                                                                    }
                                                                    int i214 = (z10 ? 1 : 0) | i4;
                                                                    lc1Var = new lc1();
                                                                    zJ = nl2.j(str7);
                                                                    Map map6 = j0;
                                                                    if (zJ) {
                                                                        lc1Var.z = r3.P;
                                                                        lc1Var.A = r3.R;
                                                                        lc1Var.B = iY;
                                                                        i5 = 1;
                                                                    } else if (nl2.m(str7)) {
                                                                        if (r3.r == 0) {
                                                                            i10 = r3.p;
                                                                            i6 = -1;
                                                                            if (i10 == -1) {
                                                                                i10 = r3.m;
                                                                            }
                                                                            r3.p = i10;
                                                                            i11 = r3.q;
                                                                            if (i11 == -1) {
                                                                                i11 = r3.n;
                                                                            }
                                                                            r3.q = i11;
                                                                        } else {
                                                                            i6 = -1;
                                                                        }
                                                                        i7 = r3.p;
                                                                        if (i7 != i6) {
                                                                            f = -1.0f;
                                                                        } else {
                                                                            f = -1.0f;
                                                                        }
                                                                        if (r3.y) {
                                                                            if (r3.E != -1.0f) {
                                                                                bArr = null;
                                                                            } else {
                                                                                bArr = null;
                                                                            }
                                                                            int i3110 = r3.z;
                                                                            int i3111 = r3.B;
                                                                            int i3112 = r3.A;
                                                                            int i3113 = r3.o;
                                                                            rc0Var = new rc0(i3110, i3111, i3112, i3113, i3113, bArr);
                                                                        } else {
                                                                            rc0Var = null;
                                                                        }
                                                                        str4 = r3.a;
                                                                        if (str4 == null) {
                                                                            iIntValue = -1;
                                                                        } else {
                                                                            iIntValue = -1;
                                                                        }
                                                                        if (r3.s == 0) {
                                                                            i8 = iIntValue;
                                                                        } else {
                                                                            i8 = iIntValue;
                                                                        }
                                                                        lc1Var.r = r3.m;
                                                                        lc1Var.s = r3.n;
                                                                        lc1Var.v = f;
                                                                        lc1Var.u = i8;
                                                                        lc1Var.w = r3.w;
                                                                        lc1Var.x = r3.x;
                                                                        lc1Var.y = rc0Var;
                                                                        i5 = 2;
                                                                    } else {
                                                                        if ("application/x-subrip".equals(str7)) {
                                                                        }
                                                                        i5 = 3;
                                                                    }
                                                                    str5 = r3.a;
                                                                    if (str5 != null) {
                                                                        lc1Var.b = r3.a;
                                                                    }
                                                                    lc1Var.a = Integer.toString(i28);
                                                                    lc1Var.l = nl2.n(str7);
                                                                    lc1Var.m = i3;
                                                                    lc1Var.d = r3.X;
                                                                    lc1Var.e = i214;
                                                                    lc1Var.o = list5;
                                                                    lc1Var.i = str2;
                                                                    lc1Var.p = r3.l;
                                                                    mc1 mc1Var6 = new mc1(lc1Var);
                                                                    dj4 dj4VarZ6 = w71Var.z(r3.c, i5);
                                                                    r3.Y = dj4VarZ6;
                                                                    dj4VarZ6.d(mc1Var6);
                                                                    sparseArray.put(r3.c, r3);
                                                                    ja2Var7 = ja2Var;
                                                                } else {
                                                                    i45 += 255;
                                                                    i43++;
                                                                }
                                                            }
                                                        } else {
                                                            i40 += 255;
                                                            i41++;
                                                        }
                                                    }
                                                } catch (ArrayIndexOutOfBoundsException unused2) {
                                                    throw nx2.a(r3, "Error parsing vorbis codec private");
                                                }
                                            } catch (ArrayIndexOutOfBoundsException unused3) {
                                                r3 = 0;
                                            }
                                            break;
                                        case 5:
                                            str7 = "audio/mpeg-L2";
                                            ja2Var = ja2Var7;
                                            iY = -1;
                                            i3 = 4096;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z11 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i215 = (z11 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map7 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3114 = r3.z;
                                                    int i3115 = r3.B;
                                                    int i3116 = r3.A;
                                                    int i3117 = r3.o;
                                                    rc0Var = new rc0(i3114, i3115, i3116, i3117, i3117, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i215;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var7 = new mc1(lc1Var);
                                            dj4 dj4VarZ7 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ7;
                                            dj4VarZ7.d(mc1Var7);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 6:
                                            str7 = "audio/mpeg";
                                            ja2Var = ja2Var7;
                                            iY = -1;
                                            i3 = 4096;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z12 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i216 = (z12 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map8 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3118 = r3.z;
                                                    int i3119 = r3.B;
                                                    int i31110 = r3.A;
                                                    int i31111 = r3.o;
                                                    rc0Var = new rc0(i3118, i3119, i31110, i31111, i31111, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i216;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var8 = new mc1(lc1Var);
                                            dj4 dj4VarZ8 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ8;
                                            dj4VarZ8.d(mc1Var8);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 7:
                                            jx2 jx2Var3 = new jx2(r3.a(r3.b));
                                            try {
                                                jx2Var3.H(16);
                                                long jL = jx2Var3.l();
                                                if (jL == 1482049860) {
                                                    runtimeException = null;
                                                    try {
                                                        pair = new Pair("video/divx", null);
                                                        str2 = null;
                                                    } catch (ArrayIndexOutOfBoundsException unused4) {
                                                    }
                                                } else {
                                                    if (jL == 859189832) {
                                                        pair = new Pair("video/3gpp", null);
                                                    } else {
                                                        if (jL == 826496599) {
                                                            int i51 = jx2Var3.b + 20;
                                                            byte[] bArr8 = jx2Var3.a;
                                                            while (true) {
                                                                if (i51 < bArr8.length - 4) {
                                                                    if (bArr8[i51] == 0 && bArr8[i51 + 1] == 0 && bArr8[i51 + 2] == 1) {
                                                                        if (bArr8[i51 + 3] == 15) {
                                                                            pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr8, i51, bArr8.length)));
                                                                        }
                                                                    }
                                                                    i51++;
                                                                } else {
                                                                    try {
                                                                        throw nx2.a(null, "Failed to find FourCC VC1 initialization data");
                                                                    } catch (ArrayIndexOutOfBoundsException unused5) {
                                                                        runtimeException = null;
                                                                    }
                                                                }
                                                                throw nx2.a(runtimeException, "Error parsing FourCC private data");
                                                            }
                                                        }
                                                        qi5.g("Unknown FourCC. Setting mimeType to video/x-unknown");
                                                        str2 = null;
                                                        pair = new Pair("video/x-unknown", null);
                                                    }
                                                    str2 = null;
                                                }
                                                str7 = (String) pair.first;
                                                ja2Var = ja2Var7;
                                                list2 = (List) pair.second;
                                                iY = -1;
                                                i3 = -1;
                                                list5 = list2;
                                                if (r3.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z13 = r3.W;
                                                if (r3.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i217 = (z13 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map9 = j0;
                                                if (zJ) {
                                                    lc1Var.z = r3.P;
                                                    lc1Var.A = r3.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (r3.r == 0) {
                                                        i10 = r3.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = r3.m;
                                                        }
                                                        r3.p = i10;
                                                        i11 = r3.q;
                                                        if (i11 == -1) {
                                                            i11 = r3.n;
                                                        }
                                                        r3.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = r3.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (r3.y) {
                                                        if (r3.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i31112 = r3.z;
                                                        int i31113 = r3.B;
                                                        int i31114 = r3.A;
                                                        int i31115 = r3.o;
                                                        rc0Var = new rc0(i31112, i31113, i31114, i31115, i31115, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = r3.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r3.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = r3.m;
                                                    lc1Var.s = r3.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = r3.w;
                                                    lc1Var.x = r3.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = r3.a;
                                                if (str5 != null) {
                                                    lc1Var.b = r3.a;
                                                }
                                                lc1Var.a = Integer.toString(i28);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = r3.X;
                                                lc1Var.e = i217;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = r3.l;
                                                mc1 mc1Var9 = new mc1(lc1Var);
                                                dj4 dj4VarZ9 = w71Var.z(r3.c, i5);
                                                r3.Y = dj4VarZ9;
                                                dj4VarZ9.d(mc1Var9);
                                                sparseArray.put(r3.c, r3);
                                                ja2Var7 = ja2Var;
                                            } catch (ArrayIndexOutOfBoundsException unused6) {
                                                runtimeException = null;
                                            }
                                            break;
                                        case 8:
                                            byte[] bArr9 = new byte[4];
                                            System.arraycopy(r3.a(str6), 0, bArr9, 0, 4);
                                            listSingletonList = st1.q(bArr9);
                                            ja2Var = ja2Var7;
                                            str7 = "application/dvbsubs";
                                            iY = -1;
                                            i3 = -1;
                                            list = listSingletonList;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z14 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i218 = (z14 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map10 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i31116 = r3.z;
                                                    int i31117 = r3.B;
                                                    int i31118 = r3.A;
                                                    int i31119 = r3.o;
                                                    rc0Var = new rc0(i31116, i31117, i31118, i31119, i31119, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i218;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var10 = new mc1(lc1Var);
                                            dj4 dj4VarZ10 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ10;
                                            dj4VarZ10.d(mc1Var10);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 10:
                                            an anVarA = an.a(new jx2(r3.a(r3.b)));
                                            ArrayList arrayList2 = anVarA.a;
                                            r3.Z = anVarA.b;
                                            str3 = anVarA.l;
                                            str7 = "video/avc";
                                            list4 = arrayList2;
                                            str2 = str3;
                                            ja2Var = ja2Var7;
                                            list2 = list4;
                                            iY = -1;
                                            i3 = -1;
                                            list5 = list2;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z15 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i219 = (z15 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map11 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311110 = r3.z;
                                                    int i311111 = r3.B;
                                                    int i311112 = r3.A;
                                                    int i311113 = r3.o;
                                                    rc0Var = new rc0(i311110, i311111, i311112, i311113, i311113, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i219;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var11 = new mc1(lc1Var);
                                            dj4 dj4VarZ11 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ11;
                                            dj4VarZ11.d(mc1Var11);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 11:
                                            listSingletonList = st1.q(r3.a(str6));
                                            ja2Var = ja2Var7;
                                            str7 = "application/vobsub";
                                            iY = -1;
                                            i3 = -1;
                                            list = listSingletonList;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z16 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i2110 = (z16 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map12 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311114 = r3.z;
                                                    int i311115 = r3.B;
                                                    int i311116 = r3.A;
                                                    int i311117 = r3.o;
                                                    rc0Var = new rc0(i311114, i311115, i311116, i311117, i311117, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i2110;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var12 = new mc1(lc1Var);
                                            dj4 dj4VarZ12 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ12;
                                            dj4VarZ12.d(mc1Var12);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 12:
                                            str7 = "audio/vnd.dts.hd";
                                            ja2Var = ja2Var7;
                                            iY = -1;
                                            i3 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z17 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i2111 = (z17 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map13 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311118 = r3.z;
                                                    int i311119 = r3.B;
                                                    int i3111110 = r3.A;
                                                    int i3111111 = r3.o;
                                                    rc0Var = new rc0(i311118, i311119, i3111110, i3111111, i3111111, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i2111;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var13 = new mc1(lc1Var);
                                            dj4 dj4VarZ13 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ13;
                                            dj4VarZ13.d(mc1Var13);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 13:
                                            List listSingletonList2 = Collections.singletonList(r3.a(str6));
                                            f fVarE = s55.e(r3.k);
                                            r3.R = fVarE.b;
                                            r3.P = fVarE.c;
                                            str7 = "audio/mp4a-latm";
                                            ja2Var = ja2Var7;
                                            str2 = fVarE.a;
                                            i3 = -1;
                                            list3 = listSingletonList2;
                                            iY = -1;
                                            list5 = list3;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z18 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i2112 = (z18 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map14 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3111112 = r3.z;
                                                    int i3111113 = r3.B;
                                                    int i3111114 = r3.A;
                                                    int i3111115 = r3.o;
                                                    rc0Var = new rc0(i3111112, i3111113, i3111114, i3111115, i3111115, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i2112;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var14 = new mc1(lc1Var);
                                            dj4 dj4VarZ14 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ14;
                                            dj4VarZ14.d(mc1Var14);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 14:
                                            str7 = "audio/ac3";
                                            ja2Var = ja2Var7;
                                            iY = -1;
                                            i3 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z19 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i2113 = (z19 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map15 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3111116 = r3.z;
                                                    int i3111117 = r3.B;
                                                    int i3111118 = r3.A;
                                                    int i3111119 = r3.o;
                                                    rc0Var = new rc0(i3111116, i3111117, i3111118, i3111119, i3111119, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i2113;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var15 = new mc1(lc1Var);
                                            dj4 dj4VarZ15 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ15;
                                            dj4VarZ15.d(mc1Var15);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 15:
                                        case 21:
                                            str7 = "audio/vnd.dts";
                                            ja2Var = ja2Var7;
                                            iY = -1;
                                            i3 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z110 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i2114 = (z110 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map16 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i31111110 = r3.z;
                                                    int i31111111 = r3.B;
                                                    int i31111112 = r3.A;
                                                    int i31111113 = r3.o;
                                                    rc0Var = new rc0(i31111110, i31111111, i31111112, i31111113, i31111113, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i2114;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var16 = new mc1(lc1Var);
                                            dj4 dj4VarZ16 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ16;
                                            dj4VarZ16.d(mc1Var16);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 16:
                                            str7 = "video/av01";
                                            ja2Var = ja2Var7;
                                            iY = -1;
                                            i3 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z111 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i2115 = (z111 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map17 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i31111114 = r3.z;
                                                    int i31111115 = r3.B;
                                                    int i31111116 = r3.A;
                                                    int i31111117 = r3.o;
                                                    rc0Var = new rc0(i31111114, i31111115, i31111116, i31111117, i31111117, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i2115;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var17 = new mc1(lc1Var);
                                            dj4 dj4VarZ17 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ17;
                                            dj4VarZ17.d(mc1Var17);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 17:
                                            str7 = "video/x-vnd.on2.vp8";
                                            ja2Var = ja2Var7;
                                            iY = -1;
                                            i3 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z112 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i2116 = (z112 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map18 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i31111118 = r3.z;
                                                    int i31111119 = r3.B;
                                                    int i311111110 = r3.A;
                                                    int i311111111 = r3.o;
                                                    rc0Var = new rc0(i31111118, i31111119, i311111110, i311111111, i311111111, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i2116;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var18 = new mc1(lc1Var);
                                            dj4 dj4VarZ18 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ18;
                                            dj4VarZ18.d(mc1Var18);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 18:
                                            str7 = "video/x-vnd.on2.vp9";
                                            ja2Var = ja2Var7;
                                            iY = -1;
                                            i3 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z113 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i2117 = (z113 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map19 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311111112 = r3.z;
                                                    int i311111113 = r3.B;
                                                    int i311111114 = r3.A;
                                                    int i311111115 = r3.o;
                                                    rc0Var = new rc0(i311111112, i311111113, i311111114, i311111115, i311111115, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i2117;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var19 = new mc1(lc1Var);
                                            dj4 dj4VarZ19 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ19;
                                            dj4VarZ19.d(mc1Var19);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                                            ja2Var = ja2Var7;
                                            str7 = "application/pgs";
                                            iY = -1;
                                            i3 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z114 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i2118 = (z114 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map110 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311111116 = r3.z;
                                                    int i311111117 = r3.B;
                                                    int i311111118 = r3.A;
                                                    int i311111119 = r3.o;
                                                    rc0Var = new rc0(i311111116, i311111117, i311111118, i311111119, i311111119, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i2118;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var110 = new mc1(lc1Var);
                                            dj4 dj4VarZ110 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ110;
                                            dj4VarZ110.d(mc1Var110);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 20:
                                            ja2Var = ja2Var7;
                                            iY = -1;
                                            i3 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z115 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i2119 = (z115 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map111 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3111111110 = r3.z;
                                                    int i3111111111 = r3.B;
                                                    int i3111111112 = r3.A;
                                                    int i3111111113 = r3.o;
                                                    rc0Var = new rc0(i3111111110, i3111111111, i3111111112, i3111111113, i3111111113, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i2119;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var111 = new mc1(lc1Var);
                                            dj4 dj4VarZ111 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ111;
                                            dj4VarZ111.d(mc1Var111);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 22:
                                            ja2Var2 = ja2Var7;
                                            if (r3.Q == 32) {
                                                ja2Var = ja2Var2;
                                                str7 = "audio/raw";
                                                iY = 4;
                                            } else {
                                                qi5.g("Unsupported floating point PCM bit depth: " + r3.Q + ". Setting mimeType to audio/x-unknown");
                                                ja2Var = ja2Var2;
                                                str7 = "audio/x-unknown";
                                                iY = -1;
                                            }
                                            i3 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z116 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i21110 = (z116 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map112 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3111111114 = r3.z;
                                                    int i3111111115 = r3.B;
                                                    int i3111111116 = r3.A;
                                                    int i3111111117 = r3.o;
                                                    rc0Var = new rc0(i3111111114, i3111111115, i3111111116, i3111111117, i3111111117, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i21110;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var112 = new mc1(lc1Var);
                                            dj4 dj4VarZ112 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ112;
                                            dj4VarZ112.d(mc1Var112);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 23:
                                            ja2Var2 = ja2Var7;
                                            int i52 = r3.Q;
                                            if (i52 == 8) {
                                                ja2Var = ja2Var2;
                                                str7 = "audio/raw";
                                                iY = 3;
                                            } else {
                                                if (i52 == 16) {
                                                    iY = 268435456;
                                                } else if (i52 == 24) {
                                                    iY = 1342177280;
                                                } else if (i52 == 32) {
                                                    iY = 1610612736;
                                                } else {
                                                    qi5.g("Unsupported big endian PCM bit depth: " + r3.Q + ". Setting mimeType to audio/x-unknown");
                                                    ja2Var = ja2Var2;
                                                    str7 = "audio/x-unknown";
                                                    iY = -1;
                                                }
                                                ja2Var = ja2Var2;
                                                str7 = "audio/raw";
                                            }
                                            i3 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z117 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i21111 = (z117 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map113 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3111111118 = r3.z;
                                                    int i3111111119 = r3.B;
                                                    int i31111111110 = r3.A;
                                                    int i31111111111 = r3.o;
                                                    rc0Var = new rc0(i3111111118, i3111111119, i31111111110, i31111111111, i31111111111, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i21111;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var113 = new mc1(lc1Var);
                                            dj4 dj4VarZ113 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ113;
                                            dj4VarZ113.d(mc1Var113);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                                            ja2Var2 = ja2Var7;
                                            iY = lw4.y(r3.Q);
                                            if (iY == 0) {
                                                qi5.g("Unsupported little endian PCM bit depth: " + r3.Q + ". Setting mimeType to audio/x-unknown");
                                                ja2Var = ja2Var2;
                                                str7 = "audio/x-unknown";
                                                iY = -1;
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (r3.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z118 = r3.W;
                                                if (r3.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i21112 = (z118 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map114 = j0;
                                                if (zJ) {
                                                    lc1Var.z = r3.P;
                                                    lc1Var.A = r3.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (r3.r == 0) {
                                                        i10 = r3.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = r3.m;
                                                        }
                                                        r3.p = i10;
                                                        i11 = r3.q;
                                                        if (i11 == -1) {
                                                            i11 = r3.n;
                                                        }
                                                        r3.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = r3.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (r3.y) {
                                                        if (r3.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i31111111112 = r3.z;
                                                        int i31111111113 = r3.B;
                                                        int i31111111114 = r3.A;
                                                        int i31111111115 = r3.o;
                                                        rc0Var = new rc0(i31111111112, i31111111113, i31111111114, i31111111115, i31111111115, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = r3.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r3.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = r3.m;
                                                    lc1Var.s = r3.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = r3.w;
                                                    lc1Var.x = r3.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = r3.a;
                                                if (str5 != null) {
                                                    lc1Var.b = r3.a;
                                                }
                                                lc1Var.a = Integer.toString(i28);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = r3.X;
                                                lc1Var.e = i21112;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = r3.l;
                                                mc1 mc1Var114 = new mc1(lc1Var);
                                                dj4 dj4VarZ114 = w71Var.z(r3.c, i5);
                                                r3.Y = dj4VarZ114;
                                                dj4VarZ114.d(mc1Var114);
                                                sparseArray.put(r3.c, r3);
                                                ja2Var7 = ja2Var;
                                            }
                                            ja2Var = ja2Var2;
                                            str7 = "audio/raw";
                                            i3 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z119 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i21113 = (z119 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map115 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i31111111116 = r3.z;
                                                    int i31111111117 = r3.B;
                                                    int i31111111118 = r3.A;
                                                    int i31111111119 = r3.o;
                                                    rc0Var = new rc0(i31111111116, i31111111117, i31111111118, i31111111119, i31111111119, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i21113;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var115 = new mc1(lc1Var);
                                            dj4 dj4VarZ115 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ115;
                                            dj4VarZ115.d(mc1Var115);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 25:
                                            listSingletonList = st1.r(f0, r3.a(str6));
                                            ja2Var = ja2Var7;
                                            str7 = "text/x-ssa";
                                            iY = -1;
                                            i3 = -1;
                                            list = listSingletonList;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1110 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i21114 = (z1110 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map116 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311111111110 = r3.z;
                                                    int i311111111111 = r3.B;
                                                    int i311111111112 = r3.A;
                                                    int i311111111113 = r3.o;
                                                    rc0Var = new rc0(i311111111110, i311111111111, i311111111112, i311111111113, i311111111113, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i21114;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var116 = new mc1(lc1Var);
                                            dj4 dj4VarZ116 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ116;
                                            dj4VarZ116.d(mc1Var116);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                                            yk1 yk1VarA = yk1.a(new jx2(r3.a(r3.b)));
                                            List list6 = yk1VarA.a;
                                            r3.Z = yk1VarA.b;
                                            str3 = yk1VarA.j;
                                            str7 = "video/hevc";
                                            list4 = list6;
                                            str2 = str3;
                                            ja2Var = ja2Var7;
                                            list2 = list4;
                                            iY = -1;
                                            i3 = -1;
                                            list5 = list2;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1111 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i21115 = (z1111 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map117 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311111111114 = r3.z;
                                                    int i311111111115 = r3.B;
                                                    int i311111111116 = r3.A;
                                                    int i311111111117 = r3.o;
                                                    rc0Var = new rc0(i311111111114, i311111111115, i311111111116, i311111111117, i311111111117, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i21115;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var117 = new mc1(lc1Var);
                                            dj4 dj4VarZ117 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ117;
                                            dj4VarZ117.d(mc1Var117);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 27:
                                            ja2Var = ja2Var7;
                                            str7 = "text/vtt";
                                            iY = -1;
                                            i3 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1112 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i21116 = (z1112 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map118 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311111111118 = r3.z;
                                                    int i311111111119 = r3.B;
                                                    int i3111111111110 = r3.A;
                                                    int i3111111111111 = r3.o;
                                                    rc0Var = new rc0(i311111111118, i311111111119, i3111111111110, i3111111111111, i3111111111111, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i21116;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var118 = new mc1(lc1Var);
                                            dj4 dj4VarZ118 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ118;
                                            dj4VarZ118.d(mc1Var118);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 28:
                                            ja2Var = ja2Var7;
                                            str7 = "application/x-subrip";
                                            iY = -1;
                                            i3 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1113 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i21117 = (z1113 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map119 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3111111111112 = r3.z;
                                                    int i3111111111113 = r3.B;
                                                    int i3111111111114 = r3.A;
                                                    int i3111111111115 = r3.o;
                                                    rc0Var = new rc0(i3111111111112, i3111111111113, i3111111111114, i3111111111115, i3111111111115, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i21117;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var119 = new mc1(lc1Var);
                                            dj4 dj4VarZ119 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ119;
                                            dj4VarZ119.d(mc1Var119);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 29:
                                            str7 = "video/mpeg2";
                                            ja2Var = ja2Var7;
                                            iY = -1;
                                            i3 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1114 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i21118 = (z1114 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map1110 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3111111111116 = r3.z;
                                                    int i3111111111117 = r3.B;
                                                    int i3111111111118 = r3.A;
                                                    int i3111111111119 = r3.o;
                                                    rc0Var = new rc0(i3111111111116, i3111111111117, i3111111111118, i3111111111119, i3111111111119, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i21118;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var1110 = new mc1(lc1Var);
                                            dj4 dj4VarZ1110 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ1110;
                                            dj4VarZ1110.d(mc1Var1110);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 30:
                                            str7 = "audio/eac3";
                                            ja2Var = ja2Var7;
                                            iY = -1;
                                            i3 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1115 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i21119 = (z1115 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map1111 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i31111111111110 = r3.z;
                                                    int i31111111111111 = r3.B;
                                                    int i31111111111112 = r3.A;
                                                    int i31111111111113 = r3.o;
                                                    rc0Var = new rc0(i31111111111110, i31111111111111, i31111111111112, i31111111111113, i31111111111113, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i21119;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var1111 = new mc1(lc1Var);
                                            dj4 dj4VarZ1111 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ1111;
                                            dj4VarZ1111.d(mc1Var1111);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 31:
                                            str7 = "audio/flac";
                                            listSingletonList = Collections.singletonList(r3.a(str6));
                                            ja2Var = ja2Var7;
                                            iY = -1;
                                            i3 = -1;
                                            list = listSingletonList;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1116 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i211110 = (z1116 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map1112 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i31111111111114 = r3.z;
                                                    int i31111111111115 = r3.B;
                                                    int i31111111111116 = r3.A;
                                                    int i31111111111117 = r3.o;
                                                    rc0Var = new rc0(i31111111111114, i31111111111115, i31111111111116, i31111111111117, i31111111111117, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i211110;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var1112 = new mc1(lc1Var);
                                            dj4 dj4VarZ1112 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ1112;
                                            dj4VarZ1112.d(mc1Var1112);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        case 32:
                                            ArrayList arrayList3 = new ArrayList(3);
                                            arrayList3.add(r3.a(r3.b));
                                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                            arrayList3.add(byteBufferAllocate.order(byteOrder).putLong(r3.S).array());
                                            arrayList3.add(ByteBuffer.allocate(8).order(byteOrder).putLong(r3.T).array());
                                            str7 = "audio/opus";
                                            ja2Var = ja2Var7;
                                            str2 = null;
                                            i3 = 5760;
                                            list3 = arrayList3;
                                            iY = -1;
                                            list5 = list3;
                                            if (r3.O != null) {
                                                str2 = yz5VarA.S;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1117 = r3.W;
                                            if (r3.V) {
                                                i4 = 2;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i211111 = (z1117 ? 1 : 0) | i4;
                                            lc1Var = new lc1();
                                            zJ = nl2.j(str7);
                                            Map map1113 = j0;
                                            if (zJ) {
                                                lc1Var.z = r3.P;
                                                lc1Var.A = r3.R;
                                                lc1Var.B = iY;
                                                i5 = 1;
                                            } else if (nl2.m(str7)) {
                                                if (r3.r == 0) {
                                                    i10 = r3.p;
                                                    i6 = -1;
                                                    if (i10 == -1) {
                                                        i10 = r3.m;
                                                    }
                                                    r3.p = i10;
                                                    i11 = r3.q;
                                                    if (i11 == -1) {
                                                        i11 = r3.n;
                                                    }
                                                    r3.q = i11;
                                                } else {
                                                    i6 = -1;
                                                }
                                                i7 = r3.p;
                                                if (i7 != i6) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.y) {
                                                    if (r3.E != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i31111111111118 = r3.z;
                                                    int i31111111111119 = r3.B;
                                                    int i311111111111110 = r3.A;
                                                    int i311111111111111 = r3.o;
                                                    rc0Var = new rc0(i31111111111118, i31111111111119, i311111111111110, i311111111111111, i311111111111111, bArr);
                                                } else {
                                                    rc0Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.s == 0) {
                                                    i8 = iIntValue;
                                                } else {
                                                    i8 = iIntValue;
                                                }
                                                lc1Var.r = r3.m;
                                                lc1Var.s = r3.n;
                                                lc1Var.v = f;
                                                lc1Var.u = i8;
                                                lc1Var.w = r3.w;
                                                lc1Var.x = r3.x;
                                                lc1Var.y = rc0Var;
                                                i5 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i5 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                lc1Var.b = r3.a;
                                            }
                                            lc1Var.a = Integer.toString(i28);
                                            lc1Var.l = nl2.n(str7);
                                            lc1Var.m = i3;
                                            lc1Var.d = r3.X;
                                            lc1Var.e = i211111;
                                            lc1Var.o = list5;
                                            lc1Var.i = str2;
                                            lc1Var.p = r3.l;
                                            mc1 mc1Var1113 = new mc1(lc1Var);
                                            dj4 dj4VarZ1113 = w71Var.z(r3.c, i5);
                                            r3.Y = dj4VarZ1113;
                                            dj4VarZ1113.d(mc1Var1113);
                                            sparseArray.put(r3.c, r3);
                                            ja2Var7 = ja2Var;
                                            break;
                                        default:
                                            throw nx2.a(null, "Unrecognized codec identifier.");
                                    }
                                default:
                                    ja2Var7.w = null;
                                    break;
                            }
                        } else {
                            if (i21 == 19899) {
                                int i53 = ja2Var7.y;
                                if (i53 != i13) {
                                    long j8 = ja2Var7.z;
                                    if (j8 != -1) {
                                        if (i53 == 475249515) {
                                            ja2Var7.B = j8;
                                        }
                                    }
                                }
                                throw nx2.a(null, "Mandatory element SeekID or SeekPosition not found");
                            }
                            if (i21 == 25152) {
                                ja2Var7.c(i21);
                                ia2 ia2Var3 = ja2Var7.w;
                                if (ia2Var3.h) {
                                    cj4 cj4Var = ia2Var3.j;
                                    if (cj4Var == null) {
                                        throw nx2.a(null, "Encrypted Track found but ContentEncKeyID was not found");
                                    }
                                    ia2Var3.l = new ly0(new ky0(wy.a, null, "video/webm", cj4Var.b));
                                }
                            } else if (i21 == 28032) {
                                ja2Var7.c(i21);
                                ia2 ia2Var4 = ja2Var7.w;
                                if (ia2Var4.h && ia2Var4.i != null) {
                                    throw nx2.a(null, "Combining encryption and compression is not supported");
                                }
                            } else if (i21 == 357149030) {
                                if (ja2Var7.t == -9223372036854775807L) {
                                    ja2Var7.t = 1000000L;
                                }
                                long j9 = ja2Var7.u;
                                if (j9 != -9223372036854775807L) {
                                    ja2Var7.v = ja2Var7.m(j9);
                                }
                            } else if (i21 == 374648427) {
                                if (sparseArray.size() == 0) {
                                    throw nx2.a(null, "No valid tracks were found");
                                }
                                ja2Var7.d0.r();
                            } else if (i21 == 475249515) {
                                if (!ja2Var7.x) {
                                    w71 w71Var2 = ja2Var7.d0;
                                    jf4 jf4Var = ja2Var7.E;
                                    jf4 jf4Var2 = ja2Var7.F;
                                    if (ja2Var7.s == -1 || ja2Var7.v == -9223372036854775807L || jf4Var == null || (i12 = jf4Var.S) == 0 || jf4Var2 == null || jf4Var2.S != i12) {
                                        cnVar = new cn(ja2Var7.v);
                                    } else {
                                        int[] iArrCopyOf = new int[i12];
                                        long[] jArrCopyOf = new long[i12];
                                        long[] jArrCopyOf2 = new long[i12];
                                        long[] jArrCopyOf3 = new long[i12];
                                        for (int i54 = 0; i54 < i12; i54++) {
                                            jArrCopyOf3[i54] = jf4Var.m(i54);
                                            jArrCopyOf[i54] = jf4Var2.m(i54) + ja2Var7.s;
                                        }
                                        int i55 = 0;
                                        while (true) {
                                            int i56 = i12 - 1;
                                            if (i55 < i56) {
                                                int i57 = i55 + 1;
                                                iArrCopyOf[i55] = (int) (jArrCopyOf[i57] - jArrCopyOf[i55]);
                                                jArrCopyOf2[i55] = jArrCopyOf3[i57] - jArrCopyOf3[i55];
                                                i55 = i57;
                                            } else {
                                                iArrCopyOf[i56] = (int) ((ja2Var7.s + ja2Var7.r) - jArrCopyOf[i56]);
                                                long j10 = ja2Var7.v - jArrCopyOf3[i56];
                                                jArrCopyOf2[i56] = j10;
                                                if (j10 <= 0) {
                                                    qi5.g("Discarding last cue point with unexpected duration: " + j10);
                                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i56);
                                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i56);
                                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i56);
                                                    jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i56);
                                                }
                                                cnVar = new q90(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
                                            }
                                        }
                                    }
                                    w71Var2.A(cnVar);
                                    ja2Var7.x = true;
                                }
                                ja2Var7.E = null;
                                ja2Var7.F = null;
                            }
                        }
                        z3 = false;
                        v71Var2 = v71Var;
                        z2 = z3;
                    }
                    z4 = true;
                }
                if (z4) {
                    long position2 = v71Var2.getPosition();
                    ja2Var3 = this;
                    if (ja2Var3.A) {
                        ja2Var3.C = position2;
                        za1Var.a = ja2Var3.B;
                        ja2Var3.A = z2;
                        return 1;
                    }
                    if (ja2Var3.x) {
                        long j11 = ja2Var3.C;
                        if (j11 != -1) {
                            za1Var.a = j11;
                            ja2Var3.C = -1L;
                            return 1;
                        }
                    } else {
                        continue;
                    }
                } else {
                    ja2Var3 = this;
                }
            }
        }
        if (z4) {
            return 0;
        }
        int i58 = 0;
        while (true) {
            SparseArray sparseArray2 = ja2Var3.c;
            if (i58 >= sparseArray2.size()) {
                return -1;
            }
            ia2 ia2Var5 = (ia2) sparseArray2.valueAt(i58);
            ia2Var5.Y.getClass();
            wk4 wk4Var = ia2Var5.U;
            if (wk4Var != null) {
                wk4Var.a(ia2Var5.Y, ia2Var5.j);
            }
            i58++;
        }
    }

    public final void e(ia2 ia2Var, long j, int i, int i2, int i3) {
        byte[] bArrI;
        int i4;
        int i5;
        wk4 wk4Var = ia2Var.U;
        if (wk4Var != null) {
            wk4Var.b(ia2Var.Y, j, i, i2, i3, ia2Var.j);
        } else {
            if ("S_TEXT/UTF8".equals(ia2Var.b) || "S_TEXT/ASS".equals(ia2Var.b) || "S_TEXT/WEBVTT".equals(ia2Var.b)) {
                if (this.M > 1) {
                    qi5.g("Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.K;
                    if (j2 == -9223372036854775807L) {
                        qi5.g("Skipping subtitle sample with no duration.");
                    } else {
                        String str = ia2Var.b;
                        jx2 jx2Var = this.m;
                        byte[] bArr = jx2Var.a;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                                bArrI = i(j2, ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS, "%01d:%02d:%02d:%02d");
                                i4 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                bArrI = i(j2, 1000L, "%02d:%02d:%02d.%03d");
                                i4 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                bArrI = i(j2, 1000L, "%02d:%02d:%02d,%03d");
                                i4 = 19;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                        System.arraycopy(bArrI, 0, bArr, i4, bArrI.length);
                        for (int i6 = jx2Var.b; i6 < jx2Var.c; i6++) {
                            if (jx2Var.a[i6] == 0) {
                                jx2Var.F(i6);
                                ia2Var.Y.b(jx2Var, jx2Var.c, 0);
                                i5 = i2 + jx2Var.c;
                            }
                        }
                        ia2Var.Y.b(jx2Var, jx2Var.c, 0);
                        i5 = i2 + jx2Var.c;
                    }
                }
                i5 = i2;
            } else {
                i5 = i2;
            }
            if ((i & 268435456) != 0) {
                int i7 = this.M;
                jx2 jx2Var2 = this.p;
                if (i7 > 1) {
                    jx2Var2.D(0);
                } else {
                    int i8 = jx2Var2.c;
                    ia2Var.Y.b(jx2Var2, i8, 2);
                    i5 += i8;
                }
            }
            ia2Var.Y.a(j, i, i5, i3, ia2Var.j);
        }
        this.H = true;
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) throws EOFException, InterruptedIOException {
        gx3 gx3Var = new gx3(1);
        mq0 mq0Var = (mq0) v71Var;
        long j = mq0Var.T;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        jx2 jx2Var = gx3Var.b;
        mq0Var.j(jx2Var.a, 0, 4, false);
        gx3Var.c = 4;
        for (long jW = jx2Var.w(); jW != 440786851; jW = ((jW << 8) & (-256)) | ((long) (jx2Var.a[0] & 255))) {
            int i2 = gx3Var.c + 1;
            gx3Var.c = i2;
            if (i2 == i) {
                return false;
            }
            mq0Var.j(jx2Var.a, 0, 1, false);
        }
        long jA = gx3Var.a(mq0Var);
        long j3 = gx3Var.c;
        if (jA != Long.MIN_VALUE && (j == -1 || j3 + jA < j)) {
            while (true) {
                long j4 = gx3Var.c;
                long j5 = j3 + jA;
                if (j4 < j5) {
                    if (gx3Var.a(mq0Var) == Long.MIN_VALUE) {
                        break;
                    }
                    long jA2 = gx3Var.a(mq0Var);
                    if (jA2 < 0 || jA2 > 2147483647L) {
                        break;
                    }
                    if (jA2 != 0) {
                        int i3 = (int) jA2;
                        mq0Var.a(i3, false);
                        gx3Var.c += i3;
                    }
                } else if (j4 == j5) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        this.D = -9223372036854775807L;
        this.I = 0;
        iq0 iq0Var = this.a;
        iq0Var.d = 0;
        iq0Var.c.clear();
        uw4 uw4Var = (uw4) iq0Var.g;
        uw4Var.c = 0;
        uw4Var.d = 0;
        uw4 uw4Var2 = this.b;
        uw4Var2.c = 0;
        uw4Var2.d = 0;
        k();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                return;
            }
            wk4 wk4Var = ((ia2) sparseArray.valueAt(i)).U;
            if (wk4Var != null) {
                wk4Var.b = false;
                wk4Var.c = 0;
            }
            i++;
        }
    }

    public final void j(v71 v71Var, int i) {
        jx2 jx2Var = this.i;
        if (jx2Var.c >= i) {
            return;
        }
        byte[] bArr = jx2Var.a;
        if (bArr.length < i) {
            jx2Var.b(Math.max(bArr.length * 2, i));
        }
        byte[] bArr2 = jx2Var.a;
        int i2 = jx2Var.c;
        v71Var.readFully(bArr2, i2, i - i2);
        jx2Var.F(i);
    }

    public final void k() {
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.a0 = 0;
        this.b0 = (byte) 0;
        this.c0 = false;
        this.l.D(0);
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        this.d0 = w71Var;
        if (this.e) {
            w71Var = new ah2(w71Var, this.f);
        }
        this.d0 = w71Var;
    }

    public final long m(long j) throws nx2 {
        long j2 = this.t;
        if (j2 == -9223372036854775807L) {
            throw nx2.a(null, "Can't scale timecode prior to timecodeScale being set.");
        }
        int i = lw4.a;
        return lw4.Y(j, j2, 1000L, RoundingMode.FLOOR);
    }

    public final int n(v71 v71Var, ia2 ia2Var, int i, boolean z) {
        int iC;
        int iC2;
        boolean z2;
        int i2;
        if ("S_TEXT/UTF8".equals(ia2Var.b)) {
            o(v71Var, e0, i);
            int i3 = this.V;
            k();
            return i3;
        }
        if ("S_TEXT/ASS".equals(ia2Var.b)) {
            o(v71Var, g0, i);
            int i4 = this.V;
            k();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(ia2Var.b)) {
            o(v71Var, h0, i);
            int i5 = this.V;
            k();
            return i5;
        }
        dj4 dj4Var = ia2Var.Y;
        boolean z3 = this.X;
        jx2 jx2Var = this.l;
        if (!z3) {
            boolean z4 = ia2Var.h;
            jx2 jx2Var2 = this.i;
            if (z4) {
                this.Q &= -1073741825;
                if (!this.Y) {
                    v71Var.readFully(jx2Var2.a, 0, 1);
                    this.U++;
                    byte b = jx2Var2.a[0];
                    if ((b & 128) == 128) {
                        throw nx2.a(null, "Extension bit is set in signal byte");
                    }
                    this.b0 = b;
                    this.Y = true;
                }
                byte b2 = this.b0;
                if ((b2 & 1) == 1) {
                    boolean z5 = (b2 & 2) == 2;
                    this.Q |= 1073741824;
                    if (!this.c0) {
                        jx2 jx2Var3 = this.n;
                        v71Var.readFully(jx2Var3.a, 0, 8);
                        this.U += 8;
                        this.c0 = true;
                        jx2Var2.a[0] = (byte) ((z5 ? 128 : 0) | 8);
                        jx2Var2.G(0);
                        dj4Var.b(jx2Var2, 1, 1);
                        this.V++;
                        jx2Var3.G(0);
                        dj4Var.b(jx2Var3, 8, 1);
                        this.V += 8;
                    }
                    if (z5) {
                        if (!this.Z) {
                            v71Var.readFully(jx2Var2.a, 0, 1);
                            this.U++;
                            jx2Var2.G(0);
                            this.a0 = jx2Var2.u();
                            this.Z = true;
                        }
                        int i6 = this.a0 * 4;
                        jx2Var2.D(i6);
                        v71Var.readFully(jx2Var2.a, 0, i6);
                        this.U += i6;
                        short s = (short) ((this.a0 / 2) + 1);
                        int i7 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.q;
                        if (byteBuffer == null || byteBuffer.capacity() < i7) {
                            this.q = ByteBuffer.allocate(i7);
                        }
                        this.q.position(0);
                        this.q.putShort(s);
                        int i8 = 0;
                        int i9 = 0;
                        while (true) {
                            i2 = this.a0;
                            if (i8 >= i2) {
                                break;
                            }
                            int iY = jx2Var2.y();
                            if (i8 % 2 == 0) {
                                this.q.putShort((short) (iY - i9));
                            } else {
                                this.q.putInt(iY - i9);
                            }
                            i8++;
                            i9 = iY;
                        }
                        int i10 = (i - this.U) - i9;
                        if (i2 % 2 == 1) {
                            this.q.putInt(i10);
                        } else {
                            this.q.putShort((short) i10);
                            this.q.putInt(0);
                        }
                        byte[] bArrArray = this.q.array();
                        jx2 jx2Var4 = this.o;
                        jx2Var4.E(i7, bArrArray);
                        dj4Var.b(jx2Var4, i7, 1);
                        this.V += i7;
                    }
                }
            } else {
                byte[] bArr = ia2Var.i;
                if (bArr != null) {
                    jx2Var.E(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(ia2Var.b)) {
                z2 = z;
            } else {
                z2 = ia2Var.f > 0;
            }
            if (z2) {
                this.Q |= 268435456;
                this.p.D(0);
                int i11 = (jx2Var.c + i) - this.U;
                jx2Var2.D(4);
                byte[] bArr2 = jx2Var2.a;
                bArr2[0] = (byte) ((i11 >> 24) & 255);
                bArr2[1] = (byte) ((i11 >> 16) & 255);
                bArr2[2] = (byte) ((i11 >> 8) & 255);
                bArr2[3] = (byte) (i11 & 255);
                dj4Var.b(jx2Var2, 4, 2);
                this.V += 4;
            }
            this.X = true;
        }
        int i12 = i + jx2Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(ia2Var.b) && !"V_MPEGH/ISO/HEVC".equals(ia2Var.b)) {
            if (ia2Var.U != null) {
                r26.g(jx2Var.c == 0);
                ia2Var.U.c(v71Var);
            }
            while (true) {
                int i13 = this.U;
                if (i13 >= i12) {
                    break;
                }
                int i14 = i12 - i13;
                int iA = jx2Var.a();
                if (iA > 0) {
                    iC2 = Math.min(i14, iA);
                    dj4Var.b(jx2Var, iC2, 0);
                } else {
                    iC2 = dj4Var.c(v71Var, i14, false);
                }
                this.U += iC2;
                this.V += iC2;
            }
        } else {
            jx2 jx2Var5 = this.h;
            byte[] bArr3 = jx2Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i15 = ia2Var.Z;
            int i16 = 4 - i15;
            while (this.U < i12) {
                int i17 = this.W;
                if (i17 == 0) {
                    int iMin = Math.min(i15, jx2Var.a());
                    v71Var.readFully(bArr3, i16 + iMin, i15 - iMin);
                    if (iMin > 0) {
                        jx2Var.e(i16, bArr3, iMin);
                    }
                    this.U += i15;
                    jx2Var5.G(0);
                    this.W = jx2Var5.y();
                    jx2 jx2Var6 = this.g;
                    jx2Var6.G(0);
                    dj4Var.b(jx2Var6, 4, 0);
                    this.V += 4;
                } else {
                    int iA2 = jx2Var.a();
                    if (iA2 > 0) {
                        iC = Math.min(i17, iA2);
                        dj4Var.b(jx2Var, iC, 0);
                    } else {
                        iC = dj4Var.c(v71Var, i17, false);
                    }
                    this.U += iC;
                    this.V += iC;
                    this.W -= iC;
                }
            }
        }
        if ("A_VORBIS".equals(ia2Var.b)) {
            jx2 jx2Var7 = this.j;
            jx2Var7.G(0);
            dj4Var.b(jx2Var7, 4, 0);
            this.V += 4;
        }
        int i18 = this.V;
        k();
        return i18;
    }

    public final void o(v71 v71Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        jx2 jx2Var = this.m;
        byte[] bArr2 = jx2Var.a;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i);
            jx2Var.getClass();
            jx2Var.E(bArrCopyOf.length, bArrCopyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        v71Var.readFully(jx2Var.a, bArr.length, i);
        jx2Var.G(0);
        jx2Var.F(length);
    }

    @Override // defpackage.u71
    public final void release() {
    }
}
