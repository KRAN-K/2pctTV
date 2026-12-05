package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cq4 extends u02 implements bf1 {
    public final /* synthetic */ String R;
    public final /* synthetic */ StringBuilder S;
    public final /* synthetic */ TextView T;
    public final /* synthetic */ ViewGroup U;
    public final /* synthetic */ View V;
    public final /* synthetic */ dq4 W;
    public final /* synthetic */ View X;
    public final /* synthetic */ u02 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public cq4(String str, StringBuilder sb, TextView textView, ye0 ye0Var, ViewGroup viewGroup, View view, dq4 dq4Var, View view2, df1 df1Var) {
        super(0);
        this.R = str;
        this.S = sb;
        this.T = textView;
        this.U = viewGroup;
        this.V = view;
        this.W = dq4Var;
        this.X = view2;
        this.Y = (u02) df1Var;
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [df1, u02] */
    @Override // defpackage.bf1
    public final Object invoke() {
        String str = this.R;
        boolean zA = xv1.a(str, "clear");
        TextView textView = this.T;
        StringBuilder sb = this.S;
        if (zA) {
            sb.setLength(0);
            eq4.b(textView, sb);
        } else if (!xv1.a(str, "del")) {
            char cCharAt = str.charAt(0);
            if (sb.length() < 4) {
                sb.append(cCharAt);
                eq4.b(textView, sb);
                if (sb.length() >= 4) {
                    String string = sb.toString();
                    xv1.e(string, "toString(...)");
                    dq4 dq4Var = this.W;
                    dq4Var.c(false);
                    dq4Var.b();
                    HashMap map = eq4.a;
                    View view = this.V;
                    ha6.d((vp4) map.remove(view));
                    this.U.removeView(view);
                    View view2 = this.X;
                    if (view2 != null) {
                        view2.requestFocus();
                    }
                    this.Y.invoke(string);
                }
            }
        } else if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
            eq4.b(textView, sb);
        }
        return pu4.a;
    }
}
