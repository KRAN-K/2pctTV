package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class nx2 extends IOException {
    public final boolean R;
    public final int S;

    public nx2(String str, Throwable th, boolean z, int i) {
        super(str, th);
        this.R = z;
        this.S = i;
    }

    public static nx2 a(RuntimeException runtimeException, String str) {
        return new nx2(str, runtimeException, true, 1);
    }

    public static nx2 b(String str, Exception exc) {
        return new nx2(str, exc, true, 4);
    }

    public static nx2 c(String str) {
        return new nx2(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.getMessage());
        sb.append("{contentIsMalformed=");
        sb.append(this.R);
        sb.append(", dataType=");
        return sc0.h(sb, this.S, "}");
    }
}
