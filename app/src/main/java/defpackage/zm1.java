package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zm1 extends v54 implements rf1 {
    public final /* synthetic */ int R = 1;
    public List S;
    public Iterator T;
    public int U;
    public /* synthetic */ Object V;
    public Object W;
    public Object X;
    public Object Y;
    public Object Z;
    public Object a0;
    public Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm1(String str, StreamSource streamSource, String str2, PlayerActivity playerActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.Y = str;
        this.Z = streamSource;
        this.a0 = str2;
        this.b0 = playerActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                zm1 zm1Var = new zm1(this.S, (Map) this.X, qj0Var);
                zm1Var.V = obj;
                return zm1Var;
            default:
                zm1 zm1Var2 = new zm1((String) this.Y, (StreamSource) this.Z, (String) this.a0, (PlayerActivity) this.b0, qj0Var);
                zm1Var2.V = obj;
                return zm1Var2;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((zm1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:260:0x0791  */
    /* JADX WARN: Code duplicated, block: B:263:0x07ac A[LOOP:15: B:261:0x07a6->B:263:0x07ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:267:0x07df  */
    /* JADX WARN: Code duplicated, block: B:270:0x0803  */
    /* JADX WARN: Code duplicated, block: B:272:0x0811  */
    /* JADX WARN: Code duplicated, block: B:333:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:264:0x07c1 -> B:265:0x07d9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:270:0x0803 -> B:271:0x0807). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x018b -> B:281:0x0190). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x019d -> B:70:0x01a1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r46) {
        /*
            Method dump skipped, instruction units count: 2088
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm1(List list, Map map, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = list;
        this.X = map;
    }
}
