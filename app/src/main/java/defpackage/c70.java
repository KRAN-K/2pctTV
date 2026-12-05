package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class c70 extends v54 implements rf1 {
    public final /* synthetic */ int R = 5;
    public int S;
    public Object T;
    public int U;
    public Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c70(nj njVar, List list, int i, int i2, mj mjVar, qj0 qj0Var) {
        super(2, qj0Var);
        this.V = njVar;
        this.W = list;
        this.S = i;
        this.U = i2;
        this.X = mjVar;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [rf1, v54] */
    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                c70 c70Var = new c70((CategoryActivity) this.V, (View) this.W, (TextView) this.X, qj0Var);
                c70Var.T = obj;
                return c70Var;
            case 1:
                c70 c70Var2 = new c70((v54) this.V, (MovieInfo) this.W, this.U, (PlayerActivity) this.X, qj0Var);
                c70Var2.T = obj;
                return c70Var2;
            case 2:
                c70 c70Var3 = new c70((nj) this.V, (List) this.W, this.S, this.U, (mj) this.X, qj0Var);
                c70Var3.T = obj;
                return c70Var3;
            case 3:
                return new c70((th3) this.T, this.U, (PlayerActivity) this.V, (yh3) this.W, (yh3) this.X, qj0Var);
            case 4:
                return new c70((TvHomeActivity) this.T, this.U, (TextView) this.X, (ImageView) this.V, (TmdbMovie) this.W, qj0Var);
            default:
                return new c70((List) this.W, (TvHomeActivity) this.X, this.U, qj0Var);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((c70) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:198:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:220:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:
    
        if (defpackage.x86.a(1500, r20) == r0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        if (r5.Q(r20) == r0) goto L42;
     */
    /* JADX WARN: Type inference failed for: r0v20, types: [rf1, v54] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0094 -> B:33:0x00a0). Please report as a decompilation issue!!! */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 970
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c70.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c70(rf1 rf1Var, MovieInfo movieInfo, int i, PlayerActivity playerActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.V = (v54) rf1Var;
        this.W = movieInfo;
        this.U = i;
        this.X = playerActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c70(th3 th3Var, int i, PlayerActivity playerActivity, yh3 yh3Var, yh3 yh3Var2, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = th3Var;
        this.U = i;
        this.V = playerActivity;
        this.W = yh3Var;
        this.X = yh3Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c70(List list, TvHomeActivity tvHomeActivity, int i, qj0 qj0Var) {
        super(2, qj0Var);
        this.W = list;
        this.X = tvHomeActivity;
        this.U = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c70(TvHomeActivity tvHomeActivity, int i, TextView textView, ImageView imageView, TmdbMovie tmdbMovie, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = tvHomeActivity;
        this.U = i;
        this.X = textView;
        this.V = imageView;
        this.W = tmdbMovie;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c70(CategoryActivity categoryActivity, View view, TextView textView, qj0 qj0Var) {
        super(2, qj0Var);
        this.V = categoryActivity;
        this.W = view;
        this.X = textView;
    }
}
