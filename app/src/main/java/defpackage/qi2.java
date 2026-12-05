package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qi2 implements xi2 {
    public final /* synthetic */ int R;
    public final /* synthetic */ xi2 S;

    public /* synthetic */ qi2(xi2 xi2Var, int i) {
        this.R = i;
        this.S = xi2Var;
    }

    @Override // defpackage.xi2
    public final Object m(ih2 ih2Var, final gg2 gg2Var, final int i) {
        switch (this.R) {
            case 0:
                if (ih2Var != null) {
                    throw new ClassCastException();
                }
                final int i2 = 0;
                yi2.B0(null, gg2Var, i, this.S, new ri0() { // from class: ri2
                    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
                    @Override // defpackage.ri0
                    public final void accept(Object obj) {
                        m22 m22Var;
                        m22 m22Var2;
                        tt3 tt3Var;
                        int i3 = i2;
                        int i4 = i;
                        gg2 gg2Var2 = gg2Var;
                        switch (i3) {
                            case 0:
                                try {
                                    m22Var2 = (m22) ((s42) obj).get();
                                    r26.e(m22Var2, "LibraryResult must not be null");
                                } catch (InterruptedException e) {
                                    e = e;
                                    qi5.h("Library operation failed", e);
                                    String str = m22.d;
                                    nt3 nt3Var = new nt3(-1, Bundle.EMPTY, "no error message provided");
                                    m22Var = new m22(nt3Var.a, SystemClock.elapsedRealtime(), nt3Var);
                                    m22Var2 = m22Var;
                                } catch (CancellationException e2) {
                                    qi5.h("Library operation cancelled", e2);
                                    String str2 = m22.d;
                                    nt3 nt3Var2 = new nt3(1, Bundle.EMPTY, "no error message provided");
                                    m22Var = new m22(nt3Var2.a, SystemClock.elapsedRealtime(), nt3Var2);
                                    m22Var2 = m22Var;
                                } catch (ExecutionException e3) {
                                    e = e3;
                                    qi5.h("Library operation failed", e);
                                    String str3 = m22.d;
                                    nt3 nt3Var3 = new nt3(-1, Bundle.EMPTY, "no error message provided");
                                    m22Var = new m22(nt3Var3.a, SystemClock.elapsedRealtime(), nt3Var3);
                                    m22Var2 = m22Var;
                                }
                                try {
                                    fg2 fg2Var = gg2Var2.d;
                                    r26.h(fg2Var);
                                    fg2Var.d(i4, m22Var2);
                                } catch (RemoteException e4) {
                                    qi5.h("Failed to send result to browser " + gg2Var2, e4);
                                    return;
                                }
                                break;
                            default:
                                try {
                                    tt3Var = (tt3) ((s42) obj).get();
                                    r26.e(tt3Var, "SessionResult must not be null");
                                } catch (InterruptedException e5) {
                                    e = e5;
                                    qi5.h("Session operation failed", e);
                                    tt3Var = new tt3(e.getCause() instanceof UnsupportedOperationException ? -6 : -1);
                                } catch (CancellationException e6) {
                                    qi5.h("Session operation cancelled", e6);
                                    tt3Var = new tt3(1);
                                } catch (ExecutionException e7) {
                                    e = e7;
                                    qi5.h("Session operation failed", e);
                                    tt3Var = new tt3(e.getCause() instanceof UnsupportedOperationException ? -6 : -1);
                                }
                                yi2.H0(gg2Var2, i4, tt3Var);
                                break;
                        }
                    }
                });
                throw null;
            default:
                final int i3 = 1;
                return yi2.B0(ih2Var, gg2Var, i, this.S, new ri0() { // from class: ri2
                    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
                    @Override // defpackage.ri0
                    public final void accept(Object obj) {
                        m22 m22Var;
                        m22 m22Var2;
                        tt3 tt3Var;
                        int i4 = i3;
                        int i5 = i;
                        gg2 gg2Var2 = gg2Var;
                        switch (i4) {
                            case 0:
                                try {
                                    m22Var2 = (m22) ((s42) obj).get();
                                    r26.e(m22Var2, "LibraryResult must not be null");
                                } catch (InterruptedException e) {
                                    e = e;
                                    qi5.h("Library operation failed", e);
                                    String str3 = m22.d;
                                    nt3 nt3Var3 = new nt3(-1, Bundle.EMPTY, "no error message provided");
                                    m22Var = new m22(nt3Var3.a, SystemClock.elapsedRealtime(), nt3Var3);
                                    m22Var2 = m22Var;
                                } catch (CancellationException e2) {
                                    qi5.h("Library operation cancelled", e2);
                                    String str2 = m22.d;
                                    nt3 nt3Var2 = new nt3(1, Bundle.EMPTY, "no error message provided");
                                    m22Var = new m22(nt3Var2.a, SystemClock.elapsedRealtime(), nt3Var2);
                                    m22Var2 = m22Var;
                                } catch (ExecutionException e3) {
                                    e = e3;
                                    qi5.h("Library operation failed", e);
                                    String str4 = m22.d;
                                    nt3 nt3Var4 = new nt3(-1, Bundle.EMPTY, "no error message provided");
                                    m22Var = new m22(nt3Var4.a, SystemClock.elapsedRealtime(), nt3Var4);
                                    m22Var2 = m22Var;
                                }
                                try {
                                    fg2 fg2Var = gg2Var2.d;
                                    r26.h(fg2Var);
                                    fg2Var.d(i5, m22Var2);
                                } catch (RemoteException e4) {
                                    qi5.h("Failed to send result to browser " + gg2Var2, e4);
                                    return;
                                }
                                break;
                            default:
                                try {
                                    tt3Var = (tt3) ((s42) obj).get();
                                    r26.e(tt3Var, "SessionResult must not be null");
                                } catch (InterruptedException e5) {
                                    e = e5;
                                    qi5.h("Session operation failed", e);
                                    tt3Var = new tt3(e.getCause() instanceof UnsupportedOperationException ? -6 : -1);
                                } catch (CancellationException e6) {
                                    qi5.h("Session operation cancelled", e6);
                                    tt3Var = new tt3(1);
                                } catch (ExecutionException e7) {
                                    e = e7;
                                    qi5.h("Session operation failed", e);
                                    tt3Var = new tt3(e.getCause() instanceof UnsupportedOperationException ? -6 : -1);
                                }
                                yi2.H0(gg2Var2, i5, tt3Var);
                                break;
                        }
                    }
                });
        }
    }
}
