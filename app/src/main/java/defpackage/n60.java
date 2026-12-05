package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class n60 extends g {
    public final ProgressBar a;
    public final View b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final View g;
    public final View h;
    public final ImageView i;
    public tz3 j;

    public n60(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.gridProgress);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.a = (ProgressBar) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.gridMetaStrip);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.b = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.gridPoster);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.c = (ImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.gridTitle);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.d = (TextView) viewFindViewById4;
        this.e = (TextView) view.findViewById(R.id.gridRating);
        this.f = (TextView) view.findViewById(R.id.gridYear);
        this.g = view.findViewById(R.id.gridMetaStrip);
        this.h = view.findViewById(R.id.gridCheckContainer);
        this.i = (ImageView) view.findViewById(R.id.gridCheckIcon);
    }
}
