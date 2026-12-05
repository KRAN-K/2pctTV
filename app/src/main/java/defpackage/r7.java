package defpackage;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class r7 extends u02 implements bf1 {
    public final /* synthetic */ v7 R;
    public final /* synthetic */ ta0 S;
    public final /* synthetic */ TextView T;
    public final /* synthetic */ ImageView U;
    public final /* synthetic */ yh3 V;
    public final /* synthetic */ FrameLayout W;
    public final /* synthetic */ FrameLayout X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(v7 v7Var, ta0 ta0Var, TextView textView, ImageView imageView, yh3 yh3Var, FrameLayout frameLayout, FrameLayout frameLayout2) {
        super(0);
        this.R = v7Var;
        this.S = ta0Var;
        this.T = textView;
        this.U = imageView;
        this.V = yh3Var;
        this.W = frameLayout;
        this.X = frameLayout2;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        v7.j(this.R, this.S, this.T, this.U, this.V, this.W, this.X);
        return pu4.a;
    }
}
