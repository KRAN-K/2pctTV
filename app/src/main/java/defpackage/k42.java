package defpackage;

import android.database.DataSetObserver;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k42 extends DataSetObserver {
    public final /* synthetic */ n42 a;

    public k42(n42 n42Var) {
        this.a = n42Var;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        n42 n42Var = this.a;
        if (n42Var.q0.isShowing()) {
            n42Var.f();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.a.dismiss();
    }
}
