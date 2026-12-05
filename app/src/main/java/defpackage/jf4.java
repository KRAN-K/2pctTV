package defpackage;

import android.graphics.Bitmap;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jf4 implements kl3, hb2, b66 {
    public static final String[] U = {"*", "|", "_", "-"};
    public static final String[] V = {"-", "_"};
    public final /* synthetic */ int R;
    public int S;
    public Object T;

    public /* synthetic */ jf4(int i, Object obj, int i2) {
        this.R = i2;
        this.S = i;
        this.T = obj;
    }

    public static String A(String str) {
        StringBuilder sbB = a24.b();
        char c = 0;
        for (char c2 : str.toCharArray()) {
            if (c2 == '\\') {
                if (c == '\\') {
                    sbB.append(c2);
                    c = 0;
                }
            } else {
                sbB.append(c2);
            }
            c = c2;
        }
        return a24.i(sbB);
    }

    public static jf4 B(int i) {
        int i2 = i - 1;
        int i3 = 1;
        if (i2 != 0) {
            return i2 != 1 ? new jf4(new yz5("HmacSha512", 3), 3, 13) : new jf4(new yz5("HmacSha384", 3), 2, 13);
        }
        return new jf4(new yz5("HmacSha256", 3), i3, 13);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object c(jf4 jf4Var, oo0 oo0Var, nr nrVar) {
        nz1 nz1Var;
        byte bK;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        jf4 jf4Var2;
        byte bJ;
        kj4 kj4Var;
        kj4 kj4Var2 = (kj4) jf4Var.T;
        if (nrVar instanceof nz1) {
            nz1Var = (nz1) nrVar;
            int i = nz1Var.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                nz1Var.X = i - Integer.MIN_VALUE;
            } else {
                nz1Var = new nz1(jf4Var, nrVar);
            }
        } else {
            nz1Var = new nz1(jf4Var, nrVar);
        }
        Object obj = nz1Var.V;
        tk0 tk0Var = tk0.R;
        int i2 = nz1Var.X;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str = nz1Var.U;
            linkedHashMap2 = nz1Var.T;
            jf4Var2 = nz1Var.S;
            oo0 oo0Var2 = nz1Var.R;
            o56.d(obj);
            linkedHashMap2.put(str, (jy1) obj);
            bJ = ((kj4) jf4Var2.T).j();
            if (bJ == 4) {
                bK = bJ;
                jf4Var = jf4Var2;
                linkedHashMap = linkedHashMap2;
                oo0Var = oo0Var2;
            } else if (bJ != 7) {
                kj4.s((kj4) jf4Var2.T, "Expected end of the object or comma", 0, null, 6);
                throw null;
            }
            kj4Var = (kj4) jf4Var2.T;
            if (bJ == 6) {
                kj4Var.k((byte) 7);
            } else if (bJ == 4) {
                a85.d(kj4Var, "object");
                throw null;
            }
            return new az1(linkedHashMap2);
        }
        o56.d(obj);
        bK = kj4Var2.k((byte) 6);
        if (kj4Var2.H() == 4) {
            kj4.s(kj4Var2, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        linkedHashMap = new LinkedHashMap();
        kj4 kj4Var3 = (kj4) jf4Var.T;
        if (kj4Var3.g()) {
            String strN = kj4Var3.n();
            kj4Var3.k((byte) 5);
            nz1Var.R = oo0Var;
            nz1Var.S = jf4Var;
            nz1Var.T = linkedHashMap;
            nz1Var.U = strN;
            nz1Var.X = 1;
            oo0Var.getClass();
            oo0Var.S = nz1Var;
            return tk0Var;
        }
        linkedHashMap2 = linkedHashMap;
        jf4Var2 = jf4Var;
        bJ = bK;
        kj4Var = (kj4) jf4Var2.T;
        if (bJ == 6) {
            kj4Var.k((byte) 7);
        } else if (bJ == 4) {
            a85.d(kj4Var, "object");
            throw null;
        }
        return new az1(linkedHashMap2);
    }

    @Override // defpackage.b66
    public k65 a(byte[] bArr) throws InvalidAlgorithmParameterException {
        int i = this.S;
        ECParameterSpec eCParameterSpecI = u06.i(i);
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) zj6.h.a("EC");
        keyPairGenerator.initialize(eCParameterSpecI);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        byte[] bArrF = u06.f((ECPrivateKey) keyPairGenerateKeyPair.getPrivate(), u06.h(u06.i(i), bArr));
        byte[] bArrJ = u06.j(u06.i(i).getCurve(), 1, ((ECPublicKey) keyPairGenerateKeyPair.getPublic()).getW());
        byte[] bArrD = s06.d(bArrJ, bArr);
        byte[] bArrD2 = s06.d(q66.m, zzb());
        yz5 yz5Var = (yz5) this.T;
        int macLength = Mac.getInstance(yz5Var.S).getMacLength();
        byte[] bArr2 = q66.o;
        Charset charset = StandardCharsets.UTF_8;
        return new k65(21, yz5Var.c(yz5Var.d(s06.d(bArr2, bArrD2, "eae_prk".getBytes(charset), bArrF), null), s06.d(q66.b(2, macLength), bArr2, bArrD2, "shared_secret".getBytes(charset), bArrD), macLength), bArrJ, false);
    }

    @Override // defpackage.hb2
    public MediaCodecInfo b(int i) {
        if (((MediaCodecInfo[]) this.T) == null) {
            this.T = new MediaCodecList(this.S).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.T)[i];
    }

    @Override // defpackage.hb2
    public boolean d(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    public void e(long j) {
        int i = this.S;
        long[] jArr = (long[]) this.T;
        if (i == jArr.length) {
            this.T = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = (long[]) this.T;
        int i2 = this.S;
        this.S = i2 + 1;
        jArr2[i2] = j;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0073 A[LOOP:0: B:3:0x0009->B:45:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0055 A[EDGE_INSN: B:47:0x0055->B:38:0x0055 BREAK  A[LOOP:0: B:3:0x0009->B:45:0x0073], SYNTHETIC] */
    public String f(char c, char c2) {
        int i = -1;
        int i2 = -1;
        char c3 = 0;
        boolean z = false;
        boolean z2 = false;
        int i3 = 0;
        boolean z3 = false;
        while (!q()) {
            char cG = g();
            if (c3 != '\\') {
                if (cG == '\'' && cG != c && !z) {
                    z2 = !z2;
                } else if (cG == '\"' && cG != c && !z2) {
                    z = !z;
                }
                if (!z2 && !z && !z3) {
                    if (cG == c) {
                        i3++;
                        if (i == -1) {
                            i = this.S;
                        }
                    } else if (cG == c2) {
                        i3--;
                    }
                }
                if (i3 <= 0) {
                    break;
                }
                c3 = cG;
            } else if (cG == 'Q') {
                z3 = true;
            } else if (cG == 'E') {
                z3 = false;
            }
            if (i3 > 0 && c3 != 0) {
                i2 = this.S;
            }
            if (i3 <= 0) {
                break;
                break;
            }
            c3 = cG;
        }
        String strSubstring = i2 >= 0 ? ((String) this.T).substring(i, i2) : "";
        if (i3 <= 0) {
            return strSubstring;
        }
        throw new rw4(cd2.p("Did not find balanced marker at '", strSubstring, "'"));
    }

    public char g() {
        String str = (String) this.T;
        int i = this.S;
        this.S = i + 1;
        return str.charAt(i);
    }

    public String h(String... strArr) {
        String str = (String) this.T;
        int i = this.S;
        boolean z = false;
        loop0: while (!q()) {
            if (str.charAt(this.S) == '\\') {
                int length = str.length();
                int i2 = this.S;
                if (length - i2 > 1) {
                    this.S = i2 + 2;
                    z = true;
                }
            }
            if (q() || !Character.isLetterOrDigit(str.charAt(this.S))) {
                int length2 = strArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        break loop0;
                    }
                    if (t(strArr[i3])) {
                        break;
                    }
                    i3++;
                }
            }
            this.S++;
        }
        String strSubstring = str.substring(i, this.S);
        return z ? A(strSubstring) : strSubstring;
    }

    @Override // defpackage.hb2
    public boolean i(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // defpackage.hb2
    public int j() {
        if (((MediaCodecInfo[]) this.T) == null) {
            this.T = new MediaCodecList(this.S).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.T).length;
    }

    public boolean k() {
        boolean z = false;
        while (!q() && a24.f(((String) this.T).charAt(this.S))) {
            this.S++;
            z = true;
        }
        return z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x005d  */
    public dl4 l(int i, pq2 pq2Var) {
        String str = (String) pq2Var.S;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new fy2(new jn2(str, pq2Var.e()));
            }
            if (i == 21) {
                return new fy2(new b01());
            }
            if (i == 27) {
                if (r(4)) {
                    return null;
                }
                return new fy2(new pj1(new mr3(n(pq2Var), 0), r(1), r(8)));
            }
            if (i == 36) {
                return new fy2(new rj1(new mr3(n(pq2Var), 0)));
            }
            if (i == 45) {
                return new fy2(new ln2());
            }
            if (i == 89) {
                return new fy2(new b01((List) pq2Var.T));
            }
            if (i == 172) {
                return new fy2(new k2(str, pq2Var.e(), 1));
            }
            if (i == 257) {
                return new tq3(new ah2("application/vnd.dvb.ait"));
            }
            if (i != 138) {
                if (i == 139) {
                    return new fy2(new kz0(str, pq2Var.e(), 5408));
                }
                switch (i) {
                    case 15:
                        if (r(2)) {
                            return null;
                        }
                        return new fy2(new w8(str, pq2Var.e(), false));
                    case 16:
                        return new fy2(new mj1(new mr3(n(pq2Var), 1)));
                    case 17:
                        if (r(2)) {
                            return null;
                        }
                        return new fy2(new t12(str, pq2Var.e()));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case 129:
                                return new fy2(new k2(str, pq2Var.e(), 0));
                            case 130:
                                if (!r(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case 134:
                                        if (r(16)) {
                                            return null;
                                        }
                                        return new tq3(new ah2("application/x-scte35"));
                                    case 135:
                                        return new fy2(new k2(str, pq2Var.e(), 0));
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
            return new fy2(new kz0(str, pq2Var.e(), 4096));
        }
        return new fy2(new jj1(new mr3(n(pq2Var), 1)));
    }

    public long m(int i) {
        if (i >= 0 && i < this.S) {
            return ((long[]) this.T)[i];
        }
        StringBuilder sbL = sc0.l(i, "Invalid index ", ", size is ");
        sbL.append(this.S);
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public List n(pq2 pq2Var) {
        String str;
        int i;
        List list = (List) this.T;
        if (r(32)) {
            return list;
        }
        jx2 jx2Var = new jx2((byte[]) pq2Var.U);
        while (jx2Var.a() > 0) {
            int iU = jx2Var.u();
            int iU2 = jx2Var.b + jx2Var.u();
            if (iU == 134) {
                ArrayList arrayList = new ArrayList();
                int iU3 = jx2Var.u() & 31;
                for (int i2 = 0; i2 < iU3; i2++) {
                    String strS = jx2Var.s(3, v80.c);
                    int iU4 = jx2Var.u();
                    boolean z = (iU4 & 128) != 0;
                    if (z) {
                        i = iU4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bU = (byte) jx2Var.u();
                    jx2Var.H(1);
                    List listSingletonList = z ? Collections.singletonList((bU & 64) != 0 ? new byte[]{1} : new byte[]{0}) : null;
                    lc1 lc1Var = new lc1();
                    lc1Var.l = nl2.n(str);
                    lc1Var.d = strS;
                    lc1Var.E = i;
                    lc1Var.o = listSingletonList;
                    arrayList.add(new mc1(lc1Var));
                }
                list = arrayList;
            }
            jx2Var.G(iU2);
        }
        return list;
    }

    @Override // defpackage.hb2
    public boolean o() {
        return true;
    }

    public boolean p() {
        return this.S < ((ArrayList) this.T).size();
    }

    public boolean q() {
        return ((String) this.T).length() - this.S == 0;
    }

    public boolean r(int i) {
        return (i & this.S) != 0;
    }

    public boolean s(String str) {
        if (!t(str)) {
            return false;
        }
        this.S = str.length() + this.S;
        return true;
    }

    public boolean t(String str) {
        return ((String) this.T).regionMatches(true, this.S, str, 0, str.length());
    }

    public String toString() {
        switch (this.R) {
            case 0:
                return ((String) this.T).substring(this.S);
            default:
                return super.toString();
        }
    }

    public boolean u(char... cArr) {
        if (!q()) {
            for (char c : cArr) {
                if (((String) this.T).charAt(this.S) == c) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.kl3
    public al3 v(al3 al3Var, lv2 lv2Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) al3Var.get()).compress((Bitmap.CompressFormat) this.T, this.S, byteArrayOutputStream);
        al3Var.b();
        return new vy(byteArrayOutputStream.toByteArray());
    }

    public jy1 w() {
        jy1 az1Var;
        Object obj;
        kj4 kj4Var = (kj4) this.T;
        byte bH = kj4Var.H();
        if (bH == 1) {
            return y(true);
        }
        if (bH == 0) {
            return y(false);
        }
        if (bH != 6) {
            if (bH == 8) {
                return x();
            }
            kj4.s(kj4Var, "Cannot read Json element because of unexpected ".concat(w16.f(bH)), 0, null, 6);
            throw null;
        }
        int i = this.S + 1;
        this.S = i;
        if (i == 200) {
            mz1 mz1Var = new mz1(this, null);
            tk0 tk0Var = no0.a;
            oo0 oo0Var = new oo0();
            oo0Var.R = mz1Var;
            oo0Var.S = oo0Var;
            tk0 tk0Var2 = no0.a;
            oo0Var.T = tk0Var2;
            while (true) {
                obj = oo0Var.T;
                qj0 qj0Var = oo0Var.S;
                if (qj0Var == null) {
                    break;
                }
                if (xv1.a(tk0Var2, obj)) {
                    try {
                        mz1 mz1Var2 = oo0Var.R;
                        ft4.b(3, mz1Var2);
                        mz1 mz1Var3 = new mz1(mz1Var2.T, qj0Var);
                        mz1Var3.S = oo0Var;
                        Object objInvokeSuspend = mz1Var3.invokeSuspend(pu4.a);
                        if (objInvokeSuspend != tk0.R) {
                            qj0Var.resumeWith(objInvokeSuspend);
                        }
                    } catch (Throwable th) {
                        qj0Var.resumeWith(o56.a(th));
                    }
                } else {
                    oo0Var.T = tk0Var2;
                    qj0Var.resumeWith(obj);
                }
            }
            o56.d(obj);
            az1Var = (jy1) obj;
        } else {
            byte bK = kj4Var.k((byte) 6);
            if (kj4Var.H() == 4) {
                kj4.s(kj4Var, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (kj4Var.g()) {
                String strN = kj4Var.n();
                kj4Var.k((byte) 5);
                linkedHashMap.put(strN, w());
                bK = kj4Var.j();
                if (bK != 4) {
                    if (bK == 7) {
                        break;
                    }
                    kj4.s(kj4Var, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
            }
            if (bK == 6) {
                kj4Var.k((byte) 7);
            } else if (bK == 4) {
                a85.d(kj4Var, "object");
                throw null;
            }
            az1Var = new az1(linkedHashMap);
        }
        this.S--;
        return az1Var;
    }

    public tx1 x() {
        kj4 kj4Var = (kj4) this.T;
        byte bJ = kj4Var.j();
        if (kj4Var.H() == 4) {
            kj4.s(kj4Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (kj4Var.g()) {
            arrayList.add(w());
            bJ = kj4Var.j();
            if (bJ != 4) {
                boolean z = bJ == 9;
                int i = kj4Var.S;
                if (!z) {
                    kj4.s(kj4Var, "Expected end of the array or comma", i, null, 4);
                    throw null;
                }
            }
        }
        if (bJ == 8) {
            kj4Var.k((byte) 9);
        } else if (bJ == 4) {
            a85.d(kj4Var, "array");
            throw null;
        }
        return new tx1(arrayList);
    }

    public gz1 y(boolean z) {
        kj4 kj4Var = (kj4) this.T;
        String strO = !z ? kj4Var.o() : kj4Var.n();
        return (z || !xv1.a(strO, "null")) ? new ty1(strO, z) : wy1.INSTANCE;
    }

    public String z() {
        String str = (String) this.T;
        String strSubstring = str.substring(this.S);
        this.S = str.length();
        return strSubstring;
    }

    @Override // defpackage.b66
    public byte[] zzb() {
        int i = this.S - 1;
        if (i != 0) {
            return i != 1 ? q66.e : q66.d;
        }
        return q66.c;
    }

    public /* synthetic */ jf4(Object obj, int i, int i2) {
        this.R = i2;
        this.T = obj;
        this.S = i;
    }

    public jf4(yg0 yg0Var, int i) {
        this.R = 12;
        k26.h(yg0Var);
        this.T = yg0Var;
        this.S = i;
    }

    public jf4(zx1 zx1Var, kj4 kj4Var) {
        this.R = 6;
        this.T = kj4Var;
    }

    public jf4(int i) {
        this.R = i;
        switch (i) {
            case 8:
                this.T = new long[32];
                break;
            default:
                this.T = Bitmap.CompressFormat.JPEG;
                this.S = 100;
                break;
        }
    }

    public jf4(String str) {
        this.R = 0;
        this.S = 0;
        qw4.h(str);
        this.T = str;
    }

    public jf4(ArrayList arrayList) {
        this.R = 10;
        this.T = arrayList;
    }

    public jf4(boolean z, boolean z2) {
        this.R = 9;
        this.S = (z || z2) ? 1 : 0;
    }
}
