package defpackage;

import com.google.android.material.appbar.MaterialToolbar;
import org.clipbox.player.ui.CategoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class u60 extends yt2 {
    public final /* synthetic */ CategoryActivity d;
    public final /* synthetic */ MaterialToolbar e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u60(CategoryActivity categoryActivity, MaterialToolbar materialToolbar) {
        super(true);
        this.d = categoryActivity;
        this.e = materialToolbar;
    }

    @Override // defpackage.yt2
    public final void a() {
        CategoryActivity categoryActivity = this.d;
        if (categoryActivity.x0) {
            categoryActivity.z(this.e);
        } else {
            pa.d(categoryActivity);
        }
    }
}
