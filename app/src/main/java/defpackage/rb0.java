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
/* JADX INFO: loaded from: classes2.dex */
public final class rb0 implements u71 {
    public static final byte[] h0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] i0;
    public static final byte[] j0;
    public static final byte[] k0;
    public static final UUID l0;
    public static final Map m0;
    public boolean A;
    public long B;
    public long C;
    public long D;
    public boolean E;
    public boolean F;
    public long G;
    public jf4 H;
    public jf4 I;
    public boolean J;
    public boolean K;
    public int L;
    public long M;
    public long N;
    public int O;
    public int P;
    public int[] Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public long W;
    public int X;
    public int Y;
    public int Z;
    public final iq0 a;
    public boolean a0;
    public final uw4 b;
    public boolean b0;
    public final SparseArray c;
    public boolean c0;
    public final boolean d;
    public int d0;
    public final boolean e;
    public byte e0;
    public final o34 f;
    public boolean f0;
    public final jx2 g;
    public w71 g0;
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
    public qb0 w;
    public boolean x;
    public int y;
    public long z;

    static {
        int i = lw4.a;
        i0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(v80.c);
        j0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        k0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        l0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        sc0.p(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        sc0.p(180, map, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        m0 = Collections.unmodifiableMap(map);
    }

    public rb0(o34 o34Var, int i) {
        iq0 iq0Var = new iq0(0);
        this.s = -1L;
        this.t = -9223372036854775807L;
        this.u = -9223372036854775807L;
        this.v = -9223372036854775807L;
        this.B = -1L;
        this.C = -1L;
        this.D = -1L;
        this.G = -9223372036854775807L;
        this.a = iq0Var;
        iq0Var.h = new qk5(this, 14);
        this.f = o34Var;
        this.d = (i & 1) == 0;
        this.e = (i & 2) == 0;
        this.b = new uw4(0);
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
        this.Q = new int[1];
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
        if (this.H == null || this.I == null) {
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
    /* JADX WARN: Code duplicated, block: B:232:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:42:0x010e  */
    /* JADX WARN: Code duplicated, block: B:519:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:524:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:525:0x08f5  */
    /* JADX WARN: Code duplicated, block: B:528:0x0906  */
    /* JADX WARN: Code duplicated, block: B:529:0x0913  */
    /* JADX WARN: Code duplicated, block: B:531:0x0919  */
    /* JADX WARN: Code duplicated, block: B:533:0x091d  */
    /* JADX WARN: Code duplicated, block: B:535:0x0922  */
    /* JADX WARN: Code duplicated, block: B:538:0x092a  */
    /* JADX WARN: Code duplicated, block: B:540:0x092f  */
    /* JADX WARN: Code duplicated, block: B:543:0x0934  */
    /* JADX WARN: Code duplicated, block: B:546:0x0942  */
    /* JADX WARN: Code duplicated, block: B:549:0x0948  */
    /* JADX WARN: Code duplicated, block: B:551:0x094e  */
    /* JADX WARN: Code duplicated, block: B:571:0x0a04  */
    /* JADX WARN: Code duplicated, block: B:573:0x0a20  */
    /* JADX WARN: Code duplicated, block: B:576:0x0a25  */
    /* JADX WARN: Code duplicated, block: B:579:0x0a3a  */
    /* JADX WARN: Code duplicated, block: B:582:0x0a40  */
    /* JADX WARN: Code duplicated, block: B:601:0x0a8d  */
    /* JADX WARN: Code duplicated, block: B:603:0x0aa7  */
    /* JADX WARN: Code duplicated, block: B:605:0x0aad  */
    /* JADX WARN: Code duplicated, block: B:621:0x0ad9  */
    /* JADX WARN: Code duplicated, block: B:834:0x0f3e  */
    /* JADX WARN: Code duplicated, block: B:838:0x0f55  */
    /* JADX WARN: Code duplicated, block: B:842:0x0f63  */
    /* JADX WARN: Code duplicated, block: B:845:0x0f6f  */
    /* JADX WARN: Code duplicated, block: B:847:0x0f75  */
    /* JADX WARN: Code duplicated, block: B:851:0x0f82  */
    /* JADX WARN: Code duplicated, block: B:899:0x0f48 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:900:0x0f5b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:901:0x0f7d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:903:0x0f88 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:904:0x0f88 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x01ee  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v162 */
    /* JADX WARN: Type inference failed for: r0v163 */
    /* JADX WARN: Type inference failed for: r0v164 */
    /* JADX WARN: Type inference failed for: r0v165 */
    /* JADX WARN: Type inference failed for: r0v166 */
    /* JADX WARN: Type inference failed for: r0v167 */
    /* JADX WARN: Type inference failed for: r0v168 */
    /* JADX WARN: Type inference failed for: r0v169 */
    /* JADX WARN: Type inference failed for: r0v170 */
    /* JADX WARN: Type inference failed for: r0v26, types: [v71] */
    /* JADX WARN: Type inference failed for: r0v27, types: [v71] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [v71] */
    /* JADX WARN: Type inference failed for: r2v5, types: [qk5] */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v148 */
    /* JADX WARN: Type inference failed for: r4v42, types: [int] */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v68, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r7v1, types: [iq0] */
    /* JADX WARN: Type inference failed for: r8v1, types: [uw4] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) throws nx2 {
        ?? r0;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        String str;
        int i2;
        int iA;
        ?? r1;
        rb0 rb0Var;
        long position;
        long j;
        ?? r2;
        ?? r3;
        byte b;
        rb0 rb0Var2;
        List listSingletonList;
        int iY;
        ?? r4;
        int i3;
        List list;
        RuntimeException runtimeException;
        Pair pair;
        String str2;
        List list2;
        String str3;
        List list3;
        rb0 rb0Var3;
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
        rb0 rb0Var4 = this;
        int i13 = 0;
        rb0Var4.K = false;
        boolean z4 = true;
        while (true) {
            int i14 = -1;
            if (z4 && !rb0Var4.K) {
                ?? r7 = rb0Var4.a;
                ?? r8 = (uw4) r7.g;
                ArrayDeque arrayDeque = r7.c;
                r26.h((qk5) r7.h);
                while (true) {
                    gq0 gq0Var = (gq0) arrayDeque.peek();
                    if (gq0Var != null && v71Var.getPosition() >= gq0Var.b) {
                        qk5 qk5Var = (qk5) r7.h;
                        int i15 = ((gq0) arrayDeque.pop()).a;
                        rb0 rb0Var5 = (rb0) qk5Var.S;
                        SparseArray sparseArray = rb0Var5.c;
                        r26.h(rb0Var5.g0);
                        switch (i15) {
                            case 160:
                                if (rb0Var5.L != 2) {
                                    z3 = false;
                                } else {
                                    qb0 qb0Var = (qb0) sparseArray.get(rb0Var5.R);
                                    qb0Var.Y.getClass();
                                    if (rb0Var5.W > 0 && "A_OPUS".equals(qb0Var.b)) {
                                        jx2 jx2Var = rb0Var5.p;
                                        byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(rb0Var5.W).array();
                                        jx2Var.getClass();
                                        jx2Var.E(bArrArray.length, bArrArray);
                                    }
                                    int i16 = 0;
                                    for (int i17 = 0; i17 < rb0Var5.P; i17++) {
                                        i16 += rb0Var5.Q[i17];
                                    }
                                    int i18 = 0;
                                    while (i18 < rb0Var5.P) {
                                        long j2 = rb0Var5.M + ((long) ((qb0Var.e * i18) / 1000));
                                        int i19 = rb0Var5.T;
                                        if (i18 == 0 && !rb0Var5.V) {
                                            i19 |= 1;
                                        }
                                        int i20 = rb0Var5.Q[i18];
                                        int i21 = i16 - i20;
                                        rb0Var5.e(qb0Var, j2, i19, i20, i21);
                                        i18++;
                                        i16 = i21;
                                    }
                                    z3 = false;
                                    rb0Var5.L = 0;
                                }
                                r3 = v71Var;
                                break;
                            case 174:
                                qb0 qb0Var2 = rb0Var5.w;
                                r26.h(qb0Var2);
                                String str6 = qb0Var2.b;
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
                                        w71 w71Var = rb0Var5.g0;
                                        int i22 = qb0Var2.c;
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
                                                rb0Var2 = rb0Var5;
                                                byte[] bArr2 = qb0Var2.k;
                                                str7 = "video/mp4v-es";
                                                listSingletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                                                iY = -1;
                                                i3 = -1;
                                                list = listSingletonList;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null && (yz5VarA = yz5.a(new jx2(qb0Var2.O))) != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z5 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i23 = (z5 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6 || (i9 = qb0Var2.q) == i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = (qb0Var2.n * i7) / (qb0Var2.m * i9);
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f || qb0Var2.F == -1.0f || qb0Var2.G == -1.0f || qb0Var2.H == -1.0f || qb0Var2.I == -1.0f || qb0Var2.J == -1.0f || qb0Var2.K == -1.0f || qb0Var2.L == -1.0f || qb0Var2.M == -1.0f || qb0Var2.N == -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            byte[] bArr3 = new byte[25];
                                                            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr3).order(ByteOrder.LITTLE_ENDIAN);
                                                            byteBufferOrder.put((byte) 0);
                                                            byteBufferOrder.putShort((short) ((qb0Var2.E * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((qb0Var2.F * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((qb0Var2.G * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((qb0Var2.H * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((qb0Var2.I * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((qb0Var2.J * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((qb0Var2.K * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((qb0Var2.L * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) (qb0Var2.M + 0.5f));
                                                            byteBufferOrder.putShort((short) (qb0Var2.N + 0.5f));
                                                            byteBufferOrder.putShort((short) qb0Var2.C);
                                                            byteBufferOrder.putShort((short) qb0Var2.D);
                                                            bArr = bArr3;
                                                        }
                                                        int i24 = qb0Var2.z;
                                                        int i25 = qb0Var2.B;
                                                        int i26 = qb0Var2.A;
                                                        int i27 = qb0Var2.o;
                                                        rc0Var = new rc0(i24, i25, i26, i27, i27, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null && map.containsKey(str4)) {
                                                        iIntValue = ((Integer) map.get(qb0Var2.a)).intValue();
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0 || Float.compare(qb0Var2.t, 0.0f) != 0 || Float.compare(qb0Var2.u, 0.0f) != 0) {
                                                        i8 = iIntValue;
                                                    } else if (Float.compare(qb0Var2.v, 0.0f) == 0) {
                                                        i8 = 0;
                                                    } else if (Float.compare(qb0Var2.v, 90.0f) == 0) {
                                                        i8 = 90;
                                                    } else if (Float.compare(qb0Var2.v, -180.0f) == 0 || Float.compare(qb0Var2.v, 180.0f) == 0) {
                                                        i8 = 180;
                                                    } else if (Float.compare(qb0Var2.v, -90.0f) == 0) {
                                                        i8 = 270;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7) && !"text/x-ssa".equals(str7) && !"text/vtt".equals(str7) && !"application/vobsub".equals(str7) && !"application/pgs".equals(str7) && !"application/dvbsubs".equals(str7)) {
                                                        throw nx2.a(null, "Unexpected MIME type.");
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null && !map.containsKey(str5)) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i23;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA = lc1Var.a();
                                                dj4 dj4VarZ = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ;
                                                dj4VarZ.d(mc1VarA);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 2:
                                                rb0Var2 = rb0Var5;
                                                jx2 jx2Var2 = new jx2(qb0Var2.a(qb0Var2.b));
                                                try {
                                                    int iN = jx2Var2.n();
                                                    if (iN != 1) {
                                                        if (iN == 65534) {
                                                            jx2Var2.G(24);
                                                            long jO = jx2Var2.o();
                                                            UUID uuid = l0;
                                                            if (jO != uuid.getMostSignificantBits() || jx2Var2.o() != uuid.getLeastSignificantBits()) {
                                                            }
                                                            str7 = "audio/x-unknown";
                                                            iY = -1;
                                                            i3 = -1;
                                                            list = null;
                                                            str2 = null;
                                                            list5 = list;
                                                            if (qb0Var2.O != null) {
                                                                str2 = yz5VarA.S;
                                                                str7 = "video/dolby-vision";
                                                            }
                                                            boolean z6 = qb0Var2.W;
                                                            if (qb0Var2.V) {
                                                                i4 = 2;
                                                            } else {
                                                                i4 = 0;
                                                            }
                                                            int i28 = (z6 ? 1 : 0) | i4;
                                                            lc1Var = new lc1();
                                                            zJ = nl2.j(str7);
                                                            Map map2 = m0;
                                                            if (zJ) {
                                                                lc1Var.z = qb0Var2.P;
                                                                lc1Var.A = qb0Var2.R;
                                                                lc1Var.B = iY;
                                                                i5 = 1;
                                                            } else if (nl2.m(str7)) {
                                                                if (qb0Var2.r == 0) {
                                                                    i10 = qb0Var2.p;
                                                                    i6 = -1;
                                                                    if (i10 == -1) {
                                                                        i10 = qb0Var2.m;
                                                                    }
                                                                    qb0Var2.p = i10;
                                                                    i11 = qb0Var2.q;
                                                                    if (i11 == -1) {
                                                                        i11 = qb0Var2.n;
                                                                    }
                                                                    qb0Var2.q = i11;
                                                                } else {
                                                                    i6 = -1;
                                                                }
                                                                i7 = qb0Var2.p;
                                                                if (i7 != i6) {
                                                                    f = -1.0f;
                                                                } else {
                                                                    f = -1.0f;
                                                                }
                                                                if (qb0Var2.y) {
                                                                    if (qb0Var2.E != -1.0f) {
                                                                        bArr = null;
                                                                    } else {
                                                                        bArr = null;
                                                                    }
                                                                    int i29 = qb0Var2.z;
                                                                    int i210 = qb0Var2.B;
                                                                    int i211 = qb0Var2.A;
                                                                    int i212 = qb0Var2.o;
                                                                    rc0Var = new rc0(i29, i210, i211, i212, i212, bArr);
                                                                } else {
                                                                    rc0Var = null;
                                                                }
                                                                str4 = qb0Var2.a;
                                                                if (str4 == null) {
                                                                    iIntValue = -1;
                                                                } else {
                                                                    iIntValue = -1;
                                                                }
                                                                if (qb0Var2.s == 0) {
                                                                    i8 = iIntValue;
                                                                } else {
                                                                    i8 = iIntValue;
                                                                }
                                                                lc1Var.r = qb0Var2.m;
                                                                lc1Var.s = qb0Var2.n;
                                                                lc1Var.v = f;
                                                                lc1Var.u = i8;
                                                                lc1Var.w = qb0Var2.w;
                                                                lc1Var.x = qb0Var2.x;
                                                                lc1Var.y = rc0Var;
                                                                i5 = 2;
                                                            } else {
                                                                if ("application/x-subrip".equals(str7)) {
                                                                }
                                                                i5 = 3;
                                                            }
                                                            str5 = qb0Var2.a;
                                                            if (str5 != null) {
                                                                lc1Var.b = qb0Var2.a;
                                                            }
                                                            lc1Var.a = Integer.toString(i22);
                                                            lc1Var.l = nl2.n(str7);
                                                            lc1Var.m = i3;
                                                            lc1Var.d = qb0Var2.X;
                                                            lc1Var.e = i28;
                                                            lc1Var.o = list5;
                                                            lc1Var.i = str2;
                                                            lc1Var.p = qb0Var2.l;
                                                            mc1 mc1VarA2 = lc1Var.a();
                                                            dj4 dj4VarZ2 = w71Var.z(qb0Var2.c, i5);
                                                            qb0Var2.Y = dj4VarZ2;
                                                            dj4VarZ2.d(mc1VarA2);
                                                            sparseArray.put(qb0Var2.c, qb0Var2);
                                                            rb0Var5 = rb0Var2;
                                                        }
                                                        qi5.g("Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                                        str7 = "audio/x-unknown";
                                                        iY = -1;
                                                        i3 = -1;
                                                        list = null;
                                                        str2 = null;
                                                        list5 = list;
                                                        if (qb0Var2.O != null) {
                                                            str2 = yz5VarA.S;
                                                            str7 = "video/dolby-vision";
                                                        }
                                                        boolean z7 = qb0Var2.W;
                                                        if (qb0Var2.V) {
                                                            i4 = 2;
                                                        } else {
                                                            i4 = 0;
                                                        }
                                                        int i213 = (z7 ? 1 : 0) | i4;
                                                        lc1Var = new lc1();
                                                        zJ = nl2.j(str7);
                                                        Map map3 = m0;
                                                        if (zJ) {
                                                            lc1Var.z = qb0Var2.P;
                                                            lc1Var.A = qb0Var2.R;
                                                            lc1Var.B = iY;
                                                            i5 = 1;
                                                        } else if (nl2.m(str7)) {
                                                            if (qb0Var2.r == 0) {
                                                                i10 = qb0Var2.p;
                                                                i6 = -1;
                                                                if (i10 == -1) {
                                                                    i10 = qb0Var2.m;
                                                                }
                                                                qb0Var2.p = i10;
                                                                i11 = qb0Var2.q;
                                                                if (i11 == -1) {
                                                                    i11 = qb0Var2.n;
                                                                }
                                                                qb0Var2.q = i11;
                                                            } else {
                                                                i6 = -1;
                                                            }
                                                            i7 = qb0Var2.p;
                                                            if (i7 != i6) {
                                                                f = -1.0f;
                                                            } else {
                                                                f = -1.0f;
                                                            }
                                                            if (qb0Var2.y) {
                                                                if (qb0Var2.E != -1.0f) {
                                                                    bArr = null;
                                                                } else {
                                                                    bArr = null;
                                                                }
                                                                int i214 = qb0Var2.z;
                                                                int i215 = qb0Var2.B;
                                                                int i216 = qb0Var2.A;
                                                                int i217 = qb0Var2.o;
                                                                rc0Var = new rc0(i214, i215, i216, i217, i217, bArr);
                                                            } else {
                                                                rc0Var = null;
                                                            }
                                                            str4 = qb0Var2.a;
                                                            if (str4 == null) {
                                                                iIntValue = -1;
                                                            } else {
                                                                iIntValue = -1;
                                                            }
                                                            if (qb0Var2.s == 0) {
                                                                i8 = iIntValue;
                                                            } else {
                                                                i8 = iIntValue;
                                                            }
                                                            lc1Var.r = qb0Var2.m;
                                                            lc1Var.s = qb0Var2.n;
                                                            lc1Var.v = f;
                                                            lc1Var.u = i8;
                                                            lc1Var.w = qb0Var2.w;
                                                            lc1Var.x = qb0Var2.x;
                                                            lc1Var.y = rc0Var;
                                                            i5 = 2;
                                                        } else {
                                                            if ("application/x-subrip".equals(str7)) {
                                                            }
                                                            i5 = 3;
                                                        }
                                                        str5 = qb0Var2.a;
                                                        if (str5 != null) {
                                                            lc1Var.b = qb0Var2.a;
                                                        }
                                                        lc1Var.a = Integer.toString(i22);
                                                        lc1Var.l = nl2.n(str7);
                                                        lc1Var.m = i3;
                                                        lc1Var.d = qb0Var2.X;
                                                        lc1Var.e = i213;
                                                        lc1Var.o = list5;
                                                        lc1Var.i = str2;
                                                        lc1Var.p = qb0Var2.l;
                                                        mc1 mc1VarA3 = lc1Var.a();
                                                        dj4 dj4VarZ3 = w71Var.z(qb0Var2.c, i5);
                                                        qb0Var2.Y = dj4VarZ3;
                                                        dj4VarZ3.d(mc1VarA3);
                                                        sparseArray.put(qb0Var2.c, qb0Var2);
                                                        rb0Var5 = rb0Var2;
                                                        break;
                                                    }
                                                    iY = lw4.y(qb0Var2.Q);
                                                    if (iY == 0) {
                                                        qi5.g("Unsupported PCM bit depth: " + qb0Var2.Q + ". Setting mimeType to audio/x-unknown");
                                                        str7 = "audio/x-unknown";
                                                        iY = -1;
                                                    } else {
                                                        str7 = "audio/raw";
                                                    }
                                                    i3 = -1;
                                                    list = null;
                                                    str2 = null;
                                                    list5 = list;
                                                    if (qb0Var2.O != null) {
                                                        str2 = yz5VarA.S;
                                                        str7 = "video/dolby-vision";
                                                    }
                                                    boolean z8 = qb0Var2.W;
                                                    if (qb0Var2.V) {
                                                        i4 = 2;
                                                    } else {
                                                        i4 = 0;
                                                    }
                                                    int i218 = (z8 ? 1 : 0) | i4;
                                                    lc1Var = new lc1();
                                                    zJ = nl2.j(str7);
                                                    Map map4 = m0;
                                                    if (zJ) {
                                                        lc1Var.z = qb0Var2.P;
                                                        lc1Var.A = qb0Var2.R;
                                                        lc1Var.B = iY;
                                                        i5 = 1;
                                                    } else if (nl2.m(str7)) {
                                                        if (qb0Var2.r == 0) {
                                                            i10 = qb0Var2.p;
                                                            i6 = -1;
                                                            if (i10 == -1) {
                                                                i10 = qb0Var2.m;
                                                            }
                                                            qb0Var2.p = i10;
                                                            i11 = qb0Var2.q;
                                                            if (i11 == -1) {
                                                                i11 = qb0Var2.n;
                                                            }
                                                            qb0Var2.q = i11;
                                                        } else {
                                                            i6 = -1;
                                                        }
                                                        i7 = qb0Var2.p;
                                                        if (i7 != i6) {
                                                            f = -1.0f;
                                                        } else {
                                                            f = -1.0f;
                                                        }
                                                        if (qb0Var2.y) {
                                                            if (qb0Var2.E != -1.0f) {
                                                                bArr = null;
                                                            } else {
                                                                bArr = null;
                                                            }
                                                            int i219 = qb0Var2.z;
                                                            int i2110 = qb0Var2.B;
                                                            int i2111 = qb0Var2.A;
                                                            int i2112 = qb0Var2.o;
                                                            rc0Var = new rc0(i219, i2110, i2111, i2112, i2112, bArr);
                                                        } else {
                                                            rc0Var = null;
                                                        }
                                                        str4 = qb0Var2.a;
                                                        if (str4 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (qb0Var2.s == 0) {
                                                            i8 = iIntValue;
                                                        } else {
                                                            i8 = iIntValue;
                                                        }
                                                        lc1Var.r = qb0Var2.m;
                                                        lc1Var.s = qb0Var2.n;
                                                        lc1Var.v = f;
                                                        lc1Var.u = i8;
                                                        lc1Var.w = qb0Var2.w;
                                                        lc1Var.x = qb0Var2.x;
                                                        lc1Var.y = rc0Var;
                                                        i5 = 2;
                                                    } else {
                                                        if ("application/x-subrip".equals(str7)) {
                                                        }
                                                        i5 = 3;
                                                    }
                                                    str5 = qb0Var2.a;
                                                    if (str5 != null) {
                                                        lc1Var.b = qb0Var2.a;
                                                    }
                                                    lc1Var.a = Integer.toString(i22);
                                                    lc1Var.l = nl2.n(str7);
                                                    lc1Var.m = i3;
                                                    lc1Var.d = qb0Var2.X;
                                                    lc1Var.e = i218;
                                                    lc1Var.o = list5;
                                                    lc1Var.i = str2;
                                                    lc1Var.p = qb0Var2.l;
                                                    mc1 mc1VarA4 = lc1Var.a();
                                                    dj4 dj4VarZ4 = w71Var.z(qb0Var2.c, i5);
                                                    qb0Var2.Y = dj4VarZ4;
                                                    dj4VarZ4.d(mc1VarA4);
                                                    sparseArray.put(qb0Var2.c, qb0Var2);
                                                    rb0Var5 = rb0Var2;
                                                } catch (ArrayIndexOutOfBoundsException unused) {
                                                    throw nx2.a(null, "Error parsing MS/ACM codec private");
                                                }
                                                break;
                                            case 3:
                                                rb0Var2 = rb0Var5;
                                                qb0Var2.U = new wk4();
                                                str7 = "audio/true-hd";
                                                iY = -1;
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z9 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i2113 = (z9 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map5 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i2114 = qb0Var2.z;
                                                        int i2115 = qb0Var2.B;
                                                        int i2116 = qb0Var2.A;
                                                        int i2117 = qb0Var2.o;
                                                        rc0Var = new rc0(i2114, i2115, i2116, i2117, i2117, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i2113;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA5 = lc1Var.a();
                                                dj4 dj4VarZ5 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ5;
                                                dj4VarZ5.d(mc1VarA5);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 4:
                                                byte[] bArrA = qb0Var2.a(str6);
                                                try {
                                                    r4 = bArrA[0];
                                                    try {
                                                        if (r4 != 2) {
                                                            throw nx2.a(null, "Error parsing vorbis codec private");
                                                        }
                                                        int i30 = 0;
                                                        int i31 = 1;
                                                        while (true) {
                                                            int i32 = bArrA[i31] & 255;
                                                            if (i32 != 255) {
                                                                int i33 = i31 + 1;
                                                                int i34 = i30 + i32;
                                                                rb0Var2 = rb0Var5;
                                                                int i35 = 0;
                                                                while (true) {
                                                                    int i36 = bArrA[i33] & 255;
                                                                    if (i36 != 255) {
                                                                        int i37 = i33 + 1;
                                                                        int i38 = i35 + i36;
                                                                        if (bArrA[i37] != 1) {
                                                                            throw nx2.a(null, "Error parsing vorbis codec private");
                                                                        }
                                                                        byte[] bArr4 = new byte[i34];
                                                                        System.arraycopy(bArrA, i37, bArr4, 0, i34);
                                                                        int i39 = i37 + i34;
                                                                        if (bArrA[i39] != 3) {
                                                                            throw nx2.a(null, "Error parsing vorbis codec private");
                                                                        }
                                                                        int i40 = i39 + i38;
                                                                        if (bArrA[i40] != 5) {
                                                                            throw nx2.a(null, "Error parsing vorbis codec private");
                                                                        }
                                                                        byte[] bArr5 = new byte[bArrA.length - i40];
                                                                        System.arraycopy(bArrA, i40, bArr5, 0, bArrA.length - i40);
                                                                        ArrayList arrayList = new ArrayList(2);
                                                                        arrayList.add(bArr4);
                                                                        arrayList.add(bArr5);
                                                                        str7 = "audio/vorbis";
                                                                        i3 = 8192;
                                                                        list = arrayList;
                                                                        iY = -1;
                                                                        str2 = null;
                                                                        list5 = list;
                                                                        if (qb0Var2.O != null) {
                                                                            str2 = yz5VarA.S;
                                                                            str7 = "video/dolby-vision";
                                                                        }
                                                                        boolean z10 = qb0Var2.W;
                                                                        if (qb0Var2.V) {
                                                                            i4 = 2;
                                                                        } else {
                                                                            i4 = 0;
                                                                        }
                                                                        int i2118 = (z10 ? 1 : 0) | i4;
                                                                        lc1Var = new lc1();
                                                                        zJ = nl2.j(str7);
                                                                        Map map6 = m0;
                                                                        if (zJ) {
                                                                            lc1Var.z = qb0Var2.P;
                                                                            lc1Var.A = qb0Var2.R;
                                                                            lc1Var.B = iY;
                                                                            i5 = 1;
                                                                        } else if (nl2.m(str7)) {
                                                                            if (qb0Var2.r == 0) {
                                                                                i10 = qb0Var2.p;
                                                                                i6 = -1;
                                                                                if (i10 == -1) {
                                                                                    i10 = qb0Var2.m;
                                                                                }
                                                                                qb0Var2.p = i10;
                                                                                i11 = qb0Var2.q;
                                                                                if (i11 == -1) {
                                                                                    i11 = qb0Var2.n;
                                                                                }
                                                                                qb0Var2.q = i11;
                                                                            } else {
                                                                                i6 = -1;
                                                                            }
                                                                            i7 = qb0Var2.p;
                                                                            if (i7 != i6) {
                                                                                f = -1.0f;
                                                                            } else {
                                                                                f = -1.0f;
                                                                            }
                                                                            if (qb0Var2.y) {
                                                                                if (qb0Var2.E != -1.0f) {
                                                                                    bArr = null;
                                                                                } else {
                                                                                    bArr = null;
                                                                                }
                                                                                int i2119 = qb0Var2.z;
                                                                                int i21110 = qb0Var2.B;
                                                                                int i21111 = qb0Var2.A;
                                                                                int i21112 = qb0Var2.o;
                                                                                rc0Var = new rc0(i2119, i21110, i21111, i21112, i21112, bArr);
                                                                            } else {
                                                                                rc0Var = null;
                                                                            }
                                                                            str4 = qb0Var2.a;
                                                                            if (str4 == null) {
                                                                                iIntValue = -1;
                                                                            } else {
                                                                                iIntValue = -1;
                                                                            }
                                                                            if (qb0Var2.s == 0) {
                                                                                i8 = iIntValue;
                                                                            } else {
                                                                                i8 = iIntValue;
                                                                            }
                                                                            lc1Var.r = qb0Var2.m;
                                                                            lc1Var.s = qb0Var2.n;
                                                                            lc1Var.v = f;
                                                                            lc1Var.u = i8;
                                                                            lc1Var.w = qb0Var2.w;
                                                                            lc1Var.x = qb0Var2.x;
                                                                            lc1Var.y = rc0Var;
                                                                            i5 = 2;
                                                                        } else {
                                                                            if ("application/x-subrip".equals(str7)) {
                                                                            }
                                                                            i5 = 3;
                                                                        }
                                                                        str5 = qb0Var2.a;
                                                                        if (str5 != null) {
                                                                            lc1Var.b = qb0Var2.a;
                                                                        }
                                                                        lc1Var.a = Integer.toString(i22);
                                                                        lc1Var.l = nl2.n(str7);
                                                                        lc1Var.m = i3;
                                                                        lc1Var.d = qb0Var2.X;
                                                                        lc1Var.e = i2118;
                                                                        lc1Var.o = list5;
                                                                        lc1Var.i = str2;
                                                                        lc1Var.p = qb0Var2.l;
                                                                        mc1 mc1VarA6 = lc1Var.a();
                                                                        dj4 dj4VarZ6 = w71Var.z(qb0Var2.c, i5);
                                                                        qb0Var2.Y = dj4VarZ6;
                                                                        dj4VarZ6.d(mc1VarA6);
                                                                        sparseArray.put(qb0Var2.c, qb0Var2);
                                                                        rb0Var5 = rb0Var2;
                                                                    } else {
                                                                        i35 += 255;
                                                                        i33++;
                                                                    }
                                                                }
                                                            } else {
                                                                i30 += 255;
                                                                i31++;
                                                            }
                                                        }
                                                    } catch (ArrayIndexOutOfBoundsException unused2) {
                                                        throw nx2.a(r4, "Error parsing vorbis codec private");
                                                    }
                                                } catch (ArrayIndexOutOfBoundsException unused3) {
                                                    r4 = 0;
                                                }
                                                break;
                                            case 5:
                                                str7 = "audio/mpeg-L2";
                                                rb0Var2 = rb0Var5;
                                                iY = -1;
                                                i3 = 4096;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z11 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i21113 = (z11 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map7 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i21114 = qb0Var2.z;
                                                        int i21115 = qb0Var2.B;
                                                        int i21116 = qb0Var2.A;
                                                        int i21117 = qb0Var2.o;
                                                        rc0Var = new rc0(i21114, i21115, i21116, i21117, i21117, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i21113;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA7 = lc1Var.a();
                                                dj4 dj4VarZ7 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ7;
                                                dj4VarZ7.d(mc1VarA7);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 6:
                                                str7 = "audio/mpeg";
                                                rb0Var2 = rb0Var5;
                                                iY = -1;
                                                i3 = 4096;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z12 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i21118 = (z12 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map8 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i21119 = qb0Var2.z;
                                                        int i211110 = qb0Var2.B;
                                                        int i211111 = qb0Var2.A;
                                                        int i211112 = qb0Var2.o;
                                                        rc0Var = new rc0(i21119, i211110, i211111, i211112, i211112, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i21118;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA8 = lc1Var.a();
                                                dj4 dj4VarZ8 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ8;
                                                dj4VarZ8.d(mc1VarA8);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 7:
                                                jx2 jx2Var3 = new jx2(qb0Var2.a(qb0Var2.b));
                                                try {
                                                    jx2Var3.H(16);
                                                    long jL = jx2Var3.l();
                                                    if (jL != 1482049860) {
                                                        if (jL != 859189832) {
                                                            if (jL == 826496599) {
                                                                int i41 = jx2Var3.b + 20;
                                                                byte[] bArr6 = jx2Var3.a;
                                                                while (true) {
                                                                    if (i41 >= bArr6.length - 4) {
                                                                        runtimeException = null;
                                                                        throw nx2.a(null, "Failed to find FourCC VC1 initialization data");
                                                                    }
                                                                    if (bArr6[i41] == 0 && bArr6[i41 + 1] == 0 && bArr6[i41 + 2] == 1) {
                                                                        if (bArr6[i41 + 3] == 15) {
                                                                            pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr6, i41, bArr6.length)));
                                                                        }
                                                                    }
                                                                    i41++;
                                                                    throw nx2.a(runtimeException, "Error parsing FourCC private data");
                                                                }
                                                            }
                                                            qi5.g("Unknown FourCC. Setting mimeType to video/x-unknown");
                                                            str2 = null;
                                                            pair = new Pair("video/x-unknown", null);
                                                            str7 = (String) pair.first;
                                                            rb0Var2 = rb0Var5;
                                                            list2 = (List) pair.second;
                                                            iY = -1;
                                                            i3 = -1;
                                                            list5 = list2;
                                                            if (qb0Var2.O != null) {
                                                                str2 = yz5VarA.S;
                                                                str7 = "video/dolby-vision";
                                                            }
                                                            boolean z13 = qb0Var2.W;
                                                            if (qb0Var2.V) {
                                                                i4 = 2;
                                                            } else {
                                                                i4 = 0;
                                                            }
                                                            int i211113 = (z13 ? 1 : 0) | i4;
                                                            lc1Var = new lc1();
                                                            zJ = nl2.j(str7);
                                                            Map map9 = m0;
                                                            if (zJ) {
                                                                lc1Var.z = qb0Var2.P;
                                                                lc1Var.A = qb0Var2.R;
                                                                lc1Var.B = iY;
                                                                i5 = 1;
                                                            } else if (nl2.m(str7)) {
                                                                if (qb0Var2.r == 0) {
                                                                    i10 = qb0Var2.p;
                                                                    i6 = -1;
                                                                    if (i10 == -1) {
                                                                        i10 = qb0Var2.m;
                                                                    }
                                                                    qb0Var2.p = i10;
                                                                    i11 = qb0Var2.q;
                                                                    if (i11 == -1) {
                                                                        i11 = qb0Var2.n;
                                                                    }
                                                                    qb0Var2.q = i11;
                                                                } else {
                                                                    i6 = -1;
                                                                }
                                                                i7 = qb0Var2.p;
                                                                if (i7 != i6) {
                                                                    f = -1.0f;
                                                                } else {
                                                                    f = -1.0f;
                                                                }
                                                                if (qb0Var2.y) {
                                                                    if (qb0Var2.E != -1.0f) {
                                                                        bArr = null;
                                                                    } else {
                                                                        bArr = null;
                                                                    }
                                                                    int i211114 = qb0Var2.z;
                                                                    int i211115 = qb0Var2.B;
                                                                    int i211116 = qb0Var2.A;
                                                                    int i211117 = qb0Var2.o;
                                                                    rc0Var = new rc0(i211114, i211115, i211116, i211117, i211117, bArr);
                                                                } else {
                                                                    rc0Var = null;
                                                                }
                                                                str4 = qb0Var2.a;
                                                                if (str4 == null) {
                                                                    iIntValue = -1;
                                                                } else {
                                                                    iIntValue = -1;
                                                                }
                                                                if (qb0Var2.s == 0) {
                                                                    i8 = iIntValue;
                                                                } else {
                                                                    i8 = iIntValue;
                                                                }
                                                                lc1Var.r = qb0Var2.m;
                                                                lc1Var.s = qb0Var2.n;
                                                                lc1Var.v = f;
                                                                lc1Var.u = i8;
                                                                lc1Var.w = qb0Var2.w;
                                                                lc1Var.x = qb0Var2.x;
                                                                lc1Var.y = rc0Var;
                                                                i5 = 2;
                                                            } else {
                                                                if ("application/x-subrip".equals(str7)) {
                                                                }
                                                                i5 = 3;
                                                            }
                                                            str5 = qb0Var2.a;
                                                            if (str5 != null) {
                                                                lc1Var.b = qb0Var2.a;
                                                            }
                                                            lc1Var.a = Integer.toString(i22);
                                                            lc1Var.l = nl2.n(str7);
                                                            lc1Var.m = i3;
                                                            lc1Var.d = qb0Var2.X;
                                                            lc1Var.e = i211113;
                                                            lc1Var.o = list5;
                                                            lc1Var.i = str2;
                                                            lc1Var.p = qb0Var2.l;
                                                            mc1 mc1VarA9 = lc1Var.a();
                                                            dj4 dj4VarZ9 = w71Var.z(qb0Var2.c, i5);
                                                            qb0Var2.Y = dj4VarZ9;
                                                            dj4VarZ9.d(mc1VarA9);
                                                            sparseArray.put(qb0Var2.c, qb0Var2);
                                                            rb0Var5 = rb0Var2;
                                                        } else {
                                                            pair = new Pair("video/3gpp", null);
                                                        }
                                                        break;
                                                    } else {
                                                        runtimeException = null;
                                                        try {
                                                            pair = new Pair("video/divx", null);
                                                        } catch (ArrayIndexOutOfBoundsException unused4) {
                                                        }
                                                    }
                                                    str2 = null;
                                                    str7 = (String) pair.first;
                                                    rb0Var2 = rb0Var5;
                                                    list2 = (List) pair.second;
                                                    iY = -1;
                                                    i3 = -1;
                                                    list5 = list2;
                                                    if (qb0Var2.O != null) {
                                                        str2 = yz5VarA.S;
                                                        str7 = "video/dolby-vision";
                                                    }
                                                    boolean z14 = qb0Var2.W;
                                                    if (qb0Var2.V) {
                                                        i4 = 2;
                                                    } else {
                                                        i4 = 0;
                                                    }
                                                    int i211118 = (z14 ? 1 : 0) | i4;
                                                    lc1Var = new lc1();
                                                    zJ = nl2.j(str7);
                                                    Map map10 = m0;
                                                    if (zJ) {
                                                        lc1Var.z = qb0Var2.P;
                                                        lc1Var.A = qb0Var2.R;
                                                        lc1Var.B = iY;
                                                        i5 = 1;
                                                    } else if (nl2.m(str7)) {
                                                        if (qb0Var2.r == 0) {
                                                            i10 = qb0Var2.p;
                                                            i6 = -1;
                                                            if (i10 == -1) {
                                                                i10 = qb0Var2.m;
                                                            }
                                                            qb0Var2.p = i10;
                                                            i11 = qb0Var2.q;
                                                            if (i11 == -1) {
                                                                i11 = qb0Var2.n;
                                                            }
                                                            qb0Var2.q = i11;
                                                        } else {
                                                            i6 = -1;
                                                        }
                                                        i7 = qb0Var2.p;
                                                        if (i7 != i6) {
                                                            f = -1.0f;
                                                        } else {
                                                            f = -1.0f;
                                                        }
                                                        if (qb0Var2.y) {
                                                            if (qb0Var2.E != -1.0f) {
                                                                bArr = null;
                                                            } else {
                                                                bArr = null;
                                                            }
                                                            int i211119 = qb0Var2.z;
                                                            int i2111110 = qb0Var2.B;
                                                            int i2111111 = qb0Var2.A;
                                                            int i2111112 = qb0Var2.o;
                                                            rc0Var = new rc0(i211119, i2111110, i2111111, i2111112, i2111112, bArr);
                                                        } else {
                                                            rc0Var = null;
                                                        }
                                                        str4 = qb0Var2.a;
                                                        if (str4 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (qb0Var2.s == 0) {
                                                            i8 = iIntValue;
                                                        } else {
                                                            i8 = iIntValue;
                                                        }
                                                        lc1Var.r = qb0Var2.m;
                                                        lc1Var.s = qb0Var2.n;
                                                        lc1Var.v = f;
                                                        lc1Var.u = i8;
                                                        lc1Var.w = qb0Var2.w;
                                                        lc1Var.x = qb0Var2.x;
                                                        lc1Var.y = rc0Var;
                                                        i5 = 2;
                                                    } else {
                                                        if ("application/x-subrip".equals(str7)) {
                                                        }
                                                        i5 = 3;
                                                    }
                                                    str5 = qb0Var2.a;
                                                    if (str5 != null) {
                                                        lc1Var.b = qb0Var2.a;
                                                    }
                                                    lc1Var.a = Integer.toString(i22);
                                                    lc1Var.l = nl2.n(str7);
                                                    lc1Var.m = i3;
                                                    lc1Var.d = qb0Var2.X;
                                                    lc1Var.e = i211118;
                                                    lc1Var.o = list5;
                                                    lc1Var.i = str2;
                                                    lc1Var.p = qb0Var2.l;
                                                    mc1 mc1VarA10 = lc1Var.a();
                                                    dj4 dj4VarZ10 = w71Var.z(qb0Var2.c, i5);
                                                    qb0Var2.Y = dj4VarZ10;
                                                    dj4VarZ10.d(mc1VarA10);
                                                    sparseArray.put(qb0Var2.c, qb0Var2);
                                                    rb0Var5 = rb0Var2;
                                                } catch (ArrayIndexOutOfBoundsException unused5) {
                                                    runtimeException = null;
                                                }
                                                break;
                                            case 8:
                                                byte[] bArr7 = new byte[4];
                                                System.arraycopy(qb0Var2.a(str6), 0, bArr7, 0, 4);
                                                listSingletonList = st1.q(bArr7);
                                                rb0Var2 = rb0Var5;
                                                str7 = "application/dvbsubs";
                                                iY = -1;
                                                i3 = -1;
                                                list = listSingletonList;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z15 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i2111113 = (z15 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map11 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i2111114 = qb0Var2.z;
                                                        int i2111115 = qb0Var2.B;
                                                        int i2111116 = qb0Var2.A;
                                                        int i2111117 = qb0Var2.o;
                                                        rc0Var = new rc0(i2111114, i2111115, i2111116, i2111117, i2111117, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i2111113;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA11 = lc1Var.a();
                                                dj4 dj4VarZ11 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ11;
                                                dj4VarZ11.d(mc1VarA11);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 10:
                                                an anVarA = an.a(new jx2(qb0Var2.a(qb0Var2.b)));
                                                ArrayList arrayList2 = anVarA.a;
                                                qb0Var2.Z = anVarA.b;
                                                str3 = anVarA.l;
                                                str7 = "video/avc";
                                                list4 = arrayList2;
                                                str2 = str3;
                                                rb0Var2 = rb0Var5;
                                                list2 = list4;
                                                iY = -1;
                                                i3 = -1;
                                                list5 = list2;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z16 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i2111118 = (z16 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map12 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i2111119 = qb0Var2.z;
                                                        int i21111110 = qb0Var2.B;
                                                        int i21111111 = qb0Var2.A;
                                                        int i21111112 = qb0Var2.o;
                                                        rc0Var = new rc0(i2111119, i21111110, i21111111, i21111112, i21111112, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i2111118;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA12 = lc1Var.a();
                                                dj4 dj4VarZ12 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ12;
                                                dj4VarZ12.d(mc1VarA12);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 11:
                                                listSingletonList = st1.q(qb0Var2.a(str6));
                                                rb0Var2 = rb0Var5;
                                                str7 = "application/vobsub";
                                                iY = -1;
                                                i3 = -1;
                                                list = listSingletonList;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z17 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i21111113 = (z17 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map13 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i21111114 = qb0Var2.z;
                                                        int i21111115 = qb0Var2.B;
                                                        int i21111116 = qb0Var2.A;
                                                        int i21111117 = qb0Var2.o;
                                                        rc0Var = new rc0(i21111114, i21111115, i21111116, i21111117, i21111117, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i21111113;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA13 = lc1Var.a();
                                                dj4 dj4VarZ13 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ13;
                                                dj4VarZ13.d(mc1VarA13);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 12:
                                                str7 = "audio/vnd.dts.hd";
                                                rb0Var2 = rb0Var5;
                                                iY = -1;
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z18 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i21111118 = (z18 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map14 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i21111119 = qb0Var2.z;
                                                        int i211111110 = qb0Var2.B;
                                                        int i211111111 = qb0Var2.A;
                                                        int i211111112 = qb0Var2.o;
                                                        rc0Var = new rc0(i21111119, i211111110, i211111111, i211111112, i211111112, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i21111118;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA14 = lc1Var.a();
                                                dj4 dj4VarZ14 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ14;
                                                dj4VarZ14.d(mc1VarA14);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 13:
                                                List listSingletonList2 = Collections.singletonList(qb0Var2.a(str6));
                                                f fVarE = s55.e(qb0Var2.k);
                                                qb0Var2.R = fVarE.b;
                                                qb0Var2.P = fVarE.c;
                                                str7 = "audio/mp4a-latm";
                                                rb0Var2 = rb0Var5;
                                                str2 = fVarE.a;
                                                i3 = -1;
                                                list3 = listSingletonList2;
                                                iY = -1;
                                                list5 = list3;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z19 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i211111113 = (z19 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map15 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i211111114 = qb0Var2.z;
                                                        int i211111115 = qb0Var2.B;
                                                        int i211111116 = qb0Var2.A;
                                                        int i211111117 = qb0Var2.o;
                                                        rc0Var = new rc0(i211111114, i211111115, i211111116, i211111117, i211111117, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i211111113;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA15 = lc1Var.a();
                                                dj4 dj4VarZ15 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ15;
                                                dj4VarZ15.d(mc1VarA15);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 14:
                                                str7 = "audio/ac3";
                                                rb0Var2 = rb0Var5;
                                                iY = -1;
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z110 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i211111118 = (z110 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map16 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i211111119 = qb0Var2.z;
                                                        int i2111111110 = qb0Var2.B;
                                                        int i2111111111 = qb0Var2.A;
                                                        int i2111111112 = qb0Var2.o;
                                                        rc0Var = new rc0(i211111119, i2111111110, i2111111111, i2111111112, i2111111112, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i211111118;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA16 = lc1Var.a();
                                                dj4 dj4VarZ16 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ16;
                                                dj4VarZ16.d(mc1VarA16);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 15:
                                            case 21:
                                                str7 = "audio/vnd.dts";
                                                rb0Var2 = rb0Var5;
                                                iY = -1;
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z111 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i2111111113 = (z111 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map17 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i2111111114 = qb0Var2.z;
                                                        int i2111111115 = qb0Var2.B;
                                                        int i2111111116 = qb0Var2.A;
                                                        int i2111111117 = qb0Var2.o;
                                                        rc0Var = new rc0(i2111111114, i2111111115, i2111111116, i2111111117, i2111111117, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i2111111113;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA17 = lc1Var.a();
                                                dj4 dj4VarZ17 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ17;
                                                dj4VarZ17.d(mc1VarA17);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 16:
                                                str7 = "video/av01";
                                                rb0Var2 = rb0Var5;
                                                iY = -1;
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z112 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i2111111118 = (z112 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map18 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i2111111119 = qb0Var2.z;
                                                        int i21111111110 = qb0Var2.B;
                                                        int i21111111111 = qb0Var2.A;
                                                        int i21111111112 = qb0Var2.o;
                                                        rc0Var = new rc0(i2111111119, i21111111110, i21111111111, i21111111112, i21111111112, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i2111111118;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA18 = lc1Var.a();
                                                dj4 dj4VarZ18 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ18;
                                                dj4VarZ18.d(mc1VarA18);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 17:
                                                str7 = "video/x-vnd.on2.vp8";
                                                rb0Var2 = rb0Var5;
                                                iY = -1;
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z113 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i21111111113 = (z113 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map19 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i21111111114 = qb0Var2.z;
                                                        int i21111111115 = qb0Var2.B;
                                                        int i21111111116 = qb0Var2.A;
                                                        int i21111111117 = qb0Var2.o;
                                                        rc0Var = new rc0(i21111111114, i21111111115, i21111111116, i21111111117, i21111111117, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i21111111113;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA19 = lc1Var.a();
                                                dj4 dj4VarZ19 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ19;
                                                dj4VarZ19.d(mc1VarA19);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 18:
                                                str7 = "video/x-vnd.on2.vp9";
                                                rb0Var2 = rb0Var5;
                                                iY = -1;
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z114 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i21111111118 = (z114 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map110 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i21111111119 = qb0Var2.z;
                                                        int i211111111110 = qb0Var2.B;
                                                        int i211111111111 = qb0Var2.A;
                                                        int i211111111112 = qb0Var2.o;
                                                        rc0Var = new rc0(i21111111119, i211111111110, i211111111111, i211111111112, i211111111112, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i21111111118;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA110 = lc1Var.a();
                                                dj4 dj4VarZ110 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ110;
                                                dj4VarZ110.d(mc1VarA110);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case Base64.Encoder.LINE_GROUPS /* 19 */:
                                                rb0Var2 = rb0Var5;
                                                str7 = "application/pgs";
                                                iY = -1;
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z115 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i211111111113 = (z115 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map111 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i211111111114 = qb0Var2.z;
                                                        int i211111111115 = qb0Var2.B;
                                                        int i211111111116 = qb0Var2.A;
                                                        int i211111111117 = qb0Var2.o;
                                                        rc0Var = new rc0(i211111111114, i211111111115, i211111111116, i211111111117, i211111111117, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i211111111113;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA111 = lc1Var.a();
                                                dj4 dj4VarZ111 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ111;
                                                dj4VarZ111.d(mc1VarA111);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 20:
                                                rb0Var2 = rb0Var5;
                                                iY = -1;
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z116 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i211111111118 = (z116 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map112 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i211111111119 = qb0Var2.z;
                                                        int i2111111111110 = qb0Var2.B;
                                                        int i2111111111111 = qb0Var2.A;
                                                        int i2111111111112 = qb0Var2.o;
                                                        rc0Var = new rc0(i211111111119, i2111111111110, i2111111111111, i2111111111112, i2111111111112, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i211111111118;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA112 = lc1Var.a();
                                                dj4 dj4VarZ112 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ112;
                                                dj4VarZ112.d(mc1VarA112);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 22:
                                                rb0Var3 = rb0Var5;
                                                if (qb0Var2.Q == 32) {
                                                    rb0Var2 = rb0Var3;
                                                    str7 = "audio/raw";
                                                    iY = 4;
                                                } else {
                                                    qi5.g("Unsupported floating point PCM bit depth: " + qb0Var2.Q + ". Setting mimeType to audio/x-unknown");
                                                    rb0Var2 = rb0Var3;
                                                    str7 = "audio/x-unknown";
                                                    iY = -1;
                                                }
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z117 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i2111111111113 = (z117 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map113 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i2111111111114 = qb0Var2.z;
                                                        int i2111111111115 = qb0Var2.B;
                                                        int i2111111111116 = qb0Var2.A;
                                                        int i2111111111117 = qb0Var2.o;
                                                        rc0Var = new rc0(i2111111111114, i2111111111115, i2111111111116, i2111111111117, i2111111111117, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i2111111111113;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA113 = lc1Var.a();
                                                dj4 dj4VarZ113 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ113;
                                                dj4VarZ113.d(mc1VarA113);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 23:
                                                rb0Var3 = rb0Var5;
                                                int i42 = qb0Var2.Q;
                                                if (i42 == 8) {
                                                    rb0Var2 = rb0Var3;
                                                    str7 = "audio/raw";
                                                    iY = 3;
                                                } else {
                                                    if (i42 == 16) {
                                                        iY = 268435456;
                                                    } else if (i42 == 24) {
                                                        iY = 1342177280;
                                                    } else if (i42 == 32) {
                                                        iY = 1610612736;
                                                    } else {
                                                        qi5.g("Unsupported big endian PCM bit depth: " + qb0Var2.Q + ". Setting mimeType to audio/x-unknown");
                                                        rb0Var2 = rb0Var3;
                                                        str7 = "audio/x-unknown";
                                                        iY = -1;
                                                    }
                                                    rb0Var2 = rb0Var3;
                                                    str7 = "audio/raw";
                                                }
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z118 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i2111111111118 = (z118 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map114 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i2111111111119 = qb0Var2.z;
                                                        int i21111111111110 = qb0Var2.B;
                                                        int i21111111111111 = qb0Var2.A;
                                                        int i21111111111112 = qb0Var2.o;
                                                        rc0Var = new rc0(i2111111111119, i21111111111110, i21111111111111, i21111111111112, i21111111111112, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i2111111111118;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA114 = lc1Var.a();
                                                dj4 dj4VarZ114 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ114;
                                                dj4VarZ114.d(mc1VarA114);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                                                rb0Var3 = rb0Var5;
                                                iY = lw4.y(qb0Var2.Q);
                                                if (iY == 0) {
                                                    qi5.g("Unsupported little endian PCM bit depth: " + qb0Var2.Q + ". Setting mimeType to audio/x-unknown");
                                                    rb0Var2 = rb0Var3;
                                                    str7 = "audio/x-unknown";
                                                    iY = -1;
                                                    i3 = -1;
                                                    list = null;
                                                    str2 = null;
                                                    list5 = list;
                                                    if (qb0Var2.O != null) {
                                                        str2 = yz5VarA.S;
                                                        str7 = "video/dolby-vision";
                                                    }
                                                    boolean z119 = qb0Var2.W;
                                                    if (qb0Var2.V) {
                                                        i4 = 2;
                                                    } else {
                                                        i4 = 0;
                                                    }
                                                    int i21111111111113 = (z119 ? 1 : 0) | i4;
                                                    lc1Var = new lc1();
                                                    zJ = nl2.j(str7);
                                                    Map map115 = m0;
                                                    if (zJ) {
                                                        lc1Var.z = qb0Var2.P;
                                                        lc1Var.A = qb0Var2.R;
                                                        lc1Var.B = iY;
                                                        i5 = 1;
                                                    } else if (nl2.m(str7)) {
                                                        if (qb0Var2.r == 0) {
                                                            i10 = qb0Var2.p;
                                                            i6 = -1;
                                                            if (i10 == -1) {
                                                                i10 = qb0Var2.m;
                                                            }
                                                            qb0Var2.p = i10;
                                                            i11 = qb0Var2.q;
                                                            if (i11 == -1) {
                                                                i11 = qb0Var2.n;
                                                            }
                                                            qb0Var2.q = i11;
                                                        } else {
                                                            i6 = -1;
                                                        }
                                                        i7 = qb0Var2.p;
                                                        if (i7 != i6) {
                                                            f = -1.0f;
                                                        } else {
                                                            f = -1.0f;
                                                        }
                                                        if (qb0Var2.y) {
                                                            if (qb0Var2.E != -1.0f) {
                                                                bArr = null;
                                                            } else {
                                                                bArr = null;
                                                            }
                                                            int i21111111111114 = qb0Var2.z;
                                                            int i21111111111115 = qb0Var2.B;
                                                            int i21111111111116 = qb0Var2.A;
                                                            int i21111111111117 = qb0Var2.o;
                                                            rc0Var = new rc0(i21111111111114, i21111111111115, i21111111111116, i21111111111117, i21111111111117, bArr);
                                                        } else {
                                                            rc0Var = null;
                                                        }
                                                        str4 = qb0Var2.a;
                                                        if (str4 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (qb0Var2.s == 0) {
                                                            i8 = iIntValue;
                                                        } else {
                                                            i8 = iIntValue;
                                                        }
                                                        lc1Var.r = qb0Var2.m;
                                                        lc1Var.s = qb0Var2.n;
                                                        lc1Var.v = f;
                                                        lc1Var.u = i8;
                                                        lc1Var.w = qb0Var2.w;
                                                        lc1Var.x = qb0Var2.x;
                                                        lc1Var.y = rc0Var;
                                                        i5 = 2;
                                                    } else {
                                                        if ("application/x-subrip".equals(str7)) {
                                                        }
                                                        i5 = 3;
                                                    }
                                                    str5 = qb0Var2.a;
                                                    if (str5 != null) {
                                                        lc1Var.b = qb0Var2.a;
                                                    }
                                                    lc1Var.a = Integer.toString(i22);
                                                    lc1Var.l = nl2.n(str7);
                                                    lc1Var.m = i3;
                                                    lc1Var.d = qb0Var2.X;
                                                    lc1Var.e = i21111111111113;
                                                    lc1Var.o = list5;
                                                    lc1Var.i = str2;
                                                    lc1Var.p = qb0Var2.l;
                                                    mc1 mc1VarA115 = lc1Var.a();
                                                    dj4 dj4VarZ115 = w71Var.z(qb0Var2.c, i5);
                                                    qb0Var2.Y = dj4VarZ115;
                                                    dj4VarZ115.d(mc1VarA115);
                                                    sparseArray.put(qb0Var2.c, qb0Var2);
                                                    rb0Var5 = rb0Var2;
                                                }
                                                rb0Var2 = rb0Var3;
                                                str7 = "audio/raw";
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z1110 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i21111111111118 = (z1110 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map116 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i21111111111119 = qb0Var2.z;
                                                        int i211111111111110 = qb0Var2.B;
                                                        int i211111111111111 = qb0Var2.A;
                                                        int i211111111111112 = qb0Var2.o;
                                                        rc0Var = new rc0(i21111111111119, i211111111111110, i211111111111111, i211111111111112, i211111111111112, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i21111111111118;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA116 = lc1Var.a();
                                                dj4 dj4VarZ116 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ116;
                                                dj4VarZ116.d(mc1VarA116);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 25:
                                                listSingletonList = st1.r(i0, qb0Var2.a(str6));
                                                rb0Var2 = rb0Var5;
                                                str7 = "text/x-ssa";
                                                iY = -1;
                                                i3 = -1;
                                                list = listSingletonList;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z1111 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i211111111111113 = (z1111 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map117 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i211111111111114 = qb0Var2.z;
                                                        int i211111111111115 = qb0Var2.B;
                                                        int i211111111111116 = qb0Var2.A;
                                                        int i211111111111117 = qb0Var2.o;
                                                        rc0Var = new rc0(i211111111111114, i211111111111115, i211111111111116, i211111111111117, i211111111111117, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i211111111111113;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA117 = lc1Var.a();
                                                dj4 dj4VarZ117 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ117;
                                                dj4VarZ117.d(mc1VarA117);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                                                yk1 yk1VarA = yk1.a(new jx2(qb0Var2.a(qb0Var2.b)));
                                                List list6 = yk1VarA.a;
                                                qb0Var2.Z = yk1VarA.b;
                                                str3 = yk1VarA.j;
                                                str7 = "video/hevc";
                                                list4 = list6;
                                                str2 = str3;
                                                rb0Var2 = rb0Var5;
                                                list2 = list4;
                                                iY = -1;
                                                i3 = -1;
                                                list5 = list2;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z1112 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i211111111111118 = (z1112 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map118 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i211111111111119 = qb0Var2.z;
                                                        int i2111111111111110 = qb0Var2.B;
                                                        int i2111111111111111 = qb0Var2.A;
                                                        int i2111111111111112 = qb0Var2.o;
                                                        rc0Var = new rc0(i211111111111119, i2111111111111110, i2111111111111111, i2111111111111112, i2111111111111112, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i211111111111118;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA118 = lc1Var.a();
                                                dj4 dj4VarZ118 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ118;
                                                dj4VarZ118.d(mc1VarA118);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 27:
                                                rb0Var2 = rb0Var5;
                                                str7 = "text/vtt";
                                                iY = -1;
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z1113 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i2111111111111113 = (z1113 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map119 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i2111111111111114 = qb0Var2.z;
                                                        int i2111111111111115 = qb0Var2.B;
                                                        int i2111111111111116 = qb0Var2.A;
                                                        int i2111111111111117 = qb0Var2.o;
                                                        rc0Var = new rc0(i2111111111111114, i2111111111111115, i2111111111111116, i2111111111111117, i2111111111111117, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i2111111111111113;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA119 = lc1Var.a();
                                                dj4 dj4VarZ119 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ119;
                                                dj4VarZ119.d(mc1VarA119);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 28:
                                                rb0Var2 = rb0Var5;
                                                str7 = "application/x-subrip";
                                                iY = -1;
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z1114 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i2111111111111118 = (z1114 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map1110 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i2111111111111119 = qb0Var2.z;
                                                        int i21111111111111110 = qb0Var2.B;
                                                        int i21111111111111111 = qb0Var2.A;
                                                        int i21111111111111112 = qb0Var2.o;
                                                        rc0Var = new rc0(i2111111111111119, i21111111111111110, i21111111111111111, i21111111111111112, i21111111111111112, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i2111111111111118;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA1110 = lc1Var.a();
                                                dj4 dj4VarZ1110 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ1110;
                                                dj4VarZ1110.d(mc1VarA1110);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 29:
                                                str7 = "video/mpeg2";
                                                rb0Var2 = rb0Var5;
                                                iY = -1;
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z1115 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i21111111111111113 = (z1115 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map1111 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i21111111111111114 = qb0Var2.z;
                                                        int i21111111111111115 = qb0Var2.B;
                                                        int i21111111111111116 = qb0Var2.A;
                                                        int i21111111111111117 = qb0Var2.o;
                                                        rc0Var = new rc0(i21111111111111114, i21111111111111115, i21111111111111116, i21111111111111117, i21111111111111117, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i21111111111111113;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA1111 = lc1Var.a();
                                                dj4 dj4VarZ1111 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ1111;
                                                dj4VarZ1111.d(mc1VarA1111);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 30:
                                                str7 = "audio/eac3";
                                                rb0Var2 = rb0Var5;
                                                iY = -1;
                                                i3 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z1116 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i21111111111111118 = (z1116 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map1112 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i21111111111111119 = qb0Var2.z;
                                                        int i211111111111111110 = qb0Var2.B;
                                                        int i211111111111111111 = qb0Var2.A;
                                                        int i211111111111111112 = qb0Var2.o;
                                                        rc0Var = new rc0(i21111111111111119, i211111111111111110, i211111111111111111, i211111111111111112, i211111111111111112, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i21111111111111118;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA1112 = lc1Var.a();
                                                dj4 dj4VarZ1112 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ1112;
                                                dj4VarZ1112.d(mc1VarA1112);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 31:
                                                str7 = "audio/flac";
                                                listSingletonList = Collections.singletonList(qb0Var2.a(str6));
                                                rb0Var2 = rb0Var5;
                                                iY = -1;
                                                i3 = -1;
                                                list = listSingletonList;
                                                str2 = null;
                                                list5 = list;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z1117 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i211111111111111113 = (z1117 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map1113 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i211111111111111114 = qb0Var2.z;
                                                        int i211111111111111115 = qb0Var2.B;
                                                        int i211111111111111116 = qb0Var2.A;
                                                        int i211111111111111117 = qb0Var2.o;
                                                        rc0Var = new rc0(i211111111111111114, i211111111111111115, i211111111111111116, i211111111111111117, i211111111111111117, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i211111111111111113;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA1113 = lc1Var.a();
                                                dj4 dj4VarZ1113 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ1113;
                                                dj4VarZ1113.d(mc1VarA1113);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            case 32:
                                                ArrayList arrayList3 = new ArrayList(3);
                                                arrayList3.add(qb0Var2.a(qb0Var2.b));
                                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                                arrayList3.add(byteBufferAllocate.order(byteOrder).putLong(qb0Var2.S).array());
                                                arrayList3.add(ByteBuffer.allocate(8).order(byteOrder).putLong(qb0Var2.T).array());
                                                str7 = "audio/opus";
                                                rb0Var2 = rb0Var5;
                                                str2 = null;
                                                i3 = 5760;
                                                list3 = arrayList3;
                                                iY = -1;
                                                list5 = list3;
                                                if (qb0Var2.O != null) {
                                                    str2 = yz5VarA.S;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z1118 = qb0Var2.W;
                                                if (qb0Var2.V) {
                                                    i4 = 2;
                                                } else {
                                                    i4 = 0;
                                                }
                                                int i211111111111111118 = (z1118 ? 1 : 0) | i4;
                                                lc1Var = new lc1();
                                                zJ = nl2.j(str7);
                                                Map map1114 = m0;
                                                if (zJ) {
                                                    lc1Var.z = qb0Var2.P;
                                                    lc1Var.A = qb0Var2.R;
                                                    lc1Var.B = iY;
                                                    i5 = 1;
                                                } else if (nl2.m(str7)) {
                                                    if (qb0Var2.r == 0) {
                                                        i10 = qb0Var2.p;
                                                        i6 = -1;
                                                        if (i10 == -1) {
                                                            i10 = qb0Var2.m;
                                                        }
                                                        qb0Var2.p = i10;
                                                        i11 = qb0Var2.q;
                                                        if (i11 == -1) {
                                                            i11 = qb0Var2.n;
                                                        }
                                                        qb0Var2.q = i11;
                                                    } else {
                                                        i6 = -1;
                                                    }
                                                    i7 = qb0Var2.p;
                                                    if (i7 != i6) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (qb0Var2.y) {
                                                        if (qb0Var2.E != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i211111111111111119 = qb0Var2.z;
                                                        int i2111111111111111110 = qb0Var2.B;
                                                        int i2111111111111111111 = qb0Var2.A;
                                                        int i2111111111111111112 = qb0Var2.o;
                                                        rc0Var = new rc0(i211111111111111119, i2111111111111111110, i2111111111111111111, i2111111111111111112, i2111111111111111112, bArr);
                                                    } else {
                                                        rc0Var = null;
                                                    }
                                                    str4 = qb0Var2.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (qb0Var2.s == 0) {
                                                        i8 = iIntValue;
                                                    } else {
                                                        i8 = iIntValue;
                                                    }
                                                    lc1Var.r = qb0Var2.m;
                                                    lc1Var.s = qb0Var2.n;
                                                    lc1Var.v = f;
                                                    lc1Var.u = i8;
                                                    lc1Var.w = qb0Var2.w;
                                                    lc1Var.x = qb0Var2.x;
                                                    lc1Var.y = rc0Var;
                                                    i5 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i5 = 3;
                                                }
                                                str5 = qb0Var2.a;
                                                if (str5 != null) {
                                                    lc1Var.b = qb0Var2.a;
                                                }
                                                lc1Var.a = Integer.toString(i22);
                                                lc1Var.l = nl2.n(str7);
                                                lc1Var.m = i3;
                                                lc1Var.d = qb0Var2.X;
                                                lc1Var.e = i211111111111111118;
                                                lc1Var.o = list5;
                                                lc1Var.i = str2;
                                                lc1Var.p = qb0Var2.l;
                                                mc1 mc1VarA1114 = lc1Var.a();
                                                dj4 dj4VarZ1114 = w71Var.z(qb0Var2.c, i5);
                                                qb0Var2.Y = dj4VarZ1114;
                                                dj4VarZ1114.d(mc1VarA1114);
                                                sparseArray.put(qb0Var2.c, qb0Var2);
                                                rb0Var5 = rb0Var2;
                                                break;
                                            default:
                                                throw nx2.a(null, "Unrecognized codec identifier.");
                                        }
                                    default:
                                        rb0Var5.w = null;
                                        z3 = false;
                                        r3 = v71Var;
                                        break;
                                }
                                break;
                            case 19899:
                                int i43 = rb0Var5.y;
                                if (i43 != i14) {
                                    long j3 = rb0Var5.z;
                                    if (j3 != -1) {
                                        if (i43 == 475249515) {
                                            rb0Var5.B = j3;
                                        } else if (i43 == 290298740 && rb0Var5.D == -1) {
                                            rb0Var5.D = j3;
                                        }
                                        z3 = false;
                                        r3 = v71Var;
                                        break;
                                    }
                                }
                                throw nx2.a(null, "Mandatory element SeekID or SeekPosition not found");
                            case 25152:
                                rb0Var5.c(i15);
                                qb0 qb0Var3 = rb0Var5.w;
                                if (qb0Var3.h) {
                                    cj4 cj4Var = qb0Var3.j;
                                    if (cj4Var == null) {
                                        throw nx2.a(null, "Encrypted Track found but ContentEncKeyID was not found");
                                    }
                                    qb0Var3.l = new ly0(new ky0(wy.a, null, "video/webm", cj4Var.b));
                                }
                                z3 = false;
                                r3 = v71Var;
                                break;
                            case 28032:
                                rb0Var5.c(i15);
                                qb0 qb0Var4 = rb0Var5.w;
                                if (qb0Var4.h && qb0Var4.i != null) {
                                    throw nx2.a(null, "Combining encryption and compression is not supported");
                                }
                                z3 = false;
                                r3 = v71Var;
                                break;
                            case 290298740:
                                if (rb0Var5.F && !rb0Var5.x && rb0Var5.C != -1) {
                                    if (rb0Var5.B != -1) {
                                        rb0Var5.A = true;
                                    } else {
                                        rb0Var5.g0.A(new cn(rb0Var5.v));
                                        rb0Var5.x = true;
                                    }
                                }
                                z3 = false;
                                r3 = v71Var;
                                break;
                            case 357149030:
                                if (rb0Var5.t == -9223372036854775807L) {
                                    rb0Var5.t = 1000000L;
                                }
                                long j4 = rb0Var5.u;
                                if (j4 != -9223372036854775807L) {
                                    rb0Var5.v = rb0Var5.m(j4);
                                }
                                z3 = false;
                                r3 = v71Var;
                                break;
                            case 374648427:
                                if (sparseArray.size() == 0) {
                                    throw nx2.a(null, "No valid tracks were found");
                                }
                                rb0Var5.g0.r();
                                z3 = false;
                                r3 = v71Var;
                                break;
                                break;
                            case 475249515:
                                if (!rb0Var5.x) {
                                    w71 w71Var2 = rb0Var5.g0;
                                    jf4 jf4Var = rb0Var5.H;
                                    jf4 jf4Var2 = rb0Var5.I;
                                    if (rb0Var5.s == -1 || rb0Var5.v == -9223372036854775807L || jf4Var == null || (i12 = jf4Var.S) == 0 || jf4Var2 == null || jf4Var2.S != i12) {
                                        cnVar = new cn(rb0Var5.v);
                                    } else {
                                        int[] iArrCopyOf = new int[i12];
                                        long[] jArrCopyOf = new long[i12];
                                        long[] jArrCopyOf2 = new long[i12];
                                        long[] jArrCopyOf3 = new long[i12];
                                        for (int i44 = i13; i44 < i12; i44++) {
                                            jArrCopyOf3[i44] = jf4Var.m(i44);
                                            jArrCopyOf[i44] = jf4Var2.m(i44) + rb0Var5.s;
                                        }
                                        int i45 = 0;
                                        while (true) {
                                            int i46 = i12 - 1;
                                            if (i45 < i46) {
                                                int i47 = i45 + 1;
                                                iArrCopyOf[i45] = (int) (jArrCopyOf[i47] - jArrCopyOf[i45]);
                                                jArrCopyOf2[i45] = jArrCopyOf3[i47] - jArrCopyOf3[i45];
                                                i45 = i47;
                                            } else {
                                                iArrCopyOf[i46] = (int) ((rb0Var5.s + rb0Var5.r) - jArrCopyOf[i46]);
                                                long j5 = rb0Var5.v - jArrCopyOf3[i46];
                                                jArrCopyOf2[i46] = j5;
                                                if (j5 <= 0) {
                                                    qi5.g("Discarding last cue point with unexpected duration: " + j5);
                                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i46);
                                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i46);
                                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i46);
                                                    jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i46);
                                                }
                                                cnVar = new q90(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
                                            }
                                        }
                                    }
                                    w71Var2.A(cnVar);
                                    rb0Var5.x = true;
                                }
                                rb0Var5.H = null;
                                rb0Var5.I = null;
                                z3 = false;
                                r3 = v71Var;
                                break;
                            default:
                                z3 = false;
                                r3 = v71Var;
                                break;
                        }
                    } else {
                        ?? r5 = i13;
                        if (r7.d == 0) {
                            ?? r6 = v71Var;
                            int i48 = 4;
                            long jE = r8.e(r6, true, r5, 4);
                            if (jE == -2) {
                                byte[] bArr8 = r7.b;
                                r6.q();
                                ?? r9 = r5;
                                while (true) {
                                    r6.d(r9, bArr8, i48);
                                    byte b2 = bArr8[r9];
                                    int i49 = 0;
                                    while (true) {
                                        long[] jArr = uw4.e;
                                        if (i49 >= 8) {
                                            i2 = -1;
                                        } else if ((((long) b2) & jArr[i49]) != 0) {
                                            i2 = i49 + 1;
                                        } else {
                                            i49++;
                                        }
                                    }
                                    if (i2 != -1 && i2 <= 4) {
                                        iA = (int) uw4.a(i2, false, bArr8);
                                        Object obj = ((qk5) r7.h).S;
                                        if (iA == 357149030 || iA == 524531317 || iA == 475249515 || iA == 374648427) {
                                        }
                                    }
                                    r6.s(1);
                                    r9 = 0;
                                    i48 = 4;
                                }
                                r6.s(i2);
                                jE = iA;
                            }
                            z = true;
                            if (jE == -1) {
                                z4 = false;
                                z2 = false;
                                r1 = r6;
                            } else {
                                r7.e = (int) jE;
                                r7.d = 1;
                                r0 = r6;
                            }
                            if (z4) {
                                position = r1.getPosition();
                                rb0Var = this;
                                if (rb0Var.E) {
                                    rb0Var.C = position;
                                    za1Var.a = rb0Var.D;
                                    rb0Var.E = z2;
                                    return 1;
                                }
                                if (rb0Var.A) {
                                    if (rb0Var.C == -1) {
                                        rb0Var.C = position;
                                    }
                                    za1Var.a = rb0Var.B;
                                    rb0Var.A = false;
                                    return 1;
                                }
                                if (rb0Var.x) {
                                    j = rb0Var.C;
                                    if (j != -1) {
                                        za1Var.a = j;
                                        rb0Var.C = -1L;
                                        return 1;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                rb0Var = this;
                            }
                            rb0Var4 = rb0Var;
                            i13 = 0;
                        } else {
                            r0 = v71Var;
                            z = true;
                        }
                        if (r7.d == z) {
                            r7.f = r8.e(r0, false, z, 8);
                            r7.d = 2;
                        }
                        ?? r10 = (qk5) r7.h;
                        int i50 = r7.e;
                        Object obj2 = r10.S;
                        switch (i50) {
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
                        if (i != 0) {
                            if (i == 1) {
                                long position2 = r0.getPosition();
                                arrayDeque.push(new gq0(r7.e, r7.f + position2));
                                qk5 qk5Var2 = (qk5) r7.h;
                                int i51 = r7.e;
                                long j6 = r7.f;
                                rb0 rb0Var6 = (rb0) qk5Var2.S;
                                r26.h(rb0Var6.g0);
                                if (i51 != 160) {
                                    if (i51 == 174) {
                                        qb0 qb0Var5 = new qb0();
                                        qb0Var5.m = -1;
                                        qb0Var5.n = -1;
                                        qb0Var5.o = -1;
                                        qb0Var5.p = -1;
                                        qb0Var5.q = -1;
                                        qb0Var5.r = 0;
                                        qb0Var5.s = -1;
                                        qb0Var5.t = 0.0f;
                                        qb0Var5.u = 0.0f;
                                        qb0Var5.v = 0.0f;
                                        qb0Var5.w = null;
                                        qb0Var5.x = -1;
                                        qb0Var5.y = false;
                                        qb0Var5.z = -1;
                                        qb0Var5.A = -1;
                                        qb0Var5.B = -1;
                                        qb0Var5.C = 1000;
                                        qb0Var5.D = 200;
                                        qb0Var5.E = -1.0f;
                                        qb0Var5.F = -1.0f;
                                        qb0Var5.G = -1.0f;
                                        qb0Var5.H = -1.0f;
                                        qb0Var5.I = -1.0f;
                                        qb0Var5.J = -1.0f;
                                        qb0Var5.K = -1.0f;
                                        qb0Var5.L = -1.0f;
                                        qb0Var5.M = -1.0f;
                                        qb0Var5.N = -1.0f;
                                        qb0Var5.P = 1;
                                        qb0Var5.Q = -1;
                                        qb0Var5.R = 8000;
                                        qb0Var5.S = 0L;
                                        qb0Var5.T = 0L;
                                        qb0Var5.W = true;
                                        qb0Var5.X = "eng";
                                        rb0Var6.w = qb0Var5;
                                    } else if (i51 == 187) {
                                        z2 = false;
                                        rb0Var6.J = false;
                                    } else if (i51 == 19899) {
                                        rb0Var6.y = -1;
                                        rb0Var6.z = -1L;
                                    } else if (i51 == 20533) {
                                        rb0Var6.c(i51);
                                        rb0Var6.w.h = true;
                                    } else if (i51 == 21968) {
                                        rb0Var6.c(i51);
                                        rb0Var6.w.y = true;
                                    } else if (i51 == 408125543) {
                                        long j7 = rb0Var6.s;
                                        if (j7 != -1 && j7 != position2) {
                                            throw nx2.a(null, "Multiple Segment elements not supported");
                                        }
                                        rb0Var6.s = position2;
                                        rb0Var6.r = j6;
                                    } else if (i51 == 475249515) {
                                        rb0Var6.H = new jf4(8);
                                        rb0Var6.I = new jf4(8);
                                    } else if (i51 == 524531317 && !rb0Var6.x) {
                                        boolean z20 = rb0Var6.d;
                                        if (z20 && rb0Var6.B != -1) {
                                            rb0Var6.A = true;
                                        } else if (!z20 || rb0Var6.D == -1 || rb0Var6.F) {
                                            rb0Var6.g0.A(new cn(rb0Var6.v));
                                            rb0Var6.x = true;
                                        } else {
                                            rb0Var6.F = true;
                                            rb0Var6.E = true;
                                        }
                                    }
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    rb0Var6.V = false;
                                    rb0Var6.W = 0L;
                                }
                                r7.d = z2 ? 1 : 0;
                                r2 = r0;
                            } else if (i == 2) {
                                long j8 = r7.f;
                                if (j8 > 8) {
                                    throw nx2.a(null, "Invalid integer size: " + r7.f);
                                }
                                r10.y(i50, r7.a(r0, (int) j8));
                                z3 = false;
                                r7.d = 0;
                                r3 = r0;
                            } else if (i == 3) {
                                long j9 = r7.f;
                                if (j9 > 2147483647L) {
                                    throw nx2.a(null, "String element size: " + r7.f);
                                }
                                int i52 = (int) j9;
                                if (i52 == 0) {
                                    str = "";
                                } else {
                                    byte[] bArr9 = new byte[i52];
                                    r0.readFully(bArr9, 0, i52);
                                    while (i52 > 0 && bArr9[i52 - 1] == 0) {
                                        i52--;
                                    }
                                    str = new String(bArr9, 0, i52);
                                }
                                rb0 rb0Var7 = (rb0) r10.S;
                                if (i50 == 134) {
                                    rb0Var7.c(i50);
                                    rb0Var7.w.b = str;
                                } else if (i50 != 17026) {
                                    if (i50 == 21358) {
                                        rb0Var7.c(i50);
                                        rb0Var7.w.a = str;
                                    } else if (i50 == 2274716) {
                                        rb0Var7.c(i50);
                                        rb0Var7.w.X = str;
                                    }
                                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                                    throw nx2.a(null, "DocType " + str + " not supported");
                                }
                                z3 = false;
                                r7.d = 0;
                                r3 = r0;
                            } else if (i == 4) {
                                r10.q(i50, (int) r7.f, r0);
                                z3 = false;
                                r7.d = 0;
                                r3 = r0;
                            } else {
                                if (i != 5) {
                                    throw nx2.a(null, "Invalid element type " + i);
                                }
                                long j10 = r7.f;
                                if (j10 != 4 && j10 != 8) {
                                    throw nx2.a(null, "Invalid float size: " + r7.f);
                                }
                                int i53 = (int) j10;
                                long jA = r7.a(r0, i53);
                                double dIntBitsToFloat = i53 == 4 ? Float.intBitsToFloat((int) jA) : Double.longBitsToDouble(jA);
                                rb0 rb0Var8 = (rb0) r10.S;
                                if (i50 == 181) {
                                    rb0Var8.c(i50);
                                    rb0Var8.w.R = (int) dIntBitsToFloat;
                                } else if (i50 != 17545) {
                                    switch (i50) {
                                        case 21969:
                                            rb0Var8.c(i50);
                                            rb0Var8.w.E = (float) dIntBitsToFloat;
                                            break;
                                        case 21970:
                                            rb0Var8.c(i50);
                                            rb0Var8.w.F = (float) dIntBitsToFloat;
                                            break;
                                        case 21971:
                                            rb0Var8.c(i50);
                                            rb0Var8.w.G = (float) dIntBitsToFloat;
                                            break;
                                        case 21972:
                                            rb0Var8.c(i50);
                                            rb0Var8.w.H = (float) dIntBitsToFloat;
                                            break;
                                        case 21973:
                                            rb0Var8.c(i50);
                                            rb0Var8.w.I = (float) dIntBitsToFloat;
                                            break;
                                        case 21974:
                                            rb0Var8.c(i50);
                                            rb0Var8.w.J = (float) dIntBitsToFloat;
                                            break;
                                        case 21975:
                                            rb0Var8.c(i50);
                                            rb0Var8.w.K = (float) dIntBitsToFloat;
                                            break;
                                        case 21976:
                                            rb0Var8.c(i50);
                                            rb0Var8.w.L = (float) dIntBitsToFloat;
                                            break;
                                        case 21977:
                                            rb0Var8.c(i50);
                                            rb0Var8.w.M = (float) dIntBitsToFloat;
                                            break;
                                        case 21978:
                                            rb0Var8.c(i50);
                                            rb0Var8.w.N = (float) dIntBitsToFloat;
                                            break;
                                        default:
                                            switch (i50) {
                                                case 30323:
                                                    rb0Var8.c(i50);
                                                    rb0Var8.w.t = (float) dIntBitsToFloat;
                                                    break;
                                                case 30324:
                                                    rb0Var8.c(i50);
                                                    rb0Var8.w.u = (float) dIntBitsToFloat;
                                                    break;
                                                case 30325:
                                                    rb0Var8.c(i50);
                                                    rb0Var8.w.v = (float) dIntBitsToFloat;
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    rb0Var8.u = (long) dIntBitsToFloat;
                                }
                                z3 = false;
                                r7.d = 0;
                                r3 = r0;
                            }
                            z4 = true;
                            r1 = r2;
                            if (z4) {
                                position = r1.getPosition();
                                rb0Var = this;
                                if (rb0Var.E) {
                                    rb0Var.C = position;
                                    za1Var.a = rb0Var.D;
                                    rb0Var.E = z2;
                                    return 1;
                                }
                                if (rb0Var.A) {
                                    if (rb0Var.C == -1) {
                                        rb0Var.C = position;
                                    }
                                    za1Var.a = rb0Var.B;
                                    rb0Var.A = false;
                                    return 1;
                                }
                                if (rb0Var.x) {
                                    j = rb0Var.C;
                                    if (j != -1) {
                                        za1Var.a = j;
                                        rb0Var.C = -1L;
                                        return 1;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                rb0Var = this;
                            }
                            rb0Var4 = rb0Var;
                            i13 = 0;
                        } else {
                            r0.s((int) r7.f);
                            r7.d = 0;
                            i13 = 0;
                            i14 = -1;
                        }
                    }
                    z2 = z3;
                    r2 = r3;
                    z4 = true;
                    r1 = r2;
                    if (z4) {
                        position = r1.getPosition();
                        rb0Var = this;
                        if (rb0Var.E) {
                            rb0Var.C = position;
                            za1Var.a = rb0Var.D;
                            rb0Var.E = z2;
                            return 1;
                        }
                        if (rb0Var.A) {
                            if (rb0Var.C == -1) {
                                rb0Var.C = position;
                            }
                            za1Var.a = rb0Var.B;
                            rb0Var.A = false;
                            return 1;
                        }
                        if (rb0Var.x) {
                            j = rb0Var.C;
                            if (j != -1) {
                                za1Var.a = j;
                                rb0Var.C = -1L;
                                return 1;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        rb0Var = this;
                    }
                    rb0Var4 = rb0Var;
                    i13 = 0;
                }
            }
        }
        rb0 rb0Var9 = rb0Var4;
        if (z4) {
            return 0;
        }
        int i54 = 0;
        while (true) {
            SparseArray sparseArray2 = rb0Var9.c;
            if (i54 >= sparseArray2.size()) {
                return -1;
            }
            qb0 qb0Var6 = (qb0) sparseArray2.valueAt(i54);
            qb0Var6.Y.getClass();
            wk4 wk4Var = qb0Var6.U;
            if (wk4Var != null) {
                wk4Var.a(qb0Var6.Y, qb0Var6.j);
            }
            i54++;
        }
    }

    public final void e(qb0 qb0Var, long j, int i, int i2, int i3) {
        byte[] bArrI;
        int i4;
        int i5;
        wk4 wk4Var = qb0Var.U;
        if (wk4Var != null) {
            wk4Var.b(qb0Var.Y, j, i, i2, i3, qb0Var.j);
        } else {
            if ("S_TEXT/UTF8".equals(qb0Var.b) || "S_TEXT/ASS".equals(qb0Var.b) || "S_TEXT/WEBVTT".equals(qb0Var.b)) {
                if (this.P > 1) {
                    qi5.g("Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.N;
                    if (j2 == -9223372036854775807L) {
                        qi5.g("Skipping subtitle sample with no duration.");
                    } else {
                        String str = qb0Var.b;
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
                                qb0Var.Y.b(jx2Var, jx2Var.c, 0);
                                i5 = i2 + jx2Var.c;
                            }
                        }
                        qb0Var.Y.b(jx2Var, jx2Var.c, 0);
                        i5 = i2 + jx2Var.c;
                    }
                }
                i5 = i2;
            } else {
                i5 = i2;
            }
            if ((i & 268435456) != 0) {
                int i7 = this.P;
                jx2 jx2Var2 = this.p;
                if (i7 > 1) {
                    jx2Var2.D(0);
                } else {
                    int i8 = jx2Var2.c;
                    qb0Var.Y.b(jx2Var2, i8, 2);
                    i5 += i8;
                }
            }
            qb0Var.Y.a(j, i, i5, i3, qb0Var.j);
        }
        this.K = true;
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) throws EOFException, InterruptedIOException {
        gx3 gx3Var = new gx3(0);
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
        this.G = -9223372036854775807L;
        this.L = 0;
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
            wk4 wk4Var = ((qb0) sparseArray.valueAt(i)).U;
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
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.a0 = false;
        this.b0 = false;
        this.c0 = false;
        this.d0 = 0;
        this.e0 = (byte) 0;
        this.f0 = false;
        this.l.D(0);
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        this.g0 = w71Var;
        if (this.e) {
            w71Var = new ah2(w71Var, this.f);
        }
        this.g0 = w71Var;
    }

    public final long m(long j) throws nx2 {
        long j2 = this.t;
        if (j2 == -9223372036854775807L) {
            throw nx2.a(null, "Can't scale timecode prior to timecodeScale being set.");
        }
        int i = lw4.a;
        return lw4.Y(j, j2, 1000L, RoundingMode.FLOOR);
    }

    public final int n(v71 v71Var, qb0 qb0Var, int i, boolean z) {
        int iC;
        int iC2;
        boolean z2;
        int i2;
        if ("S_TEXT/UTF8".equals(qb0Var.b)) {
            o(v71Var, h0, i);
            int i3 = this.Y;
            k();
            return i3;
        }
        if ("S_TEXT/ASS".equals(qb0Var.b)) {
            o(v71Var, j0, i);
            int i4 = this.Y;
            k();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(qb0Var.b)) {
            o(v71Var, k0, i);
            int i5 = this.Y;
            k();
            return i5;
        }
        dj4 dj4Var = qb0Var.Y;
        boolean z3 = this.a0;
        jx2 jx2Var = this.l;
        if (!z3) {
            boolean z4 = qb0Var.h;
            jx2 jx2Var2 = this.i;
            if (z4) {
                this.T &= -1073741825;
                if (!this.b0) {
                    v71Var.readFully(jx2Var2.a, 0, 1);
                    this.X++;
                    byte b = jx2Var2.a[0];
                    if ((b & 128) == 128) {
                        throw nx2.a(null, "Extension bit is set in signal byte");
                    }
                    this.e0 = b;
                    this.b0 = true;
                }
                byte b2 = this.e0;
                if ((b2 & 1) == 1) {
                    boolean z5 = (b2 & 2) == 2;
                    this.T |= 1073741824;
                    if (!this.f0) {
                        jx2 jx2Var3 = this.n;
                        v71Var.readFully(jx2Var3.a, 0, 8);
                        this.X += 8;
                        this.f0 = true;
                        jx2Var2.a[0] = (byte) ((z5 ? 128 : 0) | 8);
                        jx2Var2.G(0);
                        dj4Var.b(jx2Var2, 1, 1);
                        this.Y++;
                        jx2Var3.G(0);
                        dj4Var.b(jx2Var3, 8, 1);
                        this.Y += 8;
                    }
                    if (z5) {
                        if (!this.c0) {
                            v71Var.readFully(jx2Var2.a, 0, 1);
                            this.X++;
                            jx2Var2.G(0);
                            this.d0 = jx2Var2.u();
                            this.c0 = true;
                        }
                        int i6 = this.d0 * 4;
                        jx2Var2.D(i6);
                        v71Var.readFully(jx2Var2.a, 0, i6);
                        this.X += i6;
                        short s = (short) ((this.d0 / 2) + 1);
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
                            i2 = this.d0;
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
                        int i10 = (i - this.X) - i9;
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
                        this.Y += i7;
                    }
                }
            } else {
                byte[] bArr = qb0Var.i;
                if (bArr != null) {
                    jx2Var.E(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(qb0Var.b)) {
                z2 = z;
            } else {
                z2 = qb0Var.f > 0;
            }
            if (z2) {
                this.T |= 268435456;
                this.p.D(0);
                int i11 = (jx2Var.c + i) - this.X;
                jx2Var2.D(4);
                byte[] bArr2 = jx2Var2.a;
                bArr2[0] = (byte) ((i11 >> 24) & 255);
                bArr2[1] = (byte) ((i11 >> 16) & 255);
                bArr2[2] = (byte) ((i11 >> 8) & 255);
                bArr2[3] = (byte) (i11 & 255);
                dj4Var.b(jx2Var2, 4, 2);
                this.Y += 4;
            }
            this.a0 = true;
        }
        int i12 = i + jx2Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(qb0Var.b) && !"V_MPEGH/ISO/HEVC".equals(qb0Var.b)) {
            if (qb0Var.U != null) {
                r26.g(jx2Var.c == 0);
                qb0Var.U.c(v71Var);
            }
            while (true) {
                int i13 = this.X;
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
                this.X += iC2;
                this.Y += iC2;
            }
        } else {
            jx2 jx2Var5 = this.h;
            byte[] bArr3 = jx2Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i15 = qb0Var.Z;
            int i16 = 4 - i15;
            while (this.X < i12) {
                int i17 = this.Z;
                if (i17 == 0) {
                    int iMin = Math.min(i15, jx2Var.a());
                    v71Var.readFully(bArr3, i16 + iMin, i15 - iMin);
                    if (iMin > 0) {
                        jx2Var.e(i16, bArr3, iMin);
                    }
                    this.X += i15;
                    jx2Var5.G(0);
                    this.Z = jx2Var5.y();
                    jx2 jx2Var6 = this.g;
                    jx2Var6.G(0);
                    dj4Var.b(jx2Var6, 4, 0);
                    this.Y += 4;
                } else {
                    int iA2 = jx2Var.a();
                    if (iA2 > 0) {
                        iC = Math.min(i17, iA2);
                        dj4Var.b(jx2Var, iC, 0);
                    } else {
                        iC = dj4Var.c(v71Var, i17, false);
                    }
                    this.X += iC;
                    this.Y += iC;
                    this.Z -= iC;
                }
            }
        }
        if ("A_VORBIS".equals(qb0Var.b)) {
            jx2 jx2Var7 = this.j;
            jx2Var7.G(0);
            dj4Var.b(jx2Var7, 4, 0);
            this.Y += 4;
        }
        int i18 = this.Y;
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
