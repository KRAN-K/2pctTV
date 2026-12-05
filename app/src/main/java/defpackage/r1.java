package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r1 extends j1 implements ListIterator {
    public final /* synthetic */ s1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(s1 s1Var) {
        super(s1Var);
        this.V = s1Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        s1 s1Var = this.V;
        boolean zIsEmpty = s1Var.isEmpty();
        b().add(obj);
        s1Var.W.V++;
        if (zIsEmpty) {
            s1Var.d();
        }
    }

    public final ListIterator b() {
        a();
        return (ListIterator) this.S;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(s1 s1Var, int i) {
        super(s1Var, ((List) s1Var.S).listIterator(i));
        this.V = s1Var;
    }
}
