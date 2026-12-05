package defpackage;

import java.util.AbstractMap;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class v32 implements Iterator {
    public int S;
    public Map.Entry T;
    public final /* synthetic */ AbstractMap V;
    public final /* synthetic */ int R = 0;
    public Map.Entry U = null;

    public v32(xk6 xk6Var) {
        this.V = xk6Var;
        this.T = xk6Var.V.U;
        this.S = xk6Var.U;
    }

    public w32 a() {
        w32 w32Var = (w32) this.T;
        x32 x32Var = (x32) this.V;
        if (w32Var == x32Var.W) {
            throw new NoSuchElementException();
        }
        if (x32Var.V != this.S) {
            throw new ConcurrentModificationException();
        }
        this.T = w32Var.U;
        this.U = w32Var;
        return w32Var;
    }

    public wk6 b() {
        wk6 wk6Var = (wk6) this.T;
        xk6 xk6Var = (xk6) this.V;
        if (wk6Var == xk6Var.V) {
            throw new NoSuchElementException();
        }
        if (xk6Var.U != this.S) {
            throw new ConcurrentModificationException();
        }
        this.T = wk6Var.U;
        this.U = wk6Var;
        return wk6Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.R) {
            case 0:
                return ((w32) this.T) != ((x32) this.V).W;
            default:
                return ((wk6) this.T) != ((xk6) this.V).V;
        }
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.R) {
            case 0:
                return a();
            default:
                return b();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.R) {
            case 0:
                x32 x32Var = (x32) this.V;
                w32 w32Var = (w32) this.U;
                if (w32Var == null) {
                    throw new IllegalStateException();
                }
                x32Var.c(w32Var, true);
                this.U = null;
                this.S = x32Var.V;
                return;
            default:
                xk6 xk6Var = (xk6) this.V;
                wk6 wk6Var = (wk6) this.U;
                if (wk6Var == null) {
                    throw new IllegalStateException();
                }
                xk6Var.b(wk6Var, true);
                this.U = null;
                this.S = xk6Var.U;
                return;
        }
    }

    public v32(x32 x32Var) {
        this.V = x32Var;
        this.T = x32Var.W.U;
        this.S = x32Var.V;
    }
}
