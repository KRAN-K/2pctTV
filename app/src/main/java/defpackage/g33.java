package defpackage;

import android.util.Log;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import org.clipbox.player.R;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class g33 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g33(int i, PlayerActivity playerActivity, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = i;
        this.S = playerActivity;
        this.T = str;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new g33(0, this.S, this.T, qj0Var);
            case 1:
                return new g33(1, this.S, this.T, qj0Var);
            case 2:
                return new g33(2, this.S, this.T, qj0Var);
            default:
                return new g33(this.T, this.S, qj0Var);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                g33 g33Var = (g33) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                g33Var.invokeSuspend(pu4Var);
                return pu4Var;
            case 1:
                g33 g33Var2 = (g33) create(sk0Var, qj0Var);
                pu4 pu4Var2 = pu4.a;
                g33Var2.invokeSuspend(pu4Var2);
                return pu4Var2;
            case 2:
                g33 g33Var3 = (g33) create(sk0Var, qj0Var);
                pu4 pu4Var3 = pu4.a;
                g33Var3.invokeSuspend(pu4Var3);
                return pu4Var3;
            default:
                return ((g33) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        int i2 = 0;
        String str = this.T;
        PlayerActivity playerActivity = this.S;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                String str2 = this.T;
                playerActivity.F7 = str2;
                playerActivity.G7 = TranslateLanguage.ENGLISH;
                playerActivity.Z5 = false;
                playerActivity.T5 = true;
                playerActivity.B0(new n13(str2, TranslateLanguage.ENGLISH, (String) null, 0.0d, (Double) null, false, 0, 0, 508));
                playerActivity.H7 = playerActivity.getString(R.string.subtitle_imported_label);
                playerActivity.z7 = playerActivity.H7;
                df6.o(playerActivity, R.string.subtitle_imported_toast, false);
                return pu4Var;
            case 1:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                mi3 mi3Var = PlayerActivity.b9;
                playerActivity.getClass();
                String string = playerActivity.getString(R.string.subtitle_translate_failed_fmt, PlayerActivity.w2(str));
                xv1.e(string, "getString(...)");
                df6.p(playerActivity, string, true);
                return pu4Var;
            case 2:
                tk0 tk0Var3 = tk0.R;
                o56.d(obj);
                mi3 mi3Var2 = PlayerActivity.b9;
                playerActivity.getClass();
                String string2 = playerActivity.getString(R.string.subtitle_translating_from_fmt, PlayerActivity.w2(str));
                xv1.e(string2, "getString(...)");
                df6.p(playerActivity, string2, false);
                return pu4Var;
            default:
                tk0 tk0Var4 = tk0.R;
                o56.d(obj);
                mi3 mi3Var3 = b34.k;
                ArrayList arrayListD = w76.d(str);
                b34 b34Var = playerActivity.K7;
                if (b34Var != null) {
                    ArrayList arrayList = new ArrayList(kc0.B(arrayListD, 10));
                    int size = arrayListD.size();
                    while (i2 < size) {
                        Object obj2 = arrayListD.get(i2);
                        i2++;
                        arrayList.add(((a34) obj2).c);
                    }
                    b34Var.h(arrayList);
                }
                playerActivity.F7 = str;
                return new Integer(Log.d("PlayerActivity", "translate: full text swapped in (" + arrayListD.size() + " cues, sync untouched)"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g33(String str, PlayerActivity playerActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 3;
        this.T = str;
        this.S = playerActivity;
    }
}
