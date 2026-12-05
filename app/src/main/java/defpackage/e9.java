package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class e9 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ AlertController$RecycleListView R;
    public final /* synthetic */ i9 S;
    public final /* synthetic */ f9 T;

    public e9(f9 f9Var, AlertController$RecycleListView alertController$RecycleListView, i9 i9Var) {
        this.T = f9Var;
        this.R = alertController$RecycleListView;
        this.S = i9Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        f9 f9Var = this.T;
        boolean[] zArr = f9Var.u;
        AlertController$RecycleListView alertController$RecycleListView = this.R;
        if (zArr != null) {
            zArr[i] = alertController$RecycleListView.isItemChecked(i);
        }
        f9Var.y.onClick(this.S.b, i, alertController$RecycleListView.isItemChecked(i));
    }
}
