package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class tk2 extends ud implements Menu {
    public final zj2 T;

    public tk2(Context context, zj2 zj2Var) {
        super(context);
        if (zj2Var == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.T = zj2Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return g(this.T.a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.T.addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr[i5] = g(menuItemArr2[i5]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.T.addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        vv3 vv3Var = (vv3) this.S;
        if (vv3Var != null) {
            vv3Var.clear();
        }
        this.T.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.T.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        return g(this.T.findItem(i));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return g(this.T.getItem(i));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.T.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return this.T.isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return this.T.performIdentifierAction(i, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return this.T.performShortcut(i, keyEvent, i2);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        if (((vv3) this.S) != null) {
            int i2 = 0;
            while (true) {
                vv3 vv3Var = (vv3) this.S;
                if (i2 >= vv3Var.T) {
                    break;
                }
                if (((v44) vv3Var.j(i2)).getGroupId() == i) {
                    ((vv3) this.S).l(i2);
                    i2--;
                }
                i2++;
            }
        }
        this.T.removeGroup(i);
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        if (((vv3) this.S) != null) {
            int i2 = 0;
            while (true) {
                vv3 vv3Var = (vv3) this.S;
                if (i2 >= vv3Var.T) {
                    break;
                }
                if (((v44) vv3Var.j(i2)).getItemId() == i) {
                    ((vv3) this.S).l(i2);
                    break;
                }
                i2++;
            }
        }
        this.T.removeItem(i);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        this.T.setGroupCheckable(i, z, z2);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        this.T.setGroupEnabled(i, z);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        this.T.setGroupVisible(i, z);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.T.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.T.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return this.T.addSubMenu(i);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return g(this.T.add(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return this.T.addSubMenu(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return g(this.T.a(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return this.T.addSubMenu(i, i2, i3, i4);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return g(this.T.add(i, i2, i3, i4));
    }
}
