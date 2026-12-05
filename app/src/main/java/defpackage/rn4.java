package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rn4 implements Runnable {
    public final /* synthetic */ int R = 1;
    public final /* synthetic */ int S;
    public final /* synthetic */ RecyclerView T;
    public final /* synthetic */ int U;

    public /* synthetic */ rn4(int i, RecyclerView recyclerView, int i2) {
        this.S = i;
        this.T = recyclerView;
        this.U = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                int i = this.S;
                RecyclerView recyclerView = this.T;
                int i2 = this.U;
                if (!xn4.w(i, recyclerView, i2)) {
                    recyclerView.postDelayed(new un4(0, recyclerView, i, i2), 16L);
                    break;
                }
                break;
            default:
                RecyclerView recyclerView2 = this.T;
                xv1.f(recyclerView2, "$rv");
                xn4.u(this.U, recyclerView2, this.S + 1);
                break;
        }
    }

    public /* synthetic */ rn4(RecyclerView recyclerView, int i, int i2) {
        this.T = recyclerView;
        this.S = i;
        this.U = i2;
    }
}
