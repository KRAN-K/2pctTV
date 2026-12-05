package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageButton;
import defpackage.df2;
import defpackage.hj0;
import defpackage.kk5;
import defpackage.l26;
import defpackage.mx0;
import defpackage.tf2;
import defpackage.w3;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends androidx.recyclerview.widget.g {
    public tf2 a;
    public final ImageButton b;
    public final MediaRouteVolumeSlider c;
    public final /* synthetic */ df2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(df2 df2Var, View view, ImageButton imageButton, MediaRouteVolumeSlider mediaRouteVolumeSlider) {
        int iA;
        int iA2;
        super(view);
        this.d = df2Var;
        this.b = imageButton;
        this.c = mediaRouteVolumeSlider;
        Context context = df2Var.e0;
        Drawable drawableH = l26.h(context, R.drawable.mr_cast_mute_button);
        if (kk5.k(context)) {
            mx0.g(drawableH, hj0.a(context, R.color.mr_dynamic_dialog_icon_light));
        }
        imageButton.setImageDrawable(drawableH);
        if (kk5.k(context)) {
            iA = hj0.a(context, R.color.mr_cast_progressbar_progress_and_thumb_light);
            iA2 = hj0.a(context, R.color.mr_cast_progressbar_background_light);
        } else {
            iA = hj0.a(context, R.color.mr_cast_progressbar_progress_and_thumb_dark);
            iA2 = hj0.a(context, R.color.mr_cast_progressbar_background_dark);
        }
        mediaRouteVolumeSlider.a(iA, iA2);
    }

    public final void a(tf2 tf2Var) {
        this.a = tf2Var;
        int i = tf2Var.o;
        boolean z = i == 0;
        ImageButton imageButton = this.b;
        imageButton.setActivated(z);
        imageButton.setOnClickListener(new w3(this, 5));
        tf2 tf2Var2 = this.a;
        MediaRouteVolumeSlider mediaRouteVolumeSlider = this.c;
        mediaRouteVolumeSlider.setTag(tf2Var2);
        mediaRouteVolumeSlider.setMax(tf2Var.p);
        mediaRouteVolumeSlider.setProgress(i);
        mediaRouteVolumeSlider.setOnSeekBarChangeListener(this.d.l0);
    }

    public final void b(boolean z) {
        ImageButton imageButton = this.b;
        if (imageButton.isActivated() == z) {
            return;
        }
        imageButton.setActivated(z);
        df2 df2Var = this.d;
        if (z) {
            df2Var.o0.put(this.a.c, Integer.valueOf(this.c.getProgress()));
        } else {
            df2Var.o0.remove(this.a.c);
        }
    }
}
