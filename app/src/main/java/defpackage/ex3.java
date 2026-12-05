package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ex3 extends fh3 {
    public boolean a = false;
    public final /* synthetic */ nw2 b;

    public ex3(nw2 nw2Var) {
        this.b = nw2Var;
    }

    @Override // defpackage.fh3
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0 && this.a) {
            this.a = false;
            this.b.h();
        }
    }

    @Override // defpackage.fh3
    public final void b(int i, RecyclerView recyclerView, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.a = true;
    }
}
