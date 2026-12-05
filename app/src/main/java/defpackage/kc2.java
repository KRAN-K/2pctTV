package defpackage;

import java.io.Serializable;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kc2 {
    public boolean a;
    public boolean b;
    public boolean c;
    public Object d;
    public Object e;
    public Object f;
    public Serializable g;
    public Cloneable h;

    public kc2(wo3 wo3Var, ro3 ro3Var) {
        this.d = wo3Var;
        this.e = ro3Var;
        this.f = new t14(1);
        this.g = new LinkedHashMap();
        this.c = true;
    }

    public void a() {
        wo3 wo3Var = (wo3) this.d;
        if (wo3Var.e().d != r22.S) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.a) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        ((ro3) this.e).invoke();
        wo3Var.e().a(new oe0(this, 2));
        this.a = true;
    }

    public kc2() {
        this.f = ij3.X;
        this.b = true;
        qt1 qt1Var = st1.S;
        this.g = dj3.V;
    }
}
