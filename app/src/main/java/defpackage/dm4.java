package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dm4 extends g {
    public final View a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;
    public tz3 e;

    public dm4(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.tvCell);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.a = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.tvCastPhoto);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.b = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.tvCastName);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.c = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.tvCastRole);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.d = (TextView) viewFindViewById4;
    }
}
