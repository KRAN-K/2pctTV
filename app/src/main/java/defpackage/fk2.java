package defpackage;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fk2 extends FrameLayout implements ec0 {
    public final CollapsibleActionView R;

    /* JADX WARN: Multi-variable type inference failed */
    public fk2(View view) {
        super(view.getContext());
        this.R = (CollapsibleActionView) view;
        addView(view);
    }
}
