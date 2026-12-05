package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class l90 implements ViewGroup.OnHierarchyChangeListener {
    public ViewGroup.OnHierarchyChangeListener R;
    public final /* synthetic */ ChipGroup S;

    public l90(ChipGroup chipGroup) {
        this.S = chipGroup;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        ChipGroup chipGroup = this.S;
        if (view == chipGroup && (view2 instanceof Chip)) {
            if (view2.getId() == -1) {
                WeakHashMap weakHashMap = zz4.a;
                view2.setId(View.generateViewId());
            }
            w80 w80Var = chipGroup.b0;
            Chip chip = (Chip) view2;
            ((HashMap) w80Var.c).put(Integer.valueOf(chip.getId()), chip);
            if (chip.isChecked()) {
                w80Var.a(chip);
            }
            chip.setInternalOnCheckedChangeListener(new qk5(w80Var, 13));
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.R;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewAdded(view, view2);
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        ChipGroup chipGroup = this.S;
        if (view == chipGroup && (view2 instanceof Chip)) {
            w80 w80Var = chipGroup.b0;
            Chip chip = (Chip) view2;
            w80Var.getClass();
            chip.setInternalOnCheckedChangeListener(null);
            ((HashMap) w80Var.c).remove(Integer.valueOf(chip.getId()));
            ((HashSet) w80Var.d).remove(Integer.valueOf(chip.getId()));
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.R;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewRemoved(view, view2);
        }
    }
}
