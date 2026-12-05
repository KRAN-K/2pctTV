package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ze2 extends g {
    public final View a;
    public final ImageView b;
    public final ProgressBar c;
    public final TextView d;
    public final float e;
    public tf2 f;
    public final /* synthetic */ cf2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze2(cf2 cf2Var, View view) {
        super(view);
        this.g = cf2Var;
        this.a = view;
        this.b = (ImageView) view.findViewById(R.id.mr_cast_group_icon);
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_cast_group_progress_bar);
        this.c = progressBar;
        this.d = (TextView) view.findViewById(R.id.mr_cast_group_name);
        df2 df2Var = cf2Var.j;
        this.e = kk5.f(df2Var.e0);
        kk5.m(df2Var.e0, progressBar);
    }
}
