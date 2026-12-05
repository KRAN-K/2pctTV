package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ci1 {
    public final String a;
    public final String b;

    public ci1(String str) {
        Object[] objArr = {str, 23};
        if (!(str.length() <= 23)) {
            throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
        }
        this.a = str;
        this.b = null;
    }

    public final void a(String str) {
        if (Log.isLoggable(this.a, 3)) {
            e(str);
        }
    }

    public final void b(String str, String str2) {
        if (Log.isLoggable(this.a, 6)) {
            Log.e(str, e(str2));
        }
    }

    public final void c(String str, String str2, Exception exc) {
        if (Log.isLoggable(this.a, 6)) {
            Log.e(str, e(str2), exc);
        }
    }

    public final void d(String str) {
        if (Log.isLoggable(this.a, 5)) {
            e(str);
        }
    }

    public final String e(String str) {
        String str2 = this.b;
        return str2 == null ? str : str2.concat(str);
    }
}
