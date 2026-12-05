package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wj2 extends BaseAdapter {
    public final zj2 R;
    public int S = -1;
    public boolean T;
    public final boolean U;
    public final LayoutInflater V;
    public final int W;

    public wj2(zj2 zj2Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.U = z;
        this.V = layoutInflater;
        this.R = zj2Var;
        this.W = i;
        a();
    }

    public final void a() {
        zj2 zj2Var = this.R;
        dk2 dk2Var = zj2Var.m0;
        if (dk2Var != null) {
            zj2Var.i();
            ArrayList arrayList = zj2Var.a0;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((dk2) arrayList.get(i)) == dk2Var) {
                    this.S = i;
                    return;
                }
            }
        }
        this.S = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final dk2 getItem(int i) {
        ArrayList arrayListL;
        boolean z = this.U;
        zj2 zj2Var = this.R;
        if (z) {
            zj2Var.i();
            arrayListL = zj2Var.a0;
        } else {
            arrayListL = zj2Var.l();
        }
        int i2 = this.S;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (dk2) arrayListL.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        boolean z = this.U;
        zj2 zj2Var = this.R;
        if (z) {
            zj2Var.i();
            arrayListL = zj2Var.a0;
        } else {
            arrayListL = zj2Var.l();
        }
        return this.S < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.V.inflate(this.W, viewGroup, false);
        }
        int i2 = getItem(i).S;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).S : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.R.m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        rk2 rk2Var = (rk2) view;
        if (this.T) {
            listMenuItemView.setForceShowIcon(true);
        }
        rk2Var.c(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
