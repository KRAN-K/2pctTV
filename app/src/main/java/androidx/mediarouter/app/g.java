package androidx.mediarouter.app;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import defpackage.cf2;
import defpackage.df2;
import defpackage.ef2;
import defpackage.hj0;
import defpackage.kk5;
import defpackage.l26;
import defpackage.mx0;
import defpackage.qd1;
import defpackage.tf2;
import defpackage.w3;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g extends e {
    public final View e;
    public final ImageView f;
    public final ProgressBar g;
    public final TextView h;
    public final RelativeLayout i;
    public final CheckBox j;
    public final float k;
    public final int l;
    public final w3 m;
    public final /* synthetic */ cf2 n;

    /* JADX WARN: Illegal instructions before constructor call */
    public g(cf2 cf2Var, View view) {
        this.n = cf2Var;
        df2 df2Var = cf2Var.j;
        super(df2Var, view, (ImageButton) view.findViewById(R.id.mr_cast_mute_button), (MediaRouteVolumeSlider) view.findViewById(R.id.mr_cast_volume_slider));
        this.m = new w3(this, 7);
        this.e = view;
        this.f = (ImageView) view.findViewById(R.id.mr_cast_route_icon);
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_cast_route_progress_bar);
        this.g = progressBar;
        this.h = (TextView) view.findViewById(R.id.mr_cast_route_name);
        this.i = (RelativeLayout) view.findViewById(R.id.mr_cast_volume_layout);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.mr_cast_checkbox);
        this.j = checkBox;
        Context context = df2Var.e0;
        Drawable drawableH = l26.h(context, R.drawable.mr_cast_checkbox);
        if (kk5.k(context)) {
            mx0.g(drawableH, hj0.a(context, R.color.mr_dynamic_dialog_icon_light));
        }
        checkBox.setButtonDrawable(drawableH);
        kk5.m(context, progressBar);
        this.k = kk5.f(context);
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        TypedValue typedValue = new TypedValue();
        resources.getValue(R.dimen.mr_dynamic_dialog_row_height, typedValue, true);
        this.l = (int) typedValue.getDimension(displayMetrics);
    }

    public final boolean c(tf2 tf2Var) {
        if (tf2Var.g()) {
            return true;
        }
        qd1 qd1VarB = this.n.j.Z.b(tf2Var);
        if (qd1VarB == null) {
            return false;
        }
        ef2 ef2Var = (ef2) qd1VarB.S;
        return (ef2Var != null ? ef2Var.b : 1) == 3;
    }

    public final void d(boolean z, boolean z2) {
        CheckBox checkBox = this.j;
        checkBox.setEnabled(false);
        this.e.setEnabled(false);
        checkBox.setChecked(z);
        if (z) {
            this.f.setVisibility(4);
            this.g.setVisibility(0);
        }
        if (z2) {
            this.n.a(z ? this.l : 0, this.i);
        }
    }
}
