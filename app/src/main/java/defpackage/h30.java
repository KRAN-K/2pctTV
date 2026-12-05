package defpackage;

import android.os.SystemClock;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h30 {
    public int a;
    public long b;
    public Object c;

    public h30(bb5 bb5Var) {
        bb5Var.getClass();
    }

    public h30(long j, Exception exc) {
        this.b = SystemClock.elapsedRealtime() - j;
        if (exc instanceof t30) {
            this.a = 2;
            this.c = exc;
            return;
        }
        if (!(exc instanceof lu1)) {
            this.a = 0;
            this.c = exc;
            return;
        }
        Throwable cause = exc.getCause();
        exc = cause != null ? cause : exc;
        this.c = exc;
        if (exc instanceof n30) {
            this.a = 2;
        } else if (exc instanceof IllegalArgumentException) {
            this.a = 1;
        } else {
            this.a = 0;
        }
    }

    public h30(int i, URL url, long j) {
        this.a = i;
        this.c = url;
        this.b = j;
    }
}
