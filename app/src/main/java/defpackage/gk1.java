package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gk1 extends kk1 {
    public final /* synthetic */ int S;
    public final /* synthetic */ lk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gk1(lk1 lk1Var, int i) {
        super(lk1Var);
        this.S = i;
        this.T = lk1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.S) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    int iE = xc6.e(key);
                    lk1 lk1Var = this.T;
                    int i = lk1Var.i(iE, key);
                    if (i != -1 && b16.a(value, lk1Var.S[i])) {
                        return true;
                    }
                }
                return false;
            case 1:
                return this.T.containsKey(obj);
            default:
                return this.T.containsValue(obj);
        }
    }

    @Override // defpackage.kk1
    public final Object d(int i) {
        switch (this.S) {
            case 0:
                return new fk1(this.T, i, 0);
            case 1:
                return this.T.R[i];
            default:
                return this.T.S[i];
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.S) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    int iE = xc6.e(key);
                    lk1 lk1Var = this.T;
                    int i = lk1Var.i(iE, key);
                    if (i != -1 && b16.a(value, lk1Var.S[i])) {
                        lk1Var.p(i, iE);
                        return true;
                    }
                }
                return false;
            case 1:
                int iE2 = xc6.e(obj);
                lk1 lk1Var2 = this.T;
                int i2 = lk1Var2.i(iE2, obj);
                if (i2 == -1) {
                    return false;
                }
                lk1Var2.p(i2, iE2);
                return true;
            default:
                int iE3 = xc6.e(obj);
                lk1 lk1Var3 = this.T;
                int iJ = lk1Var3.j(iE3, obj);
                if (iJ == -1) {
                    return false;
                }
                lk1Var3.q(iJ, iE3);
                return true;
        }
    }
}
