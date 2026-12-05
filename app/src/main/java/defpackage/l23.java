package defpackage;

import android.view.PixelCopy;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class l23 implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ f40 a;

    public l23(f40 f40Var) {
        this.a = f40Var;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        f40 f40Var = this.a;
        if (f40Var.a()) {
            f40Var.resumeWith(Boolean.valueOf(i == 0));
        }
    }
}
