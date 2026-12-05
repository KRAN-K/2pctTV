package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class k15 {
    public static final r15 a;
    public static final t70 b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            a = new s15();
        } else {
            a = new r15();
        }
        b = new t70(Float.class, "translationAlpha", 9);
        new t70(Rect.class, "clipBounds", 10);
    }

    public static void a(View view, int i, int i2, int i3, int i4) {
        a.e(view, i, i2, i3, i4);
    }

    public static void b(View view, int i) {
        a.d(view, i);
    }
}
