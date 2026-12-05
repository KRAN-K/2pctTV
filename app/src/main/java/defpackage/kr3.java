package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kr3 {
    public static final cr3 a = new cr3(new byte[0], 0, 0, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(cr3 cr3Var) {
        xv1.f(cr3Var, "segment");
        if (cr3Var.f != null || cr3Var.g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (cr3Var.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        cr3 cr3Var2 = a;
        cr3 cr3Var3 = (cr3) atomicReference.getAndSet(cr3Var2);
        if (cr3Var3 == cr3Var2) {
            return;
        }
        int i = cr3Var3 != null ? cr3Var3.c : 0;
        if (i >= 65536) {
            atomicReference.set(cr3Var3);
            return;
        }
        cr3Var.f = cr3Var3;
        cr3Var.b = 0;
        cr3Var.c = i + 8192;
        atomicReference.set(cr3Var);
    }

    public static final cr3 b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        cr3 cr3Var = a;
        cr3 cr3Var2 = (cr3) atomicReference.getAndSet(cr3Var);
        if (cr3Var2 == cr3Var) {
            return new cr3();
        }
        if (cr3Var2 == null) {
            atomicReference.set(null);
            return new cr3();
        }
        atomicReference.set(cr3Var2.f);
        cr3Var2.f = null;
        cr3Var2.c = 0;
        return cr3Var2;
    }
}
