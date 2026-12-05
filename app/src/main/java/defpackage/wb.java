package defpackage;

import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wb extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ int T;
    public Object U;
    public /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(int i, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 3;
        this.T = i;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new wb((qb) this.U, (String) this.V, this.S, this.T, qj0Var);
            case 1:
                wb wbVar = new wb((CategoryActivity) this.V, this.T, qj0Var, 1);
                wbVar.U = obj;
                return wbVar;
            case 2:
                return new wb(this.T, (PlayerActivity) this.U, (StreamSource) this.V, qj0Var);
            case 3:
                wb wbVar2 = new wb(this.T, qj0Var);
                wbVar2.V = obj;
                return wbVar2;
            case 4:
                wb wbVar3 = new wb((String) this.V, this.T, qj0Var, 4);
                wbVar3.U = obj;
                return wbVar3;
            case 5:
                return new wb((String) this.V, (TvHomeActivity) this.U, this.T, qj0Var);
            default:
                wb wbVar4 = new wb((TvHomeActivity) this.U, (gm4) this.V, qj0Var);
                wbVar4.T = ((Number) obj).intValue();
                return wbVar4;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((wb) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((wb) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 2:
                return ((wb) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 3:
                return ((wb) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 4:
                return ((wb) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 5:
                return ((wb) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            default:
                return ((wb) create(Integer.valueOf(((Number) obj).intValue()), (qj0) obj2)).invokeSuspend(pu4.a);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:104:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:356:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:442:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:482:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:484:0x01e5 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x03b7, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0469, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x048a, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x04b6, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x04f3, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x051c, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x053c, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0558, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0576, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x0594, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x05b0, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x05cc, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x05e8, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0604, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x061e, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x0639, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x0654, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x0680, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0699, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x06b1, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x06c0, code lost:
    
        if (r0 == r13) goto L362;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:104:0x01e7, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v31, types: [java.lang.Object, java.util.Map] */
    /*  JADX ERROR: UnsupportedOperationException in pass: SwitchBreakVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$BaseSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:210)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$IterativeSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:177)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.runSwitchTraverse(SwitchBreakVisitor.java:52)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.visit(SwitchBreakVisitor.java:45)
        */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2544
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wb.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(int i, PlayerActivity playerActivity, StreamSource streamSource, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 2;
        this.T = i;
        this.U = playerActivity;
        this.V = streamSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(qb qbVar, String str, int i, int i2, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 0;
        this.U = qbVar;
        this.V = str;
        this.S = i;
        this.T = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(Object obj, int i, qj0 qj0Var, int i2) {
        super(2, qj0Var);
        this.R = i2;
        this.V = obj;
        this.T = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(String str, TvHomeActivity tvHomeActivity, int i, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 5;
        this.V = str;
        this.U = tvHomeActivity;
        this.T = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(TvHomeActivity tvHomeActivity, gm4 gm4Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 6;
        this.U = tvHomeActivity;
        this.V = gm4Var;
    }
}
