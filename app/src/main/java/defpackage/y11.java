package defpackage;

import android.text.TextUtils;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y11 implements x11, sz {
    public final /* synthetic */ int R;
    public final String S;

    public /* synthetic */ y11(String str, int i) {
        this.R = i;
        this.S = str;
    }

    public void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) this.S);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.x11
    public boolean g(CharSequence charSequence, int i, int i2, nt4 nt4Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.S)) {
            return true;
        }
        nt4Var.c = (nt4Var.c & 3) | 4;
        return false;
    }

    @Override // defpackage.sz
    public void r(gg3 gg3Var, ul3 ul3Var) {
        Object objA;
        rx rxVarN;
        sk1 sk1Var = ul3Var.W;
        try {
            try {
                wl3 wl3Var = ul3Var.X;
                if (wl3Var == null || (rxVarN = wl3Var.n()) == null) {
                    objA = "";
                } else {
                    rxVarN.F(8388609L);
                    if (rxVarN.b().S > 8388608) {
                        throw new IllegalStateException("too large");
                    }
                    objA = rxVarN.b().L();
                }
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            Throwable thA = em3.a(objA);
            String str = this.S;
            if (thA != null) {
                s73.a(str, "read: " + thA.getMessage());
                ul3Var.close();
                return;
            }
            String str2 = (String) objA;
            tw1 tw1Var = new tw1();
            Comparator comparator = String.CASE_INSENSITIVE_ORDER;
            xv1.e(comparator, "CASE_INSENSITIVE_ORDER");
            TreeSet treeSet = new TreeSet(comparator);
            int size = sk1Var.size();
            for (int i = 0; i < size; i++) {
                treeSet.add(sk1Var.e(i));
            }
            Set<String> setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
            xv1.e(setUnmodifiableSet, "unmodifiableSet(result)");
            for (String str3 : setUnmodifiableSet) {
                xv1.f(str3, "name");
                tw1Var.y(ic0.a0(sk1Var.i(str3), ", ", null, null, null, 62), str3);
            }
            tw1 tw1Var2 = new tw1();
            tw1Var2.y(Integer.valueOf(ul3Var.U), "status");
            tw1Var2.y(ul3Var.T, "statusText");
            tw1Var2.y(ul3Var.R.a.i, "url");
            tw1Var2.z("redirected", ul3Var.a0 != null);
            tw1Var2.y(tw1Var, "headers");
            tw1Var2.y(str2, "body");
            y73 y73Var = y73.a;
            y73.b.post(new y7("__cbFetchDone(" + tw1.C(str) + "," + tw1.C(tw1Var2.toString()) + ")", 2));
            ul3Var.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                s66.a(ul3Var, th2);
                throw th3;
            }
        }
    }

    public String toString() {
        switch (this.R) {
            case 4:
                return "<" + this.S + '>';
            default:
                return super.toString();
        }
    }

    @Override // defpackage.sz
    public void x(gg3 gg3Var, IOException iOException) {
        s73.a(this.S, iOException.getClass().getSimpleName());
    }

    public y11(String str) {
        this.R = 2;
        str.getClass();
        this.S = str;
    }

    @Override // defpackage.x11
    public Object d() {
        return this;
    }
}
