package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r52 {
    public static final AtomicLong f = new AtomicLong();
    public final long a;
    public final Uri b;
    public final Map c;
    public final long d;
    public final long e;

    public r52(long j, in0 in0Var) {
        this(j, in0Var.a, Collections.EMPTY_MAP, 0L, 0L);
    }

    public r52(long j, Uri uri, Map map, long j2, long j3) {
        this.a = j;
        this.b = uri;
        this.c = map;
        this.d = j2;
        this.e = j3;
    }
}
