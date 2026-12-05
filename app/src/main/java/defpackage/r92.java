package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r92 extends LinearLayoutManager {
    public final /* synthetic */ int E;
    public final /* synthetic */ u92 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r92(u92 u92Var, int i, int i2) {
        super(i);
        this.F = u92Var;
        this.E = i2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final void P0(RecyclerView recyclerView, int i) {
        z40 z40Var = new z40(recyclerView.getContext());
        z40Var.a = i;
        Q0(z40Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void S0(mh3 mh3Var, int[] iArr) {
        int i = this.E;
        u92 u92Var = this.F;
        if (i == 0) {
            iArr[0] = u92Var.S0.getWidth();
            iArr[1] = u92Var.S0.getWidth();
        } else {
            iArr[0] = u92Var.S0.getHeight();
            iArr[1] = u92Var.S0.getHeight();
        }
    }
}
