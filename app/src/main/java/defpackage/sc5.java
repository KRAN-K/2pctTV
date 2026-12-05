package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sc5 extends mb5 {
    public static final a72 i = new a72("AppVisibilityProxy", null);
    public static final int j = 1;
    public final Set g;
    public int h;

    public sc5() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", 0);
        this.g = Collections.synchronizedSet(new HashSet());
        this.h = j;
    }
}
