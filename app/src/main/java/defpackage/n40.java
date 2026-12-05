package defpackage;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class n40 {
    public static final pl h = new pl("camerax.core.captureConfig.rotation", Integer.TYPE, null);
    public static final pl i = new pl("camerax.core.captureConfig.jpegQuality", Integer.class, null);
    public static final pl j = new pl("camerax.core.captureConfig.resolvedFrameRate", Range.class, null);
    public final ArrayList a;
    public final mv2 b;
    public final int c;
    public final List d;
    public final boolean e;
    public final x84 f;
    public final s10 g;

    public n40(ArrayList arrayList, mv2 mv2Var, int i2, ArrayList arrayList2, boolean z, x84 x84Var, s10 s10Var) {
        this.a = arrayList;
        this.b = mv2Var;
        this.c = i2;
        this.d = Collections.unmodifiableList(arrayList2);
        this.e = z;
        this.f = x84Var;
        this.g = s10Var;
    }

    public final int a() {
        Object objE = 0;
        try {
            objE = this.b.e(xv4.O);
        } catch (IllegalArgumentException unused) {
        }
        Integer num = (Integer) objE;
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public final int b() {
        Object objE = 0;
        try {
            objE = this.b.e(xv4.P);
        } catch (IllegalArgumentException unused) {
        }
        Integer num = (Integer) objE;
        Objects.requireNonNull(num);
        return num.intValue();
    }
}
