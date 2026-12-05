package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h4 extends fe implements l4 {
    public final /* synthetic */ k4 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(k4 k4Var, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.U = k4Var;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        i96.b(this, getContentDescription());
        setOnTouchListener(new d4(this, this));
    }

    @Override // defpackage.l4
    public final boolean a() {
        return false;
    }

    @Override // defpackage.l4
    public final boolean b() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.U.n();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            mx0.f(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
