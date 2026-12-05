package defpackage;

import org.clipbox.player.ui.CategoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w60 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ CategoryActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w60(CategoryActivity categoryActivity, int i) {
        super(0);
        this.R = i;
        this.S = categoryActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        CategoryActivity categoryActivity = this.S;
        switch (i) {
            case 0:
                return Boolean.valueOf(categoryActivity.x0);
            case 1:
                me4 me4Var = me4.a;
                return me4.I0(categoryActivity.A0, categoryActivity.t0);
            default:
                j93 j93Var = j93.a;
                return Integer.valueOf(j93.D(categoryActivity));
        }
    }
}
