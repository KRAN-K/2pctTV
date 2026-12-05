package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nw1 implements Iterator {
    public static final nw1 R;
    public static final /* synthetic */ nw1[] S;

    static {
        nw1 nw1Var = new nw1("INSTANCE", 0);
        R = nw1Var;
        S = new nw1[]{nw1Var};
    }

    public static nw1 valueOf(String str) {
        return (nw1) Enum.valueOf(nw1.class, str);
    }

    public static nw1[] values() {
        return (nw1[]) S.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new IllegalStateException("no calls to next() since the last call to remove()");
    }
}
