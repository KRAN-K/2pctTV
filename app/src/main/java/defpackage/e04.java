package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class e04 extends h2 implements do2, jb1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(e04.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;
    public int d;

    public e04(Object obj) {
        this._state$volatile = obj;
    }

    @Override // defpackage.lb1
    public final Object a(Object obj, sj0 sj0Var) {
        b(obj);
        return pu4.a;
    }

    public final void b(Object obj) {
        int i;
        f04[] f04VarArr;
        y11 y11Var;
        if (obj == null) {
            obj = kj5.a;
        }
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            if (xv1.a(atomicReferenceFieldUpdater.get(this), obj)) {
                return;
            }
            atomicReferenceFieldUpdater.set(this, obj);
            int i2 = this.d;
            if ((i2 & 1) != 0) {
                this.d = i2 + 2;
                return;
            }
            int i3 = i2 + 1;
            this.d = i3;
            f04[] f04VarArr2 = this.a;
            while (true) {
                if (f04VarArr2 != null) {
                    for (f04 f04Var : f04VarArr2) {
                        if (f04Var != null) {
                            AtomicReference atomicReference = f04Var.a;
                            while (true) {
                                Object obj2 = atomicReference.get();
                                if (obj2 == null || obj2 == (y11Var = fk5.b)) {
                                    break;
                                }
                                y11 y11Var2 = fk5.a;
                                if (obj2 != y11Var2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj2, y11Var2)) {
                                            ((f40) obj2).resumeWith(pu4.a);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj2);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj2, y11Var)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj2);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.d;
                    if (i == i3) {
                        this.d = i3 + 1;
                        return;
                    }
                    f04VarArr = this.a;
                }
                f04VarArr2 = f04VarArr;
                i3 = i;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00d0 A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:14:0x003b, B:50:0x00c8, B:52:0x00d0, B:55:0x00d7, B:56:0x00db, B:58:0x00de, B:68:0x00ff, B:71:0x010f, B:72:0x012b, B:78:0x013b, B:75:0x0132, B:77:0x0138, B:60:0x00e4, B:64:0x00eb, B:21:0x0056, B:24:0x0061, B:49:0x00b9), top: B:98:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00de A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:14:0x003b, B:50:0x00c8, B:52:0x00d0, B:55:0x00d7, B:56:0x00db, B:58:0x00de, B:68:0x00ff, B:71:0x010f, B:72:0x012b, B:78:0x013b, B:75:0x0132, B:77:0x0138, B:60:0x00e4, B:64:0x00eb, B:21:0x0056, B:24:0x0061, B:49:0x00b9), top: B:98:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fe A[PHI: r4 r5 r8 r10 r11 r12 r13
  0x00fe: PHI (r4v14 java.lang.Object) = (r4v20 java.lang.Object), (r4v22 java.lang.Object) binds: [B:65:0x00fb, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r5v1 int) = (r5v6 int), (r5v0 int) binds: [B:65:0x00fb, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r8v1 int) = (r8v6 int), (r8v0 int) binds: [B:65:0x00fb, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r10v6 dx1) = (r10v8 dx1), (r10v10 dx1) binds: [B:65:0x00fb, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r11v5 f04) = (r11v7 f04), (r11v10 f04) binds: [B:65:0x00fb, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r12v2 lb1) = (r12v4 lb1), (r12v6 lb1) binds: [B:65:0x00fb, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r13v3 e04) = (r13v5 e04), (r13v8 e04) binds: [B:65:0x00fb, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x010e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x010e -> B:50:0x00c8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // defpackage.jb1
    public final java.lang.Object collect(defpackage.lb1 r18, defpackage.qj0 r19) {
        /*
            Method dump skipped, instruction units count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e04.collect(lb1, qj0):java.lang.Object");
    }
}
