package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.g;
import defpackage.aa2;
import defpackage.dh3;
import defpackage.ew4;
import defpackage.kz;
import defpackage.om2;
import defpackage.pm2;
import defpackage.ze1;
import java.util.Calendar;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c extends androidx.recyclerview.widget.c {
    public final kz a;
    public final ze1 b;
    public final int c;

    public c(ContextThemeWrapper contextThemeWrapper, kz kzVar, ze1 ze1Var) {
        om2 om2Var = kzVar.R;
        om2 om2Var2 = kzVar.S;
        om2 om2Var3 = kzVar.U;
        if (om2Var.R.compareTo(om2Var3.R) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (om2Var3.R.compareTo(om2Var2.R) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.c = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * pm2.U) + (aa2.M(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.a = kzVar;
        this.b = ze1Var;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.a.X;
    }

    @Override // androidx.recyclerview.widget.c
    public final long getItemId(int i) {
        Calendar calendarA = ew4.a(this.a.R.R);
        calendarA.add(2, i);
        calendarA.set(5, 1);
        Calendar calendarA2 = ew4.a(calendarA);
        calendarA2.get(2);
        calendarA2.get(1);
        calendarA2.getMaximum(7);
        calendarA2.getActualMaximum(5);
        calendarA2.getTimeInMillis();
        return calendarA2.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        b bVar = (b) gVar;
        kz kzVar = this.a;
        Calendar calendarA = ew4.a(kzVar.R.R);
        calendarA.add(2, i);
        om2 om2Var = new om2(calendarA);
        bVar.a.setText(om2Var.f());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.b.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !om2Var.equals(materialCalendarGridView.a().R)) {
            new pm2(om2Var, kzVar);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.a().getClass();
        throw null;
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!aa2.M(viewGroup.getContext(), android.R.attr.windowFullscreen)) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new dh3(-1, this.c));
        return new b(linearLayout, true);
    }
}
