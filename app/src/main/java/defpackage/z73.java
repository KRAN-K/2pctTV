package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z73 {
    public final a83 a;
    public final b83 b;
    public final File c;

    public z73(a83 a83Var, b83 b83Var, File file) {
        this.a = a83Var;
        this.b = b83Var;
        this.c = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z73)) {
            return false;
        }
        z73 z73Var = (z73) obj;
        return xv1.a(this.a, z73Var.a) && xv1.a(this.b, z73Var.b) && xv1.a(this.c, z73Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Active(repo=" + this.a + ", scraper=" + this.b + ", code=" + this.c + ")";
    }
}
