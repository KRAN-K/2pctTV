package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.ed0;
import defpackage.kk5;
import defpackage.tf2;
import defpackage.vf2;
import java.util.ArrayList;
import java.util.HashSet;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c extends ArrayAdapter {
    public final float R;
    public final /* synthetic */ d S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Context context, ArrayList arrayList) {
        super(context, 0, arrayList);
        this.S = dVar;
        this.R = kk5.f(context);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a9  */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z;
        d dVar = this.S;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mr_controller_volume_item, viewGroup, false);
        } else {
            d.p(dVar.F0, (LinearLayout) view.findViewById(R.id.volume_item_container));
            View viewFindViewById = view.findViewById(R.id.mr_volume_item_icon);
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            int i2 = dVar.E0;
            layoutParams.width = i2;
            layoutParams.height = i2;
            viewFindViewById.setLayoutParams(layoutParams);
        }
        tf2 tf2Var = (tf2) getItem(i);
        if (tf2Var != null) {
            boolean z2 = tf2Var.g;
            TextView textView = (TextView) view.findViewById(R.id.mr_name);
            textView.setEnabled(z2);
            textView.setText(tf2Var.d);
            MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) view.findViewById(R.id.mr_volume_slider);
            Context context = viewGroup.getContext();
            OverlayListView overlayListView = dVar.v0;
            int iE = kk5.e(context);
            if (Color.alpha(iE) != 255) {
                iE = ed0.f(iE, ((Integer) overlayListView.getTag()).intValue());
            }
            mediaRouteVolumeSlider.a(iE, iE);
            mediaRouteVolumeSlider.setTag(tf2Var);
            dVar.I0.put(tf2Var, mediaRouteVolumeSlider);
            mediaRouteVolumeSlider.b(!z2);
            mediaRouteVolumeSlider.setEnabled(z2);
            if (z2) {
                if (dVar.p0) {
                    if (((!tf2Var.e() || vf2.h()) ? tf2Var.n : 0) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    mediaRouteVolumeSlider.setMax(tf2Var.p);
                    mediaRouteVolumeSlider.setProgress(tf2Var.o);
                    mediaRouteVolumeSlider.setOnSeekBarChangeListener(dVar.C0);
                } else {
                    mediaRouteVolumeSlider.setMax(100);
                    mediaRouteVolumeSlider.setProgress(100);
                    mediaRouteVolumeSlider.setEnabled(false);
                }
            }
            ((ImageView) view.findViewById(R.id.mr_volume_item_icon)).setAlpha(z2 ? 255 : (int) (this.R * 255.0f));
            ((LinearLayout) view.findViewById(R.id.volume_item_container)).setVisibility(dVar.A0.contains(tf2Var) ? 4 : 0);
            HashSet hashSet = dVar.y0;
            if (hashSet != null && hashSet.contains(tf2Var)) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                alphaAnimation.setDuration(0L);
                alphaAnimation.setFillEnabled(true);
                alphaAnimation.setFillAfter(true);
                view.clearAnimation();
                view.startAnimation(alphaAnimation);
            }
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        return false;
    }
}
