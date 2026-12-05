package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u94 extends v86 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ TextPaint b;
    public final /* synthetic */ v86 c;
    public final /* synthetic */ v94 d;

    public u94(v94 v94Var, Context context, TextPaint textPaint, v86 v86Var) {
        this.d = v94Var;
        this.a = context;
        this.b = textPaint;
        this.c = v86Var;
    }

    @Override // defpackage.v86
    public final void a(int i) {
        this.c.a(i);
    }

    @Override // defpackage.v86
    public final void b(Typeface typeface, boolean z) {
        this.d.g(this.a, this.b, typeface);
        this.c.b(typeface, z);
    }
}
