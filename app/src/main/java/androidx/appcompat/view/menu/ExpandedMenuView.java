package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import defpackage.dk2;
import defpackage.l65;
import defpackage.sk2;
import defpackage.yj2;
import defpackage.zj2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements yj2, sk2, AdapterView.OnItemClickListener {
    public static final int[] S = {R.attr.background, R.attr.divider};
    public zj2 R;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        l65 l65VarE = l65.E(context, attributeSet, S, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) l65VarE.T;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(l65VarE.n(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(l65VarE.n(1));
        }
        l65VarE.G();
    }

    @Override // defpackage.yj2
    public final boolean a(dk2 dk2Var) {
        return this.R.q(dk2Var, null, 0);
    }

    @Override // defpackage.sk2
    public final void b(zj2 zj2Var) {
        this.R = zj2Var;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        a((dk2) getAdapter().getItem(i));
    }
}
