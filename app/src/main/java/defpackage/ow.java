package defpackage;

import java.util.List;
import java.util.Set;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ow extends v54 implements rf1 {
    public int R;
    public int S;
    public List T;
    public List U;
    public int V;
    public /* synthetic */ int W;
    public final /* synthetic */ BrowseActivity X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Set a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow(BrowseActivity browseActivity, String str, int i, Set set, qj0 qj0Var) {
        super(2, qj0Var);
        this.X = browseActivity;
        this.Y = str;
        this.Z = i;
        this.a0 = set;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        ow owVar = new ow(this.X, this.Y, this.Z, this.a0, qj0Var);
        owVar.W = ((Number) obj).intValue();
        return owVar;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((ow) create(Integer.valueOf(((Number) obj).intValue()), (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:123:0x032f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0337  */
    /* JADX WARN: Code duplicated, block: B:129:0x0351  */
    /* JADX WARN: Code duplicated, block: B:132:0x0366  */
    /* JADX WARN: Code duplicated, block: B:135:0x036e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0376  */
    /* JADX WARN: Code duplicated, block: B:138:0x037c  */
    /* JADX WARN: Code duplicated, block: B:139:0x037e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x0383  */
    /* JADX WARN: Code duplicated, block: B:144:0x0399  */
    /* JADX WARN: Code duplicated, block: B:146:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:149:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:151:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:155:0x0403  */
    /* JADX WARN: Code duplicated, block: B:178:0x03c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x03ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x03fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0142 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:126:0x034b -> B:128:0x034e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 1158
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
