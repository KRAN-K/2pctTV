package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ue2 extends g {
    public final View a;
    public final ImageView b;
    public final ProgressBar c;
    public final TextView d;
    public final /* synthetic */ ve2 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue2(ve2 ve2Var, View view) {
        super(view);
        this.e = ve2Var;
        this.a = view;
        this.b = (ImageView) view.findViewById(R.id.mr_picker_route_icon);
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_picker_route_progress_bar);
        this.c = progressBar;
        this.d = (TextView) view.findViewById(R.id.mr_picker_route_name);
        kk5.m(ve2Var.g.Y, progressBar);
    }
}
