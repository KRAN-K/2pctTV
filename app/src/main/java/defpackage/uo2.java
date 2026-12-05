package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;
import org.clipbox.player.ui.MyListActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class uo2 extends g {
    public final View a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;
    public final FrameLayout f;
    public final ImageView g;
    public final ProgressBar h;
    public final View i;
    public tz3 j;

    public uo2(to2 to2Var, View view) {
        super(view);
        this.a = view;
        View viewFindViewById = view.findViewById(R.id.gridTitle);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.b = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.gridYear);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.c = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.gridRating);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.d = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.gridPoster);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.e = (ImageView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.gridCheckContainer);
        xv1.e(viewFindViewById5, "findViewById(...)");
        this.f = (FrameLayout) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.gridCheckIcon);
        xv1.e(viewFindViewById6, "findViewById(...)");
        this.g = (ImageView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.gridProgress);
        xv1.e(viewFindViewById7, "findViewById(...)");
        this.h = (ProgressBar) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R.id.gridMetaStrip);
        xv1.e(viewFindViewById8, "findViewById(...)");
        this.i = viewFindViewById8;
        MyListActivity myListActivity = to2Var.c;
        view.setOnClickListener(new f3(this, to2Var, myListActivity, 9));
        e26.d(view, new m3(this, myListActivity, to2Var, 7));
    }
}
