package defpackage;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.c;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u92<S> extends my2 {
    public int M0;
    public kz N0;
    public om2 O0;
    public int P0;
    public t65 Q0;
    public RecyclerView R0;
    public RecyclerView S0;
    public View T0;
    public View U0;
    public View V0;
    public View W0;

    public final void J(om2 om2Var) {
        c cVar = (c) this.S0.getAdapter();
        int iG = cVar.a.R.g(om2Var);
        int iG2 = iG - cVar.a.R.g(this.O0);
        boolean z = Math.abs(iG2) > 3;
        boolean z2 = iG2 > 0;
        this.O0 = om2Var;
        if (z && z2) {
            this.S0.i0(iG - 3);
            this.S0.post(new ps(this, iG, 4));
        } else if (!z) {
            this.S0.post(new ps(this, iG, 4));
        } else {
            this.S0.i0(iG + 3);
            this.S0.post(new ps(this, iG, 4));
        }
    }

    public final void K(int i) {
        this.P0 = i;
        if (i == 2) {
            this.R0.getLayoutManager().F0(this.O0.T - ((q75) this.R0.getAdapter()).a.N0.R.T);
            this.V0.setVisibility(0);
            this.W0.setVisibility(8);
            this.T0.setVisibility(8);
            this.U0.setVisibility(8);
            return;
        }
        if (i == 1) {
            this.V0.setVisibility(8);
            this.W0.setVisibility(0);
            this.T0.setVisibility(0);
            this.U0.setVisibility(0);
            J(this.O0);
        }
    }

    @Override // defpackage.ed1
    public final void s(Bundle bundle) {
        super.s(bundle);
        if (bundle == null) {
            bundle = this.W;
        }
        this.M0 = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("GRID_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.N0 = (kz) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.O0 = (om2) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // defpackage.ed1
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        int i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(h(), this.M0);
        this.Q0 = new t65(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        om2 om2Var = this.N0.R;
        if (aa2.M(contextThemeWrapper, R.attr.windowFullscreen)) {
            i = org.clipbox.player.R.layout.mtrl_calendar_vertical;
            i2 = 1;
        } else {
            i = org.clipbox.player.R.layout.mtrl_calendar_horizontal;
            i2 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i, viewGroup, false);
        Resources resources = F().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(org.clipbox.player.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(org.clipbox.player.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(org.clipbox.player.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(org.clipbox.player.R.dimen.mtrl_calendar_days_of_week_height);
        int i3 = pm2.U;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(org.clipbox.player.R.dimen.mtrl_calendar_month_vertical_padding) * (i3 - 1)) + (resources.getDimensionPixelSize(org.clipbox.player.R.dimen.mtrl_calendar_day_height) * i3) + resources.getDimensionPixelOffset(org.clipbox.player.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(org.clipbox.player.R.id.mtrl_calendar_days_of_week);
        zz4.m(gridView, new ay0(1));
        int i4 = this.N0.V;
        gridView.setAdapter((ListAdapter) (i4 > 0 ? new qn0(i4) : new qn0()));
        gridView.setNumColumns(om2Var.U);
        gridView.setEnabled(false);
        this.S0 = (RecyclerView) viewInflate.findViewById(org.clipbox.player.R.id.mtrl_calendar_months);
        this.S0.setLayoutManager(new r92(this, i2, i2));
        this.S0.setTag("MONTHS_VIEW_GROUP_TAG");
        c cVar = new c(contextThemeWrapper, this.N0, new ze1(this, 6));
        this.S0.setAdapter(cVar);
        int integer = contextThemeWrapper.getResources().getInteger(org.clipbox.player.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(org.clipbox.player.R.id.mtrl_calendar_year_selector_frame);
        this.R0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.R0.setLayoutManager(new GridLayoutManager(integer, 0));
            this.R0.setAdapter(new q75(this));
            RecyclerView recyclerView2 = this.R0;
            s92 s92Var = new s92();
            ew4.c(null);
            ew4.c(null);
            recyclerView2.i(s92Var);
        }
        if (viewInflate.findViewById(org.clipbox.player.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(org.clipbox.player.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            zz4.m(materialButton, new zs(this, 3));
            View viewFindViewById = viewInflate.findViewById(org.clipbox.player.R.id.month_navigation_previous);
            this.T0 = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(org.clipbox.player.R.id.month_navigation_next);
            this.U0 = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.V0 = viewInflate.findViewById(org.clipbox.player.R.id.mtrl_calendar_year_selector_frame);
            this.W0 = viewInflate.findViewById(org.clipbox.player.R.id.mtrl_calendar_day_selector_frame);
            K(1);
            materialButton.setText(this.O0.f());
            this.S0.j(new t92(this, cVar, materialButton));
            materialButton.setOnClickListener(new w3(this, 3));
            this.U0.setOnClickListener(new q92(this, cVar, 1));
            this.T0.setOnClickListener(new q92(this, cVar, 0));
        }
        if (!aa2.M(contextThemeWrapper, R.attr.windowFullscreen)) {
            new nw2().a(this.S0);
        }
        this.S0.i0(cVar.a.R.g(this.O0));
        zz4.m(this.S0, new ay0(2));
        return viewInflate;
    }

    @Override // defpackage.ed1
    public final void y(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.M0);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.N0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.O0);
    }
}
