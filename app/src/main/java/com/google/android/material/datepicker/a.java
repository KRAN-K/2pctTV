package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import defpackage.pm2;
import defpackage.u92;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class a implements AdapterView.OnItemClickListener {
    public final /* synthetic */ MaterialCalendarGridView R;
    public final /* synthetic */ c S;

    public a(c cVar, MaterialCalendarGridView materialCalendarGridView) {
        this.S = cVar;
        this.R = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        MaterialCalendarGridView materialCalendarGridView = this.R;
        pm2 pm2VarA = materialCalendarGridView.a();
        if (i < pm2VarA.a() || i > pm2VarA.c()) {
            return;
        }
        if (materialCalendarGridView.a().getItem(i).longValue() >= ((u92) this.S.b.S).N0.T.R) {
            throw null;
        }
    }
}
