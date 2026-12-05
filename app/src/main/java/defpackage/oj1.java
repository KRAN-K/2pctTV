package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oj1 {
    public final dj4 a;
    public final boolean b;
    public final boolean c;
    public final j70 f;
    public byte[] g;
    public int h;
    public int i;
    public long j;
    public long l;
    public long p;
    public long q;
    public boolean r;
    public boolean s;
    public final SparseArray d = new SparseArray();
    public final SparseArray e = new SparseArray();
    public nj1 m = new nj1();
    public nj1 n = new nj1();
    public boolean k = false;
    public boolean o = false;

    public oj1(dj4 dj4Var, boolean z, boolean z2) {
        this.a = dj4Var;
        this.b = z;
        this.c = z2;
        byte[] bArr = new byte[128];
        this.g = bArr;
        this.f = new j70(bArr, 0, 0);
        nj1 nj1Var = this.n;
        nj1Var.b = false;
        nj1Var.a = false;
    }

    public final void a() {
        boolean z;
        int i;
        boolean z2 = false;
        if (this.b) {
            nj1 nj1Var = this.n;
            z = nj1Var.b && ((i = nj1Var.e) == 7 || i == 2);
        } else {
            z = this.s;
        }
        boolean z3 = this.r;
        int i2 = this.i;
        if (i2 == 5 || (z && i2 == 1)) {
            z2 = true;
        }
        this.r = z3 | z2;
    }
}
