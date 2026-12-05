package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ox3 implements Comparable {
    public boolean R;
    public float V;
    public int c0;
    public int S = -1;
    public int T = -1;
    public int U = 0;
    public boolean W = false;
    public final float[] X = new float[9];
    public final float[] Y = new float[9];
    public ug[] Z = new ug[16];
    public int a0 = 0;
    public int b0 = 0;

    public ox3(int i) {
        this.c0 = i;
    }

    public final void a(ug ugVar) {
        int i = 0;
        while (true) {
            int i2 = this.a0;
            if (i >= i2) {
                ug[] ugVarArr = this.Z;
                if (i2 >= ugVarArr.length) {
                    this.Z = (ug[]) Arrays.copyOf(ugVarArr, ugVarArr.length * 2);
                }
                ug[] ugVarArr2 = this.Z;
                int i3 = this.a0;
                ugVarArr2[i3] = ugVar;
                this.a0 = i3 + 1;
                return;
            }
            if (this.Z[i] == ugVar) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void b(ug ugVar) {
        int i = this.a0;
        int i2 = 0;
        while (i2 < i) {
            if (this.Z[i2] == ugVar) {
                while (i2 < i - 1) {
                    ug[] ugVarArr = this.Z;
                    int i3 = i2 + 1;
                    ugVarArr[i2] = ugVarArr[i3];
                    i2 = i3;
                }
                this.a0--;
                return;
            }
            i2++;
        }
    }

    public final void c() {
        this.c0 = 5;
        this.U = 0;
        this.S = -1;
        this.T = -1;
        this.V = 0.0f;
        this.W = false;
        int i = this.a0;
        for (int i2 = 0; i2 < i; i2++) {
            this.Z[i2] = null;
        }
        this.a0 = 0;
        this.b0 = 0;
        this.R = false;
        Arrays.fill(this.Y, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.S - ((ox3) obj).S;
    }

    public final void d(p32 p32Var, float f) {
        this.V = f;
        this.W = true;
        int i = this.a0;
        this.T = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.Z[i2].h(p32Var, this, false);
        }
        this.a0 = 0;
    }

    public final void e(p32 p32Var, ug ugVar) {
        int i = this.a0;
        for (int i2 = 0; i2 < i; i2++) {
            this.Z[i2].i(p32Var, ugVar, false);
        }
        this.a0 = 0;
    }

    public final String toString() {
        return "" + this.S;
    }
}
