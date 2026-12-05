package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class e42 extends BaseAdapter {
    public int R = -1;
    public final /* synthetic */ f42 S;

    public e42(f42 f42Var) {
        this.S = f42Var;
        a();
    }

    public final void a() {
        zj2 zj2Var = this.S.T;
        dk2 dk2Var = zj2Var.m0;
        if (dk2Var != null) {
            zj2Var.i();
            ArrayList arrayList = zj2Var.a0;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((dk2) arrayList.get(i)) == dk2Var) {
                    this.R = i;
                    return;
                }
            }
        }
        this.R = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final dk2 getItem(int i) {
        f42 f42Var = this.S;
        zj2 zj2Var = f42Var.T;
        zj2Var.i();
        ArrayList arrayList = zj2Var.a0;
        f42Var.getClass();
        int i2 = this.R;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (dk2) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        f42 f42Var = this.S;
        zj2 zj2Var = f42Var.T;
        zj2Var.i();
        int size = zj2Var.a0.size();
        f42Var.getClass();
        return this.R < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.S.S.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((rk2) view).c(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
