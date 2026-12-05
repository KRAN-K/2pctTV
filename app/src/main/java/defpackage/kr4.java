package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.leanback.widget.HorizontalGridView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kr4 extends g {
    public final TextView a;
    public final HorizontalGridView b;

    public kr4(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.tvRailTitle);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.tvRailList);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.b = (HorizontalGridView) viewFindViewById2;
    }
}
