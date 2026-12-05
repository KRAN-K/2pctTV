package defpackage;

import com.google.mlkit.nl.translate.Translator;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class g63 extends v54 implements rf1 {
    public final /* synthetic */ int R = 1;
    public int S;
    public /* synthetic */ Object T;
    public Collection U;
    public Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Serializable Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g63(List list, String[] strArr, List list2, df1 df1Var, AtomicInteger atomicInteger, Translator translator, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = list;
        this.V = strArr;
        this.W = list2;
        this.X = df1Var;
        this.Y = atomicInteger;
        this.Z = translator;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                g63 g63Var = new g63((PlayerActivity) this.W, (ArrayList) this.X, (String) this.Y, (HashSet) this.Z, qj0Var);
                g63Var.T = obj;
                return g63Var;
            default:
                g63 g63Var2 = new g63((List) this.U, (String[]) this.V, (List) this.W, (df1) this.X, (AtomicInteger) this.Y, (Translator) this.Z, qj0Var);
                g63Var2.T = obj;
                return g63Var2;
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
        return ((g63) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0151  */
    /* JADX WARN: Code duplicated, block: B:55:0x016d  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0166 -> B:53:0x0169). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g63.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g63(PlayerActivity playerActivity, ArrayList arrayList, String str, HashSet hashSet, qj0 qj0Var) {
        super(2, qj0Var);
        this.W = playerActivity;
        this.X = arrayList;
        this.Y = str;
        this.Z = hashSet;
    }
}
