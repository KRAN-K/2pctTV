package defpackage;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qq4 extends g {
    public final View a;
    public final View b;
    public final ImageView c;
    public final TextView d;
    public final ViewStub e;
    public ProgressBar f;
    public final View g;
    public final ViewStub h;
    public View i;
    public final TextView j;
    public final TextView k;
    public tz3 l;

    public qq4(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.tvCell);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.a = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.tvCellCard);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.b = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.tvCellPoster);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.c = (ImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.tvCellTitle);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.d = (TextView) viewFindViewById4;
        this.e = (ViewStub) view.findViewById(R.id.tvCellProgressStub);
        View viewFindViewById5 = view.findViewById(R.id.tvCellMeta);
        xv1.e(viewFindViewById5, "findViewById(...)");
        this.g = viewFindViewById5;
        this.h = (ViewStub) view.findViewById(R.id.tvCellSelectStub);
        View viewFindViewById6 = view.findViewById(R.id.tvCellRating);
        xv1.e(viewFindViewById6, "findViewById(...)");
        this.j = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.tvCellYear);
        xv1.e(viewFindViewById7, "findViewById(...)");
        this.k = (TextView) viewFindViewById7;
    }

    public final ProgressBar a(boolean z) {
        if (this.f == null && z) {
            ViewStub viewStub = this.e;
            View viewInflate = viewStub != null ? viewStub.inflate() : null;
            this.f = viewInflate instanceof ProgressBar ? (ProgressBar) viewInflate : null;
        }
        return this.f;
    }
}
