package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.chip.ChipGroup;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w80 {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Serializable d;
    public Object e;

    public w80() {
        this.c = new HashMap();
        this.d = new HashSet();
    }

    public boolean a(z92 z92Var) {
        int id = z92Var.getId();
        HashSet hashSet = (HashSet) this.d;
        if (hashSet.contains(Integer.valueOf(id))) {
            return false;
        }
        z92 z92Var2 = (z92) ((HashMap) this.c).get(Integer.valueOf(c()));
        if (z92Var2 != null) {
            e(z92Var2, false);
        }
        boolean zAdd = hashSet.add(Integer.valueOf(id));
        if (!z92Var.isChecked()) {
            z92Var.setChecked(true);
        }
        return zAdd;
    }

    public ArrayList b(ViewGroup viewGroup) {
        HashSet hashSet = new HashSet((HashSet) this.d);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof z92) && hashSet.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    public int c() {
        HashSet hashSet = (HashSet) this.d;
        if (!this.a || hashSet.isEmpty()) {
            return -1;
        }
        return ((Integer) hashSet.iterator().next()).intValue();
    }

    public void d() {
        hn3 hn3Var = (hn3) this.e;
        if (hn3Var != null) {
            new HashSet((HashSet) this.d);
            ChipGroup chipGroup = (ChipGroup) hn3Var.S;
            k90 k90Var = chipGroup.a0;
            if (k90Var != null) {
                chipGroup.b0.b(chipGroup);
                ChipGroup chipGroup2 = (ChipGroup) ((m35) k90Var).S;
                if (chipGroup2.b0.a) {
                    chipGroup2.getCheckedChipId();
                    throw null;
                }
            }
        }
    }

    public boolean e(z92 z92Var, boolean z) {
        int id = z92Var.getId();
        HashSet hashSet = (HashSet) this.d;
        if (!hashSet.contains(Integer.valueOf(id))) {
            return false;
        }
        if (z && hashSet.size() == 1 && hashSet.contains(Integer.valueOf(id))) {
            z92Var.setChecked(true);
            return false;
        }
        boolean zRemove = hashSet.remove(Integer.valueOf(id));
        if (z92Var.isChecked()) {
            z92Var.setChecked(false);
        }
        return zRemove;
    }

    public w80(Context context, String str, ne1 ne1Var, boolean z, boolean z2) {
        xv1.f(ne1Var, "callback");
        this.c = context;
        this.d = str;
        this.e = ne1Var;
        this.a = z;
        this.b = z2;
    }
}
