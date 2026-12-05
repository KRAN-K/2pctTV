package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ip1 implements Closeable {
    public static final Logger U;
    public final rx R;
    public final hp1 S;
    public final ln1 T;

    static {
        Logger logger = Logger.getLogger(wo1.class.getName());
        xv1.e(logger, "getLogger(Http2::class.java.name)");
        U = logger;
    }

    public ip1(cg3 cg3Var) {
        xv1.f(cg3Var, "source");
        this.R = cg3Var;
        hp1 hp1Var = new hp1(cg3Var);
        this.S = hp1Var;
        this.T = new ln1(hp1Var);
    }

    public final boolean a(boolean z, bp1 bp1Var) throws IOException {
        int i;
        int i2;
        int i3;
        Object[] array;
        int i4 = 0;
        try {
            this.R.O(9L);
            int iS = kw4.s(this.R);
            if (iS > 16384) {
                throw new IOException(cd2.l(iS, "FRAME_SIZE_ERROR: "));
            }
            int i5 = this.R.readByte() & 255;
            byte b = this.R.readByte();
            int i6 = b & 255;
            int i7 = this.R.readInt();
            int i8 = i7 & Integer.MAX_VALUE;
            Logger logger = U;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(wo1.a(i8, iS, i5, i6, true));
            }
            if (z && i5 != 4) {
                StringBuilder sb = new StringBuilder("Expected a SETTINGS frame but was ");
                String[] strArr = wo1.b;
                sb.append(i5 < strArr.length ? strArr[i5] : kw4.h("0x%02x", Integer.valueOf(i5)));
                throw new IOException(sb.toString());
            }
            int i9 = 3;
            int i10 = 2;
            switch (i5) {
                case 0:
                    d(bp1Var, iS, i6, i8);
                    return true;
                case 1:
                    k(bp1Var, iS, i6, i8);
                    return true;
                case 2:
                    if (iS != 5) {
                        throw new IOException(t00.o("TYPE_PRIORITY length: ", iS, " != 5"));
                    }
                    if (i8 == 0) {
                        throw new IOException("TYPE_PRIORITY streamId == 0");
                    }
                    rx rxVar = this.R;
                    rxVar.readInt();
                    rxVar.readByte();
                    return true;
                case 3:
                    if (iS != 4) {
                        throw new IOException(t00.o("TYPE_RST_STREAM length: ", iS, " != 4"));
                    }
                    if (i8 == 0) {
                        throw new IOException("TYPE_RST_STREAM streamId == 0");
                    }
                    int i11 = this.R.readInt();
                    int[] iArrE = t00.E(14);
                    int length = iArrE.length;
                    int i12 = 0;
                    while (true) {
                        if (i12 < length) {
                            int i13 = iArrE[i12];
                            if (t00.B(i13) == i11) {
                                i = i13;
                            } else {
                                i12++;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    if (i == 0) {
                        throw new IOException(cd2.l(i11, "TYPE_RST_STREAM unexpected error code: "));
                    }
                    fp1 fp1Var = bp1Var.S;
                    if (i8 != 0 && (i7 & 1) == 0) {
                        i4 = 1;
                    }
                    if (i4 == 0) {
                        mp1 mp1VarF = fp1Var.f(i8);
                        if (mp1VarF == null) {
                            return true;
                        }
                        mp1VarF.j(i);
                        return true;
                    }
                    fp1Var.Z.c(new ap1(fp1Var.T + '[' + i8 + "] onReset", fp1Var, i8, i, 1), 0L);
                    return true;
                case 4:
                    rx rxVar2 = this.R;
                    if (i8 != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((b & 1) == 0) {
                        if (iS % 6 != 0) {
                            throw new IOException(cd2.l(iS, "TYPE_SETTINGS length % 6 != 0: "));
                        }
                        gu3 gu3Var = new gu3();
                        kv1 kv1VarG = q46.g(q46.h(0, iS), 6);
                        int i14 = kv1VarG.R;
                        int i15 = kv1VarG.S;
                        int i16 = kv1VarG.T;
                        if ((i16 > 0 && i14 <= i15) || (i16 < 0 && i15 <= i14)) {
                            while (true) {
                                short s = rxVar2.readShort();
                                byte[] bArr = kw4.a;
                                int i17 = s & 65535;
                                i2 = rxVar2.readInt();
                                if (i17 != 2) {
                                    if (i17 == i9) {
                                        i17 = 4;
                                    } else if (i17 == 4) {
                                        if (i2 < 0) {
                                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                        }
                                        i17 = 7;
                                    } else if (i17 == 5 && (i2 < 16384 || i2 > 16777215)) {
                                    }
                                } else if (i2 != 0 && i2 != 1) {
                                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                }
                                gu3Var.c(i17, i2);
                                if (i14 != i15) {
                                    i14 += i16;
                                    i9 = 3;
                                }
                            }
                            throw new IOException(cd2.l(i2, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                        }
                        fp1 fp1Var2 = bp1Var.S;
                        fp1Var2.Y.c(new zo1(sc0.i(new StringBuilder(), fp1Var2.T, " applyAndAckSettings"), bp1Var, gu3Var, i10), 0L);
                        return true;
                    }
                    if (iS != 0) {
                        throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                    }
                    break;
                case 5:
                    n(bp1Var, iS, i6, i8);
                    return true;
                case 6:
                    if (iS != 8) {
                        throw new IOException(cd2.l(iS, "TYPE_PING length != 8: "));
                    }
                    if (i8 != 0) {
                        throw new IOException("TYPE_PING streamId != 0");
                    }
                    int i18 = this.R.readInt();
                    int i19 = this.R.readInt();
                    if (((b & 1) != 0 ? 1 : 0) == 0) {
                        bp1Var.S.Y.c(new ap1(sc0.i(new StringBuilder(), bp1Var.S.T, " ping"), bp1Var.S, i18, i19, 0), 0L);
                        return true;
                    }
                    fp1 fp1Var3 = bp1Var.S;
                    synchronized (fp1Var3) {
                        try {
                            if (i18 == 1) {
                                fp1Var3.c0++;
                            } else if (i18 == 2) {
                                fp1Var3.e0++;
                            } else if (i18 == 3) {
                                fp1Var3.notifyAll();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return true;
                case 7:
                    if (iS < 8) {
                        throw new IOException(cd2.l(iS, "TYPE_GOAWAY length < 8: "));
                    }
                    if (i8 != 0) {
                        throw new IOException("TYPE_GOAWAY streamId != 0");
                    }
                    int i20 = this.R.readInt();
                    int i21 = this.R.readInt();
                    int i22 = iS - 8;
                    int[] iArrE2 = t00.E(14);
                    int length2 = iArrE2.length;
                    int i23 = 0;
                    while (true) {
                        if (i23 < length2) {
                            i3 = iArrE2[i23];
                            if (t00.B(i3) != i21) {
                                i23++;
                            }
                        } else {
                            i3 = 0;
                        }
                    }
                    if (i3 == 0) {
                        throw new IOException(cd2.l(i21, "TYPE_GOAWAY unexpected error code: "));
                    }
                    uy uyVarG = uy.U;
                    if (i22 > 0) {
                        uyVarG = this.R.g(i22);
                    }
                    xv1.f(uyVarG, "debugData");
                    uyVarG.c();
                    fp1 fp1Var4 = bp1Var.S;
                    synchronized (fp1Var4) {
                        array = fp1Var4.S.values().toArray(new mp1[0]);
                        fp1Var4.W = true;
                    }
                    mp1[] mp1VarArr = (mp1[]) array;
                    int length3 = mp1VarArr.length;
                    while (i4 < length3) {
                        mp1 mp1Var = mp1VarArr[i4];
                        if (mp1Var.a > i20 && mp1Var.g()) {
                            mp1Var.j(8);
                            bp1Var.S.f(mp1Var.a);
                        }
                        i4++;
                    }
                    break;
                    break;
                case 8:
                    if (iS != 4) {
                        throw new IOException(cd2.l(iS, "TYPE_WINDOW_UPDATE length !=4: "));
                    }
                    long j = ((long) this.R.readInt()) & 2147483647L;
                    if (j == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    if (i8 == 0) {
                        fp1 fp1Var5 = bp1Var.S;
                        synchronized (fp1Var5) {
                            fp1Var5.l0 += j;
                            fp1Var5.notifyAll();
                        }
                        return true;
                    }
                    mp1 mp1VarD = bp1Var.S.d(i8);
                    if (mp1VarD != null) {
                        synchronized (mp1VarD) {
                            mp1VarD.f += j;
                            if (j > 0) {
                                mp1VarD.notifyAll();
                            }
                            break;
                        }
                        return true;
                    }
                    break;
                default:
                    this.R.skip(iS);
                    return true;
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.R.close();
    }

    public final void d(bp1 bp1Var, int i, int i2, int i3) throws IOException {
        int i4;
        boolean z;
        long j;
        boolean z2;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z3 = (i2 & 1) != 0;
        if ((i2 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        if ((i2 & 8) != 0) {
            byte b = this.R.readByte();
            byte[] bArr = kw4.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int iK = c41.k(i, i2, i4);
        rx rxVar = this.R;
        xv1.f(rxVar, "source");
        fp1 fp1Var = bp1Var.S;
        long j2 = 0;
        if (i3 == 0 || (i3 & 1) != 0) {
            mp1 mp1VarD = fp1Var.d(i3);
            if (mp1VarD == null) {
                bp1Var.S.r(i3, 2);
                long j3 = iK;
                bp1Var.S.n(j3);
                rxVar.skip(j3);
            } else {
                byte[] bArr2 = kw4.a;
                kp1 kp1Var = mp1VarD.i;
                long j4 = iK;
                kp1Var.getClass();
                long j5 = j4;
                while (true) {
                    if (j5 <= j2) {
                        mp1 mp1Var = kp1Var.W;
                        byte[] bArr3 = kw4.a;
                        mp1Var.b.n(j4);
                        break;
                    }
                    synchronized (kp1Var.W) {
                        z = kp1Var.S;
                        j = j2;
                        z2 = kp1Var.U.S + j5 > kp1Var.R;
                    }
                    if (z2) {
                        rxVar.skip(j5);
                        kp1Var.W.e(4);
                        break;
                    }
                    if (z) {
                        rxVar.skip(j5);
                        break;
                    }
                    long jS = rxVar.s(kp1Var.T, j5);
                    if (jS == -1) {
                        throw new EOFException();
                    }
                    j5 -= jS;
                    mp1 mp1Var2 = kp1Var.W;
                    synchronized (mp1Var2) {
                        try {
                            if (kp1Var.V) {
                                kp1Var.T.a();
                            } else {
                                hx hxVar = kp1Var.U;
                                boolean z4 = hxVar.S == j;
                                hxVar.X(kp1Var.T);
                                if (z4) {
                                    mp1Var2.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    j2 = j;
                }
                if (z3) {
                    mp1VarD.i(kw4.b, true);
                }
            }
        } else {
            hx hxVar2 = new hx();
            long j6 = iK;
            rxVar.O(j6);
            rxVar.s(hxVar2, j6);
            fp1Var.Z.c(new cp1(fp1Var.T + '[' + i3 + "] onData", fp1Var, i3, hxVar2, iK, z3), 0L);
        }
        this.R.skip(i4);
    }

    public final List f(int i, int i2, int i3, int i4) throws IOException {
        hp1 hp1Var = this.S;
        hp1Var.V = i;
        hp1Var.S = i;
        hp1Var.W = i2;
        hp1Var.T = i3;
        hp1Var.U = i4;
        ln1 ln1Var = this.T;
        cg3 cg3Var = ln1Var.c;
        ArrayList arrayList = ln1Var.b;
        while (!cg3Var.a()) {
            byte b = cg3Var.readByte();
            byte[] bArr = kw4.a;
            int i5 = b & 255;
            if (i5 == 128) {
                throw new IOException("index == 0");
            }
            if ((b & 128) == 128) {
                int iE = ln1Var.e(i5, 127);
                int i6 = iE - 1;
                if (i6 >= 0) {
                    nk1[] nk1VarArr = nn1.a;
                    if (i6 <= nk1VarArr.length - 1) {
                        arrayList.add(nk1VarArr[i6]);
                    }
                }
                int length = ln1Var.e + 1 + (i6 - nn1.a.length);
                if (length >= 0) {
                    nk1[] nk1VarArr2 = ln1Var.d;
                    if (length < nk1VarArr2.length) {
                        nk1 nk1Var = nk1VarArr2[length];
                        xv1.c(nk1Var);
                        arrayList.add(nk1Var);
                    }
                }
                throw new IOException(cd2.l(iE, "Header index too large "));
            }
            if (i5 == 64) {
                nk1[] nk1VarArr3 = nn1.a;
                uy uyVarD = ln1Var.d();
                nn1.a(uyVarD);
                ln1Var.c(new nk1(uyVarD, ln1Var.d()));
            } else if ((b & 64) == 64) {
                ln1Var.c(new nk1(ln1Var.b(ln1Var.e(i5, 63) - 1), ln1Var.d()));
            } else if ((b & 32) == 32) {
                int iE2 = ln1Var.e(i5, 31);
                ln1Var.a = iE2;
                if (iE2 < 0 || iE2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + ln1Var.a);
                }
                int i7 = ln1Var.g;
                if (iE2 < i7) {
                    if (iE2 == 0) {
                        nk1[] nk1VarArr4 = ln1Var.d;
                        yg.t(0, nk1VarArr4.length, null, nk1VarArr4);
                        ln1Var.e = ln1Var.d.length - 1;
                        ln1Var.f = 0;
                        ln1Var.g = 0;
                    } else {
                        ln1Var.a(i7 - iE2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                nk1[] nk1VarArr5 = nn1.a;
                uy uyVarD2 = ln1Var.d();
                nn1.a(uyVarD2);
                arrayList.add(new nk1(uyVarD2, ln1Var.d()));
            } else {
                arrayList.add(new nk1(ln1Var.b(ln1Var.e(i5, 15) - 1), ln1Var.d()));
            }
        }
        List listW0 = ic0.w0(arrayList);
        arrayList.clear();
        return listW0;
    }

    public final void k(bp1 bp1Var, int i, int i2, int i3) throws IOException {
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        int i4 = 0;
        int i5 = 1;
        boolean z = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            byte b = this.R.readByte();
            byte[] bArr = kw4.a;
            i4 = b & 255;
        }
        if ((i2 & 32) != 0) {
            rx rxVar = this.R;
            rxVar.readInt();
            rxVar.readByte();
            byte[] bArr2 = kw4.a;
            i -= 5;
        }
        List listF = f(c41.k(i, i2, i4), i4, i2, i3);
        fp1 fp1Var = bp1Var.S;
        if (i3 != 0 && (i3 & 1) == 0) {
            fp1Var.Z.c(new dp1(fp1Var.T + '[' + i3 + "] onHeaders", fp1Var, i3, listF, z), 0L);
            return;
        }
        synchronized (fp1Var) {
            mp1 mp1VarD = fp1Var.d(i3);
            if (mp1VarD != null) {
                mp1VarD.i(kw4.u(listF), z);
                return;
            }
            if (fp1Var.W) {
                return;
            }
            if (i3 <= fp1Var.U) {
                return;
            }
            if (i3 % 2 == fp1Var.V % 2) {
                return;
            }
            mp1 mp1Var = new mp1(i3, fp1Var, false, z, kw4.u(listF));
            fp1Var.U = i3;
            fp1Var.S.put(Integer.valueOf(i3), mp1Var);
            fp1Var.X.e().c(new zo1(fp1Var.T + '[' + i3 + "] onStream", fp1Var, mp1Var, i5), 0L);
        }
    }

    public final void n(bp1 bp1Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        if ((i2 & 8) != 0) {
            byte b = this.R.readByte();
            byte[] bArr = kw4.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int i5 = this.R.readInt() & Integer.MAX_VALUE;
        List listF = f(c41.k(i - 4, i2, i4), i4, i2, i3);
        fp1 fp1Var = bp1Var.S;
        synchronized (fp1Var) {
            if (fp1Var.p0.contains(Integer.valueOf(i5))) {
                fp1Var.r(i5, 2);
                return;
            }
            fp1Var.p0.add(Integer.valueOf(i5));
            fp1Var.Z.c(new dp1(fp1Var.T + '[' + i5 + "] onRequest", fp1Var, i5, listF), 0L);
        }
    }
}
