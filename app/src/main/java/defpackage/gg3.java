package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gg3 implements Cloneable {
    public final ut2 R;
    public final dk3 S;
    public final jg3 T;
    public final fg3 U;
    public final AtomicBoolean V;
    public Object W;
    public v51 X;
    public ig3 Y;
    public dy Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public volatile boolean d0;
    public volatile dy e0;
    public volatile ig3 f0;

    public gg3(ut2 ut2Var, dk3 dk3Var) {
        xv1.f(dk3Var, "originalRequest");
        this.R = ut2Var;
        this.S = dk3Var;
        this.T = (jg3) ut2Var.S.S;
        ut2Var.V.getClass();
        fg3 fg3Var = new fg3(this);
        fg3Var.g(ut2Var.n0, TimeUnit.MILLISECONDS);
        this.U = fg3Var;
        this.V = new AtomicBoolean();
        this.c0 = true;
    }

    public static final String a(gg3 gg3Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(gg3Var.d0 ? "canceled " : "");
        sb.append("call");
        sb.append(" to ");
        sb.append(gg3Var.S.a.i());
        return sb.toString();
    }

    public final void b(ig3 ig3Var) {
        byte[] bArr = kw4.a;
        if (this.Y != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.Y = ig3Var;
        ig3Var.p.add(new eg3(this, this.W));
    }

    public final IOException c(IOException iOException) {
        IOException interruptedIOException;
        Socket socketM;
        byte[] bArr = kw4.a;
        ig3 ig3Var = this.Y;
        if (ig3Var != null) {
            synchronized (ig3Var) {
                socketM = m();
            }
            if (this.Y == null) {
                if (socketM != null) {
                    kw4.e(socketM);
                }
            } else if (socketM != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (this.U.i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            xv1.c(interruptedIOException);
        }
        return interruptedIOException;
    }

    public final void cancel() {
        Socket socket;
        if (this.d0) {
            return;
        }
        this.d0 = true;
        dy dyVar = this.e0;
        if (dyVar != null) {
            ((u51) dyVar.d).cancel();
        }
        ig3 ig3Var = this.f0;
        if (ig3Var == null || (socket = ig3Var.c) == null) {
            return;
        }
        kw4.e(socket);
    }

    public final Object clone() {
        return new gg3(this.R, this.S);
    }

    public final void e(sz szVar) {
        dg3 dg3Var;
        if (!this.V.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        yy2 yy2Var = yy2.a;
        this.W = yy2.a.g();
        r74 r74Var = this.R.R;
        dg3 dg3Var2 = new dg3(this, szVar);
        r74Var.getClass();
        synchronized (r74Var) {
            ((ArrayDeque) r74Var.T).add(dg3Var2);
            String str = this.S.a.d;
            Iterator it = ((ArrayDeque) r74Var.U).iterator();
            do {
                if (!it.hasNext()) {
                    Iterator it2 = ((ArrayDeque) r74Var.T).iterator();
                    do {
                        if (!it2.hasNext()) {
                            dg3Var = null;
                            break;
                        }
                        dg3Var = (dg3) it2.next();
                    } while (!xv1.a(dg3Var.T.S.a.d, str));
                } else {
                    dg3Var = (dg3) it.next();
                }
            } while (!xv1.a(dg3Var.T.S.a.d, str));
            if (dg3Var != null) {
                dg3Var2.S = dg3Var.S;
            }
        }
        r74Var.l0();
    }

    public final ul3 g() {
        if (!this.V.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.U.h();
        yy2 yy2Var = yy2.a;
        this.W = yy2.a.g();
        try {
            r74 r74Var = this.R.R;
            synchronized (r74Var) {
                ((ArrayDeque) r74Var.V).add(this);
            }
            ul3 ul3VarI = i();
            r74 r74Var2 = this.R.R;
            r74Var2.I((ArrayDeque) r74Var2.V, this);
            return ul3VarI;
        } catch (Throwable th) {
            r74 r74Var3 = this.R.R;
            r74Var3.I((ArrayDeque) r74Var3.V, this);
            throw th;
        }
    }

    public final void h(boolean z) {
        dy dyVar;
        synchronized (this) {
            if (!this.c0) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (dyVar = this.e0) != null) {
            ((u51) dyVar.d).cancel();
            ((gg3) dyVar.b).j(dyVar, true, true, null);
        }
        this.Z = null;
    }

    public final ul3 i() {
        ArrayList arrayList = new ArrayList();
        oc0.F(this.R.T, arrayList);
        arrayList.add(new gz(this.R, 3));
        arrayList.add(new gz(this.R.a0));
        arrayList.add(new gz(this.R.b0, 0));
        arrayList.add(mg0.b);
        oc0.F(this.R.U, arrayList);
        arrayList.add(new mg0(2));
        dk3 dk3Var = this.S;
        ut2 ut2Var = this.R;
        try {
            try {
                ul3 ul3VarB = new kg3(this, arrayList, 0, null, dk3Var, ut2Var.o0, ut2Var.p0, ut2Var.q0).b(this.S);
                if (this.d0) {
                    kw4.d(ul3VarB);
                    throw new IOException("Canceled");
                }
                l(null);
                return ul3VarB;
            } catch (IOException e) {
                IOException iOExceptionL = l(e);
                xv1.d(iOExceptionL, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionL;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                l(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0020 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0022 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0013, B:17:0x0022, B:19:0x0026, B:20:0x0028, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:14:0x001c), top: B:53:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0026 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0013, B:17:0x0022, B:19:0x0026, B:20:0x0028, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:14:0x001c), top: B:53:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    public final IOException j(dy dyVar, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        xv1.f(dyVar, "exchange");
        if (dyVar.equals(this.e0)) {
            synchronized (this) {
                z3 = false;
                if (z) {
                    try {
                        if (this.a0) {
                            if (z) {
                                this.a0 = false;
                            }
                            if (z2) {
                                this.b0 = false;
                            }
                            z5 = this.a0;
                            if (z5) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (!z5) {
                                z3 = true;
                            }
                            z4 = z3;
                            z3 = z6;
                        } else if (z2 || !this.b0) {
                            z4 = false;
                        } else {
                            if (z) {
                                this.a0 = false;
                            }
                            if (z2) {
                                this.b0 = false;
                            }
                            z5 = this.a0;
                            if (z5 || this.b0) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (!z5 && !this.b0 && !this.c0) {
                                z3 = true;
                            }
                            z4 = z3;
                            z3 = z6;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z2) {
                    }
                    z4 = false;
                }
            }
            if (z3) {
                this.e0 = null;
                ig3 ig3Var = this.Y;
                if (ig3Var != null) {
                    synchronized (ig3Var) {
                        ig3Var.m++;
                    }
                }
            }
            if (z4) {
                return c(iOException);
            }
        }
        return iOException;
    }

    public final IOException l(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.c0) {
                this.c0 = false;
                if (!this.a0 && !this.b0) {
                    z = true;
                }
            }
        }
        return z ? c(iOException) : iOException;
    }

    public final Socket m() {
        ig3 ig3Var = this.Y;
        xv1.c(ig3Var);
        byte[] bArr = kw4.a;
        ArrayList arrayList = ig3Var.p;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            if (xv1.a(((Reference) obj).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            throw new IllegalStateException("Check failed.");
        }
        arrayList.remove(i);
        this.Y = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        ig3Var.q = System.nanoTime();
        jg3 jg3Var = this.T;
        ConcurrentLinkedQueue concurrentLinkedQueue = jg3Var.e;
        l94 l94Var = jg3Var.c;
        byte[] bArr2 = kw4.a;
        if (!ig3Var.j && jg3Var.a != 0) {
            l94Var.c(jg3Var.d, 0L);
            return null;
        }
        ig3Var.j = true;
        concurrentLinkedQueue.remove(ig3Var);
        if (concurrentLinkedQueue.isEmpty()) {
            l94Var.a();
        }
        Socket socket = ig3Var.d;
        xv1.c(socket);
        return socket;
    }
}
