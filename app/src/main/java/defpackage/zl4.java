package defpackage;

import android.content.Intent;
import android.view.View;
import android.widget.EditText;
import java.util.List;
import org.clipbox.player.tv.TvAccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zl4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvAccountActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zl4(TvAccountActivity tvAccountActivity, int i) {
        super(0);
        this.R = i;
        this.S = tvAccountActivity;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0072  */
    @Override // defpackage.bf1
    public final Object invoke() {
        EditText editText;
        int i = this.R;
        pu4 pu4Var = pu4.a;
        TvAccountActivity tvAccountActivity = this.S;
        switch (i) {
            case 0:
                int i2 = TvAccountActivity.T0;
                tvAccountActivity.F();
                return pu4Var;
            case 1:
                int i3 = TvAccountActivity.T0;
                tvAccountActivity.F();
                List list = tb3.a;
                Intent intentPutExtra = tb3.i(tvAccountActivity, false, true).putExtra("profiles_welcome", true);
                xv1.e(intentPutExtra, "putExtra(...)");
                tvAccountActivity.startActivity(intentPutExtra);
                return pu4Var;
            case 2:
                tvAccountActivity.N0 = false;
                return pu4Var;
            case 3:
                tvAccountActivity.R0 = false;
                tvAccountActivity.finish();
                return pu4Var;
            case 4:
                tvAccountActivity.R0 = false;
                tvAccountActivity.Q0 = true;
                return pu4Var;
            case 5:
                EditText editText2 = tvAccountActivity.A0;
                if (editText2 == null) {
                    xv1.q("codeField");
                    throw null;
                }
                if (editText2.getVisibility() == 0) {
                    Object parent = editText2.getParent();
                    View view = parent instanceof View ? (View) parent : null;
                    if (view == null || view.getVisibility() != 8) {
                        editText = tvAccountActivity.A0;
                        if (editText == null) {
                            xv1.q("codeField");
                            throw null;
                        }
                    } else {
                        editText = tvAccountActivity.w0;
                        if (editText == null) {
                            xv1.q("passField");
                            throw null;
                        }
                    }
                } else {
                    editText = tvAccountActivity.w0;
                    if (editText == null) {
                        xv1.q("passField");
                        throw null;
                    }
                }
                return editText;
            case 6:
                int i4 = TvAccountActivity.T0;
                tvAccountActivity.D();
                return pu4Var;
            case 7:
                EditText editText3 = tvAccountActivity.w0;
                if (editText3 != null) {
                    return editText3;
                }
                xv1.q("passField");
                throw null;
            case 8:
                int i5 = TvAccountActivity.T0;
                tvAccountActivity.D();
                return pu4Var;
            case 9:
                EditText editText4 = tvAccountActivity.B0;
                if (editText4 == null) {
                    xv1.q("confirmField");
                    throw null;
                }
                if (tvAccountActivity.O0 == tl4.S) {
                    return editText4;
                }
                return null;
            case 10:
                int i6 = TvAccountActivity.T0;
                tvAccountActivity.D();
                return pu4Var;
            default:
                int i7 = TvAccountActivity.T0;
                tvAccountActivity.D();
                return pu4Var;
        }
    }
}
