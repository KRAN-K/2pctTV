package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cq3 extends fh3 {
    public mf0 a;
    public final ViewPager2 b;
    public final a15 c;
    public final LinearLayoutManager d;
    public int e;
    public int f;
    public final bq3 g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public cq3(ViewPager2 viewPager2) {
        this.b = viewPager2;
        a15 a15Var = viewPager2.d0;
        this.c = a15Var;
        this.d = (LinearLayoutManager) a15Var.getLayoutManager();
        this.g = new bq3();
        e();
    }

    @Override // defpackage.fh3
    public final void a(RecyclerView recyclerView, int i) {
        mf0 mf0Var;
        int i2 = this.e;
        if (!(i2 == 1 && this.f == 1) && i == 1) {
            this.e = 1;
            int i3 = this.i;
            if (i3 != -1) {
                this.h = i3;
                this.i = -1;
            } else if (this.h == -1) {
                this.h = this.d.c1();
            }
            d(1);
            return;
        }
        if ((i2 == 1 || i2 == 4) && i == 2) {
            if (this.k) {
                d(2);
                this.j = true;
                return;
            }
            return;
        }
        bq3 bq3Var = this.g;
        if ((i2 == 1 || i2 == 4) && i == 0) {
            f();
            if (!this.k) {
                int i4 = bq3Var.b;
                if (i4 != -1 && (mf0Var = this.a) != null) {
                    mf0Var.b(i4, 0.0f, 0);
                }
            } else if (bq3Var.c == 0) {
                int i5 = this.h;
                int i6 = bq3Var.b;
                if (i5 != i6) {
                    c(i6);
                }
            }
            d(0);
            e();
        }
        if (this.e == 2 && i == 0 && this.l) {
            f();
            if (bq3Var.c == 0) {
                int i7 = this.i;
                int i8 = bq3Var.b;
                if (i7 != i8) {
                    if (i8 == -1) {
                        i8 = 0;
                    }
                    c(i8);
                }
                d(0);
                e();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    @Override // defpackage.fh3
    public final void b(int i, RecyclerView recyclerView, int i2) {
        int i3;
        this.k = true;
        f();
        boolean z = this.j;
        bq3 bq3Var = this.g;
        if (z) {
            this.j = false;
            if (i2 <= 0) {
                if (i2 == 0) {
                    if ((i < 0) == (this.b.a0.I() == 1)) {
                        if (bq3Var.c != 0) {
                            i3 = bq3Var.b + 1;
                        }
                    }
                }
                i3 = bq3Var.b;
            } else if (bq3Var.c != 0) {
                i3 = bq3Var.b + 1;
            } else {
                i3 = bq3Var.b;
            }
            this.i = i3;
            if (this.h != i3) {
                c(i3);
            }
        } else if (this.e == 0) {
            int i4 = bq3Var.b;
            if (i4 == -1) {
                i4 = 0;
            }
            c(i4);
        }
        int i5 = bq3Var.b;
        if (i5 == -1) {
            i5 = 0;
        }
        float f = bq3Var.a;
        int i6 = bq3Var.c;
        mf0 mf0Var = this.a;
        if (mf0Var != null) {
            mf0Var.b(i5, f, i6);
        }
        int i7 = bq3Var.b;
        int i8 = this.i;
        if ((i7 == i8 || i8 == -1) && bq3Var.c == 0 && this.f != 1) {
            d(0);
            e();
        }
    }

    public final void c(int i) {
        mf0 mf0Var = this.a;
        if (mf0Var != null) {
            mf0Var.c(i);
        }
    }

    public final void d(int i) {
        if ((this.e == 3 && this.f == 0) || this.f == i) {
            return;
        }
        this.f = i;
        mf0 mf0Var = this.a;
        if (mf0Var != null) {
            mf0Var.a(i);
        }
    }

    public final void e() {
        this.e = 0;
        this.f = 0;
        bq3 bq3Var = this.g;
        bq3Var.b = -1;
        bq3Var.a = 0.0f;
        bq3Var.c = 0;
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.k = false;
        this.l = false;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0132  */
    /* JADX WARN: Code duplicated, block: B:65:0x013e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0148 A[LOOP:2: B:64:0x013c->B:67:0x0148, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x014b A[SYNTHETIC] */
    public final void f() {
        int top;
        int iX;
        int top2;
        int i;
        int bottom;
        int i2;
        LinearLayoutManager linearLayoutManager = this.d;
        int iC1 = linearLayoutManager.c1();
        bq3 bq3Var = this.g;
        bq3Var.b = iC1;
        if (iC1 == -1) {
            bq3Var.b = -1;
            bq3Var.a = 0.0f;
            bq3Var.c = 0;
            return;
        }
        View viewS = linearLayoutManager.s(iC1);
        if (viewS == null) {
            bq3Var.b = -1;
            bq3Var.a = 0.0f;
            bq3Var.c = 0;
            return;
        }
        int i3 = ((dh3) viewS.getLayoutParams()).b.left;
        int i4 = ((dh3) viewS.getLayoutParams()).b.right;
        int i5 = ((dh3) viewS.getLayoutParams()).b.top;
        int i6 = ((dh3) viewS.getLayoutParams()).b.bottom;
        ViewGroup.LayoutParams layoutParams = viewS.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i3 += marginLayoutParams.leftMargin;
            i4 += marginLayoutParams.rightMargin;
            i5 += marginLayoutParams.topMargin;
            i6 += marginLayoutParams.bottomMargin;
        }
        int height = viewS.getHeight() + i5 + i6;
        int width = viewS.getWidth() + i3 + i4;
        int i7 = linearLayoutManager.p;
        a15 a15Var = this.c;
        if (i7 == 0) {
            top = (viewS.getLeft() - i3) - a15Var.getPaddingLeft();
            if (this.b.a0.I() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewS.getTop() - i5) - a15Var.getPaddingTop();
        }
        int i8 = -top;
        bq3Var.c = i8;
        if (i8 >= 0) {
            bq3Var.a = height != 0 ? i8 / height : 0.0f;
            return;
        }
        int iX2 = linearLayoutManager.x();
        if (iX2 != 0) {
            boolean z = linearLayoutManager.p == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iX2, 2);
            for (int i9 = 0; i9 < iX2; i9++) {
                View viewW = linearLayoutManager.w(i9);
                if (viewW == null) {
                    throw new IllegalStateException("null view contained in the view hierarchy");
                }
                ViewGroup.LayoutParams layoutParams2 = viewW.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : ta.a;
                int[] iArr2 = iArr[i9];
                if (z) {
                    top2 = viewW.getLeft();
                    i = marginLayoutParams2.leftMargin;
                } else {
                    top2 = viewW.getTop();
                    i = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i;
                int[] iArr3 = iArr[i9];
                if (z) {
                    bottom = viewW.getRight();
                    i2 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = viewW.getBottom();
                    i2 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i2;
            }
            Arrays.sort(iArr, new be2(4));
            int i10 = 1;
            while (true) {
                if (i10 >= iX2) {
                    int[] iArr4 = iArr[0];
                    int i11 = iArr4[1];
                    int i12 = iArr4[0];
                    int i13 = i11 - i12;
                    if (i12 <= 0 && iArr[iX2 - 1][1] >= i13) {
                        if (linearLayoutManager.x() <= 1) {
                        }
                    }
                } else if (iArr[i10 - 1][1] == iArr[i10][0]) {
                    i10++;
                }
                iX = linearLayoutManager.x();
                for (int i14 = 0; i14 < iX; i14++) {
                    if (!ta.a(linearLayoutManager.w(i14))) {
                        throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                    }
                }
            }
        } else if (linearLayoutManager.x() <= 1) {
            iX = linearLayoutManager.x();
            while (i14 < iX) {
                if (!ta.a(linearLayoutManager.w(i14))) {
                    throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                }
            }
        }
        Locale locale = Locale.US;
        throw new IllegalStateException(cd2.l(bq3Var.c, "Page can only be offset by a positive amount, not by "));
    }
}
