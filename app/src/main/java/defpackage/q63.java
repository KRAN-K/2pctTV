package defpackage;

import java.util.ArrayList;
import java.util.Set;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class q63 extends v54 implements rf1 {
    public int R;
    public final /* synthetic */ th3 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ PlayerActivity U;
    public final /* synthetic */ xh3 V;
    public final /* synthetic */ ArrayList W;
    public final /* synthetic */ xh3 X;
    public final /* synthetic */ yh3 Y;
    public final /* synthetic */ yh3 Z;
    public final /* synthetic */ Set a0;
    public final /* synthetic */ MovieInfo b0;
    public final /* synthetic */ yh3 c0;
    public final /* synthetic */ yh3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q63(th3 th3Var, int i, PlayerActivity playerActivity, xh3 xh3Var, ArrayList arrayList, xh3 xh3Var2, yh3 yh3Var, yh3 yh3Var2, Set set, MovieInfo movieInfo, yh3 yh3Var3, yh3 yh3Var4, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = th3Var;
        this.T = i;
        this.U = playerActivity;
        this.V = xh3Var;
        this.W = arrayList;
        this.X = xh3Var2;
        this.Y = yh3Var;
        this.Z = yh3Var2;
        this.a0 = set;
        this.b0 = movieInfo;
        this.c0 = yh3Var3;
        this.d0 = yh3Var4;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new q63(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((q63) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0112  */
    /* JADX WARN: Code duplicated, block: B:81:0x0155  */
    /* JADX WARN: Code duplicated, block: B:83:0x0167  */
    /* JADX WARN: Code duplicated, block: B:92:0x0185  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:12:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:80:0x0153
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q63.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
