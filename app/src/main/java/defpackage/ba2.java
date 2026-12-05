package defpackage;

import android.R;
import android.content.res.ColorStateList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ba2 extends ie {
    public static final int[][] a0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList V;
    public boolean W;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.V == null) {
            int iB = sj5.b(org.clipbox.player.R.attr.colorControlActivated, this);
            int iB2 = sj5.b(org.clipbox.player.R.attr.colorOnSurface, this);
            int iB3 = sj5.b(org.clipbox.player.R.attr.colorSurface, this);
            this.V = new ColorStateList(a0, new int[]{sj5.f(iB3, 1.0f, iB), sj5.f(iB3, 0.54f, iB2), sj5.f(iB3, 0.38f, iB2), sj5.f(iB3, 0.38f, iB2)});
        }
        return this.V;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.W && wf0.a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.W = z;
        if (z) {
            wf0.c(this, getMaterialThemeColorsTintList());
        } else {
            wf0.c(this, null);
        }
    }
}
