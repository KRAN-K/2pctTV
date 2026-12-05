package defpackage;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class se implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ se(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Object item;
        switch (this.R) {
            case 0:
                ue ueVar = (ue) this.S;
                xe xeVar = ueVar.x0;
                xeVar.setSelection(i);
                if (xeVar.getOnItemClickListener() != null) {
                    xeVar.performItemClick(view, i, ueVar.u0.getItemId(i));
                }
                ueVar.dismiss();
                break;
            default:
                e92 e92Var = (e92) this.S;
                n42 n42Var = e92Var.V;
                if (i < 0) {
                    item = !n42Var.q0.isShowing() ? null : n42Var.T.getSelectedItem();
                } else {
                    item = e92Var.getAdapter().getItem(i);
                }
                e92.a(e92Var, item);
                AdapterView.OnItemClickListener onItemClickListener = e92Var.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        view = !n42Var.q0.isShowing() ? null : n42Var.T.getSelectedView();
                        i = !n42Var.q0.isShowing() ? -1 : n42Var.T.getSelectedItemPosition();
                        j = !n42Var.q0.isShowing() ? Long.MIN_VALUE : n42Var.T.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(n42Var.T, view, i, j);
                }
                n42Var.dismiss();
                break;
        }
    }
}
