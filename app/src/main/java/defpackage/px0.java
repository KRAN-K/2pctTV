package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.a;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class px0 implements rj4 {
    public final rj4 b;
    public final boolean c;

    public px0(rj4 rj4Var, boolean z) {
        this.b = rj4Var;
        this.c = z;
    }

    @Override // defpackage.rj4
    public final al3 a(Context context, al3 al3Var, int i, int i2) {
        ju juVar = a.b(context).R;
        Drawable drawable = (Drawable) al3Var.get();
        ku kuVarC = a85.c(juVar, drawable, i, i2);
        if (kuVarC != null) {
            al3 al3VarA = this.b.a(context, kuVarC, i, i2);
            if (!al3VarA.equals(kuVarC)) {
                return new ku(context.getResources(), al3VarA);
            }
            al3VarA.b();
            return al3Var;
        }
        if (!this.c) {
            return al3Var;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // defpackage.h02
    public final void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // defpackage.h02
    public final boolean equals(Object obj) {
        if (obj instanceof px0) {
            return this.b.equals(((px0) obj).b);
        }
        return false;
    }

    @Override // defpackage.h02
    public final int hashCode() {
        return this.b.hashCode();
    }
}
