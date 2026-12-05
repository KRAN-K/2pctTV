package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bj4 {
    public static final bj4 d = new bj4(new aj4[0]);
    public static final String e;
    public final int a;
    public final dj3 b;
    public int c;

    static {
        int i = lw4.a;
        e = Integer.toString(0, 36);
    }

    public bj4(aj4... aj4VarArr) {
        dj3 dj3VarN = st1.n(aj4VarArr);
        this.b = dj3VarN;
        this.a = aj4VarArr.length;
        int i = 0;
        while (i < dj3VarN.U) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < dj3VarN.U; i3++) {
                if (((aj4) dj3VarN.get(i)).equals(dj3VarN.get(i3))) {
                    qi5.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final aj4 a(int i) {
        return (aj4) this.b.get(i);
    }

    public final int b(aj4 aj4Var) {
        int iIndexOf = this.b.indexOf(aj4Var);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bj4.class != obj.getClass()) {
            return false;
        }
        bj4 bj4Var = (bj4) obj;
        return this.a == bj4Var.a && this.b.equals(bj4Var.b);
    }

    public final int hashCode() {
        if (this.c == 0) {
            this.c = this.b.hashCode();
        }
        return this.c;
    }
}
