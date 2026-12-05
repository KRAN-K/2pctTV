package defpackage;

import java.io.File;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ga1 extends b1 {
    public final ArrayDeque T;
    public final /* synthetic */ ia1 U;

    public ga1(ia1 ia1Var) {
        this.U = ia1Var;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.T = arrayDeque;
        File file = (File) ia1Var.b;
        if (file.isDirectory()) {
            arrayDeque.push(b(file));
        } else if (file.isFile()) {
            arrayDeque.push(new ea1(file));
        } else {
            this.R = 2;
        }
    }

    @Override // defpackage.b1
    public final void a() {
        File file;
        while (true) {
            ArrayDeque arrayDeque = this.T;
            ha1 ha1Var = (ha1) arrayDeque.peek();
            if (ha1Var == null) {
                file = null;
                break;
            }
            File fileA = ha1Var.a();
            if (fileA == null) {
                arrayDeque.pop();
            } else {
                if (fileA.equals(ha1Var.a) || !fileA.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                    file = fileA;
                    break;
                }
                arrayDeque.push(b(fileA));
            }
        }
        if (file == null) {
            this.R = 2;
        } else {
            this.S = file;
            this.R = 1;
        }
    }

    public final ca1 b(File file) {
        int iOrdinal = ((ja1) this.U.c).ordinal();
        if (iOrdinal == 0) {
            return new fa1(file);
        }
        if (iOrdinal == 1) {
            return new da1(file);
        }
        throw new ke0();
    }
}
