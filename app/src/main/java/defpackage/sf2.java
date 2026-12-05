package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sf2 {
    public final hf2 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final b11 d;
    public if2 e;

    public sf2(hf2 hf2Var, boolean z) {
        this.a = hf2Var;
        this.d = hf2Var.S;
        this.c = z;
    }

    public final tf2 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((tf2) arrayList.get(i)).b.equals(str)) {
                return (tf2) arrayList.get(i);
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.S).getPackageName() + " }";
    }
}
