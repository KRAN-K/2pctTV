package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;
import org.clipbox.player.ui.HistoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class il1 extends g {
    public final View a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;
    public final FrameLayout f;
    public final ProgressBar g;
    public final ImageView h;
    public final ImageView i;
    public tz3 j;

    public il1(jl1 jl1Var, View view) {
        super(view);
        this.a = view;
        View viewFindViewById = view.findViewById(R.id.resTitle);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.b = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.resMeta);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.c = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.resDate);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.d = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.resPoster);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.e = (ImageView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.resCheckContainer);
        xv1.e(viewFindViewById5, "findViewById(...)");
        this.f = (FrameLayout) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.resProgress);
        xv1.e(viewFindViewById6, "findViewById(...)");
        this.g = (ProgressBar) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.resShare);
        xv1.e(viewFindViewById7, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById7;
        this.h = imageView;
        View viewFindViewById8 = view.findViewById(R.id.resDelete);
        xv1.e(viewFindViewById8, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById8;
        this.i = imageView2;
        HistoryActivity historyActivity = jl1Var.b;
        view.setOnClickListener(new gl1(this, jl1Var, historyActivity));
        view.setOnLongClickListener(new hl1(this, historyActivity, jl1Var, 0));
        imageView.setOnClickListener(new gl1(this, historyActivity, jl1Var, 1));
        imageView2.setOnClickListener(new gl1(this, historyActivity, jl1Var, 2));
    }
}
