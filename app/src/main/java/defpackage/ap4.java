package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ap4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ bf1 a;
    public final /* synthetic */ u02 b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ap4(bf1 bf1Var, bf1 bf1Var2) {
        this.a = bf1Var;
        this.b = (u02) bf1Var2;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [bf1, u02] */
    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getAction() != 0) {
            return true;
        }
        View view = (View) this.a.invoke();
        if (view != null) {
            view.requestFocus();
            return true;
        }
        xv1.c(textView);
        Object systemService = textView.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(textView.getWindowToken(), 0);
        }
        this.b.invoke();
        return true;
    }
}
