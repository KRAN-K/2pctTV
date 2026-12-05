package defpackage;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;
import org.clipbox.player.tv.widget.TvPanel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class k6 extends ViewOutlineProvider {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k6(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.a) {
            case 0:
                xv1.f(view, "v");
                xv1.f(outline, "o");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((q6) this.b).e(8));
                break;
            case 1:
                h90 h90Var = ((Chip) this.b).V;
                if (h90Var == null) {
                    outline.setAlpha(0.0f);
                } else {
                    h90Var.getOutline(outline);
                }
                break;
            case 2:
                gv3 gv3Var = (gv3) this.b;
                if (gv3Var.c != null && !gv3Var.d.isEmpty()) {
                    RectF rectF = gv3Var.d;
                    outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, gv3Var.g);
                    break;
                }
                break;
            case 3:
                Path path = ((hv3) this.b).e;
                if (!path.isEmpty()) {
                    outline.setPath(path);
                }
                break;
            default:
                xv1.f(view, "view");
                xv1.f(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((TvPanel) this.b).getCornerRadius());
                break;
        }
    }
}
