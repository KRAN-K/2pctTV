package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nc6 {
    public final yz5 a;
    public final int b;
    public final vj5 c;

    public /* synthetic */ nc6(yz5 yz5Var, int i, vj5 vj5Var) {
        this.a = yz5Var;
        this.b = i;
        this.c = vj5Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nc6)) {
            return false;
        }
        nc6 nc6Var = (nc6) obj;
        return this.a == nc6Var.a && this.b == nc6Var.b && this.c.equals(nc6Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Integer.valueOf(this.b), Integer.valueOf(this.c.hashCode())});
    }

    public final String toString() {
        return String.format("(status=%s, keyId=%s, parameters='%s')", this.a, Integer.valueOf(this.b), this.c);
    }
}
