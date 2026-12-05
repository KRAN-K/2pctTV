package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class su1 extends InputConnectionWrapper {
    public final /* synthetic */ l7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su1(InputConnection inputConnection, l7 l7Var) {
        super(inputConnection, false);
        this.a = l7Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        b11 b11Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            b11Var = new b11(new uu1(inputContentInfo), 9);
        }
        if (this.a.h(b11Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
