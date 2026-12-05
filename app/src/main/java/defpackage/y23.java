package defpackage;

import java.util.ArrayList;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class y23 extends v54 implements rf1 {
    public Object R;
    public Object S;
    public long T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ ArrayList W;
    public final /* synthetic */ int X;
    public final /* synthetic */ PlayerActivity Y;
    public final /* synthetic */ MovieInfo Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y23(ArrayList arrayList, int i, PlayerActivity playerActivity, MovieInfo movieInfo, int i2, int i3, qj0 qj0Var) {
        super(2, qj0Var);
        this.W = arrayList;
        this.X = i;
        this.Y = playerActivity;
        this.Z = movieInfo;
        this.a0 = i2;
        this.b0 = i3;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        y23 y23Var = new y23(this.W, this.X, this.Y, this.Z, this.a0, this.b0, qj0Var);
        y23Var.V = obj;
        return y23Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((y23) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0093  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ed A[LOOP:1: B:29:0x00eb->B:30:0x00ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x011a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0132  */
    /* JADX WARN: Code duplicated, block: B:39:0x013a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0151 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0152  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00be A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00a7 -> B:19:0x00ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0132 -> B:38:0x0133). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y23.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
