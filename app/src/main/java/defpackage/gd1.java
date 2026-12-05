package defpackage;

import android.os.Handler;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gd1 extends ac6 implements o05, d32, wo3, zd1 {
    public final zc R;
    public final zc S;
    public final Handler T;
    public final vd1 U;
    public final /* synthetic */ zc V;

    public gd1(zc zcVar) {
        this.V = zcVar;
        Handler handler = new Handler();
        this.U = new vd1();
        this.R = zcVar;
        this.S = zcVar;
        this.T = handler;
    }

    @Override // defpackage.o05
    public final n05 b() {
        return this.V.b();
    }

    @Override // defpackage.wo3
    public final t65 c() {
        return (t65) this.V.U.S;
    }

    @Override // defpackage.d32
    public final f32 e() {
        return this.V.l0;
    }

    @Override // defpackage.ac6
    public final View f(int i) {
        return this.V.findViewById(i);
    }

    @Override // defpackage.ac6
    public final boolean g() {
        Window window = this.V.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // defpackage.zd1
    public final void a() {
    }
}
