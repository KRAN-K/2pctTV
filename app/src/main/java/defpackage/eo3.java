package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class eo3 extends fo3 implements Iterator {
    public do3 R;
    public boolean S = true;
    public final /* synthetic */ go3 T;

    public eo3(go3 go3Var) {
        this.T = go3Var;
    }

    @Override // defpackage.fo3
    public final void a(do3 do3Var) {
        do3 do3Var2 = this.R;
        if (do3Var == do3Var2) {
            do3 do3Var3 = do3Var2.U;
            this.R = do3Var3;
            this.S = do3Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.S) {
            return this.T.R != null;
        }
        do3 do3Var = this.R;
        return (do3Var == null || do3Var.T == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.S) {
            this.S = false;
            this.R = this.T.R;
        } else {
            do3 do3Var = this.R;
            this.R = do3Var != null ? do3Var.T : null;
        }
        return this.R;
    }
}
