package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ab3 implements d32 {
    public static final ab3 Z = new ab3();
    public int R;
    public int S;
    public Handler V;
    public boolean T = true;
    public boolean U = true;
    public final f32 W = new f32(this);
    public final j73 X = new j73(this, 2);
    public final b11 Y = new b11(this, 21);

    public final void a() {
        int i = this.S + 1;
        this.S = i;
        if (i == 1) {
            if (this.T) {
                this.W.d(q22.ON_RESUME);
                this.T = false;
            } else {
                Handler handler = this.V;
                xv1.c(handler);
                handler.removeCallbacks(this.X);
            }
        }
    }

    @Override // defpackage.d32
    public final f32 e() {
        return this.W;
    }
}
