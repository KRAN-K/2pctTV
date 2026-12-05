package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dd4 extends v54 implements rf1 {
    public String R;
    public String S;
    public String T;
    public Iterator U;
    public String V;
    public boolean W;
    public long X;
    public int Y;
    public int Z;
    public int a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ String c0;
    public final /* synthetic */ String d0;
    public final /* synthetic */ int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd4(int i, String str, String str2, String str3, qj0 qj0Var) {
        super(2, qj0Var);
        this.b0 = str;
        this.c0 = str2;
        this.d0 = str3;
        this.e0 = i;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new dd4(this.e0, this.b0, this.c0, this.d0, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((dd4) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0267  */
    /* JADX WARN: Code duplicated, block: B:103:0x026c  */
    /* JADX WARN: Code duplicated, block: B:45:0x014c A[Catch: all -> 0x0058, TryCatch #1 {all -> 0x0058, blocks: (B:43:0x0130, B:45:0x014c, B:47:0x0150, B:49:0x0157, B:51:0x0162, B:59:0x0176, B:65:0x018a, B:67:0x018e, B:10:0x0051), top: B:109:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0150 A[Catch: all -> 0x0058, TryCatch #1 {all -> 0x0058, blocks: (B:43:0x0130, B:45:0x014c, B:47:0x0150, B:49:0x0157, B:51:0x0162, B:59:0x0176, B:65:0x018a, B:67:0x018e, B:10:0x0051), top: B:109:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0155  */
    /* JADX WARN: Code duplicated, block: B:51:0x0162 A[Catch: all -> 0x0058, TryCatch #1 {all -> 0x0058, blocks: (B:43:0x0130, B:45:0x014c, B:47:0x0150, B:49:0x0157, B:51:0x0162, B:59:0x0176, B:65:0x018a, B:67:0x018e, B:10:0x0051), top: B:109:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x016b  */
    /* JADX WARN: Code duplicated, block: B:67:0x018e A[Catch: all -> 0x0058, TRY_LEAVE, TryCatch #1 {all -> 0x0058, blocks: (B:43:0x0130, B:45:0x014c, B:47:0x0150, B:49:0x0157, B:51:0x0162, B:59:0x0176, B:65:0x018a, B:67:0x018e, B:10:0x0051), top: B:109:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:93:0x0242  */
    /* JADX WARN: Code duplicated, block: B:94:0x024a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x011f -> B:43:0x0130). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x01ab -> B:91:0x023e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x0225 -> B:90:0x0231). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x0261 -> B:100:0x0265). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 634
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
