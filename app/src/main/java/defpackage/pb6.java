package defpackage;

import android.util.LruCache;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pb6 extends LruCache {
    public final /* synthetic */ gc2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb6(gc2 gc2Var) {
        super(20);
        this.a = gc2Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            k26.h(arrayList);
            arrayList.add(num);
        }
    }
}
