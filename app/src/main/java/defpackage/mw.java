package defpackage;

import java.util.Iterator;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mw extends sj0 {
    public Iterator R;
    public /* synthetic */ Object S;
    public final /* synthetic */ BrowseActivity T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mw(BrowseActivity browseActivity, sj0 sj0Var) {
        super(sj0Var);
        this.T = browseActivity;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return BrowseActivity.w(this.T, null, this);
    }
}
