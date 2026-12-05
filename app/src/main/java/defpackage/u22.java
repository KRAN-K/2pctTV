package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u22 implements c32, k10 {
    public final d32 S;
    public final r30 T;
    public final Object R = new Object();
    public boolean U = false;

    public u22(d32 d32Var, r30 r30Var) {
        this.S = d32Var;
        this.T = r30Var;
        if (d32Var.e().d.compareTo(r22.U) >= 0) {
            r30Var.d();
        } else {
            r30Var.s();
        }
        d32Var.e().a(this);
    }

    @Override // defpackage.k10
    public final v20 a() {
        return this.T.h0;
    }

    public final List b() {
        List listUnmodifiableList;
        synchronized (this.R) {
            listUnmodifiableList = Collections.unmodifiableList(this.T.w());
        }
        return listUnmodifiableList;
    }

    public final void h() {
        synchronized (this.R) {
            try {
                if (this.U) {
                    return;
                }
                onStop(this.S);
                this.U = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        synchronized (this.R) {
            try {
                if (this.U) {
                    this.U = false;
                    if (this.S.e().d.compareTo(r22.U) >= 0) {
                        onStart(this.S);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @ru2(q22.ON_DESTROY)
    public void onDestroy(d32 d32Var) {
        synchronized (this.R) {
            r30 r30Var = this.T;
            r30Var.z((ArrayList) r30Var.w());
        }
    }

    @ru2(q22.ON_PAUSE)
    public void onPause(d32 d32Var) {
        this.T.R.i(false);
    }

    @ru2(q22.ON_RESUME)
    public void onResume(d32 d32Var) {
        this.T.R.i(true);
    }

    @ru2(q22.ON_START)
    public void onStart(d32 d32Var) {
        synchronized (this.R) {
            try {
                if (!this.U) {
                    this.T.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @ru2(q22.ON_STOP)
    public void onStop(d32 d32Var) {
        synchronized (this.R) {
            try {
                if (!this.U) {
                    this.T.s();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
