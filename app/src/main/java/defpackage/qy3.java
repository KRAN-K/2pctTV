package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qy3 extends w66 {
    public final jx2 a = new jx2();
    public final j70 b = new j70();
    public xb4 c;

    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    @Override // defpackage.w66
    public final zk2 b(cl2 cl2Var, ByteBuffer byteBuffer) {
        int i;
        yk2 ty3Var;
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        int iA;
        int iU;
        int iU2;
        long jW;
        boolean z4;
        long j4;
        long j5;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i2;
        int i3;
        int iU3;
        long j6;
        boolean z9;
        long j7;
        jx2 jx2Var = this.a;
        j70 j70Var = this.b;
        xb4 xb4Var = this.c;
        if (xb4Var != null) {
            long j8 = cl2Var.b0;
            synchronized (xb4Var) {
                j7 = xb4Var.b;
            }
            if (j8 != j7) {
                xb4 xb4Var2 = new xb4(cl2Var.X);
                this.c = xb4Var2;
                xb4Var2.a(cl2Var.X - cl2Var.b0);
            }
        } else {
            xb4 xb4Var3 = new xb4(cl2Var.X);
            this.c = xb4Var3;
            xb4Var3.a(cl2Var.X - cl2Var.b0);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        jx2Var.E(iLimit, bArrArray);
        j70Var.o(iLimit, bArrArray);
        j70Var.t(39);
        boolean z10 = true;
        long jI = (((long) j70Var.i(1)) << 32) | ((long) j70Var.i(32));
        j70Var.t(20);
        int i4 = j70Var.i(12);
        int i5 = j70Var.i(8);
        jx2Var.H(14);
        if (i5 == 0) {
            i = 0;
            ty3Var = new ty3();
        } else if (i5 != 255) {
            long j9 = 1;
            long jW2 = -9223372036854775807L;
            if (i5 == 4) {
                int iU4 = jx2Var.u();
                ArrayList arrayList = new ArrayList(iU4);
                int i6 = 0;
                while (i6 < iU4) {
                    long jW3 = jx2Var.w();
                    boolean z11 = (jx2Var.u() & 128) != 0 ? z10 : false;
                    ArrayList arrayList2 = new ArrayList();
                    if (z11) {
                        j = j9;
                        j2 = -9223372036854775807L;
                        j3 = -9223372036854775807L;
                        z = false;
                        z2 = false;
                        z3 = false;
                        iA = 0;
                        iU = 0;
                        iU2 = 0;
                    } else {
                        int iU5 = jx2Var.u();
                        boolean z12 = (iU5 & 128) != 0 ? z10 : false;
                        boolean z13 = (iU5 & 64) != 0 ? z10 : false;
                        boolean z14 = (iU5 & 32) != 0 ? z10 : false;
                        long jW4 = z13 ? jx2Var.w() : -9223372036854775807L;
                        if (!z13) {
                            int iU6 = jx2Var.u();
                            ArrayList arrayList3 = new ArrayList(iU6);
                            int i7 = 0;
                            while (i7 < iU6) {
                                arrayList3.add(new uy3(jx2Var.u(), jx2Var.w()));
                                i7++;
                                j9 = j9;
                            }
                            arrayList2 = arrayList3;
                        }
                        j = j9;
                        if (z14) {
                            long jU = jx2Var.u();
                            z4 = (jU & 128) != 0;
                            jW = ((((jU & j) << 32) | jx2Var.w()) * 1000) / 90;
                        } else {
                            jW = -9223372036854775807L;
                            z4 = false;
                        }
                        j3 = jW;
                        z3 = z4;
                        iA = jx2Var.A();
                        z = z12;
                        z2 = z13;
                        j2 = jW4;
                        iU = jx2Var.u();
                        iU2 = jx2Var.u();
                    }
                    arrayList.add(new vy3(jW3, z11, z, z2, arrayList2, j2, z3, j3, iA, iU, iU2));
                    i6++;
                    j9 = j;
                    z10 = true;
                }
                ty3Var = new wy3(arrayList);
            } else if (i5 == 5) {
                xb4 xb4Var4 = this.c;
                long jW5 = jx2Var.w();
                boolean z15 = (jx2Var.u() & 128) != 0;
                List list = Collections.EMPTY_LIST;
                if (z15) {
                    j4 = -9223372036854775807L;
                    j5 = -9223372036854775807L;
                    z5 = false;
                    z6 = false;
                    z7 = false;
                    z8 = false;
                    i2 = 0;
                    i3 = 0;
                    iU3 = 0;
                } else {
                    int iU7 = jx2Var.u();
                    boolean z16 = (iU7 & 128) != 0;
                    boolean z17 = (iU7 & 64) != 0;
                    boolean z18 = (iU7 & 32) != 0;
                    boolean z19 = (iU7 & 16) != 0;
                    long jD = (!z17 || z19) ? -9223372036854775807L : jb4.d(jI, jx2Var);
                    if (z17) {
                        j6 = 90;
                    } else {
                        int iU8 = jx2Var.u();
                        ArrayList arrayList4 = new ArrayList(iU8);
                        j6 = 90;
                        for (int i8 = 0; i8 < iU8; i8++) {
                            int iU9 = jx2Var.u();
                            long jD2 = !z19 ? jb4.d(jI, jx2Var) : -9223372036854775807L;
                            arrayList4.add(new ry3(iU9, jD2, xb4Var4.b(jD2)));
                        }
                        list = arrayList4;
                    }
                    if (z18) {
                        long jU2 = jx2Var.u();
                        z9 = (jU2 & 128) != 0;
                        jW2 = ((((jU2 & 1) << 32) | jx2Var.w()) * 1000) / j6;
                    } else {
                        z9 = false;
                    }
                    int iA2 = jx2Var.A();
                    int iU10 = jx2Var.u();
                    iU3 = jx2Var.u();
                    z8 = z9;
                    z5 = z16;
                    i2 = iA2;
                    i3 = iU10;
                    j5 = jW2;
                    long j10 = jD;
                    z7 = z19;
                    z6 = z17;
                    j4 = j10;
                }
                ty3Var = new sy3(jW5, z15, z5, z6, z7, j4, xb4Var4.b(j4), list, z8, j5, i2, i3, iU3);
            } else if (i5 != 6) {
                ty3Var = null;
            } else {
                xb4 xb4Var5 = this.c;
                long jD3 = jb4.d(jI, jx2Var);
                ty3Var = new jb4(jD3, xb4Var5.b(jD3));
            }
            i = 0;
        } else {
            long jW6 = jx2Var.w();
            int i9 = i4 - 4;
            byte[] bArr = new byte[i9];
            i = 0;
            jx2Var.e(0, bArr, i9);
            ty3Var = new wa3(jW6, bArr, jI);
        }
        if (ty3Var == null) {
            return new zk2(new yk2[i]);
        }
        yk2[] yk2VarArr = new yk2[1];
        yk2VarArr[i] = ty3Var;
        return new zk2(yk2VarArr);
    }
}
