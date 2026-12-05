package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qh1 extends ContextWrapper {
    public static final ah1 i;
    public final b96 a;
    public final m41 b;
    public final gl0 c;
    public final List d;
    public final tg e;
    public final t31 f;
    public final int g;
    public sk3 h;

    static {
        ah1 ah1Var = new ah1();
        ah1Var.R = qq2.a;
        i = ah1Var;
    }

    public qh1(Context context, b96 b96Var, m41 m41Var, gl0 gl0Var, tg tgVar, List list, t31 t31Var) {
        super(context.getApplicationContext());
        this.a = b96Var;
        this.b = m41Var;
        this.c = gl0Var;
        this.d = list;
        this.e = tgVar;
        this.f = t31Var;
        this.g = 4;
    }
}
