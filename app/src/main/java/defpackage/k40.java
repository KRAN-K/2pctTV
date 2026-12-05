package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class k40 extends ie0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(k40.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public k40(f40 f40Var, Throwable th, boolean z) {
        if (th == null) {
            th = new CancellationException("Continuation " + f40Var + " was cancelled normally");
        }
        super(z, th);
        this._resumed$volatile = 0;
    }
}
