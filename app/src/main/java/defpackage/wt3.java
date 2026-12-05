package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wt3 {
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public final int a;
    public final String b;
    public final yi2 c;

    static {
        int i2 = lw4.a;
        d = Integer.toString(0, 36);
        e = Integer.toString(1, 36);
        f = Integer.toString(2, 36);
        g = Integer.toString(3, 36);
        h = Integer.toString(4, 36);
        i = Integer.toString(5, 36);
        j = Integer.toString(6, 36);
        k = Integer.toString(7, 36);
        l = Integer.toString(8, 36);
    }

    public wt3(int i2, String str, yi2 yi2Var) {
        Bundle bundle = Bundle.EMPTY;
        str.getClass();
        bundle.getClass();
        this.a = i2;
        this.b = str;
        this.c = yi2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wt3)) {
            return false;
        }
        wt3 wt3Var = (wt3) obj;
        if (this.a != wt3Var.a || !TextUtils.equals(this.b, wt3Var.b) || !TextUtils.equals("", "")) {
            return false;
        }
        int i2 = lw4.a;
        return this.c.equals(wt3Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 0, 1004000300, 4, this.b, "", null, this.c});
    }

    public final String toString() {
        return "SessionToken {pkg=" + this.b + " type=0 libraryVersion=1004000300 interfaceVersion=4 service= IMediaSession=" + this.c + " extras=" + Bundle.EMPTY + "}";
    }
}
