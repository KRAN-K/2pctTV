package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class v86 {
    public static zz c(ArrayList arrayList, ds3 ds3Var, zj1 zj1Var) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(di5.f(((zs0) obj).c()));
        }
        return f56.a(new w40(f56.a(new jg1(new c42(new ArrayList(arrayList2), false, a66.a()), 5000L, zj1Var)), ds3Var, arrayList, 3));
    }

    public abstract void a(int i);

    public abstract void b(Typeface typeface, boolean z);
}
