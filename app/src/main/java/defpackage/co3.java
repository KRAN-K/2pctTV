package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class co3 extends fo3 implements Iterator {
    public do3 R;
    public do3 S;
    public final /* synthetic */ int T;

    public co3(do3 do3Var, do3 do3Var2, int i) {
        this.T = i;
        this.R = do3Var2;
        this.S = do3Var;
    }

    @Override // defpackage.fo3
    public final void a(do3 do3Var) {
        do3 do3Var2;
        do3 do3VarB = null;
        if (this.R == do3Var && do3Var == this.S) {
            this.S = null;
            this.R = null;
        }
        do3 do3Var3 = this.R;
        if (do3Var3 == do3Var) {
            switch (this.T) {
                case 0:
                    do3Var2 = do3Var3.U;
                    break;
                default:
                    do3Var2 = do3Var3.T;
                    break;
            }
            this.R = do3Var2;
        }
        do3 do3Var4 = this.S;
        if (do3Var4 == do3Var) {
            do3 do3Var5 = this.R;
            if (do3Var4 != do3Var5 && do3Var5 != null) {
                do3VarB = b(do3Var4);
            }
            this.S = do3VarB;
        }
    }

    public final do3 b(do3 do3Var) {
        switch (this.T) {
            case 0:
                return do3Var.T;
            default:
                return do3Var.U;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.S != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        do3 do3Var = this.S;
        do3 do3Var2 = this.R;
        this.S = (do3Var == do3Var2 || do3Var2 == null) ? null : b(do3Var);
        return do3Var;
    }
}
