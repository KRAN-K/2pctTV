package defpackage;

import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ln implements sd1 {
    public final od1 a;
    public final ClassLoader b;
    public final ArrayList c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public String j;
    public int k;
    public CharSequence l;
    public int m;
    public CharSequence n;
    public ArrayList o;
    public ArrayList p;
    public boolean q;
    public final ud1 r;
    public boolean s;
    public int t;

    public ln(ud1 ud1Var) {
        od1 od1VarD = ud1Var.D();
        gd1 gd1Var = ud1Var.u;
        ClassLoader classLoader = gd1Var != null ? gd1Var.S.getClassLoader() : null;
        this.c = new ArrayList();
        this.q = false;
        this.a = od1VarD;
        this.b = classLoader;
        this.t = -1;
        this.r = ud1Var;
    }

    @Override // defpackage.sd1
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (ud1.F(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.i) {
            return true;
        }
        ud1 ud1Var = this.r;
        if (ud1Var.d == null) {
            ud1Var.d = new ArrayList();
        }
        ud1Var.d.add(this);
        return true;
    }

    public final void b(fe1 fe1Var) {
        this.c.add(fe1Var);
        fe1Var.d = this.d;
        fe1Var.e = this.e;
        fe1Var.f = this.f;
        fe1Var.g = this.g;
    }

    public final void c(int i) {
        if (this.i) {
            if (ud1.F(2)) {
                toString();
            }
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                fe1 fe1Var = (fe1) arrayList.get(i2);
                ed1 ed1Var = fe1Var.b;
                if (ed1Var != null) {
                    ed1Var.h0 += i;
                    if (ud1.F(2)) {
                        Objects.toString(fe1Var.b);
                        int i3 = fe1Var.b.h0;
                    }
                }
            }
        }
    }

    public final int d(boolean z) {
        if (this.s) {
            throw new IllegalStateException("commit already called");
        }
        if (ud1.F(2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new y62());
            f("  ", printWriter, true);
            printWriter.close();
        }
        this.s = true;
        boolean z2 = this.i;
        ud1 ud1Var = this.r;
        if (z2) {
            this.t = ud1Var.i.getAndIncrement();
        } else {
            this.t = -1;
        }
        ud1Var.w(this, z);
        return this.t;
    }

    public final void e(int i, ed1 ed1Var, String str, int i2) {
        String str2 = ed1Var.B0;
        if (str2 != null) {
            ee1.b(ed1Var, str2);
        }
        Class<?> cls = ed1Var.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = ed1Var.o0;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + ed1Var + ": was " + ed1Var.o0 + " now " + str);
            }
            ed1Var.o0 = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + ed1Var + " with tag " + str + " to container view with no id");
            }
            int i3 = ed1Var.m0;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + ed1Var + ": was " + ed1Var.m0 + " now " + i);
            }
            ed1Var.m0 = i;
            ed1Var.n0 = i;
        }
        b(new fe1(i2, ed1Var));
        ed1Var.i0 = this.r;
    }

    public final void f(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.j);
            printWriter.print(" mIndex=");
            printWriter.print(this.t);
            printWriter.print(" mCommitted=");
            printWriter.println(this.s);
            if (this.h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.h));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.f != 0 || this.g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.g));
            }
            if (this.k != 0 || this.l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.k));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.l);
            }
            if (this.m != 0 || this.n != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.m));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.n);
            }
        }
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            fe1 fe1Var = (fe1) arrayList.get(i);
            switch (fe1Var.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + fe1Var.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(fe1Var.b);
            if (z) {
                if (fe1Var.d != 0 || fe1Var.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(fe1Var.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(fe1Var.e));
                }
                if (fe1Var.f != 0 || fe1Var.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(fe1Var.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(fe1Var.g));
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.t >= 0) {
            sb.append(" #");
            sb.append(this.t);
        }
        if (this.j != null) {
            sb.append(" ");
            sb.append(this.j);
        }
        sb.append("}");
        return sb.toString();
    }
}
