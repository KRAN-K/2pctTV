package defpackage;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pv4 implements hm2 {
    public static final Set b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));
    public final Object a;

    public pv4(ov4 ov4Var) {
        this.a = ov4Var;
    }

    @Override // defpackage.hm2
    public final boolean a(Object obj) {
        return b.contains(((Uri) obj).getScheme());
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, ov4] */
    @Override // defpackage.hm2
    public final gm2 b(Object obj, int i, int i2, lv2 lv2Var) {
        Uri uri = (Uri) obj;
        return new gm2(new ct2(uri), this.a.c(uri));
    }
}
