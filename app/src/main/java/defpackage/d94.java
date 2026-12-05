package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d94 implements b32 {
    public final Set R = Collections.newSetFromMap(new WeakHashMap());

    @Override // defpackage.b32
    public final void d() {
        ArrayList arrayListD = jw4.d(this.R);
        int size = arrayListD.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListD.get(i);
            i++;
            ((a94) obj).d();
        }
    }

    @Override // defpackage.b32
    public final void e() {
        ArrayList arrayListD = jw4.d(this.R);
        int size = arrayListD.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListD.get(i);
            i++;
            ((a94) obj).e();
        }
    }

    @Override // defpackage.b32
    public final void j() {
        ArrayList arrayListD = jw4.d(this.R);
        int size = arrayListD.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListD.get(i);
            i++;
            ((a94) obj).j();
        }
    }
}
