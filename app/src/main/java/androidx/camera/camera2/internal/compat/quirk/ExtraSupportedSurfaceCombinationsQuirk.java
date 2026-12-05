package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import defpackage.cd2;
import defpackage.d54;
import defpackage.e54;
import defpackage.pm;
import defpackage.qe3;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements qe3 {
    public static final d54 a;
    public static final d54 b;
    public static final HashSet c;
    public static final HashSet d;

    static {
        d54 d54Var = new d54();
        e54 e54Var = e54.VGA;
        cd2.v(2, e54Var, 0L, d54Var);
        e54 e54Var2 = e54.PREVIEW;
        cd2.v(1, e54Var2, 0L, d54Var);
        e54 e54Var3 = e54.MAXIMUM;
        cd2.v(2, e54Var3, 0L, d54Var);
        a = d54Var;
        d54 d54Var2 = new d54();
        d54Var2.a(new pm(1, e54Var2, 0L));
        d54Var2.a(new pm(1, e54Var, 0L));
        cd2.v(2, e54Var3, 0L, d54Var2);
        b = d54Var2;
        c = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO"));
        d = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26"));
    }

    public static boolean b() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String upperCase = Build.MODEL.toUpperCase(Locale.US);
        Iterator it = d.iterator();
        while (it.hasNext()) {
            if (upperCase.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }
}
