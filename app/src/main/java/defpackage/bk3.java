package defpackage;

import java.math.RoundingMode;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class bk3 {
    public final mc1 R;
    public final st1 S;
    public final long T;
    public final List U;
    public final List V;
    public final List W;
    public final sf3 X;

    public bk3(mc1 mc1Var, List list, jr3 jr3Var, List list2, List list3, List list4) {
        r26.c(!list.isEmpty());
        this.R = mc1Var;
        this.S = st1.m(list);
        this.U = list2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list2);
        this.V = list3;
        this.W = list4;
        this.X = jr3Var.a(this);
        long j = jr3Var.c;
        long j2 = jr3Var.b;
        int i = lw4.a;
        this.T = lw4.Y(j, 1000000L, j2, RoundingMode.FLOOR);
    }

    public abstract String b();

    public abstract km0 d();

    public abstract sf3 e();
}
