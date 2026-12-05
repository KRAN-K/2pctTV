package defpackage;

import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.util.HashSet;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class l63 extends v54 implements rf1 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ k9 T;
    public final /* synthetic */ ProgressBar U;
    public final /* synthetic */ TextView V;
    public final /* synthetic */ PlayerActivity W;
    public final /* synthetic */ HashSet X;
    public final /* synthetic */ LinearLayout Y;
    public final /* synthetic */ StreamSource Z;
    public final /* synthetic */ th3 a0;
    public final /* synthetic */ float b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ th3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l63(k9 k9Var, ProgressBar progressBar, TextView textView, PlayerActivity playerActivity, HashSet hashSet, LinearLayout linearLayout, StreamSource streamSource, th3 th3Var, float f, int i, th3 th3Var2, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = k9Var;
        this.U = progressBar;
        this.V = textView;
        this.W = playerActivity;
        this.X = hashSet;
        this.Y = linearLayout;
        this.Z = streamSource;
        this.a0 = th3Var;
        this.b0 = f;
        this.c0 = i;
        this.d0 = th3Var2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        l63 l63Var = new l63(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, qj0Var);
        l63Var.S = obj;
        return l63Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((l63) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0085, code lost:
    
        if (r2.L(r19) == r4) goto L15;
     */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l63.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
