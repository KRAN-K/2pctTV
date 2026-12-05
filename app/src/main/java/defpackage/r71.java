package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class r71 extends o2 {
    public static final Rect n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public static final hl0 o;
    public static final im0 p;
    public final AccessibilityManager h;
    public final View i;
    public q71 j;
    public final Rect d = new Rect();
    public final Rect e = new Rect();
    public final Rect f = new Rect();
    public final int[] g = new int[2];
    public int k = Integer.MIN_VALUE;
    public int l = Integer.MIN_VALUE;
    public int m = Integer.MIN_VALUE;

    static {
        int i = 7;
        o = new hl0(i);
        p = new im0(i);
    }

    public r71(View view) {
        this.i = view;
        this.h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap weakHashMap = zz4.a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @Override // defpackage.o2
    public final AccessibilityNodeProviderCompat b(View view) {
        if (this.j == null) {
            this.j = new q71(this);
        }
        return this.j;
    }

    @Override // defpackage.o2
    public final void d(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        this.a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.unwrap());
        t(accessibilityNodeInfoCompat);
    }

    public final boolean j(int i) {
        if (this.l != i) {
            return false;
        }
        this.l = Integer.MIN_VALUE;
        v(i, false);
        x(i, 8);
        return true;
    }

    public final AccessibilityEvent k(int i, int i2) {
        View view = this.i;
        if (i == -1) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
            return accessibilityEventObtain;
        }
        AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain(i2);
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatR = r(i);
        accessibilityEventObtain2.getText().add(accessibilityNodeInfoCompatR.getText());
        accessibilityEventObtain2.setContentDescription(accessibilityNodeInfoCompatR.getContentDescription());
        accessibilityEventObtain2.setScrollable(accessibilityNodeInfoCompatR.isScrollable());
        accessibilityEventObtain2.setPassword(accessibilityNodeInfoCompatR.isPassword());
        accessibilityEventObtain2.setEnabled(accessibilityNodeInfoCompatR.isEnabled());
        accessibilityEventObtain2.setChecked(accessibilityNodeInfoCompatR.isChecked());
        if (accessibilityEventObtain2.getText().isEmpty() && accessibilityEventObtain2.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain2.setClassName(accessibilityNodeInfoCompatR.getClassName());
        AccessibilityRecordCompat.setSource(accessibilityEventObtain2, view, i);
        accessibilityEventObtain2.setPackageName(view.getContext().getPackageName());
        return accessibilityEventObtain2;
    }

    public final AccessibilityNodeInfoCompat l(int i) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtain = AccessibilityNodeInfoCompat.obtain();
        accessibilityNodeInfoCompatObtain.setEnabled(true);
        accessibilityNodeInfoCompatObtain.setFocusable(true);
        accessibilityNodeInfoCompatObtain.setClassName("android.view.View");
        Rect rect = n;
        accessibilityNodeInfoCompatObtain.setBoundsInParent(rect);
        accessibilityNodeInfoCompatObtain.setBoundsInScreen(rect);
        View view = this.i;
        accessibilityNodeInfoCompatObtain.setParent(view);
        u(i, accessibilityNodeInfoCompatObtain);
        if (accessibilityNodeInfoCompatObtain.getText() == null && accessibilityNodeInfoCompatObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.e;
        accessibilityNodeInfoCompatObtain.getBoundsInParent(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoCompatObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoCompatObtain.setPackageName(view.getContext().getPackageName());
        accessibilityNodeInfoCompatObtain.setSource(view, i);
        if (this.k == i) {
            accessibilityNodeInfoCompatObtain.setAccessibilityFocused(true);
            accessibilityNodeInfoCompatObtain.addAction(128);
        } else {
            accessibilityNodeInfoCompatObtain.setAccessibilityFocused(false);
            accessibilityNodeInfoCompatObtain.addAction(64);
        }
        boolean z = this.l == i;
        if (z) {
            accessibilityNodeInfoCompatObtain.addAction(2);
        } else if (accessibilityNodeInfoCompatObtain.isFocusable()) {
            accessibilityNodeInfoCompatObtain.addAction(1);
        }
        accessibilityNodeInfoCompatObtain.setFocused(z);
        int[] iArr = this.g;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.d;
        accessibilityNodeInfoCompatObtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            accessibilityNodeInfoCompatObtain.getBoundsInParent(rect3);
            if (accessibilityNodeInfoCompatObtain.mParentVirtualDescendantId != -1) {
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtain2 = AccessibilityNodeInfoCompat.obtain();
                for (int i2 = accessibilityNodeInfoCompatObtain.mParentVirtualDescendantId; i2 != -1; i2 = accessibilityNodeInfoCompatObtain2.mParentVirtualDescendantId) {
                    accessibilityNodeInfoCompatObtain2.setParent(view, -1);
                    accessibilityNodeInfoCompatObtain2.setBoundsInParent(rect);
                    u(i2, accessibilityNodeInfoCompatObtain2);
                    accessibilityNodeInfoCompatObtain2.getBoundsInParent(rect2);
                    rect3.offset(rect2.left, rect2.top);
                }
                accessibilityNodeInfoCompatObtain2.recycle();
            }
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.f;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                accessibilityNodeInfoCompatObtain.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (parent instanceof View) {
                        View view2 = (View) parent;
                        if (view2.getAlpha() > 0.0f && view2.getVisibility() == 0) {
                            parent = view2.getParent();
                        }
                    }
                    if (parent != null) {
                        accessibilityNodeInfoCompatObtain.setVisibleToUser(true);
                    }
                }
            }
        }
        return accessibilityNodeInfoCompatObtain;
    }

    public final boolean m(MotionEvent motionEvent) {
        int i;
        AccessibilityManager accessibilityManager = this.h;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iN = n(motionEvent.getX(), motionEvent.getY());
            int i2 = this.m;
            if (i2 != iN) {
                this.m = iN;
                x(iN, 128);
                x(i2, 256);
            }
            if (iN == Integer.MIN_VALUE) {
                return false;
            }
        } else {
            if (action != 10 || (i = this.m) == Integer.MIN_VALUE) {
                return false;
            }
            if (i != Integer.MIN_VALUE) {
                this.m = Integer.MIN_VALUE;
                x(Integer.MIN_VALUE, 128);
                x(i, 256);
                return true;
            }
        }
        return true;
    }

    public abstract int n(float f, float f2);

    public abstract void o(ArrayList arrayList);

    public final void p(int i) {
        View view;
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = (view = this.i).getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventK = k(i, 2048);
        AccessibilityEventCompat.setContentChangeTypes(accessibilityEventK, 0);
        parent.requestSendAccessibilityEvent(view, accessibilityEventK);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:51:0x0104  */
    /* JADX WARN: Code duplicated, block: B:54:0x010d  */
    /* JADX WARN: Code duplicated, block: B:57:0x011a  */
    /* JADX WARN: Code duplicated, block: B:66:0x012f  */
    /* JADX WARN: Code duplicated, block: B:68:0x014d  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a5  */
    public final boolean q(int i, Rect rect) {
        int i2;
        int i3;
        Object obj;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat;
        int i4;
        int i5;
        int i6;
        Rect rect2;
        int i7;
        Rect rect3;
        int i8;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2;
        int i9;
        int iE;
        int iF;
        ArrayList arrayList = new ArrayList();
        o(arrayList);
        xx3 xx3Var = new xx3();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            xx3Var.c(((Integer) arrayList.get(i10)).intValue(), l(((Integer) arrayList.get(i10)).intValue()));
        }
        int i11 = this.l;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat3 = i11 == Integer.MIN_VALUE ? null : (AccessibilityNodeInfoCompat) xx3Var.b(i11, null);
        hl0 hl0Var = o;
        im0 im0Var = p;
        View view = this.i;
        if (i == 1 || i == 2) {
            i2 = -1;
            i3 = 0;
            WeakHashMap weakHashMap = zz4.a;
            boolean z = view.getLayoutDirection() == 1;
            im0Var.getClass();
            int i12 = xx3Var.T;
            ArrayList arrayList2 = new ArrayList(i12);
            for (int i13 = 0; i13 < i12; i13++) {
                arrayList2.add((AccessibilityNodeInfoCompat) xx3Var.S[i13]);
            }
            Collections.sort(arrayList2, new rb1(z, hl0Var));
            if (i == 1) {
                int size = arrayList2.size();
                if (accessibilityNodeInfoCompat3 != null) {
                    size = arrayList2.indexOf(accessibilityNodeInfoCompat3);
                }
                int i14 = size - 1;
                if (i14 >= 0) {
                    obj = arrayList2.get(i14);
                } else {
                    obj = null;
                }
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (accessibilityNodeInfoCompat3 == null ? -1 : arrayList2.lastIndexOf(accessibilityNodeInfoCompat3)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                } else {
                    obj = null;
                }
            }
            accessibilityNodeInfoCompat = (AccessibilityNodeInfoCompat) obj;
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect4 = new Rect();
            int i15 = this.l;
            if (i15 != Integer.MIN_VALUE) {
                r(i15).getBoundsInParent(rect4);
            } else {
                if (rect != null) {
                    rect4.set(rect);
                } else {
                    int width = view.getWidth();
                    int height = view.getHeight();
                    if (i == 17) {
                        i6 = -1;
                        rect4.set(width, 0, width, height);
                    } else if (i == 33) {
                        i6 = -1;
                        rect4.set(0, height, width, height);
                    } else if (i == 66) {
                        i6 = -1;
                        rect4.set(-1, 0, -1, height);
                    } else {
                        if (i != 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        i6 = -1;
                        rect4.set(0, -1, width, -1);
                    }
                }
                rect2 = new Rect(rect4);
                if (i != 17) {
                    i3 = 0;
                    rect2.offset(rect4.width() + 1, 0);
                } else if (i != 33) {
                    i3 = 0;
                    rect2.offset(0, rect4.height() + 1);
                } else if (i != 66) {
                    i3 = 0;
                    rect2.offset(-(rect4.width() + 1), 0);
                } else {
                    if (i == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i3 = 0;
                    rect2.offset(0, -(rect4.height() + 1));
                }
                im0Var.getClass();
                i7 = xx3Var.T;
                rect3 = new Rect();
                accessibilityNodeInfoCompat = null;
                for (i8 = i3; i8 < i7; i8++) {
                    accessibilityNodeInfoCompat2 = (AccessibilityNodeInfoCompat) xx3Var.S[i8];
                    if (accessibilityNodeInfoCompat2 == accessibilityNodeInfoCompat3) {
                        hl0Var.getClass();
                        accessibilityNodeInfoCompat2.getBoundsInParent(rect3);
                        if (nb6.d(i, rect4, rect3)) {
                            if (nb6.d(i, rect4, rect2) || nb6.a(i, rect4, rect3, rect2)) {
                                rect2.set(rect3);
                                accessibilityNodeInfoCompat = accessibilityNodeInfoCompat2;
                            } else if (nb6.a(i, rect4, rect2, rect3)) {
                                int iE2 = nb6.e(i, rect4, rect3);
                                int iF2 = nb6.f(i, rect4, rect3);
                                i9 = (iF2 * iF2) + (iE2 * 13 * iE2);
                                iE = nb6.e(i, rect4, rect2);
                                iF = nb6.f(i, rect4, rect2);
                                if (i9 < (iF * iF) + (iE * 13 * iE)) {
                                    rect2.set(rect3);
                                    accessibilityNodeInfoCompat = accessibilityNodeInfoCompat2;
                                }
                            }
                        }
                    }
                }
                i2 = i6;
            }
            i6 = -1;
            rect2 = new Rect(rect4);
            if (i != 17) {
                i3 = 0;
                rect2.offset(rect4.width() + 1, 0);
            } else if (i != 33) {
                i3 = 0;
                rect2.offset(0, rect4.height() + 1);
            } else if (i != 66) {
                i3 = 0;
                rect2.offset(-(rect4.width() + 1), 0);
            } else {
                if (i == 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                i3 = 0;
                rect2.offset(0, -(rect4.height() + 1));
            }
            im0Var.getClass();
            i7 = xx3Var.T;
            rect3 = new Rect();
            accessibilityNodeInfoCompat = null;
            while (i8 < i7) {
                accessibilityNodeInfoCompat2 = (AccessibilityNodeInfoCompat) xx3Var.S[i8];
                if (accessibilityNodeInfoCompat2 == accessibilityNodeInfoCompat3) {
                    hl0Var.getClass();
                    accessibilityNodeInfoCompat2.getBoundsInParent(rect3);
                    if (nb6.d(i, rect4, rect3)) {
                        if (nb6.d(i, rect4, rect2)) {
                            rect2.set(rect3);
                            accessibilityNodeInfoCompat = accessibilityNodeInfoCompat2;
                        } else if (nb6.a(i, rect4, rect2, rect3)) {
                            int iE3 = nb6.e(i, rect4, rect3);
                            int iF3 = nb6.f(i, rect4, rect3);
                            i9 = (iF3 * iF3) + (iE3 * 13 * iE3);
                            iE = nb6.e(i, rect4, rect2);
                            iF = nb6.f(i, rect4, rect2);
                            if (i9 < (iF * iF) + (iE * 13 * iE)) {
                                rect2.set(rect3);
                                accessibilityNodeInfoCompat = accessibilityNodeInfoCompat2;
                            }
                        }
                    }
                }
            }
            i2 = i6;
        }
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat4 = accessibilityNodeInfoCompat;
        if (accessibilityNodeInfoCompat4 == null) {
            i5 = Integer.MIN_VALUE;
        } else {
            int i16 = i3;
            while (true) {
                if (i16 >= xx3Var.T) {
                    i4 = i2;
                    break;
                }
                if (xx3Var.S[i16] == accessibilityNodeInfoCompat4) {
                    i4 = i16;
                    break;
                }
                i16++;
            }
            i5 = xx3Var.R[i4];
        }
        return w(i5);
    }

    public final AccessibilityNodeInfoCompat r(int i) {
        if (i != -1) {
            return l(i);
        }
        View view = this.i;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtain = AccessibilityNodeInfoCompat.obtain(view);
        WeakHashMap weakHashMap = zz4.a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompatObtain.unwrap());
        ArrayList arrayList = new ArrayList();
        o(arrayList);
        if (accessibilityNodeInfoCompatObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            accessibilityNodeInfoCompatObtain.addChild(view, ((Integer) arrayList.get(i2)).intValue());
        }
        return accessibilityNodeInfoCompatObtain;
    }

    public abstract boolean s(int i, int i2, Bundle bundle);

    public abstract void u(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat);

    public final boolean w(int i) {
        int i2;
        View view = this.i;
        if ((!view.isFocused() && !view.requestFocus()) || (i2 = this.l) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            j(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.l = i;
        v(i, true);
        x(i, 8);
        return true;
    }

    public final void x(int i, int i2) {
        View view;
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = (view = this.i).getParent()) == null) {
            return;
        }
        parent.requestSendAccessibilityEvent(view, k(i, i2));
    }

    public void t(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
    }

    public void v(int i, boolean z) {
    }
}
