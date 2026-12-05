package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vm1 extends mo3 {
    public final Map H;
    public ly0 I;

    public vm1(p9 p9Var, uy0 uy0Var, qy0 qy0Var, Map map) {
        super(p9Var, uy0Var, qy0Var);
        this.H = map;
    }

    @Override // defpackage.mo3
    public final mc1 k(mc1 mc1Var) {
        ly0 ly0Var;
        ly0 ly0Var2 = this.I;
        if (ly0Var2 == null) {
            ly0Var2 = mc1Var.q;
        }
        if (ly0Var2 != null && (ly0Var = (ly0) this.H.get(ly0Var2.T)) != null) {
            ly0Var2 = ly0Var;
        }
        zk2 zk2Var = mc1Var.k;
        zk2 zk2Var2 = null;
        if (zk2Var == null) {
            zk2Var = zk2Var2;
        } else {
            yk2[] yk2VarArr = zk2Var.R;
            int length = yk2VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                yk2 yk2Var = yk2VarArr[i2];
                if ((yk2Var instanceof va3) && "com.apple.streaming.transportStreamTimestamp".equals(((va3) yk2Var).S)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    yk2[] yk2VarArr2 = new yk2[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            yk2VarArr2[i < i2 ? i : i - 1] = yk2VarArr[i];
                        }
                        i++;
                    }
                    zk2Var2 = new zk2(yk2VarArr2);
                }
                zk2Var = zk2Var2;
            }
        }
        if (ly0Var2 != mc1Var.q || zk2Var != mc1Var.k) {
            lc1 lc1VarA = mc1Var.a();
            lc1VarA.p = ly0Var2;
            lc1VarA.j = zk2Var;
            mc1Var = new mc1(lc1VarA);
        }
        return super.k(mc1Var);
    }
}
