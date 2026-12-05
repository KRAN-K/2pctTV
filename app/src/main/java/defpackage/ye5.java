package defpackage;

import android.os.Build;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ye5 implements Iterator {
    public String R;
    public int S;
    public int T;
    public int U;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2 = this.S;
        if (i2 == 4) {
            throw new IllegalStateException();
        }
        int i3 = i2 - 1;
        String string = null;
        if (i2 == 0) {
            throw null;
        }
        if (i3 == 0) {
            return true;
        }
        if (i3 != 2) {
            this.S = 4;
            String str = Build.FINGERPRINT;
            int i4 = this.T;
            while (true) {
                int length = this.T;
                if (length == -1) {
                    this.S = 3;
                    break;
                }
                int length2 = str.length();
                rh5.d(length, length2);
                while (true) {
                    if (length >= length2) {
                        length = -1;
                        break;
                    }
                    if (str.charAt(length) == ':') {
                        break;
                    }
                    length++;
                }
                if (length == -1) {
                    length = str.length();
                    this.T = -1;
                    i = -1;
                } else {
                    i = length + 1;
                    this.T = i;
                }
                if (i != i4) {
                    if (i4 < length) {
                        str.charAt(i4);
                    }
                    if (i4 < length) {
                        str.charAt(length - 1);
                    }
                    int i5 = this.U;
                    if (i5 == 1) {
                        length = str.length();
                        this.T = -1;
                        if (length > i4) {
                            str.charAt(length - 1);
                        }
                    } else {
                        this.U = i5 - 1;
                    }
                    string = str.subSequence(i4, length).toString();
                    break;
                }
                int i6 = i + 1;
                this.T = i6;
                if (i6 > str.length()) {
                    this.T = -1;
                }
            }
            this.R = string;
            if (this.S != 3) {
                this.S = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.S = 2;
        String str = this.R;
        this.R = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
