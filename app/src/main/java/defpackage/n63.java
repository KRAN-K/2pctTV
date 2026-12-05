package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Set;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class n63 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ th3 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Serializable Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Serializable d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public n63(int i, th3 th3Var, StringBuilder sb, TextView textView, View view, LinearLayout linearLayout, df1 df1Var, th3 th3Var2, Dialog dialog, df1 df1Var2, CharSequence charSequence, Activity activity) {
        super(0);
        this.R = 2;
        this.T = i;
        this.S = th3Var;
        this.U = sb;
        this.V = textView;
        this.W = view;
        this.Y = linearLayout;
        this.X = df1Var;
        this.Z = th3Var2;
        this.c0 = dialog;
        this.d0 = (u02) df1Var2;
        this.a0 = charSequence;
        this.b0 = activity;
    }

    /* JADX WARN: Type inference failed for: r9v5, types: [df1, u02] */
    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                PlayerActivity.j0(this.S, this.T, (PlayerActivity) this.U, (ArrayList) this.V, (xh3) this.W, (yh3) this.X, (xh3) this.Y, (yh3) this.Z, (Set) this.a0, (MovieInfo) this.b0, (yh3) this.c0, (yh3) this.d0);
                break;
            case 1:
                PlayerActivity.j0(this.S, this.T, (PlayerActivity) this.U, (ArrayList) this.V, (xh3) this.W, (yh3) this.X, (xh3) this.Y, (yh3) this.Z, (Set) this.a0, (MovieInfo) this.b0, (yh3) this.c0, (yh3) this.d0);
                break;
            default:
                oi1.B(this.S, (StringBuilder) this.U, (TextView) this.V, (View) this.W, (LinearLayout) this.Y, (df1) this.X, (th3) this.Z, (Dialog) this.c0, (u02) this.d0, (CharSequence) this.a0, (Activity) this.b0, (char) (this.T + 48));
                break;
        }
        return pu4.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n63(th3 th3Var, int i, PlayerActivity playerActivity, ArrayList arrayList, xh3 xh3Var, yh3 yh3Var, xh3 xh3Var2, yh3 yh3Var2, Set set, MovieInfo movieInfo, yh3 yh3Var3, yh3 yh3Var4, int i2) {
        super(0);
        this.R = i2;
        this.S = th3Var;
        this.T = i;
        this.U = playerActivity;
        this.V = arrayList;
        this.W = xh3Var;
        this.X = yh3Var;
        this.Y = xh3Var2;
        this.Z = yh3Var2;
        this.a0 = set;
        this.b0 = movieInfo;
        this.c0 = yh3Var3;
        this.d0 = yh3Var4;
    }
}
