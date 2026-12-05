package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wm4 extends u02 implements df1 {
    public final /* synthetic */ long R;
    public final /* synthetic */ ViewGroup S;
    public final /* synthetic */ View T;
    public final /* synthetic */ vm4 U;
    public final /* synthetic */ View V;
    public final /* synthetic */ u02 W;
    public final /* synthetic */ yh3 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public wm4(long j, ViewGroup viewGroup, View view, vm4 vm4Var, View view2, df1 df1Var, yh3 yh3Var) {
        super(1);
        this.R = j;
        this.S = viewGroup;
        this.T = view;
        this.U = vm4Var;
        this.V = view2;
        this.W = (u02) df1Var;
        this.X = yh3Var;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [df1, u02] */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (SystemClock.uptimeMillis() - this.R >= 250) {
            v01.d(this.S, this.T, this.U, this.V);
            this.W.invoke(((List) this.X.R).get(iIntValue));
        }
        return pu4.a;
    }
}
