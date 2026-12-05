package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.Window;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s5 implements DialogInterface.OnShowListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s5(KeyEvent.Callback callback, Object obj, int i) {
        this.a = i;
        this.b = callback;
        this.c = obj;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        switch (this.a) {
            case 0:
                zc zcVar = (zc) this.b;
                b6 b6Var = (b6) this.c;
                xv1.f(zcVar, "$activity");
                xv1.f(b6Var, "$callbacks");
                zcVar.registerComponentCallbacks(b6Var);
                break;
            default:
                EditText editText = (EditText) this.b;
                k9 k9Var = (k9) this.c;
                xv1.f(editText, "$input");
                xv1.f(k9Var, "$d");
                editText.requestFocus();
                Window window = k9Var.getWindow();
                if (window != null) {
                    window.setSoftInputMode(5);
                }
                break;
        }
    }
}
