package defpackage;

import android.net.Uri;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.tv.TvAccountActivity;
import org.clipbox.player.tv.TvDetailActivity;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.tv.TvPremiumActivity;
import org.clipbox.player.tv.TvProfileEditActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ul4 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ul4(df1 df1Var, TvAccountActivity tvAccountActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 1;
        this.U = (v54) df1Var;
        this.T = tvAccountActivity;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [df1, v54] */
    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new ul4((TvAccountActivity) this.T, (Uri) this.U, qj0Var, 0);
            case 1:
                return new ul4((v54) this.U, (TvAccountActivity) this.T, qj0Var);
            case 2:
                return new ul4((String) this.T, (dm4) this.U, qj0Var, 2);
            case 3:
                return new ul4((at0) this.T, (TvDetailActivity) this.U, qj0Var, 3);
            case 4:
                ul4 ul4Var = new ul4((TvDetailActivity) this.U, qj0Var);
                ul4Var.T = obj;
                return ul4Var;
            case 5:
                return new ul4((TvDetailActivity) this.T, (String) this.U, qj0Var, 5);
            case 6:
                return new ul4((TvDetailActivity) this.T, (MovieInfo) this.U, qj0Var, 6);
            case 7:
                return new ul4((TvHomeActivity) this.T, (TmdbMovie) this.U, qj0Var, 7);
            case 8:
                return new ul4((String) this.T, (qq4) this.U, qj0Var, 8);
            case 9:
                return new ul4((TvPremiumActivity) this.T, (String) this.U, qj0Var, 9);
            default:
                return new ul4((TvProfileEditActivity) this.T, (xb3) this.U, qj0Var, 10);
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
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
        }
        return ((ul4) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x01c3, code lost:
    
        if (r0 == r10) goto L91;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [df1, v54] */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 978
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ul4(Object obj, Object obj2, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = obj;
        this.U = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul4(TvDetailActivity tvDetailActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 4;
        this.U = tvDetailActivity;
    }
}
