package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xy3 implements Iterator {
    public String S;
    public final CharSequence T;
    public final k80 U;
    public int W;
    public final /* synthetic */ qd1 X;
    public int R = 2;
    public int V = 0;

    public xy3(qd1 qd1Var, ne1 ne1Var, CharSequence charSequence) {
        this.X = qd1Var;
        this.U = (k80) ne1Var.T;
        this.W = ne1Var.S;
        this.T = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        k80 k80Var;
        int i = this.R;
        if (i == 4) {
            throw new IllegalStateException();
        }
        int iB = t00.B(i);
        if (iB == 0) {
            return true;
        }
        if (iB == 2) {
            return false;
        }
        this.R = 4;
        int i2 = this.V;
        while (true) {
            int length = this.V;
            if (length == -1) {
                this.R = 3;
                string = null;
                break;
            }
            l80 l80Var = (l80) this.X.S;
            CharSequence charSequence = this.T;
            int length2 = charSequence.length();
            l26.f(length, length2);
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (l80Var.a(charSequence.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = charSequence.length();
                this.V = -1;
            } else {
                this.V = length + 1;
            }
            int i3 = this.V;
            if (i3 != i2) {
                while (true) {
                    k80Var = this.U;
                    if (i2 >= length || !k80Var.a(charSequence.charAt(i2))) {
                        break;
                    }
                    i2++;
                }
                while (length > i2 && k80Var.a(charSequence.charAt(length - 1))) {
                    length--;
                }
                int i4 = this.W;
                if (i4 == 1) {
                    length = charSequence.length();
                    this.V = -1;
                    while (length > i2 && k80Var.a(charSequence.charAt(length - 1))) {
                        length--;
                    }
                } else {
                    this.W = i4 - 1;
                }
                string = charSequence.subSequence(i2, length).toString();
                break;
            }
            int i5 = i3 + 1;
            this.V = i5;
            if (i5 > charSequence.length()) {
                this.V = -1;
            }
        }
        this.S = string;
        if (this.R == 3) {
            return false;
        }
        this.R = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.R = 2;
        String str = this.S;
        this.S = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
