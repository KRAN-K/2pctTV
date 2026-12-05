package org.clipbox.player.util;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.f;
import defpackage.c96;
import defpackage.j93;
import defpackage.mh3;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AutoFitGridLayoutManager extends GridLayoutManager {
    public final int M;
    public final int N;
    public int O;
    public int P;

    public /* synthetic */ AutoFitGridLayoutManager(Context context) {
        this(context, c96.c(context) ? 112 : 120, c96.c(context) ? 4 : 3);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final void n0(f fVar, mh3 mh3Var) {
        int i;
        xv1.f(fVar, "recycler");
        xv1.f(mh3Var, "state");
        int i2 = this.n;
        if (i2 > 0 && (i = this.o) > 0 && (i2 != this.O || i != this.P)) {
            this.O = i2;
            this.P = i;
            F1(Math.max(this.M, ((i2 - K()) - L()) / this.N));
        }
        super.n0(fVar, mh3Var);
    }

    public AutoFitGridLayoutManager(Context context, int i, int i2) {
        super(i2);
        this.M = i2;
        j93 j93Var = j93.a;
        int iR = j93.R(context, i);
        this.N = iR < 1 ? 1 : iR;
        this.O = -1;
        this.P = -1;
    }
}
