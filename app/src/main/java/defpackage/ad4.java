package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ad4 extends v54 implements rf1 {
    public ArrayList R;
    public List S;
    public Iterator T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ List W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ ClipBoxApplication a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad4(List list, boolean z, boolean z2, boolean z3, ClipBoxApplication clipBoxApplication, qj0 qj0Var) {
        super(2, qj0Var);
        this.W = list;
        this.X = z;
        this.Y = z2;
        this.Z = z3;
        this.a0 = clipBoxApplication;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        ad4 ad4Var = new ad4(this.W, this.X, this.Y, this.Z, this.a0, qj0Var);
        ad4Var.V = obj;
        return ad4Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((ad4) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0056  */
    /* JADX WARN: Code duplicated, block: B:14:0x0071 A[LOOP:1: B:12:0x006b->B:14:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:17:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x00a9 -> B:18:0x00ac). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0056
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
