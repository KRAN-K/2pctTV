package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class f42 implements qk2, AdapterView.OnItemClickListener {
    public Context R;
    public LayoutInflater S;
    public zj2 T;
    public ExpandedMenuView U;
    public pk2 V;
    public e42 W;

    public f42(Context context) {
        this.R = context;
        this.S = LayoutInflater.from(context);
    }

    @Override // defpackage.qk2
    public final boolean b(t24 t24Var) {
        boolean zHasVisibleItems = t24Var.hasVisibleItems();
        Context context = t24Var.R;
        if (!zHasVisibleItems) {
            return false;
        }
        ak2 ak2Var = new ak2();
        ak2Var.R = t24Var;
        j9 j9Var = new j9(context);
        f42 f42Var = new f42(j9Var.getContext());
        ak2Var.T = f42Var;
        f42Var.V = ak2Var;
        t24Var.b(f42Var, context);
        f42 f42Var2 = ak2Var.T;
        if (f42Var2.W == null) {
            f42Var2.W = new e42(f42Var2);
        }
        e42 e42Var = f42Var2.W;
        f9 f9Var = j9Var.a;
        f9Var.r = e42Var;
        f9Var.s = ak2Var;
        View view = t24Var.f0;
        if (view != null) {
            f9Var.e = view;
        } else {
            f9Var.c = t24Var.e0;
            j9Var.setTitle(t24Var.d0);
        }
        f9Var.p = ak2Var;
        k9 k9VarCreate = j9Var.create();
        ak2Var.S = k9VarCreate;
        k9VarCreate.setOnDismissListener(ak2Var);
        WindowManager.LayoutParams attributes = ak2Var.S.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        ak2Var.S.show();
        pk2 pk2Var = this.V;
        if (pk2Var == null) {
            return true;
        }
        pk2Var.F(t24Var);
        return true;
    }

    @Override // defpackage.qk2
    public final boolean c() {
        return false;
    }

    @Override // defpackage.qk2
    public final void d(zj2 zj2Var, boolean z) {
        pk2 pk2Var = this.V;
        if (pk2Var != null) {
            pk2Var.d(zj2Var, z);
        }
    }

    @Override // defpackage.qk2
    public final boolean e(dk2 dk2Var) {
        return false;
    }

    @Override // defpackage.qk2
    public final void g(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.U.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // defpackage.qk2
    public final int getId() {
        return 0;
    }

    @Override // defpackage.qk2
    public final void h(pk2 pk2Var) {
        throw null;
    }

    @Override // defpackage.qk2
    public final boolean i(dk2 dk2Var) {
        return false;
    }

    @Override // defpackage.qk2
    public final void j() {
        e42 e42Var = this.W;
        if (e42Var != null) {
            e42Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.qk2
    public final void l(Context context, zj2 zj2Var) {
        if (this.R != null) {
            this.R = context;
            if (this.S == null) {
                this.S = LayoutInflater.from(context);
            }
        }
        this.T = zj2Var;
        e42 e42Var = this.W;
        if (e42Var != null) {
            e42Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.qk2
    public final Parcelable m() {
        if (this.U == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.U;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.T.q(this.W.getItem(i), this, 0);
    }
}
