package defpackage;

import org.clipbox.player.tv.TvAccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class am4 extends u02 implements tf1 {
    public final /* synthetic */ TvAccountActivity R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am4(TvAccountActivity tvAccountActivity) {
        super(3);
        this.R = tvAccountActivity;
    }

    @Override // defpackage.tf1
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        String str2 = (String) obj3;
        xv1.f(str, "token");
        xv1.f(str2, "username");
        TvAccountActivity.w(this.R, str, iIntValue, str2, true);
        return pu4.a;
    }
}
