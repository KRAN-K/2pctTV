package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ty2 extends u02 implements bf1 {
    public final /* synthetic */ th3 R;
    public final /* synthetic */ StringBuilder S;
    public final /* synthetic */ TextView T;
    public final /* synthetic */ View U;
    public final /* synthetic */ LinearLayout V;
    public final /* synthetic */ df1 W;
    public final /* synthetic */ th3 X;
    public final /* synthetic */ Dialog Y;
    public final /* synthetic */ u02 Z;
    public final /* synthetic */ CharSequence a0;
    public final /* synthetic */ Activity b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ty2(th3 th3Var, StringBuilder sb, TextView textView, View view, LinearLayout linearLayout, df1 df1Var, th3 th3Var2, Dialog dialog, df1 df1Var2, CharSequence charSequence, Activity activity) {
        super(0);
        this.R = th3Var;
        this.S = sb;
        this.T = textView;
        this.U = view;
        this.V = linearLayout;
        this.W = df1Var;
        this.X = th3Var2;
        this.Y = dialog;
        this.Z = (u02) df1Var2;
        this.a0 = charSequence;
        this.b0 = activity;
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [df1, u02] */
    @Override // defpackage.bf1
    public final Object invoke() {
        oi1.B(this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, '0');
        return pu4.a;
    }
}
