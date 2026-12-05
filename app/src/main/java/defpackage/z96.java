package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class z96 {
    public static final double a(double d, tz0 tz0Var, tz0 tz0Var2) {
        xv1.f(tz0Var2, "targetUnit");
        TimeUnit timeUnit = tz0Var2.R;
        TimeUnit timeUnit2 = tz0Var.R;
        long jConvert = timeUnit.convert(1L, timeUnit2);
        return jConvert > 0 ? d * jConvert : d / timeUnit2.convert(1L, timeUnit);
    }

    public static final qw2 b(Object obj, Object obj2) {
        return new qw2(obj, obj2);
    }
}
