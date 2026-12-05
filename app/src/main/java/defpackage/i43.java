package defpackage;

import java.io.Serializable;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class i43 extends v54 implements rf1 {
    public final /* synthetic */ int R = 0;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ boolean U;
    public Object V;
    public Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Serializable b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i43(List list, PlayerActivity playerActivity, xh3 xh3Var, sk0 sk0Var, IdentityHashMap identityHashMap, boolean z, qj0 qj0Var) {
        super(2, qj0Var);
        this.X = list;
        this.Y = playerActivity;
        this.Z = xh3Var;
        this.a0 = sk0Var;
        this.b0 = identityHashMap;
        this.U = z;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                i43 i43Var = new i43((List) this.X, (PlayerActivity) this.Y, (xh3) this.Z, (sk0) this.a0, (IdentityHashMap) this.b0, this.U, qj0Var);
                i43Var.T = obj;
                return i43Var;
            default:
                i43 i43Var2 = new i43(this.U, (String) this.V, (String) this.W, (Integer) this.X, (Integer) this.Y, (Map) this.Z, (Integer) this.a0, (m63) this.b0, qj0Var);
                i43Var2.T = obj;
                return i43Var2;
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
        return ((i43) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x014f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0168  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0168 -> B:39:0x016a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i43.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i43(boolean z, String str, String str2, Integer num, Integer num2, Map map, Integer num3, m63 m63Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = z;
        this.V = str;
        this.W = str2;
        this.X = num;
        this.Y = num2;
        this.Z = map;
        this.a0 = num3;
        this.b0 = m63Var;
    }
}
