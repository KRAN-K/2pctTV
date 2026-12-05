package defpackage;

import android.opengl.GLES20;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kj4 implements sq3 {
    public final /* synthetic */ int R;
    public int S;
    public final Object T;
    public Object U;
    public final Object V;
    public Object W;

    public kj4(a30 a30Var) {
        this.R = 1;
        this.S = 0;
        HashMap map = new HashMap();
        this.U = map;
        this.W = new HashSet();
        this.T = new ArrayList();
        this.V = new ArrayList();
        Set hashSet = new HashSet();
        try {
            hashSet = a30Var.a.m();
        } catch (l10 unused) {
            ej5.b("Camera2CameraCoordinator", "Failed to get concurrent camera ids");
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ArrayList arrayList = new ArrayList((Set) it.next());
            if (arrayList.size() >= 2) {
                String str = (String) arrayList.get(0);
                String str2 = (String) arrayList.get(1);
                try {
                    if (l56.b(a30Var, str) && l56.b(a30Var, str2)) {
                        ((HashSet) this.W).add(new HashSet(Arrays.asList(str, str2)));
                        if (!map.containsKey(str)) {
                            map.put(str, new ArrayList());
                        }
                        if (!map.containsKey(str2)) {
                            map.put(str2, new ArrayList());
                        }
                        ((List) map.get(str)).add((String) arrayList.get(1));
                        ((List) map.get(str2)).add((String) arrayList.get(0));
                    }
                } catch (lu1 unused2) {
                    ej5.a("Camera2CameraCoordinator");
                }
            }
        }
    }

    public static void a(int i, int i2, String str) throws ph1 {
        int iGlCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        mc6.c(GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        mc6.b();
    }

    public static /* synthetic */ void s(kj4 kj4Var, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = kj4Var.S;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        kj4Var.r(i, str, str2);
        throw null;
    }

    public View A(int i) {
        return ((RecyclerView) ((b11) this.T).S).getChildAt(i);
    }

    public int B() {
        return ((RecyclerView) ((b11) this.T).S).getChildCount();
    }

    public void C(View view) {
        ((ArrayList) this.V).add(view);
        b11 b11Var = (b11) this.T;
        g gVarN = RecyclerView.N(view);
        if (gVarN != null) {
            gVarN.onEnteredHiddenState((RecyclerView) b11Var.S);
        }
    }

    public int D(View view) {
        c90 c90Var = (c90) this.U;
        int iIndexOfChild = ((RecyclerView) ((b11) this.T).S).indexOfChild(view);
        if (iIndexOfChild == -1 || c90Var.C(iIndexOfChild)) {
            return -1;
        }
        return iIndexOfChild - c90Var.w(iIndexOfChild);
    }

    public boolean E(kj4 kj4Var, int i) {
        return kj4Var != null && lw4.a(((uj3[]) this.T)[i], ((uj3[]) kj4Var.T)[i]) && lw4.a(((p71[]) this.U)[i], ((p71[]) kj4Var.U)[i]);
    }

    public boolean F(int i) {
        return ((uj3[]) this.T)[i] != null;
    }

    public String G(String str) {
        xv1.f(str, "keyToMatch");
        int i = this.S;
        try {
            if (j() == 6 && xv1.a(I(), str)) {
                this.U = null;
                if (j() == 5) {
                    return I();
                }
            }
            return null;
        } finally {
            this.S = i;
            this.U = null;
        }
    }

    public byte H() {
        String str = (String) this.W;
        int i = this.S;
        while (true) {
            int iJ = J(i);
            if (iJ == -1) {
                this.S = iJ;
                return (byte) 10;
            }
            char cCharAt = str.charAt(iJ);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.S = iJ;
                return w16.b(cCharAt);
            }
            i = iJ + 1;
        }
    }

    public String I() {
        if (H() != 1) {
            return null;
        }
        String strN = n();
        this.U = strN;
        return strN;
    }

    public int J(int i) {
        if (i < ((String) this.W).length()) {
            return i;
        }
        return -1;
    }

    public int K() {
        char cCharAt;
        String str = (String) this.W;
        int i = this.S;
        if (i == -1) {
            return i;
        }
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i++;
        }
        this.S = i;
        return i;
    }

    public boolean L() {
        int iK = K();
        String str = (String) this.W;
        if (iK == str.length() || iK == -1 || str.charAt(iK) != ',') {
            return false;
        }
        this.S++;
        return true;
    }

    public boolean M(boolean z) {
        int iJ = J(K());
        String str = (String) this.W;
        int length = str.length() - iJ;
        if (length >= 4 && iJ != -1) {
            for (int i = 0; i < 4; i++) {
                if ("null".charAt(i) == str.charAt(iJ + i)) {
                }
            }
            if (length <= 4 || w16.b(str.charAt(iJ + 4)) != 0) {
                if (z) {
                    this.S = iJ + 4;
                }
                return true;
            }
        }
        return false;
    }

    public void N(char c) {
        int i = this.S;
        if (i > 0 && c == '\"') {
            try {
                this.S = i - 1;
                String strO = o();
                this.S = i;
                if (xv1.a(strO, "null")) {
                    r(this.S - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.S = i;
                throw th;
            }
        }
        t(w16.b(c), true);
        throw null;
    }

    public void O(View view) {
        if (((ArrayList) this.V).remove(view)) {
            b11 b11Var = (b11) this.T;
            g gVarN = RecyclerView.N(view);
            if (gVarN != null) {
                gVarN.onLeftHiddenState((RecyclerView) b11Var.S);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0141  */
    @Override // defpackage.sq3
    public void b(jx2 jx2Var) {
        xb4 xb4Var;
        xb4 xb4Var2;
        SparseArray sparseArray;
        int i;
        j70 j70Var;
        char c;
        SparseArray sparseArray2 = (SparseArray) this.U;
        SparseIntArray sparseIntArray = (SparseIntArray) this.V;
        j70 j70Var2 = (j70) this.T;
        al4 al4Var = (al4) this.W;
        SparseArray sparseArray3 = al4Var.h;
        SparseBooleanArray sparseBooleanArray = al4Var.i;
        jf4 jf4Var = al4Var.f;
        List list = al4Var.c;
        int i2 = al4Var.a;
        if (jx2Var.u() == 2) {
            if (i2 == 1 || i2 == 2 || al4Var.n == 1) {
                xb4Var = (xb4) list.get(0);
            } else {
                xb4Var = new xb4(((xb4) list.get(0)).d());
                list.add(xb4Var);
            }
            if ((jx2Var.u() & 128) != 0) {
                jx2Var.H(1);
                int iA = jx2Var.A();
                jx2Var.H(3);
                jx2Var.e(0, j70Var2.b, 2);
                j70Var2.q(0);
                j70Var2.t(3);
                al4Var.t = j70Var2.i(13);
                jx2Var.e(0, j70Var2.b, 2);
                j70Var2.q(0);
                j70Var2.t(4);
                jx2Var.H(j70Var2.i(12));
                if (i2 == 2 && al4Var.r == null) {
                    dl4 dl4VarL = jf4Var.l(21, new pq2(21, null, 0, null, lw4.f));
                    al4Var.r = dl4VarL;
                    if (dl4VarL != null) {
                        dl4VarL.c(xb4Var, al4Var.m, new cl4(iA, 21, 8192));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int iA2 = jx2Var.a();
                while (iA2 > 0) {
                    jx2Var.e(0, j70Var2.b, 5);
                    j70Var2.q(0);
                    int i3 = j70Var2.i(8);
                    j70Var2.t(3);
                    int i4 = j70Var2.i(13);
                    j70Var2.t(4);
                    int i5 = j70Var2.i(12);
                    int i6 = jx2Var.b;
                    int i7 = i6 + i5;
                    int i8 = -1;
                    String strTrim = null;
                    ArrayList arrayList = null;
                    int iU = 0;
                    int i9 = iA2;
                    while (true) {
                        if (jx2Var.b >= i7) {
                            j70Var = j70Var2;
                            break;
                        }
                        int iU2 = jx2Var.u();
                        j70Var = j70Var2;
                        int iU3 = jx2Var.b + jx2Var.u();
                        if (iU3 > i7) {
                            break;
                        }
                        SparseArray sparseArray4 = sparseArray3;
                        if (iU2 == 5) {
                            long jW = jx2Var.w();
                            if (jW == 1094921523) {
                                i8 = 129;
                            } else if (jW == 1161904947) {
                                i8 = 135;
                            } else if (jW == 1094921524) {
                                i8 = 172;
                            } else if (jW == 1212503619) {
                                i8 = 36;
                            }
                        } else if (iU2 == 106) {
                            iU3 = iU3;
                            i8 = 129;
                        } else if (iU2 == 122) {
                            i8 = 135;
                            iU3 = iU3;
                        } else if (iU2 == 127) {
                            int iU4 = jx2Var.u();
                            if (iU4 == 21) {
                                i8 = 172;
                            } else if (iU4 == 14) {
                                i8 = 136;
                            } else if (iU4 == 33) {
                                i8 = 139;
                            }
                        } else if (iU2 == 123) {
                            i8 = 138;
                        } else if (iU2 == 10) {
                            strTrim = jx2Var.s(3, v80.c).trim();
                            iU = jx2Var.u();
                        } else if (iU2 == 89) {
                            ArrayList arrayList2 = new ArrayList();
                            while (jx2Var.b < iU3) {
                                String strTrim2 = jx2Var.s(3, v80.c).trim();
                                jx2Var.u();
                                xb4 xb4Var3 = xb4Var;
                                byte[] bArr = new byte[4];
                                jx2Var.e(0, bArr, 4);
                                arrayList2.add(new bl4(strTrim2, bArr));
                                xb4Var = xb4Var3;
                                iU3 = iU3;
                                iA = iA;
                            }
                            iU3 = iU3;
                            iA = iA;
                            xb4Var = xb4Var;
                            arrayList = arrayList2;
                            i8 = 89;
                        } else {
                            iU3 = iU3;
                            iA = iA;
                            xb4Var = xb4Var;
                            if (iU2 == 111) {
                                i8 = 257;
                            }
                        }
                        jx2Var.H(iU3 - jx2Var.b);
                        xb4Var = xb4Var;
                        j70Var2 = j70Var;
                        sparseArray3 = sparseArray4;
                        iA = iA;
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i10 = iA;
                    xb4 xb4Var4 = xb4Var;
                    jx2Var.G(i7);
                    pq2 pq2Var = new pq2(i8, strTrim, iU, arrayList, Arrays.copyOfRange(jx2Var.a, i6, i7));
                    if (i3 == 6 || i3 == 5) {
                        i3 = i8;
                    }
                    int i11 = i9 - (i5 + 5);
                    int i12 = i2 == 2 ? i3 : i4;
                    if (sparseBooleanArray.get(i12)) {
                        c = 21;
                    } else {
                        c = 21;
                        dl4 dl4VarL2 = (i2 == 2 && i3 == 21) ? al4Var.r : jf4Var.l(i3, pq2Var);
                        if (i2 != 2 || i4 < sparseIntArray.get(i12, 8192)) {
                            sparseIntArray.put(i12, i4);
                            sparseArray2.put(i12, dl4VarL2);
                        }
                    }
                    iA2 = i11;
                    xb4Var = xb4Var4;
                    j70Var2 = j70Var;
                    sparseArray3 = sparseArray5;
                    iA = i10;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i13 = iA;
                xb4 xb4Var5 = xb4Var;
                int size = sparseIntArray.size();
                int i14 = 0;
                while (i14 < size) {
                    int iKeyAt = sparseIntArray.keyAt(i14);
                    int iValueAt = sparseIntArray.valueAt(i14);
                    sparseBooleanArray.put(iKeyAt, true);
                    al4Var.j.put(iValueAt, true);
                    dl4 dl4Var = (dl4) sparseArray2.valueAt(i14);
                    if (dl4Var != null) {
                        if (dl4Var != al4Var.r) {
                            i = i13;
                            xb4Var2 = xb4Var5;
                            dl4Var.c(xb4Var2, al4Var.m, new cl4(i, iKeyAt, 8192));
                        } else {
                            xb4Var2 = xb4Var5;
                            i = i13;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(iValueAt, dl4Var);
                    } else {
                        xb4Var2 = xb4Var5;
                        sparseArray = sparseArray6;
                        i = i13;
                    }
                    i14++;
                    sparseArray6 = sparseArray;
                    i13 = i;
                    xb4Var5 = xb4Var2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (i2 == 2) {
                    if (al4Var.o) {
                        return;
                    }
                    al4Var.m.r();
                    al4Var.n = 0;
                    al4Var.o = true;
                    return;
                }
                sparseArray7.remove(this.S);
                int i15 = i2 == 1 ? 0 : al4Var.n - 1;
                al4Var.n = i15;
                if (i15 == 0) {
                    al4Var.m.r();
                    al4Var.o = true;
                }
            }
        }
    }

    public void d(View view, int i, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((b11) this.T).S;
        int childCount = i < 0 ? recyclerView.getChildCount() : y(i);
        ((c90) this.U).D(childCount, z);
        if (z) {
            C(view);
        }
        recyclerView.addView(view, childCount);
        g gVarN = RecyclerView.N(view);
        c cVar = recyclerView.g0;
        if (cVar != null && gVarN != null) {
            cVar.onViewAttachedToWindow(gVarN);
        }
        ArrayList arrayList = recyclerView.x0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((s05) recyclerView.x0.get(size)).getClass();
                dh3 dh3Var = (dh3) view.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) dh3Var).width != -1 || ((ViewGroup.MarginLayoutParams) dh3Var).height != -1) {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
            }
        }
    }

    public int e(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.V).append((char) (u(charSequence, i + 3) + (u(charSequence, i) << 12) + (u(charSequence, i + 1) << 8) + (u(charSequence, i + 2) << 4)));
            return i2;
        }
        this.S = i;
        if (i2 < charSequence.length()) {
            return e(charSequence, this.S);
        }
        s(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public void f(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((b11) this.T).S;
        int childCount = i < 0 ? recyclerView.getChildCount() : y(i);
        ((c90) this.U).D(childCount, z);
        if (z) {
            C(view);
        }
        g gVarN = RecyclerView.N(view);
        if (gVarN != null) {
            if (!gVarN.isTmpDetached() && !gVarN.shouldIgnore()) {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(gVarN);
                throw new IllegalArgumentException(t00.n(recyclerView, sb));
            }
            if (RecyclerView.u1) {
                gVarN.toString();
            }
            gVarN.clearTmpDetachFlag();
        } else if (RecyclerView.t1) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            sb2.append(", index: ");
            sb2.append(childCount);
            throw new IllegalArgumentException(t00.n(recyclerView, sb2));
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public boolean g() {
        String str = (String) this.W;
        int i = this.S;
        if (i == -1) {
            return false;
        }
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.S = i;
                return !(cCharAt == '}' || cCharAt == ']' || cCharAt == ':' || cCharAt == ',');
            }
            i++;
        }
        this.S = i;
        return false;
    }

    public void h(int i, String str) {
        String str2 = (String) this.W;
        if (str2.length() - i < str.length()) {
            s(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                s(this, "Expected valid boolean literal prefix, but had '" + o() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.S = str.length() + i;
    }

    public String i() {
        StringBuilder sb = (StringBuilder) this.V;
        String str = (String) this.W;
        l('\"');
        int i = this.S;
        int iG = c24.G(str, '\"', i, 4);
        if (iG == -1) {
            o();
            t((byte) 1, false);
            throw null;
        }
        int i2 = i;
        while (i2 < iG) {
            if (str.charAt(i2) == '\\') {
                int iJ = this.S;
                char cCharAt = str.charAt(i2);
                boolean z = false;
                while (cCharAt != '\"') {
                    if (cCharAt == '\\') {
                        sb.append((CharSequence) str, iJ, i2);
                        int iJ2 = J(i2 + 1);
                        if (iJ2 == -1) {
                            s(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                            throw null;
                        }
                        int iE = iJ2 + 1;
                        char cCharAt2 = str.charAt(iJ2);
                        if (cCharAt2 == 'u') {
                            iE = e(str, iE);
                        } else {
                            char c = cCharAt2 < 'u' ? j80.a[cCharAt2] : (char) 0;
                            if (c == 0) {
                                s(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                                throw null;
                            }
                            sb.append(c);
                        }
                        iJ = J(iE);
                        if (iJ == -1) {
                            s(this, "Unexpected EOF", iJ, null, 4);
                            throw null;
                        }
                    } else {
                        i2++;
                        if (i2 >= str.length()) {
                            sb.append((CharSequence) str, iJ, i2);
                            iJ = J(i2);
                            if (iJ == -1) {
                                s(this, "Unexpected EOF", iJ, null, 4);
                                throw null;
                            }
                        } else {
                            continue;
                        }
                        cCharAt = str.charAt(i2);
                    }
                    i2 = iJ;
                    z = true;
                    cCharAt = str.charAt(i2);
                }
                String string = !z ? str.subSequence(iJ, i2).toString() : p(iJ, i2);
                this.S = i2 + 1;
                return string;
            }
            i2++;
        }
        this.S = iG + 1;
        String strSubstring = str.substring(i, iG);
        xv1.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public byte j() {
        byte b;
        String str = (String) this.W;
        do {
            int i = this.S;
            if (i == -1 || i >= str.length()) {
                return (byte) 10;
            }
            int i2 = this.S;
            this.S = i2 + 1;
            b = w16.b(str.charAt(i2));
        } while (b == 3);
        return b;
    }

    public byte k(byte b) {
        byte bJ = j();
        if (bJ == b) {
            return bJ;
        }
        t(b, true);
        throw null;
    }

    public void l(char c) {
        if (this.S == -1) {
            N(c);
            throw null;
        }
        String str = (String) this.W;
        while (this.S < str.length()) {
            int i = this.S;
            this.S = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt == c) {
                    return;
                }
                N(c);
                throw null;
            }
        }
        this.S = -1;
        N(c);
        throw null;
    }

    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v9 */
    public long m() {
        boolean z;
        boolean z2;
        long j;
        double dPow;
        int iJ = J(K());
        String str = (String) this.W;
        ?? r6 = 0;
        if (iJ >= str.length() || iJ == -1) {
            s(this, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iJ) == '\"') {
            iJ++;
            if (iJ == str.length()) {
                s(this, "EOF", 0, null, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i = iJ;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        long j2 = 0;
        long j3 = 0;
        while (true) {
            if (i == str.length()) {
                z2 = z;
                break;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt != 'e' && cCharAt != 'E') || z4) {
                if (cCharAt == '-' && z4) {
                    if (i == iJ) {
                        s(this, "Unexpected symbol '-' in numeric literal", 0, null, 6);
                        throw null;
                    }
                    i++;
                    z3 = false;
                } else if (cCharAt != '+' || !z4) {
                    z2 = z;
                    if (cCharAt != '-') {
                        if (w16.b(cCharAt) != 0) {
                            break;
                        }
                        i++;
                        int i2 = cCharAt - '0';
                        if (i2 < 0 || i2 >= 10) {
                            s(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", 0, null, 6);
                            throw null;
                        }
                        if (z4) {
                            j2 = (j2 * ((long) 10)) + ((long) i2);
                        } else {
                            j3 = (j3 * ((long) 10)) - ((long) i2);
                            if (j3 > 0) {
                                s(this, "Numeric value overflow", 0, null, 6);
                                throw null;
                            }
                        }
                        z = z2;
                    } else {
                        if (i != iJ) {
                            s(this, "Unexpected symbol '-' in numeric literal", 0, null, 6);
                            throw null;
                        }
                        i++;
                        z = z2;
                        r6 = 0;
                        z5 = true;
                    }
                } else {
                    if (i == iJ) {
                        s(this, "Unexpected symbol '+' in numeric literal", 0, null, 6);
                        throw null;
                    }
                    i++;
                    r6 = 0;
                    z3 = true;
                }
                r6 = 0;
            } else {
                if (i == iJ) {
                    s(this, "Unexpected symbol " + cCharAt + " in numeric literal", 0, r6, 6);
                    throw r6;
                }
                i++;
                z3 = true;
                z4 = true;
            }
        }
        boolean z6 = i != iJ;
        if (iJ == i || (z5 && iJ == i - 1)) {
            s(this, "Expected numeric literal", 0, null, 6);
            throw null;
        }
        if (z2) {
            if (!z6) {
                s(this, "EOF", 0, null, 6);
                throw null;
            }
            if (str.charAt(i) != '\"') {
                s(this, "Expected closing quotation mark", 0, null, 6);
                throw null;
            }
            i++;
        }
        this.S = i;
        long j4 = j3;
        if (z4) {
            double d = j4;
            if (!z3) {
                dPow = Math.pow(10.0d, -j2);
            } else {
                if (!z3) {
                    throw new ke0();
                }
                dPow = Math.pow(10.0d, j2);
            }
            double d2 = d * dPow;
            if (d2 > 9.223372036854776E18d || d2 < -9.223372036854776E18d) {
                s(this, "Numeric value overflow", 0, null, 6);
                throw null;
            }
            if (Math.floor(d2) != d2) {
                s(this, "Can't convert " + d2 + " to Long", 0, null, 6);
                throw null;
            }
            j = (long) d2;
        } else {
            j = j4;
        }
        if (z5) {
            return j;
        }
        if (j != Long.MIN_VALUE) {
            return -j;
        }
        s(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    public String n() {
        String str = (String) this.U;
        if (str == null) {
            return i();
        }
        xv1.c(str);
        this.U = null;
        return str;
    }

    public String o() {
        String str = (String) this.W;
        String str2 = (String) this.U;
        if (str2 != null) {
            xv1.c(str2);
            this.U = null;
            return str2;
        }
        int iK = K();
        if (iK >= str.length() || iK == -1) {
            s(this, "EOF", iK, null, 4);
            throw null;
        }
        byte b = w16.b(str.charAt(iK));
        if (b == 1) {
            return n();
        }
        if (b != 0) {
            s(this, "Expected beginning of the string, but got " + str.charAt(iK), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (w16.b(str.charAt(iK)) == 0) {
            iK++;
            if (iK >= str.length()) {
                ((StringBuilder) this.V).append((CharSequence) str, this.S, iK);
                int iJ = J(iK);
                if (iJ == -1) {
                    this.S = iK;
                    return p(0, 0);
                }
                iK = iJ;
                z = true;
            }
        }
        String string = !z ? str.subSequence(this.S, iK).toString() : p(this.S, iK);
        this.S = iK;
        return string;
    }

    public String p(int i, int i2) {
        StringBuilder sb = (StringBuilder) this.V;
        sb.append((CharSequence) this.W, i, i2);
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        sb.setLength(0);
        return string;
    }

    public void q(int i) {
        int iY = y(i);
        ((c90) this.U).E(iY);
        RecyclerView recyclerView = (RecyclerView) ((b11) this.T).S;
        View childAt = recyclerView.getChildAt(iY);
        if (childAt != null) {
            g gVarN = RecyclerView.N(childAt);
            if (gVarN != null) {
                if (gVarN.isTmpDetached() && !gVarN.shouldIgnore()) {
                    StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                    sb.append(gVarN);
                    throw new IllegalArgumentException(t00.n(recyclerView, sb));
                }
                if (RecyclerView.u1) {
                    gVarN.toString();
                }
                gVarN.addFlags(256);
            }
        } else if (RecyclerView.t1) {
            StringBuilder sb2 = new StringBuilder("No view at offset ");
            sb2.append(iY);
            throw new IllegalArgumentException(t00.n(recyclerView, sb2));
        }
        recyclerView.detachViewFromParent(iY);
    }

    public void r(int i, String str, String str2) {
        xv1.f(str, "message");
        xv1.f(str2, "hint");
        throw a85.b(str + " at path: " + ((ne1) this.T).u() + (str2.length() == 0 ? "" : "\n".concat(str2)), (String) this.W, i);
    }

    public void t(byte b, boolean z) {
        String str = (String) this.W;
        String strF = w16.f(b);
        int i = z ? this.S - 1 : this.S;
        s(this, cd2.B("Expected ", strF, ", but had '", (this.S == str.length() || i < 0) ? "EOF" : String.valueOf(str.charAt(i)), "' instead"), i, null, 4);
        throw null;
    }

    public String toString() {
        switch (this.R) {
            case 2:
                return ((c90) this.U).toString() + ", hidden list:" + ((ArrayList) this.V).size();
            case 3:
            default:
                return super.toString();
            case 4:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append(this.W);
                sb.append("', currentPosition=");
                sb.append(this.S);
                sb.append(')');
                return sb.toString();
        }
    }

    public int u(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        s(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public int v(String str) throws ph1 {
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.S, str);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        mc6.b();
        return iGlGetAttribLocation;
    }

    public View w(int i) {
        return ((RecyclerView) ((b11) this.T).S).getChildAt(y(i));
    }

    public int x() {
        return ((RecyclerView) ((b11) this.T).S).getChildCount() - ((ArrayList) this.V).size();
    }

    public int y(int i) {
        c90 c90Var = (c90) this.U;
        if (i < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((b11) this.T).S).getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int iW = i - (i2 - c90Var.w(i2));
            if (iW == 0) {
                while (c90Var.C(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iW;
        }
        return -1;
    }

    public String z(String str) {
        HashMap map = (HashMap) this.U;
        if (!map.containsKey(str)) {
            return null;
        }
        for (String str2 : (List) map.get(str)) {
            ArrayList arrayList = (ArrayList) this.V;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v20 v20VarD = ((v20) obj).d();
                n26.a("CameraInfo doesn't contain Camera2 implementation.", v20VarD instanceof z00);
                if (str2.equals(((z00) ((z00) v20VarD).c.S).a)) {
                    return str2;
                }
            }
        }
        return null;
    }

    public kj4(b11 b11Var) {
        this.R = 2;
        this.S = 0;
        this.T = b11Var;
        this.U = new c90(0);
        this.V = new ArrayList();
    }

    public kj4(String str, String str2) throws ph1 {
        this.R = 3;
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.S = iGlCreateProgram;
        mc6.b();
        a(iGlCreateProgram, 35633, str);
        a(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        mc6.c("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(iGlCreateProgram);
        this.V = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.T = new hl0[iArr2[0]];
        for (int i = 0; i < iArr2[0]; i++) {
            int i2 = this.S;
            int[] iArr3 = new int[1];
            GLES20.glGetProgramiv(i2, 35722, iArr3, 0);
            int i3 = iArr3[0];
            byte[] bArr = new byte[i3];
            GLES20.glGetActiveAttrib(i2, i, i3, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            for (int i4 = 0; i4 < i3; i4++) {
                if (bArr[i4] == 0) {
                    i3 = i4;
                    break;
                }
            }
            String str3 = new String(bArr, 0, i3);
            GLES20.glGetAttribLocation(i2, str3);
            hl0 hl0Var = new hl0(12);
            ((hl0[]) this.T)[i] = hl0Var;
            ((HashMap) this.V).put(str3, hl0Var);
        }
        this.W = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.S, 35718, iArr4, 0);
        this.U = new im0[iArr4[0]];
        for (int i5 = 0; i5 < iArr4[0]; i5++) {
            int i6 = this.S;
            int[] iArr5 = new int[1];
            GLES20.glGetProgramiv(i6, 35719, iArr5, 0);
            int i7 = iArr5[0];
            byte[] bArr2 = new byte[i7];
            GLES20.glGetActiveUniform(i6, i5, i7, new int[1], 0, new int[1], 0, new int[1], 0, bArr2, 0);
            for (int i8 = 0; i8 < i7; i8++) {
                if (bArr2[i8] == 0) {
                    i7 = i8;
                    break;
                }
            }
            String str4 = new String(bArr2, 0, i7);
            GLES20.glGetUniformLocation(i6, str4);
            im0 im0Var = new im0(12);
            ((im0[]) this.U)[i5] = im0Var;
            ((HashMap) this.W).put(str4, im0Var);
        }
        mc6.b();
    }

    public kj4(uj3[] uj3VarArr, p71[] p71VarArr, mj4 mj4Var, c82 c82Var) {
        this.R = 0;
        r26.c(uj3VarArr.length == p71VarArr.length);
        this.T = uj3VarArr;
        this.U = (p71[]) p71VarArr.clone();
        this.V = mj4Var;
        this.W = c82Var;
        this.S = uj3VarArr.length;
    }

    public kj4(String str) {
        this.R = 4;
        xv1.f(str, "source");
        ne1 ne1Var = new ne1(7, (byte) 0);
        ne1Var.T = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        ne1Var.U = iArr;
        ne1Var.S = -1;
        this.T = ne1Var;
        this.V = new StringBuilder();
        this.W = str;
    }

    public kj4(kn2 kn2Var, l25 l25Var, byte[] bArr, st3[] st3VarArr, int i) {
        this.R = 6;
        this.T = kn2Var;
        this.U = l25Var;
        this.V = bArr;
        this.W = st3VarArr;
        this.S = i;
    }

    public kj4(al4 al4Var, int i) {
        this.R = 5;
        this.W = al4Var;
        this.T = new j70(new byte[5], 5);
        this.U = new SparseArray();
        this.V = new SparseIntArray();
        this.S = i;
    }

    @Override // defpackage.sq3
    public void c(xb4 xb4Var, w71 w71Var, cl4 cl4Var) {
    }
}
