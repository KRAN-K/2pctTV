package defpackage;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hh3 {
    public final SparseArray a = new SparseArray();
    public int b = 0;
    public final Set c = Collections.newSetFromMap(new IdentityHashMap());

    public final gh3 a(int i) {
        SparseArray sparseArray = this.a;
        gh3 gh3Var = (gh3) sparseArray.get(i);
        if (gh3Var != null) {
            return gh3Var;
        }
        gh3 gh3Var2 = new gh3();
        sparseArray.put(i, gh3Var2);
        return gh3Var2;
    }

    public final void b(g gVar) {
        int itemViewType = gVar.getItemViewType();
        ArrayList arrayList = a(itemViewType).a;
        if (((gh3) this.a.get(itemViewType)).b <= arrayList.size()) {
            d26.a(gVar.itemView);
        } else {
            if (RecyclerView.t1 && arrayList.contains(gVar)) {
                throw new IllegalArgumentException("this scrap item already exists");
            }
            gVar.resetInternal();
            arrayList.add(gVar);
        }
    }

    public final void c(int i, int i2) {
        gh3 gh3VarA = a(i);
        gh3VarA.b = i2;
        ArrayList arrayList = gh3VarA.a;
        while (arrayList.size() > i2) {
            arrayList.remove(arrayList.size() - 1);
        }
    }
}
