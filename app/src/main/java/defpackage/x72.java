package defpackage;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x72 {
    public int R;
    public int S;
    public int T;
    public Object U;

    public x72() {
        if (n34.R == null) {
            n34.R = new n34();
        }
    }

    public int a(int i) {
        if (i < this.T) {
            return ((ByteBuffer) this.U).getShort(this.S + i);
        }
        return 0;
    }

    public void b() {
        if (((y72) this.U).Y != this.T) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object c(View view);

    public abstract void d(View view, Object obj);

    public void e() {
        while (true) {
            int i = this.R;
            y72 y72Var = (y72) this.U;
            if (i >= y72Var.W || y72Var.T[i] >= 0) {
                return;
            } else {
                this.R = i + 1;
            }
        }
    }

    public void f(View view, Object obj) {
        Object tag;
        o2 o2Var;
        if (Build.VERSION.SDK_INT >= this.S) {
            d(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.S) {
            tag = c(view);
        } else {
            tag = view.getTag(this.R);
            if (!((Class) this.U).isInstance(tag)) {
                tag = null;
            }
        }
        if (g(tag, obj)) {
            View.AccessibilityDelegate accessibilityDelegateD = zz4.d(view);
            if (accessibilityDelegateD == null) {
                o2Var = null;
            } else {
                o2Var = accessibilityDelegateD instanceof n2 ? ((n2) accessibilityDelegateD).a : new o2(accessibilityDelegateD);
            }
            if (o2Var == null) {
                o2Var = new o2();
            }
            zz4.m(view, o2Var);
            view.setTag(this.R, obj);
            zz4.h(this.T, view);
        }
    }

    public abstract boolean g(Object obj, Object obj2);

    public boolean hasNext() {
        return this.R < ((y72) this.U).W;
    }

    public void remove() {
        y72 y72Var = (y72) this.U;
        b();
        if (this.S == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        y72Var.c();
        y72Var.n(this.S);
        this.S = -1;
        this.T = y72Var.Y;
    }
}
