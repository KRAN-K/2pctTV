package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class js implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ ls S;

    public /* synthetic */ js(ls lsVar, int i) {
        this.R = i;
        this.S = lsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ls lsVar = this.S;
                if (lsVar.U > 0) {
                    SystemClock.uptimeMillis();
                }
                lsVar.setVisibility(0);
                break;
            default:
                ls lsVar2 = this.S;
                ((xx0) lsVar2.getCurrentDrawable()).c(false, false, true);
                if ((lsVar2.getProgressDrawable() == null || !lsVar2.getProgressDrawable().isVisible()) && (lsVar2.getIndeterminateDrawable() == null || !lsVar2.getIndeterminateDrawable().isVisible())) {
                    lsVar2.setVisibility(4);
                }
                lsVar2.getClass();
                break;
        }
    }
}
