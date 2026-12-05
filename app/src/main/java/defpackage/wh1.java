package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wh1 implements h02 {
    public final uk1 b;
    public final URL c;
    public final String d;
    public String e;
    public URL f;
    public volatile byte[] g;
    public int h;

    public wh1(URL url) {
        c22 c22Var = uk1.a;
        j26.c(url, "Argument must not be null");
        this.c = url;
        this.d = null;
        j26.c(c22Var, "Argument must not be null");
        this.b = c22Var;
    }

    @Override // defpackage.h02
    public final void b(MessageDigest messageDigest) {
        if (this.g == null) {
            this.g = c().getBytes(h02.a);
        }
        messageDigest.update(this.g);
    }

    public final String c() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        URL url = this.c;
        j26.c(url, "Argument must not be null");
        return url.toString();
    }

    public final URL d() {
        if (this.f == null) {
            if (TextUtils.isEmpty(this.e)) {
                String string = this.d;
                if (TextUtils.isEmpty(string)) {
                    URL url = this.c;
                    j26.c(url, "Argument must not be null");
                    string = url.toString();
                }
                this.e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
            }
            this.f = new URL(this.e);
        }
        return this.f;
    }

    @Override // defpackage.h02
    public final boolean equals(Object obj) {
        if (obj instanceof wh1) {
            wh1 wh1Var = (wh1) obj;
            if (c().equals(wh1Var.c()) && this.b.equals(wh1Var.b)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.h02
    public final int hashCode() {
        if (this.h == 0) {
            int iHashCode = c().hashCode();
            this.h = iHashCode;
            this.h = this.b.hashCode() + (iHashCode * 31);
        }
        return this.h;
    }

    public final String toString() {
        return c();
    }

    public wh1(String str) {
        c22 c22Var = uk1.a;
        this.c = null;
        if (!TextUtils.isEmpty(str)) {
            this.d = str;
            j26.c(c22Var, "Argument must not be null");
            this.b = c22Var;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}
