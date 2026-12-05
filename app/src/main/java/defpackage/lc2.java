package defpackage;

import android.net.Uri;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lc2 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final UUID a;
    public final Uri b;
    public final ut1 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final st1 g;
    public final byte[] h;

    static {
        int i2 = lw4.a;
        i = Integer.toString(0, 36);
        j = Integer.toString(1, 36);
        k = Integer.toString(2, 36);
        l = Integer.toString(3, 36);
        m = Integer.toString(4, 36);
        n = Integer.toString(5, 36);
        o = Integer.toString(6, 36);
        p = Integer.toString(7, 36);
    }

    public lc2(kc2 kc2Var) {
        r26.g((kc2Var.c && ((Uri) kc2Var.e) == null) ? false : true);
        UUID uuid = (UUID) kc2Var.d;
        uuid.getClass();
        this.a = uuid;
        this.b = (Uri) kc2Var.e;
        this.c = (ut1) kc2Var.f;
        this.d = kc2Var.a;
        this.f = kc2Var.c;
        this.e = kc2Var.b;
        this.g = (st1) kc2Var.g;
        byte[] bArr = (byte[]) kc2Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [byte[], java.lang.Cloneable] */
    public final kc2 a() {
        kc2 kc2Var = new kc2();
        kc2Var.d = this.a;
        kc2Var.e = this.b;
        kc2Var.f = this.c;
        kc2Var.a = this.d;
        kc2Var.b = this.e;
        kc2Var.c = this.f;
        kc2Var.g = this.g;
        kc2Var.h = this.h;
        return kc2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lc2)) {
            return false;
        }
        lc2 lc2Var = (lc2) obj;
        return this.a.equals(lc2Var.a) && lw4.a(this.b, lc2Var.b) && lw4.a(this.c, lc2Var.c) && this.d == lc2Var.d && this.f == lc2Var.f && this.e == lc2Var.e && this.g.equals(lc2Var.g) && Arrays.equals(this.h, lc2Var.h);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
