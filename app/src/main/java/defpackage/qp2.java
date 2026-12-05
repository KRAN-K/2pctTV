package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.internal.NavigationMenuView;
import java.util.ArrayList;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qp2 implements qk2 {
    public NavigationMenuView R;
    public LinearLayout S;
    public zj2 T;
    public int U;
    public ip2 V;
    public LayoutInflater W;
    public ColorStateList Y;
    public ColorStateList b0;
    public ColorStateList c0;
    public Drawable d0;
    public RippleDrawable e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public boolean n0;
    public int p0;
    public int q0;
    public int r0;
    public int X = 0;
    public int Z = 0;
    public boolean a0 = true;
    public boolean o0 = true;
    public int s0 = -1;
    public final w3 t0 = new w3(this, 8);

    @Override // defpackage.qk2
    public final boolean b(t24 t24Var) {
        return false;
    }

    @Override // defpackage.qk2
    public final boolean c() {
        return false;
    }

    @Override // defpackage.qk2
    public final boolean e(dk2 dk2Var) {
        return false;
    }

    @Override // defpackage.qk2
    public final void g(Parcelable parcelable) {
        dk2 dk2Var;
        View actionView;
        fx2 fx2Var;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.R.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                ip2 ip2Var = this.V;
                ArrayList arrayList = ip2Var.a;
                int i = bundle2.getInt("android:menu:checked", 0);
                if (i != 0) {
                    ip2Var.c = true;
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        kp2 kp2Var = (kp2) arrayList.get(i2);
                        if (kp2Var instanceof mp2) {
                            dk2 dk2Var2 = ((mp2) kp2Var).a;
                            if (dk2Var2.R == i) {
                                ip2Var.b(dk2Var2);
                                break;
                            }
                        }
                    }
                    ip2Var.c = false;
                    ip2Var.a();
                }
                SparseArray sparseParcelableArray2 = bundle2.getSparseParcelableArray("android:menu:action_views");
                if (sparseParcelableArray2 != null) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        kp2 kp2Var2 = (kp2) arrayList.get(i3);
                        if ((kp2Var2 instanceof mp2) && (actionView = (dk2Var = ((mp2) kp2Var2).a).getActionView()) != null && (fx2Var = (fx2) sparseParcelableArray2.get(dk2Var.R)) != null) {
                            actionView.restoreHierarchyState(fx2Var);
                        }
                    }
                }
            }
            SparseArray<Parcelable> sparseParcelableArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray3 != null) {
                this.S.restoreHierarchyState(sparseParcelableArray3);
            }
        }
    }

    @Override // defpackage.qk2
    public final int getId() {
        return this.U;
    }

    @Override // defpackage.qk2
    public final boolean i(dk2 dk2Var) {
        return false;
    }

    @Override // defpackage.qk2
    public final void j() {
        ip2 ip2Var = this.V;
        if (ip2Var != null) {
            ip2Var.a();
            ip2Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.qk2
    public final void l(Context context, zj2 zj2Var) {
        this.W = LayoutInflater.from(context);
        this.T = zj2Var;
        this.r0 = context.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    @Override // defpackage.qk2
    public final Parcelable m() {
        Bundle bundle = new Bundle();
        if (this.R != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.R.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        ip2 ip2Var = this.V;
        if (ip2Var != null) {
            ArrayList arrayList = ip2Var.a;
            Bundle bundle2 = new Bundle();
            dk2 dk2Var = ip2Var.b;
            if (dk2Var != null) {
                bundle2.putInt("android:menu:checked", dk2Var.R);
            }
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                kp2 kp2Var = (kp2) arrayList.get(i);
                if (kp2Var instanceof mp2) {
                    dk2 dk2Var2 = ((mp2) kp2Var).a;
                    View actionView = dk2Var2 != null ? dk2Var2.getActionView() : null;
                    if (actionView != null) {
                        fx2 fx2Var = new fx2();
                        actionView.saveHierarchyState(fx2Var);
                        sparseArray2.put(dk2Var2.R, fx2Var);
                    }
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.S != null) {
            SparseArray<Parcelable> sparseArray3 = new SparseArray<>();
            this.S.saveHierarchyState(sparseArray3);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray3);
        }
        return bundle;
    }

    @Override // defpackage.qk2
    public final void d(zj2 zj2Var, boolean z) {
    }
}
