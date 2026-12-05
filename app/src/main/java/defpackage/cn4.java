package defpackage;

import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.clipbox.player.tv.TvDetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cn4 extends v54 implements rf1 {
    public Iterator R;
    public Collection S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ ArrayList V;
    public final /* synthetic */ TvDetailActivity W;
    public final /* synthetic */ LinearLayout X;
    public final /* synthetic */ float Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn4(ArrayList arrayList, TvDetailActivity tvDetailActivity, LinearLayout linearLayout, float f, qj0 qj0Var) {
        super(2, qj0Var);
        this.V = arrayList;
        this.W = tvDetailActivity;
        this.X = linearLayout;
        this.Y = f;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        cn4 cn4Var = new cn4(this.V, this.W, this.X, this.Y, qj0Var);
        cn4Var.U = obj;
        return cn4Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((cn4) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x006b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0083  */
    /* JADX WARN: Code duplicated, block: B:70:0x0170  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0083 -> B:18:0x0085). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 544
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
