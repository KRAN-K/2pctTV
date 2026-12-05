package androidx.mediarouter.app;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h implements View.OnClickListener {
    public final /* synthetic */ MediaRouteExpandCollapseButton R;

    public h(MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton) {
        this.R = mediaRouteExpandCollapseButton;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = this.R;
        boolean z = mediaRouteExpandCollapseButton.b0;
        mediaRouteExpandCollapseButton.b0 = !z;
        if (z) {
            mediaRouteExpandCollapseButton.setImageDrawable(mediaRouteExpandCollapseButton.V);
            mediaRouteExpandCollapseButton.V.start();
            mediaRouteExpandCollapseButton.setContentDescription(mediaRouteExpandCollapseButton.W);
        } else {
            mediaRouteExpandCollapseButton.setImageDrawable(mediaRouteExpandCollapseButton.U);
            mediaRouteExpandCollapseButton.U.start();
            mediaRouteExpandCollapseButton.setContentDescription(mediaRouteExpandCollapseButton.a0);
        }
        View.OnClickListener onClickListener = mediaRouteExpandCollapseButton.c0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
