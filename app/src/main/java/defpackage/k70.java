package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k70 extends n70 {
    public final jx2 h = new jx2();
    public final j70 i = new j70();
    public int j = -1;
    public final int k;
    public final i70[] l;
    public i70 m;
    public List n;
    public List o;
    public j70 p;
    public int q;

    public k70(int i, List list) {
        this.k = i == -1 ? 1 : i;
        if (list != null && list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
            byte b = ((byte[]) list.get(0))[0];
        }
        this.l = new i70[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.l[i2] = new i70();
        }
        this.m = this.l[0];
    }

    @Override // defpackage.n70
    public final m35 f() {
        List list = this.n;
        this.o = list;
        list.getClass();
        return new m35(list, 16);
    }

    @Override // defpackage.n70, defpackage.ao0
    public final void flush() {
        super.flush();
        this.n = null;
        this.o = null;
        this.q = 0;
        this.m = this.l[0];
        l();
        this.p = null;
    }

    @Override // defpackage.n70
    public final void g(l70 l70Var) {
        ByteBuffer byteBuffer = l70Var.V;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        jx2 jx2Var = this.h;
        jx2Var.E(iLimit, bArrArray);
        while (jx2Var.a() >= 3) {
            int iU = jx2Var.u();
            int i = iU & 3;
            boolean z = (iU & 4) == 4;
            byte bU = (byte) jx2Var.u();
            byte bU2 = (byte) jx2Var.u();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        j();
                        int i2 = (bU & 192) >> 6;
                        int i3 = this.j;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            l();
                            qi5.g("Sequence number discontinuity. previous=" + this.j + " current=" + i2);
                        }
                        this.j = i2;
                        int i4 = bU & 63;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        j70 j70Var = new j70(i2, i4);
                        this.p = j70Var;
                        byte[] bArr = j70Var.b;
                        j70Var.e = 1;
                        bArr[0] = bU2;
                    } else {
                        r26.c(i == 2);
                        j70 j70Var2 = this.p;
                        if (j70Var2 == null) {
                            qi5.d("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = j70Var2.b;
                            int i5 = j70Var2.e;
                            int i6 = i5 + 1;
                            j70Var2.e = i6;
                            bArr2[i5] = bU;
                            j70Var2.e = i5 + 2;
                            bArr2[i6] = bU2;
                        }
                    }
                    j70 j70Var3 = this.p;
                    if (j70Var3.e == (j70Var3.d * 2) - 1) {
                        j();
                    }
                }
            }
        }
    }

    @Override // defpackage.n70
    public final boolean i() {
        return this.n != this.o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:229:0x053d  */
    public final void j() {
        boolean z;
        char c;
        j70 j70Var = this.p;
        if (j70Var == null) {
            return;
        }
        int i = 2;
        boolean z2 = true;
        if (j70Var.e != (j70Var.d * 2) - 1) {
            qi5.c("DtvCcPacket ended prematurely; size is " + ((this.p.d * 2) - 1) + ", but current index is " + this.p.e + " (sequence number " + this.p.c + ");");
        }
        j70 j70Var2 = this.p;
        byte[] bArr = j70Var2.b;
        int i2 = j70Var2.e;
        j70 j70Var3 = this.i;
        j70Var3.o(i2, bArr);
        boolean z3 = false;
        while (j70Var3.b() > 0) {
            int i3 = 3;
            int i4 = j70Var3.i(3);
            int i5 = j70Var3.i(5);
            int i6 = 7;
            if (i4 == 7) {
                j70Var3.t(i);
                i4 = j70Var3.i(6);
                if (i4 < 7) {
                    cd2.w(i4, "Invalid extended service number: ");
                }
            }
            if (i5 == 0) {
                if (i4 != 0) {
                    qi5.g("serviceNumber is non-zero (" + i4 + ") when blockSize is 0");
                }
                if (z3) {
                    this.n = k();
                }
                this.p = null;
            }
            if (i4 != this.k) {
                j70Var3.u(i5);
            } else {
                int iG = (i5 * 8) + j70Var3.g();
                while (j70Var3.g() < iG) {
                    int i7 = j70Var3.i(8);
                    if (i7 != 16) {
                        if (i7 <= 31) {
                            if (i7 != 0) {
                                if (i7 == i3) {
                                    this.n = k();
                                } else if (i7 != 8) {
                                    switch (i7) {
                                        case 12:
                                            l();
                                            break;
                                        case 13:
                                            this.m.a('\n');
                                            break;
                                        case 14:
                                            break;
                                        default:
                                            if (i7 >= 17 && i7 <= 23) {
                                                qi5.g("Currently unsupported COMMAND_EXT1 Command: " + i7);
                                                j70Var3.t(8);
                                            } else if (i7 < 24 || i7 > 31) {
                                                cd2.w(i7, "Invalid C0 command: ");
                                            } else {
                                                qi5.g("Currently unsupported COMMAND_P16 Command: " + i7);
                                                j70Var3.t(16);
                                            }
                                            break;
                                    }
                                } else {
                                    SpannableStringBuilder spannableStringBuilder = this.m.b;
                                    int length = spannableStringBuilder.length();
                                    if (length > 0) {
                                        spannableStringBuilder.delete(length - 1, length);
                                    }
                                }
                            }
                        } else if (i7 <= 127) {
                            if (i7 == 127) {
                                this.m.a((char) 9835);
                            } else {
                                this.m.a((char) (i7 & 255));
                            }
                            z3 = true;
                        } else {
                            if (i7 <= 159) {
                                i70[] i70VarArr = this.l;
                                switch (i7) {
                                    case 128:
                                    case 129:
                                    case 130:
                                    case 131:
                                    case 132:
                                    case 133:
                                    case 134:
                                    case 135:
                                        i3 = i3;
                                        z = true;
                                        int i8 = i7 - 128;
                                        if (this.q != i8) {
                                            this.q = i8;
                                            this.m = i70VarArr[i8];
                                        }
                                        break;
                                    case 136:
                                        i3 = i3;
                                        z = true;
                                        for (int i9 = 1; i9 <= 8; i9++) {
                                            if (j70Var3.h()) {
                                                i70 i70Var = i70VarArr[8 - i9];
                                                i70Var.a.clear();
                                                i70Var.b.clear();
                                                i70Var.o = -1;
                                                i70Var.p = -1;
                                                i70Var.q = -1;
                                                i70Var.s = -1;
                                                i70Var.u = 0;
                                            }
                                        }
                                        break;
                                    case 137:
                                        i3 = i3;
                                        for (int i10 = 1; i10 <= 8; i10++) {
                                            if (j70Var3.h()) {
                                                i70VarArr[8 - i10].d = true;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 138:
                                        i3 = i3;
                                        for (int i11 = 1; i11 <= 8; i11++) {
                                            if (j70Var3.h()) {
                                                i70VarArr[8 - i11].d = false;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 139:
                                        i3 = i3;
                                        for (int i12 = 1; i12 <= 8; i12++) {
                                            if (j70Var3.h()) {
                                                i70 i70Var2 = i70VarArr[8 - i12];
                                                i70Var2.d = !i70Var2.d;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 140:
                                        i3 = i3;
                                        for (int i13 = 1; i13 <= 8; i13++) {
                                            if (j70Var3.h()) {
                                                i70VarArr[8 - i13].d();
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 141:
                                        i3 = i3;
                                        j70Var3.t(8);
                                        z = true;
                                        break;
                                    case 142:
                                        i3 = i3;
                                        z = true;
                                        break;
                                    case 143:
                                        i3 = i3;
                                        l();
                                        z = true;
                                        break;
                                    case 144:
                                        int i14 = i;
                                        if (this.m.c) {
                                            j70Var3.i(4);
                                            j70Var3.i(i14);
                                            j70Var3.i(i14);
                                            boolean zH = j70Var3.h();
                                            boolean zH2 = j70Var3.h();
                                            i3 = 3;
                                            j70Var3.i(3);
                                            j70Var3.i(3);
                                            this.m.e(zH, zH2);
                                        } else {
                                            j70Var3.t(16);
                                            i3 = 3;
                                        }
                                        z = true;
                                        break;
                                    case 145:
                                        if (this.m.c) {
                                            int iC = i70.c(j70Var3.i(2), j70Var3.i(2), j70Var3.i(2), j70Var3.i(2));
                                            int iC2 = i70.c(j70Var3.i(2), j70Var3.i(2), j70Var3.i(2), j70Var3.i(2));
                                            j70Var3.t(2);
                                            i70.c(j70Var3.i(2), j70Var3.i(2), j70Var3.i(2), 0);
                                            this.m.f(iC, iC2);
                                        } else {
                                            j70Var3.t(24);
                                        }
                                        i3 = 3;
                                        z = true;
                                        break;
                                    case 146:
                                        if (this.m.c) {
                                            j70Var3.t(4);
                                            int i15 = j70Var3.i(4);
                                            j70Var3.t(2);
                                            j70Var3.i(6);
                                            i70 i70Var3 = this.m;
                                            if (i70Var3.u != i15) {
                                                i70Var3.a('\n');
                                            }
                                            i70Var3.u = i15;
                                        } else {
                                            j70Var3.t(16);
                                        }
                                        i3 = 3;
                                        z = true;
                                        break;
                                    case 147:
                                    case 148:
                                    case 149:
                                    case 150:
                                    default:
                                        cd2.w(i7, "Invalid C1 command: ");
                                        i3 = i3;
                                        z = true;
                                        break;
                                    case 151:
                                        if (this.m.c) {
                                            int iC3 = i70.c(j70Var3.i(2), j70Var3.i(2), j70Var3.i(2), j70Var3.i(2));
                                            j70Var3.i(2);
                                            i70.c(j70Var3.i(2), j70Var3.i(2), j70Var3.i(2), 0);
                                            j70Var3.h();
                                            j70Var3.h();
                                            j70Var3.i(2);
                                            j70Var3.i(2);
                                            int i16 = j70Var3.i(2);
                                            j70Var3.t(8);
                                            i70 i70Var4 = this.m;
                                            i70Var4.n = iC3;
                                            i70Var4.k = i16;
                                        } else {
                                            j70Var3.t(32);
                                        }
                                        i3 = 3;
                                        z = true;
                                        break;
                                    case 152:
                                    case 153:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                    case 159:
                                        int i17 = i7 - 152;
                                        i70 i70Var5 = i70VarArr[i17];
                                        j70Var3.t(i);
                                        boolean zH3 = j70Var3.h();
                                        j70Var3.t(i);
                                        int i18 = j70Var3.i(i3);
                                        boolean zH4 = j70Var3.h();
                                        int i19 = j70Var3.i(i6);
                                        int i20 = j70Var3.i(8);
                                        int i21 = j70Var3.i(4);
                                        int i22 = j70Var3.i(4);
                                        j70Var3.t(i);
                                        j70Var3.t(6);
                                        j70Var3.t(i);
                                        int i23 = j70Var3.i(i3);
                                        int i24 = j70Var3.i(i3);
                                        ArrayList arrayList = i70Var5.a;
                                        i70Var5.c = true;
                                        i70Var5.d = zH3;
                                        i70Var5.e = i18;
                                        i70Var5.f = zH4;
                                        i70Var5.g = i19;
                                        i70Var5.h = i20;
                                        i70Var5.i = i21;
                                        int i25 = i22 + 1;
                                        if (i70Var5.j != i25) {
                                            i70Var5.j = i25;
                                            while (true) {
                                                if (arrayList.size() >= i70Var5.j || arrayList.size() >= 15) {
                                                    arrayList.remove(0);
                                                }
                                            }
                                        }
                                        if (i23 != 0 && i70Var5.l != i23) {
                                            i70Var5.l = i23;
                                            int i26 = i23 - 1;
                                            int i27 = i70.B[i26];
                                            boolean z4 = i70.A[i26];
                                            int i28 = i70.y[i26];
                                            int i29 = i70.z[i26];
                                            int i30 = i70.x[i26];
                                            i70Var5.n = i27;
                                            i70Var5.k = i30;
                                        }
                                        if (i24 != 0 && i70Var5.m != i24) {
                                            i70Var5.m = i24;
                                            int i31 = i24 - 1;
                                            int i32 = i70.D[i31];
                                            int i33 = i70.C[i31];
                                            i70Var5.e(false, false);
                                            i70Var5.f(i70.v, i70.E[i31]);
                                        }
                                        if (this.q != i17) {
                                            this.q = i17;
                                            this.m = i70VarArr[i17];
                                        }
                                        i3 = 3;
                                        z = true;
                                        break;
                                }
                            } else {
                                i3 = i3;
                                z = true;
                                if (i7 <= 255) {
                                    this.m.a((char) (i7 & 255));
                                } else {
                                    cd2.w(i7, "Invalid base command: ");
                                }
                                i = 2;
                                i6 = 7;
                            }
                            z3 = z;
                            i = 2;
                            i6 = 7;
                        }
                        z = true;
                    } else {
                        i3 = i3;
                        z = true;
                        int i34 = j70Var3.i(8);
                        if (i34 <= 31) {
                            i6 = 7;
                            if (i34 > 7) {
                                if (i34 <= 15) {
                                    j70Var3.t(8);
                                } else if (i34 <= 23) {
                                    j70Var3.t(16);
                                } else if (i34 <= 31) {
                                    j70Var3.t(24);
                                }
                            }
                        } else {
                            i6 = 7;
                            if (i34 <= 127) {
                                if (i34 == 32) {
                                    this.m.a(' ');
                                } else if (i34 == 33) {
                                    this.m.a((char) 160);
                                } else if (i34 == 37) {
                                    this.m.a((char) 8230);
                                } else if (i34 == 42) {
                                    this.m.a((char) 352);
                                } else if (i34 == 44) {
                                    this.m.a((char) 338);
                                } else if (i34 == 63) {
                                    this.m.a((char) 376);
                                } else if (i34 == 57) {
                                    this.m.a((char) 8482);
                                } else if (i34 == 58) {
                                    this.m.a((char) 353);
                                } else if (i34 == 60) {
                                    this.m.a((char) 339);
                                } else if (i34 != 61) {
                                    switch (i34) {
                                        case 48:
                                            this.m.a((char) 9608);
                                            break;
                                        case 49:
                                            this.m.a((char) 8216);
                                            break;
                                        case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                                            this.m.a((char) 8217);
                                            break;
                                        case 51:
                                            this.m.a((char) 8220);
                                            break;
                                        case 52:
                                            this.m.a((char) 8221);
                                            break;
                                        case 53:
                                            this.m.a((char) 8226);
                                            break;
                                        default:
                                            switch (i34) {
                                                case 118:
                                                    this.m.a((char) 8539);
                                                    break;
                                                case 119:
                                                    this.m.a((char) 8540);
                                                    break;
                                                case 120:
                                                    this.m.a((char) 8541);
                                                    break;
                                                case 121:
                                                    this.m.a((char) 8542);
                                                    break;
                                                case 122:
                                                    this.m.a((char) 9474);
                                                    break;
                                                case 123:
                                                    this.m.a((char) 9488);
                                                    break;
                                                case 124:
                                                    this.m.a((char) 9492);
                                                    break;
                                                case 125:
                                                    this.m.a((char) 9472);
                                                    break;
                                                case 126:
                                                    this.m.a((char) 9496);
                                                    break;
                                                case 127:
                                                    this.m.a((char) 9484);
                                                    break;
                                                default:
                                                    cd2.w(i34, "Invalid G2 character: ");
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    this.m.a((char) 8480);
                                }
                                z3 = true;
                            } else {
                                if (i34 > 159) {
                                    i = 2;
                                    c = 6;
                                    if (i34 <= 255) {
                                        if (i34 == 160) {
                                            this.m.a((char) 13252);
                                        } else {
                                            cd2.w(i34, "Invalid G3 character: ");
                                            this.m.a('_');
                                        }
                                        z3 = true;
                                    } else {
                                        cd2.w(i34, "Invalid extended command: ");
                                    }
                                } else if (i34 <= 135) {
                                    j70Var3.t(32);
                                } else if (i34 <= 143) {
                                    j70Var3.t(40);
                                } else if (i34 <= 159) {
                                    i = 2;
                                    j70Var3.t(2);
                                    c = 6;
                                    j70Var3.t(j70Var3.i(6) * 8);
                                }
                                boolean z5 = z;
                                i3 = i3;
                                i = i;
                                z2 = z5;
                                i6 = i6;
                            }
                        }
                        i = 2;
                    }
                    c = 6;
                    boolean z6 = z;
                    i3 = i3;
                    i = i;
                    z2 = z6;
                    i6 = i6;
                }
            }
        }
        if (z3) {
            this.n = k();
        }
        this.p = null;
    }

    public final List k() {
        h70 h70Var;
        Layout.Alignment alignment;
        float f;
        float f2;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            i70[] i70VarArr = this.l;
            i70 i70Var = i70VarArr[i];
            if (i70Var.c && (!i70Var.a.isEmpty() || i70Var.b.length() != 0)) {
                i70 i70Var2 = i70VarArr[i];
                if (i70Var2.d) {
                    ArrayList arrayList2 = i70Var2.a;
                    if (!i70Var2.c || (arrayList2.isEmpty() && i70Var2.b.length() == 0)) {
                        h70Var = null;
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i2));
                            spannableStringBuilder.append('\n');
                        }
                        spannableStringBuilder.append((CharSequence) i70Var2.b());
                        int i3 = i70Var2.k;
                        if (i3 == 0) {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else if (i3 == 1) {
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        } else if (i3 != 2) {
                            if (i3 != 3) {
                                throw new IllegalArgumentException("Unexpected justification value: " + i70Var2.k);
                            }
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else {
                            alignment = Layout.Alignment.ALIGN_CENTER;
                        }
                        Layout.Alignment alignment2 = alignment;
                        if (i70Var2.f) {
                            f = i70Var2.h / 99.0f;
                            f2 = i70Var2.g / 99.0f;
                        } else {
                            f = i70Var2.h / 209.0f;
                            f2 = i70Var2.g / 74.0f;
                        }
                        float f3 = (f * 0.9f) + 0.05f;
                        float f4 = (f2 * 0.9f) + 0.05f;
                        int i4 = i70Var2.i;
                        int i5 = i4 / 3;
                        int i6 = i5 == 0 ? 0 : i5 == 1 ? 1 : 2;
                        int i7 = i4 % 3;
                        int i8 = i7 == 0 ? 0 : i7 == 1 ? 1 : 2;
                        int i9 = i70Var2.n;
                        h70Var = new h70(spannableStringBuilder, alignment2, f4, i6, f3, i8, i9 != i70.w, i9, i70Var2.e);
                    }
                    if (h70Var != null) {
                        arrayList.add(h70Var);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, h70.c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            arrayList3.add(((h70) arrayList.get(i10)).a);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    public final void l() {
        for (int i = 0; i < 8; i++) {
            this.l[i].d();
        }
    }
}
