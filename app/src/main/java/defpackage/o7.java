package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.widget.HorizontalScrollView;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o7 implements DialogInterface.OnKeyListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ o7(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) throws Throwable {
        WebChromeClient.CustomViewCallback customViewCallback;
        int i2;
        View currentFocus;
        View view;
        boolean z;
        switch (this.R) {
            case 0:
                v7 v7Var = (v7) this.S;
                if (i != 4) {
                    return false;
                }
                if (v7Var.F != null) {
                    if (keyEvent.getAction() != 1 || (customViewCallback = v7Var.G) == null) {
                        return true;
                    }
                    customViewCallback.onCustomViewHidden();
                    return true;
                }
                if (keyEvent.getAction() != 1) {
                    return true;
                }
                v7Var.h.invoke();
                v7Var.d(true);
                return true;
            default:
                fq4 fq4Var = (fq4) this.S;
                if (keyEvent.getAction() == 0) {
                    if (i != 21) {
                        if (i != 22) {
                            z = false;
                        } else {
                            i2 = 66;
                        }
                        if (z) {
                            return true;
                        }
                    } else {
                        i2 = 17;
                    }
                    fv fvVar = fq4Var.d;
                    if (fvVar == null || (currentFocus = fvVar.getCurrentFocus()) == null) {
                        z = false;
                    } else {
                        ViewParent parent = currentFocus.getParent();
                        while (true) {
                            view = null;
                            if (parent != null && !(parent instanceof HorizontalScrollView)) {
                                if (parent instanceof RecyclerView) {
                                    e layoutManager = ((RecyclerView) parent).getLayoutManager();
                                    if (layoutManager == null || !layoutManager.e()) {
                                        view = parent;
                                    }
                                } else {
                                    if (parent instanceof ScrollView ? true : parent instanceof NestedScrollView ? true : parent instanceof ListView) {
                                        view = parent;
                                    } else {
                                        parent = parent.getParent();
                                    }
                                }
                            }
                        }
                        if (view != null) {
                            View viewFocusSearch = currentFocus.focusSearch(i2);
                            if (viewFocusSearch != null) {
                                if (viewFocusSearch != view) {
                                    boolean z2 = xn4.a;
                                    if (!xn4.o(viewFocusSearch, view)) {
                                    }
                                }
                                z = false;
                            }
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (z) {
                        return true;
                    }
                }
                return false;
        }
    }
}
