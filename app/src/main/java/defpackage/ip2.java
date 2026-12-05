package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import com.google.android.material.internal.NavigationMenuItemView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ip2 extends c {
    public final ArrayList a = new ArrayList();
    public dk2 b;
    public boolean c;
    public final /* synthetic */ qp2 d;

    public ip2(qp2 qp2Var) {
        this.d = qp2Var;
        a();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a() {
        boolean z;
        if (this.c) {
            return;
        }
        this.c = true;
        ArrayList arrayList = this.a;
        arrayList.clear();
        arrayList.add(new jp2());
        qp2 qp2Var = this.d;
        int size = qp2Var.T.l().size();
        boolean z2 = false;
        int i = -1;
        int i2 = 0;
        boolean z3 = false;
        int size2 = 0;
        while (i2 < size) {
            dk2 dk2Var = (dk2) qp2Var.T.l().get(i2);
            if (dk2Var.isChecked()) {
                b(dk2Var);
            }
            if (dk2Var.isCheckable()) {
                dk2Var.f(z2);
            }
            if (dk2Var.hasSubMenu()) {
                t24 t24Var = dk2Var.f0;
                if (t24Var.hasVisibleItems()) {
                    if (i2 != 0) {
                        arrayList.add(new lp2(qp2Var.r0, z2 ? 1 : 0));
                    }
                    arrayList.add(new mp2(dk2Var));
                    int size3 = t24Var.W.size();
                    int i3 = z2 ? 1 : 0;
                    int i4 = i3;
                    while (i3 < size3) {
                        dk2 dk2Var2 = (dk2) t24Var.getItem(i3);
                        if (dk2Var2.isVisible()) {
                            if (i4 == 0 && dk2Var2.getIcon() != null) {
                                i4 = 1;
                            }
                            if (dk2Var2.isCheckable()) {
                                dk2Var2.f(z2);
                            }
                            if (dk2Var.isChecked()) {
                                b(dk2Var);
                            }
                            arrayList.add(new mp2(dk2Var2));
                        }
                        i3++;
                        z2 = false;
                    }
                    if (i4 != 0) {
                        int size4 = arrayList.size();
                        for (int size5 = arrayList.size(); size5 < size4; size5++) {
                            ((mp2) arrayList.get(size5)).b = true;
                        }
                    }
                }
                z = true;
            } else {
                int i5 = dk2Var.S;
                if (i5 != i) {
                    size2 = arrayList.size();
                    z3 = dk2Var.getIcon() != null;
                    if (i2 != 0) {
                        size2++;
                        int i6 = qp2Var.r0;
                        arrayList.add(new lp2(i6, i6));
                    }
                } else {
                    if (!z3 && dk2Var.getIcon() != null) {
                        int size6 = arrayList.size();
                        for (int i7 = size2; i7 < size6; i7++) {
                            ((mp2) arrayList.get(i7)).b = true;
                        }
                        z = true;
                        z3 = true;
                    }
                    mp2 mp2Var = new mp2(dk2Var);
                    mp2Var.b = z3;
                    arrayList.add(mp2Var);
                    i = i5;
                }
                z = true;
                mp2 mp2Var2 = new mp2(dk2Var);
                mp2Var2.b = z3;
                arrayList.add(mp2Var2);
                i = i5;
            }
            i2++;
            z2 = false;
        }
        this.c = z2 ? 1 : 0;
    }

    public final void b(dk2 dk2Var) {
        if (this.b == dk2Var || !dk2Var.isCheckable()) {
            return;
        }
        dk2 dk2Var2 = this.b;
        if (dk2Var2 != null) {
            dk2Var2.setChecked(false);
        }
        this.b = dk2Var;
        dk2Var.setChecked(true);
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemViewType(int i) {
        kp2 kp2Var = (kp2) this.a.get(i);
        if (kp2Var instanceof lp2) {
            return 2;
        }
        if (kp2Var instanceof jp2) {
            return 3;
        }
        if (kp2Var instanceof mp2) {
            return ((mp2) kp2Var).a.hasSubMenu() ? 1 : 0;
        }
        throw new RuntimeException("Unknown item type.");
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        pp2 pp2Var = (pp2) gVar;
        int itemViewType = getItemViewType(i);
        ArrayList arrayList = this.a;
        qp2 qp2Var = this.d;
        if (itemViewType != 0) {
            if (itemViewType != 1) {
                if (itemViewType != 2) {
                    return;
                }
                lp2 lp2Var = (lp2) arrayList.get(i);
                pp2Var.itemView.setPadding(qp2Var.j0, lp2Var.a, qp2Var.k0, lp2Var.b);
                return;
            }
            TextView textView = (TextView) pp2Var.itemView;
            textView.setText(((mp2) arrayList.get(i)).a.V);
            textView.setTextAppearance(qp2Var.X);
            textView.setPadding(qp2Var.l0, textView.getPaddingTop(), qp2Var.m0, textView.getPaddingBottom());
            ColorStateList colorStateList = qp2Var.Y;
            if (colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
            zz4.m(textView, new hp2(this, i, true));
            return;
        }
        NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) pp2Var.itemView;
        navigationMenuItemView.setIconTintList(qp2Var.c0);
        navigationMenuItemView.setTextAppearance(qp2Var.Z);
        ColorStateList colorStateList2 = qp2Var.b0;
        if (colorStateList2 != null) {
            navigationMenuItemView.setTextColor(colorStateList2);
        }
        Drawable drawable = qp2Var.d0;
        Drawable drawableNewDrawable = drawable != null ? drawable.getConstantState().newDrawable() : null;
        WeakHashMap weakHashMap = zz4.a;
        navigationMenuItemView.setBackground(drawableNewDrawable);
        RippleDrawable rippleDrawable = qp2Var.e0;
        if (rippleDrawable != null) {
            navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
        }
        mp2 mp2Var = (mp2) arrayList.get(i);
        navigationMenuItemView.setNeedsEmptyIcon(mp2Var.b);
        int i2 = qp2Var.f0;
        int i3 = qp2Var.g0;
        navigationMenuItemView.setPadding(i2, i3, i2, i3);
        navigationMenuItemView.setIconPadding(qp2Var.h0);
        if (qp2Var.n0) {
            navigationMenuItemView.setIconSize(qp2Var.i0);
        }
        navigationMenuItemView.setMaxLines(qp2Var.p0);
        dk2 dk2Var = mp2Var.a;
        navigationMenuItemView.s0 = qp2Var.a0;
        navigationMenuItemView.c(dk2Var);
        zz4.m(navigationMenuItemView, new hp2(this, i, false));
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        qp2 qp2Var = this.d;
        if (i == 0) {
            LayoutInflater layoutInflater = qp2Var.W;
            w3 w3Var = qp2Var.t0;
            op2 op2Var = new op2(layoutInflater.inflate(R.layout.design_navigation_item, viewGroup, false));
            op2Var.itemView.setOnClickListener(w3Var);
            return op2Var;
        }
        if (i == 1) {
            return new gp2(qp2Var.W.inflate(R.layout.design_navigation_item_subheader, viewGroup, false));
        }
        if (i == 2) {
            return new gp2(qp2Var.W.inflate(R.layout.design_navigation_item_separator, viewGroup, false));
        }
        if (i != 3) {
            return null;
        }
        return new gp2(qp2Var.S);
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewRecycled(g gVar) {
        pp2 pp2Var = (pp2) gVar;
        if (pp2Var instanceof op2) {
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) pp2Var.itemView;
            FrameLayout frameLayout = navigationMenuItemView.u0;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            navigationMenuItemView.t0.setCompoundDrawables(null, null, null, null);
        }
    }
}
