package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import org.clipbox.player.api.TmdbExtras;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pe4 extends sj0 {
    public String R;
    public LinkedHashMap S;
    public Iterator T;
    public /* synthetic */ Object U;
    public final /* synthetic */ TmdbExtras V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe4(TmdbExtras tmdbExtras, qj0 qj0Var) {
        super(qj0Var);
        this.V = tmdbExtras;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.similar(0, null, this);
    }
}
