package defpackage;

import android.app.Dialog;
import android.view.KeyEvent;
import android.widget.EditText;
import org.clipbox.player.R;
import org.clipbox.player.ui.AccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s3 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ KeyEvent.Callback S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s3(KeyEvent.Callback callback, Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(0);
        this.R = i;
        this.S = callback;
        this.U = obj;
        this.V = obj2;
        this.W = obj3;
        this.T = obj4;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                AccountActivity accountActivity = (AccountActivity) this.W;
                String string = c24.p0(((EditText) this.S).getText().toString()).toString();
                String string2 = c24.p0(((EditText) this.U).getText().toString()).toString();
                String string3 = ((EditText) this.V).getText().toString();
                if (c24.J(string) || c24.J(string2) || c24.J(string3)) {
                    df6.o(accountActivity, R.string.msg_all_fields_required, false);
                } else if (string3.length() < 8) {
                    df6.o(accountActivity, R.string.msg_password_min, false);
                } else if (t46.a(accountActivity, "recover_attempts") > 0) {
                    String string4 = accountActivity.getString(R.string.msg_too_many_attempts_fmt, Integer.valueOf(t46.a(accountActivity, "recover_attempts")));
                    xv1.e(string4, "getString(...)");
                    df6.p(accountActivity, string4, false);
                } else {
                    l46.c(pi5.a(accountActivity), null, new r3(string, string2, string3, accountActivity, (yh3) this.T, null), 3);
                }
                break;
            case 1:
                zc zcVar = (zc) this.U;
                EditText editText = (EditText) this.S;
                String string5 = editText.getText().toString();
                StringBuilder sb = new StringBuilder();
                int length = string5.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = string5.charAt(i);
                    if (Character.isLetterOrDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                String string6 = sb.toString();
                xv1.e(string6, "toString(...)");
                if (string6.length() >= 6) {
                    Dialog dialog = (Dialog) ((yh3) this.T).R;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                    l46.c(pi5.a(zcVar), null, new q3((String) this.V, string6, zcVar, (bf1) this.W, (qj0) null, 24), 3);
                } else {
                    editText.setError(zcVar.getString(R.string.pair_phone_not_found));
                }
                break;
            default:
                zc zcVar2 = (zc) this.S;
                l46.c(pi5.a(zcVar2), null, new h3((String) this.U, (String) this.V, (Integer) null, zcVar2, (String) this.W, (bf1) this.T, (qj0) null), 3);
                break;
        }
        return pu4.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(EditText editText, yh3 yh3Var, zc zcVar, String str, bf1 bf1Var) {
        super(0);
        this.R = 1;
        this.S = editText;
        this.T = yh3Var;
        this.U = zcVar;
        this.V = str;
        this.W = bf1Var;
    }
}
