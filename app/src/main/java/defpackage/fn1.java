package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fn1 extends g {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final View e;
    public final ProgressBar f;
    public tz3 g;

    public fn1(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.posterImage);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.a = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.posterTitle);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.b = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.posterRating);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.c = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.posterYear);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.d = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.posterMetaStrip);
        xv1.e(viewFindViewById5, "findViewById(...)");
        this.e = viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.posterProgress);
        xv1.e(viewFindViewById6, "findViewById(...)");
        this.f = (ProgressBar) viewFindViewById6;
    }
}
