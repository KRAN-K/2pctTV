package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class cx4 extends bx4 {
    public vx2[] a;
    public String b;
    public int c;

    public cx4() {
        this.a = null;
        this.c = 0;
    }

    public vx2[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(vx2[] vx2VarArr) {
        vx2[] vx2VarArr2 = this.a;
        boolean z = false;
        if (vx2VarArr2 != null && vx2VarArr != null && vx2VarArr2.length == vx2VarArr.length) {
            int i = 0;
            while (true) {
                if (i >= vx2VarArr2.length) {
                    z = true;
                    break;
                }
                vx2 vx2Var = vx2VarArr2[i];
                char c = vx2Var.a;
                vx2 vx2Var2 = vx2VarArr[i];
                if (c != vx2Var2.a || vx2Var.b.length != vx2Var2.b.length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        if (!z) {
            this.a = n16.F(vx2VarArr);
            return;
        }
        vx2[] vx2VarArr3 = this.a;
        for (int i2 = 0; i2 < vx2VarArr.length; i2++) {
            vx2VarArr3[i2].a = vx2VarArr[i2].a;
            int i3 = 0;
            while (true) {
                float[] fArr = vx2VarArr[i2].b;
                if (i3 < fArr.length) {
                    vx2VarArr3[i2].b[i3] = fArr[i3];
                    i3++;
                }
            }
        }
    }

    public cx4(cx4 cx4Var) {
        this.a = null;
        this.c = 0;
        this.b = cx4Var.b;
        this.a = n16.F(cx4Var.a);
    }
}
