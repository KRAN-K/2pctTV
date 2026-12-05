package defpackage;

import androidx.work.CoroutineWorker;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.tv.TvAccountActivity;
import org.clipbox.player.tv.TvProfilesActivity;
import org.clipbox.player.tv.TvVpnActivity;
import org.clipbox.player.ui.AccountActivity;
import org.clipbox.player.ui.ProfilesActivity;
import org.clipbox.player.ui.ServerGateActivity;
import org.clipbox.player.ui.VpnActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p3 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p3(Object obj, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = obj;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new p3((AccountActivity) this.T, qj0Var, 0);
            case 1:
                return new p3((CoroutineWorker) this.T, qj0Var, 1);
            case 2:
                return new p3((bt0) this.T, qj0Var, 2);
            case 3:
                return new p3((StreamSource) this.T, qj0Var, 3);
            case 4:
                return new p3((qw2) this.T, qj0Var, 4);
            case 5:
                return new p3((MovieInfo) this.T, qj0Var, 5);
            case 6:
                return new p3((ProfilesActivity) this.T, qj0Var, 6);
            case 7:
                return new p3((ce0) this.T, qj0Var, 7);
            case 8:
                return new p3((ServerGateActivity) this.T, qj0Var, 8);
            case 9:
                return new p3((TvAccountActivity) this.T, qj0Var, 9);
            case 10:
                return new p3((TvProfilesActivity) this.T, qj0Var, 10);
            case 11:
                return new p3((TvVpnActivity) this.T, qj0Var, 11);
            default:
                return new p3((VpnActivity) this.T, qj0Var, 12);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((p3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((p3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 2:
                return ((p3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 3:
                return ((p3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 4:
                return ((p3) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 5:
                return ((p3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 6:
                return ((p3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 7:
                return ((p3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 8:
                return ((p3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 9:
                return ((p3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 10:
                return ((p3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 11:
                return ((p3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            default:
                return ((p3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
    
        if (r6 == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f6, code lost:
    
        if (r6 == r0) goto L56;
     */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 898
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
