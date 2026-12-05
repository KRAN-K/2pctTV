package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class i8 {
    public int a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;

    public i8(l8 l8Var, qd1 qd1Var, gg3 gg3Var) {
        List listK;
        xv1.f(qd1Var, "routeDatabase");
        this.b = l8Var;
        this.d = qd1Var;
        j21 j21Var = j21.R;
        this.e = j21Var;
        this.f = j21Var;
        this.c = new ArrayList();
        cq1 cq1Var = l8Var.h;
        xv1.f(cq1Var, "url");
        URI uriK = cq1Var.k();
        if (uriK.getHost() == null) {
            listK = kw4.k(Proxy.NO_PROXY);
        } else {
            List<Proxy> listSelect = l8Var.g.select(uriK);
            listK = (listSelect == null || listSelect.isEmpty()) ? kw4.k(Proxy.NO_PROXY) : kw4.w(listSelect);
        }
        this.e = listK;
        this.a = 0;
    }

    public void a() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((ah0) this.d) != null) {
                if (((ah0) this.f) == null) {
                    this.f = new ah0();
                }
                ah0 ah0Var = (ah0) this.f;
                ah0Var.c = null;
                ah0Var.b = false;
                ah0Var.d = null;
                ah0Var.a = false;
                WeakHashMap weakHashMap = zz4.a;
                ColorStateList colorStateListG = nz4.g(view);
                if (colorStateListG != null) {
                    ah0Var.b = true;
                    ah0Var.c = colorStateListG;
                }
                PorterDuff.Mode modeH = nz4.h(view);
                if (modeH != null) {
                    ah0Var.a = true;
                    ah0Var.d = modeH;
                }
                if (ah0Var.b || ah0Var.a) {
                    ae.e(background, ah0Var, view.getDrawableState());
                    return;
                }
            }
            ah0 ah0Var2 = (ah0) this.e;
            if (ah0Var2 != null) {
                ae.e(background, ah0Var2, view.getDrawableState());
                return;
            }
            ah0 ah0Var3 = (ah0) this.d;
            if (ah0Var3 != null) {
                ae.e(background, ah0Var3, view.getDrawableState());
            }
        }
    }

    public boolean b(int i) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            h8 h8Var = (h8) arrayList.get(i2);
            int i3 = h8Var.a;
            if (i3 != 8) {
                if (i3 == 1) {
                    int i4 = h8Var.b;
                    int i5 = h8Var.d + i4;
                    while (i4 < i5) {
                        if (g(i4, i2 + 1) == i) {
                            return true;
                        }
                        i4++;
                    }
                } else {
                    continue;
                }
            } else {
                if (g(h8Var.d, i2 + 1) == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public void c() {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((b) this.e).a((h8) arrayList.get(i));
        }
        r(arrayList);
        this.a = 0;
    }

    public void d() {
        b bVar = (b) this.e;
        c();
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            h8 h8Var = (h8) arrayList.get(i);
            int i2 = h8Var.a;
            if (i2 == 1) {
                bVar.a(h8Var);
                bVar.d(h8Var.b, h8Var.d);
            } else if (i2 == 2) {
                bVar.a(h8Var);
                int i3 = h8Var.b;
                int i4 = h8Var.d;
                RecyclerView recyclerView = bVar.a;
                recyclerView.U(i3, i4, true);
                recyclerView.c1 = true;
                recyclerView.Z0.c += i4;
            } else if (i2 == 4) {
                bVar.a(h8Var);
                bVar.c(h8Var.b, h8Var.d, h8Var.c);
            } else if (i2 == 8) {
                bVar.a(h8Var);
                bVar.e(h8Var.b, h8Var.d);
            }
        }
        r(arrayList);
        this.a = 0;
    }

    public void e(h8 h8Var) {
        int i;
        m83 m83Var = (m83) this.b;
        int i2 = h8Var.a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iV = v(h8Var.b, i2);
        int i3 = h8Var.b;
        int i4 = h8Var.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + h8Var);
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < h8Var.d; i6++) {
            int iV2 = v((i * i6) + h8Var.b, h8Var.a);
            int i7 = h8Var.a;
            if (i7 == 2 ? iV2 != iV : !(i7 == 4 && iV2 == iV + 1)) {
                h8 h8VarM = m(h8Var.c, i7, iV, i5);
                f(h8VarM, i3);
                h8VarM.c = null;
                m83Var.a(h8VarM);
                if (h8Var.a == 4) {
                    i3 += i5;
                }
                i5 = 1;
                iV = iV2;
            } else {
                i5++;
            }
        }
        Object obj = h8Var.c;
        h8Var.c = null;
        m83Var.a(h8Var);
        if (i5 > 0) {
            h8 h8VarM2 = m(obj, h8Var.a, iV, i5);
            f(h8VarM2, i3);
            h8VarM2.c = null;
            m83Var.a(h8VarM2);
        }
    }

    public void f(h8 h8Var, int i) {
        b bVar = (b) this.e;
        bVar.a(h8Var);
        int i2 = h8Var.a;
        if (i2 != 2) {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            bVar.c(i, h8Var.d, h8Var.c);
        } else {
            int i3 = h8Var.d;
            RecyclerView recyclerView = bVar.a;
            recyclerView.U(i, i3, true);
            recyclerView.c1 = true;
            recyclerView.Z0.c += i3;
        }
    }

    public int g(int i, int i2) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (i2 < size) {
            h8 h8Var = (h8) arrayList.get(i2);
            int i3 = h8Var.a;
            if (i3 == 8) {
                int i4 = h8Var.b;
                if (i4 == i) {
                    i = h8Var.d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (h8Var.d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = h8Var.b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = h8Var.d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += h8Var.d;
                }
            }
            i2++;
        }
        return i;
    }

    public ColorStateList h() {
        ah0 ah0Var = (ah0) this.e;
        if (ah0Var != null) {
            return (ColorStateList) ah0Var.c;
        }
        return null;
    }

    public PorterDuff.Mode i() {
        ah0 ah0Var = (ah0) this.e;
        if (ah0Var != null) {
            return (PorterDuff.Mode) ah0Var.d;
        }
        return null;
    }

    public boolean j() {
        return this.a < ((List) this.e).size() || !((ArrayList) this.c).isEmpty();
    }

    public boolean k() {
        return ((ArrayList) this.c).size() > 0;
    }

    public void l(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListF;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = lf3.z;
        l65 l65VarE = l65.E(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) l65VarE.T;
        View view2 = (View) this.b;
        zz4.l(view2, view2.getContext(), iArr, attributeSet, (TypedArray) l65VarE.T, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                ae aeVar = (ae) this.c;
                Context context2 = view.getContext();
                int i2 = this.a;
                synchronized (aeVar) {
                    colorStateListF = aeVar.a.f(context2, i2);
                }
                if (colorStateListF != null) {
                    s(colorStateListF);
                }
            }
            if (typedArray.hasValue(1)) {
                nz4.q(view, l65VarE.l(1));
            }
            if (typedArray.hasValue(2)) {
                nz4.r(view, vx0.c(typedArray.getInt(2, -1), null));
            }
            l65VarE.G();
        } catch (Throwable th) {
            l65VarE.G();
            throw th;
        }
    }

    public h8 m(Object obj, int i, int i2, int i3) {
        h8 h8Var = (h8) ((m83) this.b).c();
        if (h8Var != null) {
            h8Var.a = i;
            h8Var.b = i2;
            h8Var.d = i3;
            h8Var.c = obj;
            return h8Var;
        }
        h8 h8Var2 = new h8();
        h8Var2.a = i;
        h8Var2.b = i2;
        h8Var2.d = i3;
        h8Var2.c = obj;
        return h8Var2;
    }

    public void n() {
        this.a = -1;
        s(null);
        a();
    }

    public void o(int i) {
        ColorStateList colorStateListF;
        this.a = i;
        ae aeVar = (ae) this.c;
        if (aeVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (aeVar) {
                colorStateListF = aeVar.a.f(context, i);
            }
        } else {
            colorStateListF = null;
        }
        s(colorStateListF);
        a();
    }

    public void p(h8 h8Var) {
        b bVar = (b) this.e;
        ((ArrayList) this.d).add(h8Var);
        int i = h8Var.a;
        if (i == 1) {
            bVar.d(h8Var.b, h8Var.d);
            return;
        }
        if (i == 2) {
            int i2 = h8Var.b;
            int i3 = h8Var.d;
            RecyclerView recyclerView = bVar.a;
            recyclerView.U(i2, i3, false);
            recyclerView.c1 = true;
            return;
        }
        if (i == 4) {
            bVar.c(h8Var.b, h8Var.d, h8Var.c);
        } else if (i == 8) {
            bVar.e(h8Var.b, h8Var.d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + h8Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0192  */
    /* JADX WARN: Code duplicated, block: B:104:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:187:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:76:0x013a  */
    /* JADX WARN: Code duplicated, block: B:77:0x013c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0142  */
    /* JADX WARN: Code duplicated, block: B:82:0x014d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0158  */
    /* JADX WARN: Code duplicated, block: B:88:0x0163  */
    /* JADX WARN: Code duplicated, block: B:89:0x0169  */
    /* JADX WARN: Code duplicated, block: B:90:0x016b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0171  */
    /* JADX WARN: Code duplicated, block: B:95:0x017c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0187  */
    public void q() {
        boolean z;
        byte b;
        h8 h8VarM;
        int i;
        int i2;
        int i3;
        h8 h8VarM2;
        boolean z2;
        boolean z3;
        Object obj;
        h8 h8Var;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        m83 m83Var = (m83) this.b;
        b bVar = (b) this.e;
        ze1 ze1Var = (ze1) this.f;
        ArrayList arrayList = (ArrayList) this.c;
        ze1Var.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z4 = false;
            while (true) {
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((h8) arrayList.get(size)).a == 8) {
                    if (z4) {
                        break;
                    }
                } else {
                    z4 = true;
                }
                size--;
            }
            if (size == -1) {
                break;
            }
            int i12 = size + 1;
            i8 i8Var = (i8) ze1Var.S;
            m83 m83Var2 = (m83) i8Var.b;
            h8 h8Var2 = (h8) arrayList.get(size);
            h8 h8Var3 = (h8) arrayList.get(i12);
            int i13 = h8Var3.a;
            if (i13 == 1) {
                int i14 = h8Var2.d;
                int i15 = h8Var3.b;
                int i16 = i14 < i15 ? -1 : 0;
                int i17 = h8Var2.b;
                if (i17 < i15) {
                    i16++;
                }
                if (i15 <= i17) {
                    h8Var2.b = i17 + h8Var3.d;
                }
                int i18 = h8Var3.b;
                if (i18 <= i14) {
                    h8Var2.d = i14 + h8Var3.d;
                }
                h8Var3.b = i18 + i16;
                arrayList.set(size, h8Var3);
                arrayList.set(i12, h8Var2);
            } else if (i13 == 2) {
                int i19 = h8Var2.b;
                int i20 = h8Var2.d;
                if (i19 < i20) {
                    if (h8Var3.b == i19 && h8Var3.d == i20 - i19) {
                        z3 = true;
                        z2 = false;
                    } else {
                        z2 = false;
                        z3 = false;
                    }
                } else if (h8Var3.b == i20 + 1 && h8Var3.d == i19 - i20) {
                    z2 = true;
                    z3 = true;
                } else {
                    z2 = true;
                    z3 = false;
                }
                int i21 = h8Var3.b;
                if (i20 < i21) {
                    h8Var3.b = i21 - 1;
                } else {
                    int i22 = h8Var3.d;
                    if (i20 < i21 + i22) {
                        h8Var3.d = i22 - 1;
                        h8Var2.a = 2;
                        h8Var2.d = 1;
                        if (h8Var3.d == 0) {
                            arrayList.remove(i12);
                            h8Var3.c = null;
                            m83Var2.a(h8Var3);
                        }
                    }
                }
                int i23 = h8Var2.b;
                int i24 = h8Var3.b;
                if (i23 <= i24) {
                    h8Var3.b = i24 + 1;
                } else {
                    int i25 = i24 + h8Var3.d;
                    if (i23 < i25) {
                        obj = null;
                        h8 h8VarM3 = i8Var.m(null, 2, i23 + 1, i25 - i23);
                        h8Var3.d = h8Var2.b - h8Var3.b;
                        h8Var = h8VarM3;
                    }
                    if (z3) {
                        arrayList.set(size, h8Var3);
                        arrayList.remove(i12);
                        h8Var2.c = obj;
                        m83Var2.a(h8Var2);
                    } else {
                        if (z2) {
                            if (h8Var != null) {
                                i10 = h8Var2.b;
                                if (i10 > h8Var.b) {
                                    h8Var2.b = i10 - h8Var.d;
                                }
                                i11 = h8Var2.d;
                                if (i11 > h8Var.b) {
                                    h8Var2.d = i11 - h8Var.d;
                                }
                            }
                            i8 = h8Var2.b;
                            if (i8 > h8Var3.b) {
                                h8Var2.b = i8 - h8Var3.d;
                            }
                            i9 = h8Var2.d;
                            if (i9 > h8Var3.b) {
                                h8Var2.d = i9 - h8Var3.d;
                            }
                        } else {
                            if (h8Var != null) {
                                i6 = h8Var2.b;
                                if (i6 >= h8Var.b) {
                                    h8Var2.b = i6 - h8Var.d;
                                }
                                i7 = h8Var2.d;
                                if (i7 >= h8Var.b) {
                                    h8Var2.d = i7 - h8Var.d;
                                }
                            }
                            i4 = h8Var2.b;
                            if (i4 >= h8Var3.b) {
                                h8Var2.b = i4 - h8Var3.d;
                            }
                            i5 = h8Var2.d;
                            if (i5 >= h8Var3.b) {
                                h8Var2.d = i5 - h8Var3.d;
                            }
                        }
                        arrayList.set(size, h8Var3);
                        if (h8Var2.b != h8Var2.d) {
                            arrayList.set(i12, h8Var2);
                        } else {
                            arrayList.remove(i12);
                        }
                        if (h8Var != null) {
                            arrayList.add(size, h8Var);
                        }
                    }
                }
                obj = null;
                h8Var = null;
                if (z3) {
                    arrayList.set(size, h8Var3);
                    arrayList.remove(i12);
                    h8Var2.c = obj;
                    m83Var2.a(h8Var2);
                } else {
                    if (z2) {
                        if (h8Var != null) {
                            i10 = h8Var2.b;
                            if (i10 > h8Var.b) {
                                h8Var2.b = i10 - h8Var.d;
                            }
                            i11 = h8Var2.d;
                            if (i11 > h8Var.b) {
                                h8Var2.d = i11 - h8Var.d;
                            }
                        }
                        i8 = h8Var2.b;
                        if (i8 > h8Var3.b) {
                            h8Var2.b = i8 - h8Var3.d;
                        }
                        i9 = h8Var2.d;
                        if (i9 > h8Var3.b) {
                            h8Var2.d = i9 - h8Var3.d;
                        }
                    } else {
                        if (h8Var != null) {
                            i6 = h8Var2.b;
                            if (i6 >= h8Var.b) {
                                h8Var2.b = i6 - h8Var.d;
                            }
                            i7 = h8Var2.d;
                            if (i7 >= h8Var.b) {
                                h8Var2.d = i7 - h8Var.d;
                            }
                        }
                        i4 = h8Var2.b;
                        if (i4 >= h8Var3.b) {
                            h8Var2.b = i4 - h8Var3.d;
                        }
                        i5 = h8Var2.d;
                        if (i5 >= h8Var3.b) {
                            h8Var2.d = i5 - h8Var3.d;
                        }
                    }
                    arrayList.set(size, h8Var3);
                    if (h8Var2.b != h8Var2.d) {
                        arrayList.set(i12, h8Var2);
                    } else {
                        arrayList.remove(i12);
                    }
                    if (h8Var != null) {
                        arrayList.add(size, h8Var);
                    }
                }
            } else if (i13 == 4) {
                int i26 = h8Var2.d;
                int i27 = h8Var3.b;
                if (i26 < i27) {
                    h8Var3.b = i27 - 1;
                } else {
                    int i28 = h8Var3.d;
                    if (i26 < i27 + i28) {
                        h8Var3.d = i28 - 1;
                        h8VarM = i8Var.m(h8Var3.c, 4, h8Var2.b, 1);
                    }
                    i = h8Var2.b;
                    i2 = h8Var3.b;
                    if (i <= i2) {
                        h8Var3.b = i2 + 1;
                    } else {
                        i3 = i2 + h8Var3.d;
                        if (i < i3) {
                            int i29 = i3 - i;
                            h8VarM2 = i8Var.m(h8Var3.c, 4, i + 1, i29);
                            h8Var3.d -= i29;
                        }
                        arrayList.set(i12, h8Var2);
                        if (h8Var3.d > 0) {
                            arrayList.set(size, h8Var3);
                        } else {
                            arrayList.remove(size);
                            h8Var3.c = null;
                            m83Var2.a(h8Var3);
                        }
                        if (h8VarM != null) {
                            arrayList.add(size, h8VarM);
                        }
                        if (h8VarM2 != null) {
                            arrayList.add(size, h8VarM2);
                        }
                    }
                    h8VarM2 = null;
                    arrayList.set(i12, h8Var2);
                    if (h8Var3.d > 0) {
                        arrayList.set(size, h8Var3);
                    } else {
                        arrayList.remove(size);
                        h8Var3.c = null;
                        m83Var2.a(h8Var3);
                    }
                    if (h8VarM != null) {
                        arrayList.add(size, h8VarM);
                    }
                    if (h8VarM2 != null) {
                        arrayList.add(size, h8VarM2);
                    }
                }
                h8VarM = null;
                i = h8Var2.b;
                i2 = h8Var3.b;
                if (i <= i2) {
                    h8Var3.b = i2 + 1;
                } else {
                    i3 = i2 + h8Var3.d;
                    if (i < i3) {
                        int i210 = i3 - i;
                        h8VarM2 = i8Var.m(h8Var3.c, 4, i + 1, i210);
                        h8Var3.d -= i210;
                    }
                    arrayList.set(i12, h8Var2);
                    if (h8Var3.d > 0) {
                        arrayList.set(size, h8Var3);
                    } else {
                        arrayList.remove(size);
                        h8Var3.c = null;
                        m83Var2.a(h8Var3);
                    }
                    if (h8VarM != null) {
                        arrayList.add(size, h8VarM);
                    }
                    if (h8VarM2 != null) {
                        arrayList.add(size, h8VarM2);
                    }
                }
                h8VarM2 = null;
                arrayList.set(i12, h8Var2);
                if (h8Var3.d > 0) {
                    arrayList.set(size, h8Var3);
                } else {
                    arrayList.remove(size);
                    h8Var3.c = null;
                    m83Var2.a(h8Var3);
                }
                if (h8VarM != null) {
                    arrayList.add(size, h8VarM);
                }
                if (h8VarM2 != null) {
                    arrayList.add(size, h8VarM2);
                }
            }
        }
        int size2 = arrayList.size();
        for (int i30 = 0; i30 < size2; i30++) {
            h8 h8VarM4 = (h8) arrayList.get(i30);
            int i31 = h8VarM4.a;
            if (i31 == 1) {
                p(h8VarM4);
            } else if (i31 == 2) {
                int i32 = h8VarM4.b;
                int i33 = h8VarM4.d + i32;
                int i34 = i32;
                int i35 = 0;
                byte b2 = -1;
                while (i34 < i33) {
                    if (bVar.b(i34) != null || b(i34)) {
                        if (b2 == 0) {
                            e(m(null, 2, i32, i35));
                            z = true;
                        } else {
                            z = false;
                        }
                        b = 1;
                    } else {
                        if (b2 == 1) {
                            p(m(null, 2, i32, i35));
                            z = true;
                        } else {
                            z = false;
                        }
                        b = 0;
                    }
                    if (z) {
                        i34 -= i35;
                        i33 -= i35;
                        i35 = 1;
                    } else {
                        i35++;
                    }
                    i34++;
                    b2 = b;
                }
                if (i35 != h8VarM4.d) {
                    h8VarM4.c = null;
                    m83Var.a(h8VarM4);
                    h8VarM4 = m(null, 2, i32, i35);
                }
                if (b2 == 0) {
                    e(h8VarM4);
                } else {
                    p(h8VarM4);
                }
            } else if (i31 == 4) {
                int i36 = h8VarM4.b;
                int i37 = h8VarM4.d + i36;
                int i38 = i36;
                int i39 = 0;
                byte b3 = -1;
                while (i36 < i37) {
                    if (bVar.b(i36) != null || b(i36)) {
                        if (b3 == 0) {
                            e(m(h8VarM4.c, 4, i38, i39));
                            i38 = i36;
                            i39 = 0;
                        }
                        b3 = 1;
                    } else {
                        if (b3 == 1) {
                            p(m(h8VarM4.c, 4, i38, i39));
                            i38 = i36;
                            i39 = 0;
                        }
                        b3 = 0;
                    }
                    i39++;
                    i36++;
                }
                if (i39 != h8VarM4.d) {
                    Object obj2 = h8VarM4.c;
                    h8VarM4.c = null;
                    m83Var.a(h8VarM4);
                    h8VarM4 = m(obj2, 4, i38, i39);
                }
                if (b3 == 0) {
                    e(h8VarM4);
                } else {
                    p(h8VarM4);
                }
            } else if (i31 == 8) {
                p(h8VarM4);
            }
        }
        arrayList.clear();
    }

    public void r(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            h8 h8Var = (h8) arrayList.get(i);
            h8Var.c = null;
            ((m83) this.b).a(h8Var);
        }
        arrayList.clear();
    }

    public void s(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((ah0) this.d) == null) {
                this.d = new ah0();
            }
            ah0 ah0Var = (ah0) this.d;
            ah0Var.c = colorStateList;
            ah0Var.b = true;
        } else {
            this.d = null;
        }
        a();
    }

    public void t(ColorStateList colorStateList) {
        if (((ah0) this.e) == null) {
            this.e = new ah0();
        }
        ah0 ah0Var = (ah0) this.e;
        ah0Var.c = colorStateList;
        ah0Var.b = true;
        a();
    }

    public void u(PorterDuff.Mode mode) {
        if (((ah0) this.e) == null) {
            this.e = new ah0();
        }
        ah0 ah0Var = (ah0) this.e;
        ah0Var.d = mode;
        ah0Var.a = true;
        a();
    }

    public int v(int i, int i2) {
        int i3;
        int i4;
        m83 m83Var = (m83) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h8 h8Var = (h8) arrayList.get(size);
            int i5 = h8Var.a;
            if (i5 == 8) {
                int i6 = h8Var.b;
                int i7 = h8Var.d;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            h8Var.b = i6 + 1;
                            h8Var.d = i7 + 1;
                        } else if (i2 == 2) {
                            h8Var.b = i6 - 1;
                            h8Var.d = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        h8Var.d = i7 + 1;
                    } else if (i2 == 2) {
                        h8Var.d = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        h8Var.b = i6 + 1;
                    } else if (i2 == 2) {
                        h8Var.b = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = h8Var.b;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= h8Var.d;
                    } else if (i5 == 2) {
                        i += h8Var.d;
                    }
                } else if (i2 == 1) {
                    h8Var.b = i8 + 1;
                } else if (i2 == 2) {
                    h8Var.b = i8 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            h8 h8Var2 = (h8) arrayList.get(size2);
            if (h8Var2.a == 8) {
                int i9 = h8Var2.d;
                if (i9 == h8Var2.b || i9 < 0) {
                    arrayList.remove(size2);
                    h8Var2.c = null;
                    m83Var.a(h8Var2);
                }
            } else if (h8Var2.d <= 0) {
                arrayList.remove(size2);
                h8Var2.c = null;
                m83Var.a(h8Var2);
            }
        }
        return i;
    }

    public i8(View view) {
        this.a = -1;
        this.b = view;
        this.c = ae.a();
    }

    public i8(b bVar) {
        this.b = new m83(30);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.a = 0;
        this.e = bVar;
        this.f = new ze1(this, 12);
    }
}
