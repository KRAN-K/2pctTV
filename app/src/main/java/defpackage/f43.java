package defpackage;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class f43 extends v54 implements df1 {
    public ArrayList R;
    public Iterator S;
    public Iterator T;
    public m13 U;
    public int V;
    public final /* synthetic */ List W;
    public final /* synthetic */ String X;
    public final /* synthetic */ PlayerActivity Y;
    public final /* synthetic */ xh3 Z;
    public final /* synthetic */ sk0 a0;
    public final /* synthetic */ IdentityHashMap b0;
    public final /* synthetic */ boolean c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f43(List list, String str, PlayerActivity playerActivity, xh3 xh3Var, sk0 sk0Var, IdentityHashMap identityHashMap, boolean z, qj0 qj0Var) {
        super(1, qj0Var);
        this.W = list;
        this.X = str;
        this.Y = playerActivity;
        this.Z = xh3Var;
        this.a0 = sk0Var;
        this.b0 = identityHashMap;
        this.c0 = z;
    }

    @Override // defpackage.nr
    public final qj0 create(qj0 qj0Var) {
        return new f43(this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, qj0Var);
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        return ((f43) create((qj0) obj)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    /* JADX WARN: Code duplicated, block: B:19:0x0080  */
    /* JADX WARN: Code duplicated, block: B:32:0x010f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00a5 -> B:22:0x00a8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f43.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
