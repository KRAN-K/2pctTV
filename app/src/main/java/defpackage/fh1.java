package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.a;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fh1 implements rj4 {
    public final rj4 b;

    public fh1(rj4 rj4Var) {
        j26.c(rj4Var, "Argument must not be null");
        this.b = rj4Var;
    }

    @Override // defpackage.rj4
    public final al3 a(Context context, al3 al3Var, int i, int i2) {
        dh1 dh1Var = (dh1) al3Var.get();
        al3 kuVar = new ku(a.b(context).R, ((kh1) dh1Var.R.b).l);
        rj4 rj4Var = this.b;
        al3 al3VarA = rj4Var.a(context, kuVar, i, i2);
        if (!kuVar.equals(al3VarA)) {
            kuVar.b();
        }
        ((kh1) dh1Var.R.b).c(rj4Var, (Bitmap) al3VarA.get());
        return al3Var;
    }

    @Override // defpackage.h02
    public final void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // defpackage.h02
    public final boolean equals(Object obj) {
        if (obj instanceof fh1) {
            return this.b.equals(((fh1) obj).b);
        }
        return false;
    }

    @Override // defpackage.h02
    public final int hashCode() {
        return this.b.hashCode();
    }
}
