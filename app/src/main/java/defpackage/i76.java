package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class i76 {
    public static final ExecutorService a(boolean z) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new jg0(z));
        xv1.e(executorServiceNewFixedThreadPool, "newFixedThreadPool(\n    …)),\n        factory\n    )");
        return executorServiceNewFixedThreadPool;
    }

    public static ky1 b(jz1 jz1Var) {
        boolean z;
        try {
            try {
                jz1Var.b0();
                z = false;
                try {
                    return (ky1) et4.z.read(jz1Var);
                } catch (EOFException e) {
                    e = e;
                    if (z) {
                        return xy1.R;
                    }
                    throw new ry1(e);
                }
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
        } catch (u72 e3) {
            throw new ry1(e3);
        } catch (IOException e4) {
            throw new ry1(e4);
        } catch (NumberFormatException e5) {
            throw new ry1(e5);
        }
    }
}
