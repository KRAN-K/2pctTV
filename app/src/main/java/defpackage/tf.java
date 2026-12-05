package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tf extends w66 {
    public final /* synthetic */ int a;

    public /* synthetic */ tf(int i) {
        this.a = i;
    }

    public static n51 d(jx2 jx2Var) {
        String strP = jx2Var.p();
        strP.getClass();
        String strP2 = jx2Var.p();
        strP2.getClass();
        return new n51(strP, strP2, jx2Var.o(), jx2Var.o(), Arrays.copyOfRange(jx2Var.a, jx2Var.b, jx2Var.c));
    }

    @Override // defpackage.w66
    public final zk2 b(cl2 cl2Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                j70 j70Var = new j70(byteBuffer.array(), byteBuffer.limit());
                int i = 12;
                j70Var.t(12);
                int iF = (j70Var.f() + j70Var.i(12)) - 4;
                j70Var.t(44);
                j70Var.u(j70Var.i(12));
                j70Var.t(16);
                ArrayList arrayList = new ArrayList();
                while (j70Var.f() < iF) {
                    j70Var.t(48);
                    int i2 = j70Var.i(8);
                    j70Var.t(4);
                    int iF2 = j70Var.f() + j70Var.i(i);
                    String str = null;
                    String str2 = null;
                    while (j70Var.f() < iF2) {
                        int i3 = j70Var.i(8);
                        int i4 = j70Var.i(8);
                        int iF3 = j70Var.f() + i4;
                        if (i3 == 2) {
                            int i5 = j70Var.i(16);
                            j70Var.t(8);
                            if (i5 == 3) {
                                while (j70Var.f() < iF3) {
                                    int i6 = j70Var.i(8);
                                    Charset charset = v80.a;
                                    byte[] bArr = new byte[i6];
                                    j70Var.l(i6, bArr);
                                    String str3 = new String(bArr, charset);
                                    int i7 = j70Var.i(8);
                                    for (int i8 = 0; i8 < i7; i8++) {
                                        j70Var.u(j70Var.i(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (i3 == 21) {
                            Charset charset2 = v80.a;
                            byte[] bArr2 = new byte[i4];
                            j70Var.l(i4, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        j70Var.q(iF3 * 8);
                    }
                    j70Var.q(iF2 * 8);
                    if (str != null && str2 != null) {
                        arrayList.add(new sf(i2, str.concat(str2)));
                    }
                    i = 12;
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new zk2(arrayList);
            default:
                return new zk2(d(new jx2(byteBuffer.array(), byteBuffer.limit())));
        }
    }
}
