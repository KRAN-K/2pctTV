package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vd5 {
    public final Context a;
    public final String b;
    public final gh5 c;
    public final w50 d;
    public final zg5 e;

    public vd5(Context context, w50 w50Var, zg5 zg5Var) {
        String strH;
        ArrayList arrayList = w50Var.S;
        String str = w50Var.R;
        if (Collections.unmodifiableList(arrayList).isEmpty()) {
            strH = h66.b(str);
        } else {
            List listUnmodifiableList = Collections.unmodifiableList(w50Var.S);
            if (str == null) {
                throw new IllegalArgumentException("applicationId cannot be null");
            }
            if (listUnmodifiableList == null) {
                throw new IllegalArgumentException("namespaces cannot be null");
            }
            strH = rt0.H(new rt0(str, listUnmodifiableList, 22));
        }
        this.c = new gh5(this);
        this.a = context.getApplicationContext();
        k26.d(strH);
        this.b = strH;
        this.d = w50Var;
        this.e = zg5Var;
    }
}
