package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class un4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ RecyclerView S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    public /* synthetic */ un4(int i, RecyclerView recyclerView, int i2, int i3) {
        this.R = i;
        this.S = recyclerView;
        this.T = i2;
        this.U = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R + 1;
        int i2 = this.T;
        RecyclerView recyclerView = this.S;
        int i3 = this.U;
        if (!xn4.w(i2, recyclerView, i3) && i < 12) {
            recyclerView.postDelayed(new un4(i, recyclerView, i2, i3), 16L);
        }
    }
}
