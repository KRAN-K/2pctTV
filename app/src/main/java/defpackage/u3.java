package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class u3 extends ViewOutlineProvider {
    public final /* synthetic */ int a;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.a) {
            case 0:
                xv1.f(view, "view");
                xv1.f(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), view.getWidth() * 0.18f);
                break;
            case 1:
                xv1.f(view, "view");
                xv1.f(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), view.getWidth() * 0.2f);
                break;
            default:
                xv1.f(view, "view");
                xv1.f(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), view.getWidth() * 0.2f);
                break;
        }
    }
}
