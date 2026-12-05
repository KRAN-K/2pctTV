package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import androidx.leanback.widget.VerticalGridView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class um4 implements TextWatcher {
    public final /* synthetic */ List R;
    public final /* synthetic */ yh3 S;
    public final /* synthetic */ VerticalGridView T;
    public final /* synthetic */ int U;
    public final /* synthetic */ List V;
    public final /* synthetic */ List W;
    public final /* synthetic */ long X;
    public final /* synthetic */ ViewGroup Y;
    public final /* synthetic */ View Z;
    public final /* synthetic */ vm4 a0;
    public final /* synthetic */ View b0;
    public final /* synthetic */ u02 c0;

    /* JADX WARN: Multi-variable type inference failed */
    public um4(List list, yh3 yh3Var, VerticalGridView verticalGridView, int i, List list2, List list3, long j, ViewGroup viewGroup, View view, vm4 vm4Var, View view2, df1 df1Var) {
        this.R = list;
        this.S = yh3Var;
        this.T = verticalGridView;
        this.U = i;
        this.V = list2;
        this.W = list3;
        this.X = j;
        this.Y = viewGroup;
        this.Z = view;
        this.a0 = vm4Var;
        this.b0 = view2;
        this.c0 = (u02) df1Var;
    }

    /* JADX WARN: Type inference failed for: r15v0, types: [df1, u02] */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        List listW0;
        String string = editable != null ? editable.toString() : null;
        if (string == null) {
            string = "";
        }
        boolean zJ = c24.J(string);
        List list = this.R;
        if (zJ) {
            listW0 = ic0.w0(jc0.t(list));
        } else {
            mv1 mv1VarT = jc0.t(list);
            ArrayList arrayList = new ArrayList();
            Iterator it = mv1VarT.iterator();
            while (true) {
                lv1 lv1Var = (lv1) it;
                if (!lv1Var.T) {
                    break;
                }
                Object next = lv1Var.next();
                if (c24.w((CharSequence) list.get(((Number) next).intValue()), string, true)) {
                    arrayList.add(next);
                }
            }
            listW0 = arrayList;
        }
        v01.y(this.S, this.T, this.U, this.V, this.W, list, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, listW0);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
