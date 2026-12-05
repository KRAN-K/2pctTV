package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class es0 {
    public final ViewGroup a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public boolean d = false;
    public boolean e = false;

    public es0(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    public static es0 f(ViewGroup viewGroup, im0 im0Var) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof es0) {
            return (es0) tag;
        }
        im0Var.getClass();
        es0 es0Var = new es0(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, es0Var);
        return es0Var;
    }

    public final void a(int i, int i2, ce1 ce1Var) {
        synchronized (this.b) {
            try {
                h40 h40Var = new h40();
                yx3 yx3VarD = d(ce1Var.c);
                if (yx3VarD != null) {
                    yx3VarD.c(i, i2);
                    return;
                }
                yx3 yx3Var = new yx3(i, i2, ce1Var, h40Var);
                this.b.add(yx3Var);
                yx3Var.d.add(new lg1(11, this, yx3Var, false));
                yx3Var.d.add(new kg1(10, this, yx3Var, false));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(ArrayList arrayList, boolean z) {
        boolean z2;
        ArrayList arrayList2;
        int size = arrayList.size();
        boolean z3 = false;
        yx3 yx3Var = null;
        int i = 0;
        yx3 yx3Var2 = null;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yx3 yx3Var3 = (yx3) obj;
            int iC = cd2.c(yx3Var3.c.v0);
            int iB = t00.B(yx3Var3.a);
            if (iB != 0) {
                if (iB != 1) {
                    if (iB == 2 || iB == 3) {
                    }
                } else if (iC != 2) {
                    yx3Var2 = yx3Var3;
                }
            }
            if (iC == 2 && yx3Var == null) {
                yx3Var = yx3Var3;
            }
        }
        if (ud1.F(2)) {
            Objects.toString(yx3Var);
            Objects.toString(yx3Var2);
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList(arrayList);
        ed1 ed1Var = ((yx3) t00.h(1, arrayList)).c;
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            dd1 dd1Var = ((yx3) obj2).c.y0;
            dd1 dd1Var2 = ed1Var.y0;
            dd1Var.b = dd1Var2.b;
            dd1Var.c = dd1Var2.c;
            dd1Var.d = dd1Var2.d;
            dd1Var.e = dd1Var2.e;
        }
        int size3 = arrayList.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            yx3 yx3Var4 = (yx3) obj3;
            h40 h40Var = new h40();
            yx3Var4.d();
            HashSet hashSet = yx3Var4.e;
            hashSet.add(h40Var);
            cs0 cs0Var = new cs0(yx3Var4, h40Var);
            cs0Var.U = z3;
            cs0Var.T = z;
            arrayList3.add(cs0Var);
            h40 h40Var2 = new h40();
            yx3Var4.d();
            hashSet.add(h40Var2);
            boolean z4 = (!z ? yx3Var4 == yx3Var2 : yx3Var4 == yx3Var) ? z3 : true;
            ds0 ds0Var = new ds0(yx3Var4, h40Var2);
            int i4 = yx3Var4.a;
            ed1 ed1Var2 = yx3Var4.c;
            if (i4 == 2) {
                if (z) {
                    dd1 dd1Var3 = ed1Var2.y0;
                } else {
                    ed1Var2.getClass();
                }
                if (z) {
                    dd1 dd1Var4 = ed1Var2.y0;
                } else {
                    dd1 dd1Var5 = ed1Var2.y0;
                }
            } else if (z) {
                dd1 dd1Var6 = ed1Var2.y0;
            } else {
                ed1Var2.getClass();
            }
            if (z4) {
                if (z) {
                    dd1 dd1Var7 = ed1Var2.y0;
                } else {
                    ed1Var2.getClass();
                }
            }
            arrayList4.add(ds0Var);
            yx3Var4.d.add(new lg1(this, arrayList5, yx3Var4));
            z3 = false;
        }
        HashMap map = new HashMap();
        int size4 = arrayList4.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj4 = arrayList4.get(i5);
            i5++;
            yx3 yx3Var5 = (yx3) ((ds0) obj4).R;
            cd2.c(yx3Var5.c.v0);
            int i6 = yx3Var5.a;
        }
        int size5 = arrayList4.size();
        int i7 = 0;
        while (i7 < size5) {
            Object obj5 = arrayList4.get(i7);
            i7++;
            ds0 ds0Var2 = (ds0) obj5;
            map.put((yx3) ds0Var2.R, Boolean.FALSE);
            ds0Var2.d();
        }
        boolean zContainsValue = map.containsValue(Boolean.TRUE);
        ViewGroup viewGroup = this.a;
        Context context = viewGroup.getContext();
        ArrayList arrayList6 = new ArrayList();
        int size6 = arrayList3.size();
        boolean z5 = false;
        int i8 = 0;
        while (i8 < size6) {
            Object obj6 = arrayList3.get(i8);
            i8++;
            cs0 cs0Var2 = (cs0) obj6;
            yx3 yx3Var6 = (yx3) cs0Var2.R;
            int iC2 = cd2.c(yx3Var6.c.v0);
            int i9 = yx3Var6.a;
            if (iC2 == i9 || !(iC2 == 2 || i9 == 2)) {
                z2 = zContainsValue;
                arrayList2 = arrayList3;
                cs0Var2.d();
                zContainsValue = z2;
                viewGroup = viewGroup;
                arrayList3 = arrayList2;
            } else {
                h93 h93VarL = cs0Var2.l(context);
                if (h93VarL == null) {
                    cs0Var2.d();
                } else {
                    Animator animator = (Animator) h93VarL.T;
                    if (animator == null) {
                        arrayList6.add(cs0Var2);
                    } else {
                        yx3 yx3Var7 = (yx3) cs0Var2.R;
                        ed1 ed1Var3 = yx3Var7.c;
                        z2 = zContainsValue;
                        arrayList2 = arrayList3;
                        if (Boolean.TRUE.equals(map.get(yx3Var7))) {
                            if (ud1.F(2)) {
                                Objects.toString(ed1Var3);
                            }
                            cs0Var2.d();
                            zContainsValue = z2;
                            viewGroup = viewGroup;
                            arrayList3 = arrayList2;
                        } else {
                            boolean z6 = yx3Var7.a == 3;
                            if (z6) {
                                arrayList5.remove(yx3Var7);
                            }
                            View view = ed1Var3.v0;
                            viewGroup.startViewTransition(view);
                            ViewGroup viewGroup2 = viewGroup;
                            animator.addListener(new as0(viewGroup2, view, z6, yx3Var7, cs0Var2));
                            animator.setTarget(view);
                            animator.start();
                            if (ud1.F(2)) {
                                yx3Var7.toString();
                            }
                            ((h40) cs0Var2.S).a(new h93(7, animator, yx3Var7, false));
                            zContainsValue = z2;
                            viewGroup = viewGroup2;
                            arrayList3 = arrayList2;
                            z5 = true;
                        }
                    }
                }
                z2 = zContainsValue;
                arrayList2 = arrayList3;
                zContainsValue = z2;
                viewGroup = viewGroup;
                arrayList3 = arrayList2;
            }
        }
        boolean z7 = zContainsValue;
        ViewGroup viewGroup3 = viewGroup;
        int size7 = arrayList6.size();
        int i10 = 0;
        while (i10 < size7) {
            Object obj7 = arrayList6.get(i10);
            i10++;
            cs0 cs0Var3 = (cs0) obj7;
            yx3 yx3Var8 = (yx3) cs0Var3.R;
            ed1 ed1Var4 = yx3Var8.c;
            if (z7) {
                if (ud1.F(2)) {
                    Objects.toString(ed1Var4);
                }
                cs0Var3.d();
            } else if (z5) {
                if (ud1.F(2)) {
                    Objects.toString(ed1Var4);
                }
                cs0Var3.d();
            } else {
                View view2 = ed1Var4.v0;
                h93 h93VarL2 = cs0Var3.l(context);
                h93VarL2.getClass();
                Animation animation = (Animation) h93VarL2.S;
                animation.getClass();
                if (yx3Var8.a != 1) {
                    view2.startAnimation(animation);
                    cs0Var3.d();
                } else {
                    viewGroup3.startViewTransition(view2);
                    hd1 hd1Var = new hd1(animation, viewGroup3, view2);
                    hd1Var.setAnimationListener(new bs0(yx3Var8, viewGroup3, view2, cs0Var3));
                    view2.startAnimation(hd1Var);
                    if (ud1.F(2)) {
                        yx3Var8.toString();
                    }
                }
                ((h40) cs0Var3.S).a(new r74(view2, viewGroup3, cs0Var3, yx3Var8, 12));
            }
        }
        int size8 = arrayList5.size();
        int i11 = 0;
        while (i11 < size8) {
            Object obj8 = arrayList5.get(i11);
            i11++;
            yx3 yx3Var9 = (yx3) obj8;
            cd2.a(yx3Var9.a, yx3Var9.c.v0);
        }
        arrayList5.clear();
        if (ud1.F(2)) {
            Objects.toString(yx3Var);
            Objects.toString(yx3Var2);
        }
    }

    public final void c() {
        if (this.e) {
            return;
        }
        ViewGroup viewGroup = this.a;
        WeakHashMap weakHashMap = zz4.a;
        if (!viewGroup.isAttachedToWindow()) {
            e();
            this.d = false;
            return;
        }
        synchronized (this.b) {
            try {
                if (!this.b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.c);
                    this.c.clear();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        yx3 yx3Var = (yx3) obj;
                        if (ud1.F(2)) {
                            Objects.toString(yx3Var);
                        }
                        yx3Var.a();
                        if (!yx3Var.g) {
                            this.c.add(yx3Var);
                        }
                    }
                    g();
                    ArrayList arrayList2 = new ArrayList(this.b);
                    this.b.clear();
                    this.c.addAll(arrayList2);
                    ud1.F(2);
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        ((yx3) obj2).d();
                    }
                    b(arrayList2, this.d);
                    this.d = false;
                    ud1.F(2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final yx3 d(ed1 ed1Var) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yx3 yx3Var = (yx3) obj;
            if (yx3Var.c.equals(ed1Var) && !yx3Var.f) {
                return yx3Var;
            }
        }
        return null;
    }

    public final void e() {
        ud1.F(2);
        ViewGroup viewGroup = this.a;
        WeakHashMap weakHashMap = zz4.a;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.b) {
            try {
                g();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((yx3) obj).d();
                }
                ArrayList arrayList2 = new ArrayList(this.c);
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    yx3 yx3Var = (yx3) obj2;
                    if (ud1.F(2)) {
                        if (!zIsAttachedToWindow) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Container ");
                            sb.append(this.a);
                            sb.append(" is not attached to window. ");
                        }
                        Objects.toString(yx3Var);
                    }
                    yx3Var.a();
                }
                ArrayList arrayList3 = new ArrayList(this.b);
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    yx3 yx3Var2 = (yx3) obj3;
                    if (ud1.F(2)) {
                        if (!zIsAttachedToWindow) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Container ");
                            sb2.append(this.a);
                            sb2.append(" is not attached to window. ");
                        }
                        Objects.toString(yx3Var2);
                    }
                    yx3Var2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yx3 yx3Var = (yx3) obj;
            if (yx3Var.b == 2) {
                yx3Var.c(cd2.b(yx3Var.c.G().getVisibility()), 1);
            }
        }
    }
}
