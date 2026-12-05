package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zz4 {
    public static WeakHashMap a = null;
    public static Field b = null;
    public static boolean c = false;
    public static final int[] d = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
    public static final iz4 e = new iz4();
    public static final kz4 f = new kz4();

    public static f15 a(View view) {
        if (a == null) {
            a = new WeakHashMap();
        }
        f15 f15Var = (f15) a.get(view);
        if (f15Var != null) {
            return f15Var;
        }
        f15 f15Var2 = new f15(view);
        a.put(view, f15Var2);
        return f15Var2;
    }

    public static void b(View view, r55 r55Var) {
        WindowInsets windowInsetsG = r55Var.g();
        if (windowInsetsG != null) {
            WindowInsets windowInsetsA = lz4.a(view, windowInsetsG);
            if (windowInsetsA.equals(windowInsetsG)) {
                return;
            }
            r55.h(view, windowInsetsA);
        }
    }

    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = yz4.d;
        yz4 yz4Var = (yz4) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (yz4Var == null) {
            yz4Var = new yz4();
            yz4Var.a = null;
            yz4Var.b = null;
            yz4Var.c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, yz4Var);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = yz4Var.a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = yz4.d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (yz4Var.a == null) {
                            yz4Var.a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = yz4.d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                yz4Var.a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    yz4Var.a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        View viewA = yz4Var.a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                if (yz4Var.b == null) {
                    yz4Var.b = new SparseArray();
                }
                yz4Var.b.put(keyCode, new WeakReference(viewA));
            }
        }
        return viewA != null;
    }

    public static View.AccessibilityDelegate d(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return tz4.a(view);
        }
        if (c) {
            return null;
        }
        if (b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                c = true;
                return null;
            }
        }
        try {
            Object obj = b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            c = true;
            return null;
        }
    }

    public static CharSequence e(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = sz4.b(view);
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static ArrayList f(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] g(ce ceVar) {
        return Build.VERSION.SDK_INT >= 31 ? vz4.a(ceVar) : (String[]) ceVar.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static void h(int i, View view) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = e(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i);
                if (z) {
                    accessibilityEventObtain.getText().add(e(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e2);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(e(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static bj0 i(View view, bj0 bj0Var) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(bj0Var);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return vz4.b(view, bj0Var);
        }
        su2 su2Var = (su2) view.getTag(R.id.tag_on_receive_content_listener);
        tu2 tu2Var = e;
        if (su2Var == null) {
            if (view instanceof tu2) {
                tu2Var = (tu2) view;
            }
            return tu2Var.a(bj0Var);
        }
        bj0 bj0VarA = ((qa4) su2Var).a(view, bj0Var);
        if (bj0VarA == null) {
            return null;
        }
        if (view instanceof tu2) {
            tu2Var = (tu2) view;
        }
        return tu2Var.a(bj0VarA);
    }

    public static void j(int i, View view) {
        ArrayList arrayListF = f(view);
        for (int i2 = 0; i2 < arrayListF.size(); i2++) {
            if (((AccessibilityNodeInfoCompat.AccessibilityActionCompat) arrayListF.get(i2)).getId() == i) {
                arrayListF.remove(i2);
                return;
            }
        }
    }

    public static void k(View view, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, AccessibilityViewCommand accessibilityViewCommand) {
        if (accessibilityViewCommand == null) {
            j(accessibilityActionCompat.getId(), view);
            h(0, view);
            return;
        }
        o2 o2Var = null;
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompatCreateReplacementAction = accessibilityActionCompat.createReplacementAction(null, accessibilityViewCommand);
        View.AccessibilityDelegate accessibilityDelegateD = d(view);
        if (accessibilityDelegateD != null) {
            o2Var = accessibilityDelegateD instanceof n2 ? ((n2) accessibilityDelegateD).a : new o2(accessibilityDelegateD);
        }
        if (o2Var == null) {
            o2Var = new o2();
        }
        m(view, o2Var);
        j(accessibilityActionCompatCreateReplacementAction.getId(), view);
        f(view).add(accessibilityActionCompatCreateReplacementAction);
        h(0, view);
    }

    public static void l(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            tz4.d(view, context, iArr, attributeSet, typedArray, i, 0);
        }
    }

    public static void m(View view, o2 o2Var) {
        if (o2Var == null && (d(view) instanceof n2)) {
            o2Var = new o2();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(o2Var == null ? null : o2Var.b);
    }

    public static void n(View view, CharSequence charSequence) {
        new jz4(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).f(view, charSequence);
        kz4 kz4Var = f;
        if (charSequence == null) {
            kz4Var.R.remove(view);
            view.removeOnAttachStateChangeListener(kz4Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(kz4Var);
        } else {
            kz4Var.R.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(kz4Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(kz4Var);
            }
        }
    }
}
