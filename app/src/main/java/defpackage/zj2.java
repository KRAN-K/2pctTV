package defpackage;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class zj2 implements Menu {
    public static final int[] p0 = {1, 4, 5, 3, 2, 0};
    public final Context R;
    public final Resources S;
    public boolean T;
    public final boolean U;
    public xj2 V;
    public final ArrayList W;
    public final ArrayList X;
    public boolean Y;
    public final ArrayList Z;
    public final ArrayList a0;
    public boolean b0;
    public CharSequence d0;
    public Drawable e0;
    public View f0;
    public dk2 m0;
    public boolean o0;
    public int c0 = 0;
    public boolean g0 = false;
    public boolean h0 = false;
    public boolean i0 = false;
    public boolean j0 = false;
    public final ArrayList k0 = new ArrayList();
    public final CopyOnWriteArrayList l0 = new CopyOnWriteArrayList();
    public boolean n0 = false;

    public zj2(Context context) {
        boolean zB;
        boolean z = false;
        this.R = context;
        Resources resources = context.getResources();
        this.S = resources;
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = true;
        this.Z = new ArrayList();
        this.a0 = new ArrayList();
        this.b0 = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = d05.a;
            if (Build.VERSION.SDK_INT >= 28) {
                zB = b05.b(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zB = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zB) {
                z = true;
            }
        }
        this.U = z;
    }

    public final dk2 a(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 < 0 || i5 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i6 = (p0[i5] << 16) | (65535 & i3);
        dk2 dk2Var = new dk2(this, i, i2, i3, i6, charSequence, this.c0);
        ArrayList arrayList = this.W;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((dk2) arrayList.get(size)).U <= i6) {
                i4 = size + 1;
                arrayList.add(i4, dk2Var);
                p(true);
                return dk2Var;
            }
        }
        i4 = 0;
        arrayList.add(i4, dk2Var);
        p(true);
        return dk2Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.R.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            dk2 dk2VarA = a(i, i2, i3, resolveInfo.loadLabel(packageManager));
            dk2VarA.setIcon(resolveInfo.loadIcon(packageManager));
            dk2VarA.X = intent2;
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = dk2VarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(qk2 qk2Var, Context context) {
        this.l0.add(new WeakReference(qk2Var));
        qk2Var.l(context, this);
        this.b0 = true;
    }

    public final void c(boolean z) {
        if (this.j0) {
            return;
        }
        this.j0 = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.l0;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            qk2 qk2Var = (qk2) weakReference.get();
            if (qk2Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                qk2Var.d(this, z);
            }
        }
        this.j0 = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        dk2 dk2Var = this.m0;
        if (dk2Var != null) {
            d(dk2Var);
        }
        this.W.clear();
        p(true);
    }

    public final void clearHeader() {
        this.e0 = null;
        this.d0 = null;
        this.f0 = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(dk2 dk2Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.l0;
        boolean zE = false;
        if (!copyOnWriteArrayList.isEmpty() && this.m0 == dk2Var) {
            w();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                qk2 qk2Var = (qk2) weakReference.get();
                if (qk2Var != null) {
                    zE = qk2Var.e(dk2Var);
                    if (zE) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            v();
            if (zE) {
                this.m0 = null;
            }
        }
        return zE;
    }

    public boolean e(zj2 zj2Var, MenuItem menuItem) {
        xj2 xj2Var = this.V;
        return xj2Var != null && xj2Var.j(zj2Var, menuItem);
    }

    public boolean f(dk2 dk2Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.l0;
        boolean zI = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            qk2 qk2Var = (qk2) weakReference.get();
            if (qk2Var != null) {
                zI = qk2Var.i(dk2Var);
                if (zI) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        v();
        if (zI) {
            this.m0 = dk2Var;
        }
        return zI;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            dk2 dk2Var = (dk2) arrayList.get(i2);
            if (dk2Var.R == i) {
                return dk2Var;
            }
            if (dk2Var.hasSubMenu() && (menuItemFindItem = dk2Var.f0.findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final dk2 g(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.k0;
        arrayList.clear();
        h(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (dk2) arrayList.get(0);
        }
        boolean zN = n();
        for (int i2 = 0; i2 < size; i2++) {
            dk2 dk2Var = (dk2) arrayList.get(i2);
            char c = zN ? dk2Var.a0 : dk2Var.Y;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (zN && c == '\b' && i == 67))) {
                return dk2Var;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.W.get(i);
    }

    public final void h(List list, int i, KeyEvent keyEvent) {
        boolean zN = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList = this.W;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                dk2 dk2Var = (dk2) arrayList.get(i2);
                if (dk2Var.hasSubMenu()) {
                    dk2Var.f0.h(list, i, keyEvent);
                }
                char c = zN ? dk2Var.a0 : dk2Var.Y;
                if ((modifiers & 69647) == ((zN ? dk2Var.b0 : dk2Var.Z) & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (zN && c == '\b' && i == 67)) && dk2Var.isEnabled()) {
                        list.add(dk2Var);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.o0) {
            return true;
        }
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((dk2) arrayList.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList arrayListL = l();
        if (this.b0) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.l0;
            boolean zC = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                qk2 qk2Var = (qk2) weakReference.get();
                if (qk2Var == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zC |= qk2Var.c();
                }
            }
            ArrayList arrayList = this.Z;
            ArrayList arrayList2 = this.a0;
            if (zC) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListL.size();
                for (int i = 0; i < size; i++) {
                    dk2 dk2Var = (dk2) arrayListL.get(i);
                    if ((dk2Var.o0 & 32) == 32) {
                        arrayList.add(dk2Var);
                    } else {
                        arrayList2.add(dk2Var);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(l());
            }
            this.b0 = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return g(i, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public final ArrayList l() {
        boolean z = this.Y;
        ArrayList arrayList = this.X;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.W;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            dk2 dk2Var = (dk2) arrayList2.get(i);
            if (dk2Var.isVisible()) {
                arrayList.add(dk2Var);
            }
        }
        this.Y = false;
        this.b0 = true;
        return arrayList;
    }

    public boolean m() {
        return this.n0;
    }

    public boolean n() {
        return this.T;
    }

    public boolean o() {
        return this.U;
    }

    public void p(boolean z) {
        if (this.g0) {
            this.h0 = true;
            if (z) {
                this.i0 = true;
                return;
            }
            return;
        }
        if (z) {
            this.Y = true;
            this.b0 = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.l0;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            qk2 qk2Var = (qk2) weakReference.get();
            if (qk2Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                qk2Var.j();
            }
        }
        v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return q(findItem(i), null, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        dk2 dk2VarG = g(i, keyEvent);
        boolean zQ = dk2VarG != null ? q(dk2VarG, null, i2) : false;
        if ((i2 & 2) != 0) {
            c(true);
        }
        return zQ;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ac A[SYNTHETIC] */
    public final boolean q(MenuItem menuItem, qk2 qk2Var, int i) {
        ek2 ek2Var;
        boolean zExpandActionView;
        ek2 ek2Var2;
        boolean z;
        t24 t24Var;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList;
        qk2 qk2Var2;
        dk2 dk2Var = (dk2) menuItem;
        boolean zB = false;
        if (dk2Var == null || !dk2Var.isEnabled()) {
            return false;
        }
        zj2 zj2Var = dk2Var.e0;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = dk2Var.g0;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(dk2Var)) && !zj2Var.e(zj2Var, dk2Var)) {
            Intent intent = dk2Var.X;
            if (intent != null) {
                try {
                    zj2Var.R.startActivity(intent);
                } catch (ActivityNotFoundException e) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
                    ek2Var = dk2Var.r0;
                    if (ek2Var == null) {
                    }
                    zExpandActionView = false;
                    ek2Var2 = dk2Var.r0;
                    if (ek2Var2 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (dk2Var.e()) {
                        zExpandActionView |= dk2Var.expandActionView();
                        if (zExpandActionView) {
                            c(true);
                        }
                    } else if (dk2Var.hasSubMenu()) {
                        if ((i & 4) == 0) {
                            c(false);
                        }
                        if (!dk2Var.hasSubMenu()) {
                            t24 t24Var2 = new t24(this.R, this, dk2Var);
                            dk2Var.f0 = t24Var2;
                            t24Var2.setHeaderTitle(dk2Var.V);
                        }
                        t24Var = dk2Var.f0;
                        if (z) {
                            ek2Var2.b.onPrepareSubMenu(t24Var);
                        }
                        copyOnWriteArrayList = this.l0;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            if (qk2Var != null) {
                            }
                            for (WeakReference weakReference : copyOnWriteArrayList) {
                                qk2Var2 = (qk2) weakReference.get();
                                if (qk2Var2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zB) {
                                    zB = qk2Var2.b(t24Var);
                                }
                            }
                        }
                        zExpandActionView |= zB;
                        if (!zExpandActionView) {
                            c(true);
                        }
                    } else {
                        if ((i & 4) == 0) {
                            c(false);
                        }
                        if (!dk2Var.hasSubMenu()) {
                            t24 t24Var3 = new t24(this.R, this, dk2Var);
                            dk2Var.f0 = t24Var3;
                            t24Var3.setHeaderTitle(dk2Var.V);
                        }
                        t24Var = dk2Var.f0;
                        if (z) {
                            ek2Var2.b.onPrepareSubMenu(t24Var);
                        }
                        copyOnWriteArrayList = this.l0;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            zB = qk2Var != null ? qk2Var.b(t24Var) : false;
                            while (r8.hasNext()) {
                                qk2Var2 = (qk2) weakReference.get();
                                if (qk2Var2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zB) {
                                    zB = qk2Var2.b(t24Var);
                                }
                            }
                        }
                        zExpandActionView |= zB;
                        if (!zExpandActionView) {
                            c(true);
                        }
                    }
                    return zExpandActionView;
                }
                zExpandActionView = true;
            } else {
                ek2Var = dk2Var.r0;
                if (ek2Var == null && ek2Var.b.onPerformDefaultAction()) {
                    zExpandActionView = true;
                } else {
                    zExpandActionView = false;
                }
            }
        } else {
            zExpandActionView = true;
        }
        ek2Var2 = dk2Var.r0;
        if (ek2Var2 == null && ek2Var2.b.hasSubMenu()) {
            z = true;
        } else {
            z = false;
        }
        if (dk2Var.e()) {
            zExpandActionView |= dk2Var.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else if (dk2Var.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                c(false);
            }
            if (!dk2Var.hasSubMenu()) {
                t24 t24Var4 = new t24(this.R, this, dk2Var);
                dk2Var.f0 = t24Var4;
                t24Var4.setHeaderTitle(dk2Var.V);
            }
            t24Var = dk2Var.f0;
            if (z) {
                ek2Var2.b.onPrepareSubMenu(t24Var);
            }
            copyOnWriteArrayList = this.l0;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (qk2Var != null) {
                }
                while (r8.hasNext()) {
                    qk2Var2 = (qk2) weakReference.get();
                    if (qk2Var2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zB) {
                        zB = qk2Var2.b(t24Var);
                    }
                }
            }
            zExpandActionView |= zB;
            if (!zExpandActionView) {
                c(true);
            }
        } else if ((i & 1) == 0) {
            c(true);
        }
        return zExpandActionView;
    }

    public final void r(qk2 qk2Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.l0;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            qk2 qk2Var2 = (qk2) weakReference.get();
            if (qk2Var2 == null || qk2Var2 == qk2Var) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((dk2) arrayList.get(i3)).S == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = arrayList.size() - i3;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= size2 || ((dk2) arrayList.get(i3)).S != i) {
                    break;
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    arrayList.remove(i3);
                }
                i2 = i4;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((dk2) arrayList.get(i2)).R == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i2);
        p(true);
    }

    public final void s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = this.W.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((t24) item.getSubMenu()).s(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            dk2 dk2Var = (dk2) arrayList.get(i2);
            if (dk2Var.S == i) {
                dk2Var.f(z2);
                dk2Var.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.n0 = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            dk2 dk2Var = (dk2) arrayList.get(i2);
            if (dk2Var.S == i) {
                dk2Var.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            dk2 dk2Var = (dk2) arrayList.get(i2);
            if (dk2Var.S == i) {
                int i3 = dk2Var.o0;
                int i4 = (i3 & (-9)) | (z ? 0 : 8);
                dk2Var.o0 = i4;
                if (i3 != i4) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.T = z;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.W.size();
    }

    public final void t(Bundle bundle) {
        int size = this.W.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((t24) item.getSubMenu()).t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void u(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        if (view != null) {
            this.f0 = view;
            this.d0 = null;
            this.e0 = null;
        } else {
            if (i > 0) {
                this.d0 = this.S.getText(i);
            } else if (charSequence != null) {
                this.d0 = charSequence;
            }
            if (i2 > 0) {
                this.e0 = gj0.b(this.R, i2);
            } else if (drawable != null) {
                this.e0 = drawable;
            }
            this.f0 = null;
        }
        p(false);
    }

    public final void v() {
        this.g0 = false;
        if (this.h0) {
            this.h0 = false;
            p(this.i0);
        }
    }

    public final void w() {
        if (this.g0) {
            return;
        }
        this.g0 = true;
        this.h0 = false;
        this.i0 = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return a(0, 0, 0, this.S.getString(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.S.getString(i));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        dk2 dk2VarA = a(i, i2, i3, charSequence);
        t24 t24Var = new t24(this.R, this, dk2VarA);
        dk2VarA.f0 = t24Var;
        t24Var.setHeaderTitle(dk2VarA.V);
        return t24Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return a(i, i2, i3, this.S.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.S.getString(i4));
    }

    public zj2 k() {
        return this;
    }
}
