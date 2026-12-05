package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rn3 extends c {
    public final List a;
    public final sw b;
    public final hh3 c;
    public tz3 d;
    public final rr3 e;

    public rn3(ArrayList arrayList, sw swVar) {
        xv1.f(arrayList, "rows");
        this.a = arrayList;
        this.b = swVar;
        setHasStableIds(true);
        this.c = new hh3();
        int i = sr3.a;
        this.e = new rr3(3);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(tn3 tn3Var, pn3 pn3Var) {
        String str = pn3Var.b;
        tn3Var.c.setVisibility(8);
        RecyclerView recyclerView = tn3Var.d;
        recyclerView.setVisibility(0);
        Context context = recyclerView.getContext();
        xv1.e(context, "getContext(...)");
        if (c96.c(context) && recyclerView.getTag(R.id.tv_overscan_applied) == null) {
            recyclerView.setTag(R.id.tv_overscan_applied, Boolean.TRUE);
            int i = (int) (14 * recyclerView.getContext().getResources().getDisplayMetrics().density);
            recyclerView.setClipToPadding(false);
            recyclerView.setPadding(recyclerView.getPaddingLeft() + i, 0, recyclerView.getPaddingRight() + i, i);
            recyclerView.setChildDrawingOrderCallback(new li2(recyclerView, 12));
        }
        boolean z = xv1.a(str, "continue") || xv1.a(str, "mylist");
        sn3 sn3Var = pn3Var.k;
        if (sn3Var == null) {
            sn3Var = new sn3(pn3Var.g, this.b, z);
            pn3Var.k = sn3Var;
        }
        if (recyclerView.getAdapter() != sn3Var) {
            recyclerView.setAdapter(sn3Var);
        }
    }

    public final dx1 b(pn3 pn3Var) {
        tz3 tz3Var;
        if (pn3Var.h || ((tz3Var = pn3Var.i) != null && tz3Var.a())) {
            return pn3Var.i;
        }
        pn3Var.h = true;
        yr0 yr0Var = jw0.a;
        tz3 tz3VarC = l46.c(e86.a(r72.a), null, new qn3(pn3Var, this, null), 3);
        pn3Var.i = tz3VarC;
        return tz3VarC;
    }

    @Override // androidx.recyclerview.widget.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(tn3 tn3Var, int i) {
        xv1.f(tn3Var, "h");
        TextView textView = tn3Var.a;
        FrameLayout frameLayout = tn3Var.c;
        pn3 pn3Var = (pn3) this.a.get(i);
        TextView textView2 = tn3Var.b;
        String str = pn3Var.a;
        ArrayList arrayList = pn3Var.g;
        textView2.setText(str);
        RecyclerView recyclerView = tn3Var.d;
        recyclerView.setVisibility(0);
        v5 v5Var = !c24.J(pn3Var.b) ? new v5(tn3Var, pn3Var, 16) : null;
        if (textView != null) {
            textView.setVisibility(v5Var != null ? 0 : 8);
        }
        if (textView != null) {
            textView.setOnClickListener(v5Var);
        }
        if (textView != null) {
            w56.a(textView);
        }
        textView2.setOnClickListener(v5Var);
        w56.a(textView2);
        Context context = textView2.getContext();
        xv1.c(context);
        if (c96.c(context)) {
            float f = context.getResources().getDisplayMetrics().density;
            Object parent = textView2.getParent();
            View view = parent instanceof View ? (View) parent : null;
            if (view != null) {
                view.setPadding((int) (35.0f * f), (int) (8 * f), (int) (32 * f), (int) (6 * f));
            }
            textView2.setTextSize(21.0f);
            textView2.setFocusable(false);
            textView2.setFocusableInTouchMode(false);
            if (textView != null) {
                textView.setTextSize(15.0f);
                int i2 = (int) (22 * f);
                textView.setPadding(i2, 0, i2, 0);
                MaterialButton materialButton = textView instanceof MaterialButton ? (MaterialButton) textView : null;
                if (materialButton != null) {
                    int i3 = (int) (48 * f);
                    if (materialButton.getLayoutParams().height != i3) {
                        ViewGroup.LayoutParams layoutParams = materialButton.getLayoutParams();
                        layoutParams.height = i3;
                        materialButton.setLayoutParams(layoutParams);
                    }
                    materialButton.setCornerRadius((int) (24 * f));
                    materialButton.setIconSize(i2);
                    materialButton.setIconPadding((int) (6 * f));
                }
                xn4.b(textView, 24.0f, true, 8);
            }
        }
        if (!pn3Var.h && !arrayList.isEmpty() && ((TmdbMovie) arrayList.get(0)).getId() == -1) {
            a(tn3Var, pn3Var);
            b(pn3Var);
            return;
        }
        if (pn3Var.l != null) {
            frameLayout.setVisibility(8);
            recyclerView.setVisibility(0);
            Context context2 = recyclerView.getContext();
            if (recyclerView.getTag(R.id.tv_tile_padding_applied) == null) {
                recyclerView.setTag(R.id.tv_tile_padding_applied, Boolean.TRUE);
                float f2 = context2.getResources().getDisplayMetrics().density;
                recyclerView.setClipToPadding(false);
                int i4 = (int) (32.0f * f2);
                recyclerView.setPadding(i4, 0, i4, (int) (8 * f2));
                recyclerView.setChildDrawingOrderCallback(new li2(tn3Var, 11));
            }
            c adapter = recyclerView.getAdapter();
            gw gwVar = pn3Var.l;
            if (adapter != gwVar) {
                recyclerView.setAdapter(gwVar);
                return;
            }
            return;
        }
        if (pn3Var.j == null) {
            if (arrayList.isEmpty()) {
                recyclerView.setVisibility(8);
                return;
            } else {
                a(tn3Var, pn3Var);
                return;
            }
        }
        recyclerView.setVisibility(8);
        frameLayout.setVisibility(0);
        HorizontalScrollView horizontalScrollView = pn3Var.j;
        xv1.c(horizontalScrollView);
        if (horizontalScrollView.getParent() != frameLayout) {
            ViewParent parent2 = horizontalScrollView.getParent();
            ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup != null) {
                viewGroup.removeView(horizontalScrollView);
            }
            frameLayout.removeAllViews();
            frameLayout.addView(horizontalScrollView);
        }
        Context context3 = tn3Var.itemView.getContext();
        xv1.e(context3, "getContext(...)");
        if (c96.c(context3)) {
            horizontalScrollView.setFocusable(false);
            horizontalScrollView.setFocusableInTouchMode(false);
            horizontalScrollView.setDescendantFocusability(262144);
            frameLayout.setFocusable(false);
            frameLayout.setDescendantFocusability(262144);
        }
    }

    public final tn3 d(ViewGroup viewGroup) {
        xv1.f(viewGroup, "p");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_row, viewGroup, false);
        xv1.e(viewInflate, "inflate(...)");
        return new tn3(viewInflate, this.c);
    }

    public final void e(w22 w22Var) {
        tz3 tz3Var = this.d;
        qj0 qj0Var = null;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        this.d = l46.c(w22Var, null, new j3(this, qj0Var, 24), 3);
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final long getItemId(int i) {
        return ((pn3) this.a.get(i)).a.hashCode();
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemViewType(int i) {
        return ((pn3) this.a.get(i)).l != null ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.c
    public final /* bridge */ /* synthetic */ g onCreateViewHolder(ViewGroup viewGroup, int i) {
        return d(viewGroup);
    }
}
