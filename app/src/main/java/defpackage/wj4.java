package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wj4 implements Iterator, a02 {
    public final /* synthetic */ int R;
    public Iterator S;
    public final Object T;

    public wj4(c1 c1Var) {
        this.R = 1;
        this.T = new ArrayList();
        this.S = c1Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.R) {
            case 0:
                break;
        }
        return this.S.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.R) {
            case 0:
                return ((xj4) this.T).b.invoke(this.S.next());
            default:
                Object next = this.S.next();
                ArrayList arrayList = (ArrayList) this.T;
                View view = (View) next;
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                c1 c1Var = viewGroup != null ? new c1(viewGroup, 6) : null;
                if (c1Var == null || !c1Var.hasNext()) {
                    while (!this.S.hasNext() && !arrayList.isEmpty()) {
                        this.S = (Iterator) ic0.b0(arrayList);
                        oc0.I(arrayList);
                    }
                } else {
                    arrayList.add(this.S);
                    this.S = c1Var;
                }
                return next;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.R) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public wj4(xj4 xj4Var) {
        this.R = 0;
        this.T = xj4Var;
        this.S = xj4Var.a.iterator();
    }
}
