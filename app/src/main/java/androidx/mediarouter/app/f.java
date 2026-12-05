package androidx.mediarouter.app;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import defpackage.cf2;
import defpackage.df2;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class f extends e {
    public final TextView e;
    public final int f;
    public final /* synthetic */ cf2 g;

    /* JADX WARN: Illegal instructions before constructor call */
    public f(cf2 cf2Var, View view) {
        this.g = cf2Var;
        df2 df2Var = cf2Var.j;
        super(df2Var, view, (ImageButton) view.findViewById(R.id.mr_cast_mute_button), (MediaRouteVolumeSlider) view.findViewById(R.id.mr_cast_volume_slider));
        this.e = (TextView) view.findViewById(R.id.mr_group_volume_route_name);
        Resources resources = df2Var.e0.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        TypedValue typedValue = new TypedValue();
        resources.getValue(R.dimen.mr_dynamic_volume_group_list_item_height, typedValue, true);
        this.f = (int) typedValue.getDimension(displayMetrics);
    }
}
