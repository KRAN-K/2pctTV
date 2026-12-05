package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class su0 {
    public static final su0 c;
    public static final String d;
    public static final String e;
    public final int a;
    public final int b;

    static {
        ru0 ru0Var = new ru0();
        r26.c(ru0Var.a <= ru0Var.b);
        c = new su0(ru0Var);
        int i = lw4.a;
        Integer.toString(0, 36);
        d = Integer.toString(1, 36);
        e = Integer.toString(2, 36);
        Integer.toString(3, 36);
    }

    public su0(ru0 ru0Var) {
        this.a = ru0Var.a;
        this.b = ru0Var.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof su0)) {
            return false;
        }
        su0 su0Var = (su0) obj;
        if (this.a != su0Var.a || this.b != su0Var.b) {
            return false;
        }
        int i = lw4.a;
        return true;
    }

    public final int hashCode() {
        return (((16337 + this.a) * 31) + this.b) * 31;
    }
}
