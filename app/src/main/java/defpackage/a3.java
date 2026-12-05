package defpackage;

import android.app.Dialog;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.clipbox.player.R;
import org.clipbox.player.ui.AccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a3 implements View.OnClickListener {
    public final /* synthetic */ int R = 1;
    public final /* synthetic */ AccountActivity S;
    public final /* synthetic */ qi4 T;
    public final /* synthetic */ Dialog U;

    public /* synthetic */ a3(qi4 qi4Var, AccountActivity accountActivity, Dialog dialog) {
        this.T = qi4Var;
        this.S = accountActivity;
        this.U = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.R) {
            case 0:
                int i = AccountActivity.x0;
                qi4 qi4Var = this.T;
                TextView textView = (TextView) qi4Var.T;
                String string = c24.p0(((EditText) qi4Var.V).getText().toString()).toString();
                boolean zJ = c24.J(string);
                AccountActivity accountActivity = this.S;
                if (!zJ) {
                    String strD = j93.a.d(accountActivity);
                    if (strD != null) {
                        ((TextView) qi4Var.X).setText("…");
                        ((LinearLayout) qi4Var.W).setEnabled(false);
                        l46.c(pi5.a(accountActivity), null, new n3(strD, string, accountActivity, this.U, qi4Var, (qj0) null), 3);
                        break;
                    }
                } else {
                    textView.setText(accountActivity.getString(R.string.msg_username_empty));
                    textView.setVisibility(0);
                    break;
                }
                break;
            default:
                int i2 = AccountActivity.x0;
                j93 j93Var = j93.a;
                AccountActivity accountActivity2 = this.S;
                String strD2 = j93Var.d(accountActivity2);
                if (strD2 != null) {
                    qi4 qi4Var2 = this.T;
                    ((TextView) qi4Var2.X).setText("…");
                    ((LinearLayout) qi4Var2.W).setEnabled(false);
                    l46.c(pi5.a(accountActivity2), null, new q3(strD2, qi4Var2, accountActivity2, this.U, (qj0) null, 0), 3);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ a3(AccountActivity accountActivity, qi4 qi4Var, Dialog dialog) {
        this.S = accountActivity;
        this.T = qi4Var;
        this.U = dialog;
    }
}
