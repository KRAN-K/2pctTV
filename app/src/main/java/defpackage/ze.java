package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ze extends h56 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ WeakReference c;
    public final /* synthetic */ ef d;

    public ze(ef efVar, int i, int i2, WeakReference weakReference) {
        this.d = efVar;
        this.a = i;
        this.b = i2;
        this.c = weakReference;
    }

    @Override // defpackage.h56
    public final void g(Typeface typeface) {
        int i;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.a) != -1) {
            typeface = df.a(typeface, i, (this.b & 2) != 0);
        }
        ef efVar = this.d;
        if (efVar.m) {
            efVar.l = typeface;
            TextView textView = (TextView) this.c.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new af(textView, typeface, efVar.j, 0));
                } else {
                    textView.setTypeface(typeface, efVar.j);
                }
            }
        }
    }

    @Override // defpackage.h56
    public final void f(int i) {
    }
}
