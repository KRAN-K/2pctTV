package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import com.google.mlkit.common.MlKitException;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class f92 {
    public final TimeInterpolator a;
    public final View b;
    public final int c;
    public final int d;
    public final int e;
    public kn f;

    public f92(View view) {
        this.b = view;
        Context context = view.getContext();
        this.a = o06.d(context, R.attr.motionEasingStandardDecelerateInterpolator, ux2.b(0.0f, 0.0f, 0.0f, 1.0f));
        this.c = o06.c(context, R.attr.motionDurationMedium2, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
        this.d = o06.c(context, R.attr.motionDurationShort3, 150);
        this.e = o06.c(context, R.attr.motionDurationShort2, 100);
    }
}
