package defpackage;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ha6 {
    public static void a(ViewGroup viewGroup, View view) {
        ViewGroup viewGroup2 = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup2 != null && viewGroup2.getDescendantFocusability() == 393216) {
            viewGroup2.setDescendantFocusability(262144);
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != view && (childAt instanceof ViewGroup)) {
                ((ViewGroup) childAt).setDescendantFocusability(393216);
            }
        }
    }

    public static void d(vp4 vp4Var) {
        Object objPrevious;
        if (vp4Var == null) {
            return;
        }
        ViewGroup viewGroup = vp4Var.a;
        ArrayList arrayListH = h(viewGroup);
        if (arrayListH.remove(vp4Var)) {
            vp4Var.b.setTag(R.id.tv_overlay_token, null);
            ListIterator listIterator = arrayListH.listIterator(arrayListH.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (((vp4) objPrevious).b.getParent() != viewGroup);
            vp4 vp4Var2 = (vp4) objPrevious;
            if (vp4Var2 != null) {
                a(viewGroup, vp4Var2.b);
                return;
            }
            arrayListH.clear();
            Object tag = viewGroup.getTag(R.id.tv_overlay_originals);
            List<qw2> list = tag instanceof List ? (List) tag : null;
            viewGroup.setTag(R.id.tv_overlay_originals, null);
            if (list != null) {
                for (qw2 qw2Var : list) {
                    ((ViewGroup) qw2Var.R).setDescendantFocusability(((Number) qw2Var.S).intValue());
                }
            }
        }
    }

    public static void e(View view) {
        Object tag = view != null ? view.getTag(R.id.tv_overlay_token) : null;
        vp4 vp4Var = tag instanceof vp4 ? (vp4) tag : null;
        if (vp4Var == null) {
            return;
        }
        d(vp4Var);
    }

    public static ArrayList h(ViewGroup viewGroup) {
        Object tag = viewGroup.getTag(R.id.tv_overlay_stack);
        ArrayList arrayList = tag instanceof ArrayList ? (ArrayList) tag : null;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        viewGroup.setTag(R.id.tv_overlay_stack, arrayList2);
        return arrayList2;
    }

    public static vp4 i(ViewGroup viewGroup, View view) {
        ArrayList arrayListH = h(viewGroup);
        if (arrayListH.isEmpty()) {
            ArrayList arrayList = new ArrayList(viewGroup.getChildCount());
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != view && (childAt instanceof ViewGroup)) {
                    arrayList.add(new qw2(childAt, Integer.valueOf(((ViewGroup) childAt).getDescendantFocusability())));
                }
            }
            viewGroup.setTag(R.id.tv_overlay_originals, arrayList);
        }
        vp4 vp4Var = new vp4(viewGroup, view);
        arrayListH.add(vp4Var);
        view.setTag(R.id.tv_overlay_token, vp4Var);
        view.addOnAttachStateChangeListener(new i6(vp4Var, 8));
        a(viewGroup, view);
        return vp4Var;
    }

    public abstract InputFilter[] b(InputFilter[] inputFilterArr);

    public abstract boolean c();

    public abstract void f(boolean z);

    public abstract void g(boolean z);

    public abstract TransformationMethod j(TransformationMethod transformationMethod);
}
