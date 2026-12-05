package defpackage;

import android.app.Dialog;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import org.clipbox.player.api.CastMember;
import org.clipbox.player.api.TmdbExtras;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class a6 extends v54 implements rf1 {
    public TmdbExtras.PersonInfo R;
    public int S;
    public int T;
    public final /* synthetic */ CastMember U;
    public final /* synthetic */ Dialog V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ View X;
    public final /* synthetic */ ProgressBar Y;
    public final /* synthetic */ TextView Z;
    public final /* synthetic */ zc a0;
    public final /* synthetic */ TextView b0;
    public final /* synthetic */ RecyclerView c0;
    public final /* synthetic */ TextView d0;
    public final /* synthetic */ TextView e0;
    public final /* synthetic */ TextView f0;
    public final /* synthetic */ NestedScrollView g0;
    public final /* synthetic */ ImageView h0;
    public final /* synthetic */ u02 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a6(CastMember castMember, Dialog dialog, boolean z, View view, ProgressBar progressBar, TextView textView, zc zcVar, TextView textView2, RecyclerView recyclerView, TextView textView3, TextView textView4, TextView textView5, NestedScrollView nestedScrollView, ImageView imageView, df1 df1Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = castMember;
        this.V = dialog;
        this.W = z;
        this.X = view;
        this.Y = progressBar;
        this.Z = textView;
        this.a0 = zcVar;
        this.b0 = textView2;
        this.c0 = recyclerView;
        this.d0 = textView3;
        this.e0 = textView4;
        this.f0 = textView5;
        this.g0 = nestedScrollView;
        this.h0 = imageView;
        this.i0 = (u02) df1Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [df1, u02] */
    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new a6(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((a6) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00be  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:56:0x0110  */
    /* JADX WARN: Code duplicated, block: B:59:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x011e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0129  */
    /* JADX WARN: Code duplicated, block: B:64:0x0134  */
    /* JADX WARN: Code duplicated, block: B:67:0x0145  */
    /* JADX WARN: Code duplicated, block: B:68:0x0147  */
    /* JADX WARN: Code duplicated, block: B:70:0x014a  */
    /* JADX WARN: Code duplicated, block: B:72:0x015a  */
    /* JADX WARN: Code duplicated, block: B:75:0x016c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0196  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        if (r2 == r1) goto L33;
     */
    /* JADX WARN: Type inference failed for: r4v6, types: [df1, u02] */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
