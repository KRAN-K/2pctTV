package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class c1 implements Iterator, a02 {
    public final /* synthetic */ int R;
    public int S;
    public final Object T;

    public /* synthetic */ c1(Object obj, int i) {
        this.R = i;
        this.T = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.R) {
            case 0:
                return this.S < ((f1) this.T).d();
            case 1:
                return this.S < ((Object[]) this.T).length;
            case 2:
                return this.S < ((byte[]) this.T).length;
            case 3:
                return this.S < ((int[]) this.T).length;
            case 4:
                return this.S < ((long[]) this.T).length;
            case 5:
                return this.S < ((short[]) this.T).length;
            default:
                return this.S < ((ViewGroup) this.T).getChildCount();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.R) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                f1 f1Var = (f1) this.T;
                int i = this.S;
                this.S = i + 1;
                return f1Var.get(i);
            case 1:
                try {
                    Object[] objArr = (Object[]) this.T;
                    int i2 = this.S;
                    this.S = i2 + 1;
                    return objArr[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.S--;
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i3 = this.S;
                byte[] bArr = (byte[]) this.T;
                if (i3 >= bArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.S));
                }
                this.S = i3 + 1;
                return new qt4(bArr[i3]);
            case 3:
                int i4 = this.S;
                int[] iArr = (int[]) this.T;
                if (i4 >= iArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.S));
                }
                this.S = i4 + 1;
                return new vt4(iArr[i4]);
            case 4:
                int i5 = this.S;
                long[] jArr = (long[]) this.T;
                if (i5 >= jArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.S));
                }
                this.S = i5 + 1;
                return new au4(jArr[i5]);
            case 5:
                int i6 = this.S;
                short[] sArr = (short[]) this.T;
                if (i6 >= sArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.S));
                }
                this.S = i6 + 1;
                return new fu4(sArr[i6]);
            default:
                ViewGroup viewGroup = (ViewGroup) this.T;
                int i7 = this.S;
                this.S = i7 + 1;
                View childAt = viewGroup.getChildAt(i7);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.R) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 5:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                ViewGroup viewGroup = (ViewGroup) this.T;
                int i = this.S - 1;
                this.S = i;
                viewGroup.removeViewAt(i);
                return;
        }
    }

    public c1(Object[] objArr) {
        this.R = 1;
        xv1.f(objArr, "array");
        this.T = objArr;
    }
}
