package defpackage;

import android.widget.TextView;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvPremiumActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class uq4 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ TvPremiumActivity V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uq4(String str, String str2, TvPremiumActivity tvPremiumActivity, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = str;
        this.U = str2;
        this.V = tvPremiumActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new uq4(this.T, this.U, this.V, qj0Var, 0);
            default:
                return new uq4(this.T, this.U, this.V, qj0Var, 1);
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
        return ((uq4) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a A[Catch: all -> 0x0068, TRY_ENTER, TryCatch #1 {all -> 0x0068, blocks: (B:19:0x0054, B:22:0x005a, B:25:0x006b, B:27:0x0071, B:31:0x007b, B:33:0x0086, B:34:0x008a, B:35:0x008d, B:36:0x008e, B:37:0x0091, B:16:0x004d), top: B:91:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0071 A[Catch: all -> 0x0068, TRY_LEAVE, TryCatch #1 {all -> 0x0068, blocks: (B:19:0x0054, B:22:0x005a, B:25:0x006b, B:27:0x0071, B:31:0x007b, B:33:0x0086, B:34:0x008a, B:35:0x008d, B:36:0x008e, B:37:0x0091, B:16:0x004d), top: B:91:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0078  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086 A[Catch: all -> 0x0068, TryCatch #1 {all -> 0x0068, blocks: (B:19:0x0054, B:22:0x005a, B:25:0x006b, B:27:0x0071, B:31:0x007b, B:33:0x0086, B:34:0x008a, B:35:0x008d, B:36:0x008e, B:37:0x0091, B:16:0x004d), top: B:91:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x008a A[Catch: all -> 0x0068, TryCatch #1 {all -> 0x0068, blocks: (B:19:0x0054, B:22:0x005a, B:25:0x006b, B:27:0x0071, B:31:0x007b, B:33:0x0086, B:34:0x008a, B:35:0x008d, B:36:0x008e, B:37:0x0091, B:16:0x004d), top: B:91:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008e A[Catch: all -> 0x0068, TryCatch #1 {all -> 0x0068, blocks: (B:19:0x0054, B:22:0x005a, B:25:0x006b, B:27:0x0071, B:31:0x007b, B:33:0x0086, B:34:0x008a, B:35:0x008d, B:36:0x008e, B:37:0x0091, B:16:0x004d), top: B:91:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0124  */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objH;
        String string;
        Throwable th;
        uq4 uq4Var;
        Object objJ;
        boolean z;
        String str;
        TextView textView;
        TextView textView2;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                String str2 = this.U;
                if (i == 0) {
                    o56.d(obj);
                    cr crVar = cr.a;
                    this.S = 1;
                    objH = crVar.H(this.T, str2, this);
                    if (objH == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objH = ((em3) obj).R;
                }
                TvPremiumActivity tvPremiumActivity = this.V;
                tvPremiumActivity.f1 = false;
                String str3 = (String) (objH instanceof dm3 ? null : objH);
                pu4 pu4Var = pu4.a;
                if (str3 != null) {
                    tvPremiumActivity.d1 = str3;
                    tvPremiumActivity.e1 = str2;
                    tvPremiumActivity.B();
                } else {
                    vn vnVar = tvPremiumActivity.K0;
                    if (xv1.a(vnVar != null ? vnVar.a : null, str2)) {
                        Throwable thA = em3.a(objH);
                        pn pnVar = thA instanceof pn ? (pn) thA : null;
                        if (pnVar == null) {
                            string = tvPremiumActivity.getString(R.string.premium_unavailable);
                            xv1.e(string, "getString(...)");
                        } else {
                            pn pnVar2 = pnVar.S ? pnVar : null;
                            if (pnVar2 == null || (string = pnVar2.getMessage()) == null) {
                                string = tvPremiumActivity.getString(R.string.premium_unavailable);
                                xv1.e(string, "getString(...)");
                            } else {
                                String strA = os3.a(tvPremiumActivity, string);
                                if (strA != null) {
                                    string = strA;
                                }
                            }
                        }
                        df6.p(tvPremiumActivity, string, true);
                        tvPremiumActivity.L0 = false;
                        tvPremiumActivity.B();
                    }
                }
                return pu4Var;
            default:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                TvPremiumActivity tvPremiumActivity2 = this.V;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        o56.d(obj);
                        objJ = ((em3) obj).R;
                        uq4Var = this;
                        z = objJ instanceof dm3;
                        str = uq4Var.U;
                        if (!z) {
                            tvPremiumActivity2.N0 = (String) objJ;
                            tvPremiumActivity2.O0 = str;
                            tvPremiumActivity2.P0 = System.currentTimeMillis();
                        }
                        if (em3.a(objJ) != null) {
                            textView = tvPremiumActivity2.u0;
                            if (textView != null) {
                                xv1.q("status");
                                throw null;
                            }
                            textView.setText(tvPremiumActivity2.getString(R.string.premium_unavailable));
                            textView2 = tvPremiumActivity2.u0;
                            if (textView2 != null) {
                                xv1.q("status");
                                throw null;
                            }
                            textView2.setVisibility(0);
                        }
                        tvPremiumActivity2.Q0 = false;
                        if (xv1.a(tvPremiumActivity2.O0, str)) {
                            tvPremiumActivity2.B();
                        }
                        return pu4.a;
                    } catch (Throwable th2) {
                        th = th2;
                        tvPremiumActivity2.Q0 = false;
                        throw th;
                    }
                }
                o56.d(obj);
                try {
                    cr crVar2 = cr.a;
                    String str4 = this.T;
                    String str5 = this.U;
                    String language = tvPremiumActivity2.getResources().getConfiguration().getLocales().get(0).getLanguage();
                    xv1.e(language, "getLanguage(...)");
                    this.S = 1;
                    uq4Var = this;
                    try {
                        objJ = crVar2.J(str4, str5, null, language, uq4Var);
                        if (objJ == tk0Var2) {
                            return tk0Var2;
                        }
                        z = objJ instanceof dm3;
                        str = uq4Var.U;
                        if (!z) {
                            tvPremiumActivity2.N0 = (String) objJ;
                            tvPremiumActivity2.O0 = str;
                            tvPremiumActivity2.P0 = System.currentTimeMillis();
                        }
                        if (em3.a(objJ) != null) {
                            textView = tvPremiumActivity2.u0;
                            if (textView != null) {
                                xv1.q("status");
                                throw null;
                            }
                            textView.setText(tvPremiumActivity2.getString(R.string.premium_unavailable));
                            textView2 = tvPremiumActivity2.u0;
                            if (textView2 != null) {
                                xv1.q("status");
                                throw null;
                            }
                            textView2.setVisibility(0);
                        }
                        tvPremiumActivity2.Q0 = false;
                        if (xv1.a(tvPremiumActivity2.O0, str)) {
                            tvPremiumActivity2.B();
                        }
                        return pu4.a;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        tvPremiumActivity2.Q0 = false;
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                break;
        }
    }
}
