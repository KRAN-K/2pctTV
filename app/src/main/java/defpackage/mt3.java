package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mt3 {
    public final lt3 a;

    public mt3(ArrayList arrayList, ds3 ds3Var, b20 b20Var) {
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new kt3(arrayList, ds3Var, b20Var);
        } else {
            this.a = new jt3(arrayList, ds3Var, b20Var);
        }
    }

    public static ArrayList a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OutputConfiguration) ((tv2) it.next()).a.c());
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mt3)) {
            return false;
        }
        return this.a.equals(((mt3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
