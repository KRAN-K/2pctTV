package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d9 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ i9 R;
    public final /* synthetic */ f9 S;

    public d9(f9 f9Var, i9 i9Var) {
        this.S = f9Var;
        this.R = i9Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        f9 f9Var = this.S;
        DialogInterface.OnClickListener onClickListener = f9Var.s;
        i9 i9Var = this.R;
        onClickListener.onClick(i9Var.b, i);
        if (f9Var.w) {
            return;
        }
        i9Var.b.dismiss();
    }
}
