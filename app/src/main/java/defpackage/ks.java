package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ks {
    public sa a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;

    public /* synthetic */ ks(int i, View view) {
        this.b = i;
        this.c = view;
    }

    public final void a(Drawable drawable) {
        switch (this.b) {
            case 0:
                ls lsVar = (ls) this.c;
                lsVar.setIndeterminate(false);
                lsVar.a(lsVar.S);
                break;
            case 1:
                ls lsVar2 = (ls) this.c;
                if (!lsVar2.W) {
                    lsVar2.setVisibility(lsVar2.a0);
                }
                break;
            default:
                ColorStateList colorStateList = ((x92) this.c).i0;
                if (colorStateList != null) {
                    mx0.h(drawable, colorStateList);
                }
                break;
        }
    }

    public void b(Drawable drawable) {
        switch (this.b) {
            case 2:
                x92 x92Var = (x92) this.c;
                ColorStateList colorStateList = x92Var.i0;
                if (colorStateList != null) {
                    mx0.g(drawable, colorStateList.getColorForState(x92Var.m0, colorStateList.getDefaultColor()));
                }
                break;
        }
    }

    public final void c(Drawable drawable) {
    }
}
