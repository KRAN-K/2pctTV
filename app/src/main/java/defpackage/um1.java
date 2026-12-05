package defpackage;

import java.io.EOFException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class um1 implements dj4 {
    public static final mc1 f;
    public static final mc1 g;
    public final dj4 a;
    public final mc1 b;
    public mc1 c;
    public byte[] d;
    public int e;

    static {
        lc1 lc1Var = new lc1();
        lc1Var.l = nl2.n("application/id3");
        f = new mc1(lc1Var);
        lc1 lc1Var2 = new lc1();
        lc1Var2.l = nl2.n("application/x-emsg");
        g = new mc1(lc1Var2);
    }

    public um1(dj4 dj4Var, int i) {
        this.a = dj4Var;
        if (i == 1) {
            this.b = f;
        } else {
            if (i != 3) {
                throw new IllegalArgumentException(cd2.l(i, "Unknown metadataType: "));
            }
            this.b = g;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override // defpackage.dj4
    public final void a(long j, int i, int i2, int i3, cj4 cj4Var) {
        this.c.getClass();
        int i4 = this.e - i3;
        jx2 jx2Var = new jx2(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.m;
        mc1 mc1Var = this.b;
        String str2 = mc1Var.m;
        String str3 = mc1Var.m;
        if (!lw4.a(str, str2)) {
            if (!"application/x-emsg".equals(this.c.m)) {
                qi5.g("Ignoring sample for unsupported format: " + this.c.m);
                return;
            }
            n51 n51VarD = tf.d(jx2Var);
            mc1 mc1VarA = n51VarD.a();
            if (mc1VarA == null || !lw4.a(str3, mc1VarA.m)) {
                qi5.g("Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + n51VarD.a());
                return;
            }
            byte[] bArrC = n51VarD.c();
            bArrC.getClass();
            jx2Var = new jx2(bArrC);
        }
        int iA = jx2Var.a();
        dj4 dj4Var = this.a;
        dj4Var.b(jx2Var, iA, 0);
        dj4Var.a(j, i, iA, 0, cj4Var);
    }

    @Override // defpackage.dj4
    public final void b(jx2 jx2Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            this.d = Arrays.copyOf(bArr, (i3 / 2) + i3);
        }
        jx2Var.e(this.e, this.d, i);
        this.e += i;
    }

    @Override // defpackage.dj4
    public final int c(um0 um0Var, int i, boolean z) throws EOFException {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            this.d = Arrays.copyOf(bArr, (i2 / 2) + i2);
        }
        int i3 = um0Var.read(this.d, this.e, i);
        if (i3 != -1) {
            this.e += i3;
            return i3;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.dj4
    public final void d(mc1 mc1Var) {
        this.c = mc1Var;
        this.a.d(this.b);
    }
}
