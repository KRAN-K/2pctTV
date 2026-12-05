package defpackage;

import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import java.io.File;
import org.clipbox.player.R;
import org.clipbox.player.ui.ForceUpdateActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ec1 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ ForceUpdateActivity T;
    public final /* synthetic */ String U;
    public final /* synthetic */ l65 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ec1(ForceUpdateActivity forceUpdateActivity, String str, l65 l65Var, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = forceUpdateActivity;
        this.U = str;
        this.V = l65Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new ec1(this.T, this.U, this.V, qj0Var, 0);
            default:
                return new ec1(this.T, this.U, this.V, qj0Var, 1);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((ec1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        String str = this.U;
        l65 l65Var = this.V;
        ForceUpdateActivity forceUpdateActivity = this.T;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i2 = this.S;
                if (i2 == 0) {
                    o56.d(obj);
                    mk4 mk4Var = mk4.a;
                    this.S = 1;
                    obj = mk4.b(forceUpdateActivity, str, this);
                    if (obj == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                String str2 = (String) obj;
                if (forceUpdateActivity.isFinishing() || forceUpdateActivity.isDestroyed()) {
                    return pu4Var;
                }
                ((TextView) l65Var.U).setText(str2);
                return pu4Var;
            default:
                MaterialButton materialButton = (MaterialButton) l65Var.T;
                tk0 tk0Var2 = tk0.R;
                int i3 = this.S;
                if (i3 == 0) {
                    o56.d(obj);
                    z5 z5Var = new z5(forceUpdateActivity, l65Var, 6);
                    this.S = 1;
                    obj = l46.g(jw0.b, new mp(forceUpdateActivity, str, z5Var, (qj0) null), this);
                    if (obj == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                File file = (File) obj;
                materialButton.setEnabled(true);
                materialButton.setText(R.string.force_update_download);
                if (file != null) {
                    oi1.i(forceUpdateActivity, new s(forceUpdateActivity, file, 8));
                    return pu4Var;
                }
                df6.o(forceUpdateActivity, R.string.update_download_failed, true);
                return pu4Var;
        }
    }
}
