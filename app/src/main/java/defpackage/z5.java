package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.tv.TvMyListActivity;
import org.clipbox.player.tv.TvProfileEditActivity;
import org.clipbox.player.tv.TvProfilesActivity;
import org.clipbox.player.tv.TvSettingsActivity;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.ForceUpdateActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z5 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z5(bf1 bf1Var, TvSettingsActivity tvSettingsActivity) {
        super(1);
        this.R = 25;
        this.S = (u02) bf1Var;
        this.T = tvSettingsActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r0v117, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r0v123, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r0v162, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r2v28, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r2v5, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r6v0, types: [qj0] */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        StreamSource streamSource;
        String provider;
        String string;
        int i = 10;
        int i2 = 0;
        InputMethodManager inputMethodManager = 0;
        int i3 = 1;
        switch (this.R) {
            case 0:
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                xv1.f(tmdbMovie, "movie");
                ((Dialog) this.T).dismiss();
                ((u02) this.S).invoke(tmdbMovie);
                return pu4.a;
            case 1:
                String str = (String) obj;
                xv1.f(str, "host");
                ck3 ck3Var = new ck3();
                ck3Var.h(str + ((String) this.T));
                ck3Var.c();
                ul3 ul3VarG = cr.f.b(ck3Var.b()).g();
                ?? r0 = (u02) this.S;
                try {
                    wl3 wl3Var = ul3VarG.X;
                    if (wl3Var == null) {
                        throw new Exception("Empty response");
                    }
                    String strQ = wl3Var.q();
                    if (!ul3VarG.f()) {
                        throw cr.b(ul3VarG.U, strQ);
                    }
                    Object objInvoke = r0.invoke(new tw1(strQ));
                    ul3VarG.close();
                    return objInvoke;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        s66.a(ul3VarG, th);
                        throw th2;
                    }
                }
            case 2:
                xv1.f((View) obj, "<anonymous parameter 0>");
                EditText editText = (EditText) this.T;
                editText.requestFocus();
                Object systemService = ((CategoryActivity) this.S).getSystemService("input_method");
                inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : 0;
                if (inputMethodManager != 0) {
                    inputMethodManager.showSoftInput(editText, 1);
                }
                return pu4.a;
            case 3:
                ((ot3) this.T).e((sp5) this.S);
                return pu4.a;
            case 4:
                int iIntValue = ((Number) obj).intValue();
                ((wh3) this.T).R = iIntValue;
                ((TextView) this.S).setTextColor(iIntValue);
                return pu4.a;
            case 5:
                xv1.f((IOException) obj, TranslateLanguage.ITALIAN);
                dw0 dw0Var = (dw0) this.T;
                qa1 qa1Var = (qa1) this.S;
                synchronized (dw0Var) {
                    qa1Var.j();
                }
                return pu4.a;
            case 6:
                ((ForceUpdateActivity) this.T).runOnUiThread(new oj((l65) this.S, ((Number) obj).intValue(), 4));
                return pu4.a;
            case 7:
                ((vj1) this.T).T.removeCallbacks((lg1) this.S);
                return pu4.a;
            case 8:
                String str2 = (String) obj;
                xv1.f(str2, "name");
                CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
                Context context = (Context) this.T;
                bw4 bw4VarC = cw4.c(context, str2);
                if (bw4VarC == null) {
                    String string2 = context.getString(R.string.lists_full);
                    xv1.e(string2, "getString(...)");
                    df6.p(context, string2, false);
                } else {
                    ((u02) this.S).invoke(Integer.valueOf(bw4VarC.a));
                }
                return pu4.a;
            case 9:
                m13 m13Var = (m13) obj;
                xv1.f(m13Var, "r");
                b92 b92VarB = PlayerActivity.b9.b(m13Var.a + " " + m13Var.f);
                if (b92VarB == null) {
                    return Boolean.FALSE;
                }
                boolean z = (Integer.parseInt((String) ((z82) b92VarB.a()).get(1)) == ((Integer) this.T).intValue() && Integer.parseInt((String) ((z82) b92VarB.a()).get(2)) == ((Integer) this.S).intValue()) ? false : true;
                if (z) {
                    b92VarB.c();
                }
                return Boolean.valueOf(z);
            case 10:
                PlayerActivity.P4((ArrayList) this.T, (PlayerActivity) this.S, ((Number) obj).intValue());
                return pu4.a;
            case 11:
                rs3 rs3Var = (rs3) obj;
                PlayerActivity playerActivity = (PlayerActivity) this.S;
                xv1.f(rs3Var, "row");
                int i4 = rs3Var.e;
                int i5 = rs3Var.f;
                ((fq4) this.T).a();
                int i6 = rs3Var.h;
                if (i6 >= 0) {
                    mi3 mi3Var = PlayerActivity.b9;
                    playerActivity.l3(i6, true);
                } else {
                    int i7 = rs3Var.i;
                    if (i7 >= 0) {
                        mi3 mi3Var2 = PlayerActivity.b9;
                        playerActivity.p3(i7);
                    } else {
                        playerActivity.s5 = rs3Var.a;
                        if (i5 >= 0 && (streamSource = (StreamSource) ic0.W(i4, playerActivity.C0)) != null && (provider = streamSource.getProvider()) != null) {
                            zd3 zd3Var = zd3.a;
                            String strN0 = PlayerActivity.N0(provider);
                            xv1.f(strN0, "providerName");
                            zd3.f.put(strN0, Integer.valueOf(i5));
                        }
                        playerActivity.w4(i4);
                    }
                }
                return pu4.a;
            case 12:
                String str3 = (String) obj;
                xv1.f(str3, "code");
                PlayerActivity playerActivity2 = (PlayerActivity) this.T;
                String str4 = str3.equals("*") ? null : str3;
                playerActivity2.U5 = str4;
                playerActivity2.V5 = true;
                Button button = (Button) this.S;
                if (str4 == null || (string = PlayerActivity.w2(str4)) == null) {
                    string = playerActivity2.getString(R.string.subtitle_find_all_langs);
                }
                button.setText(string);
                return pu4.a;
            case 13:
                int iIntValue2 = ((Number) obj).intValue();
                j93 j93Var = j93.a;
                PlayerActivity playerActivity3 = (PlayerActivity) this.T;
                j93.v(playerActivity3).edit().putInt("subtitle_color", iIntValue2).apply();
                ImageView imageView = (ImageView) this.S;
                int[] iArr = cd0.a;
                imageView.setImageDrawable(cd0.d(playerActivity3, iIntValue2));
                mi3 mi3Var3 = PlayerActivity.b9;
                playerActivity3.D0();
                return pu4.a;
            case 14:
                List list = (List) obj;
                xv1.f(list, "batch");
                PlayerActivity playerActivity4 = (PlayerActivity) this.T;
                playerActivity4.runOnUiThread(new q7(playerActivity4, (String) this.S, list, 26));
                return pu4.a;
            case 15:
                xn xnVar = (xn) ic0.W(((Number) obj).intValue(), ((wn) this.T).b);
                if (xnVar != null) {
                    ((yl4) this.S).invoke(Integer.valueOf(xnVar.a));
                }
                return pu4.a;
            case 16:
                int iIntValue3 = ((Number) obj).intValue();
                Set set = (Set) this.T;
                lo4 lo4Var = (lo4) this.S;
                if (iIntValue3 == 0) {
                    Set setB0 = ic0.B0(set);
                    String quantityString = lo4Var.getResources().getQuantityString(R.plurals.remove_items_fmt, setB0.size(), Integer.valueOf(setB0.size()));
                    xv1.e(quantityString, "getQuantityString(...)");
                    String string3 = lo4Var.getString(R.string.dialog_yes);
                    xv1.e(string3, "getString(...)");
                    df6.r(lo4Var, quantityString, null, null, string3, new ko4(lo4Var, setB0, i3), lo4Var.getString(R.string.dialog_no), null, null, null, null, 3980);
                } else if (iIntValue3 != 1) {
                    lo4Var.G();
                } else {
                    set.clear();
                    ArrayList arrayList = lo4Var.A0;
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        set.add(lo4.c0((TmdbMovie) obj2));
                    }
                    rq4 rq4Var = lo4Var.S0;
                    if (rq4Var == null) {
                        xv1.q("adapter");
                        throw null;
                    }
                    rq4Var.c = set;
                    rq4Var.notifyDataSetChanged();
                    lo4Var.s0();
                }
                return pu4.a;
            case 17:
                String str5 = (String) obj;
                xv1.f(str5, "name");
                CopyOnWriteArrayList copyOnWriteArrayList2 = cw4.a;
                TvMyListActivity tvMyListActivity = (TvMyListActivity) this.T;
                bw4 bw4VarC2 = cw4.c(tvMyListActivity, str5);
                if (bw4VarC2 == null) {
                    df6.m(tvMyListActivity, R.string.lists_full, false);
                } else {
                    ((y) this.S).invoke(bw4VarC2);
                }
                return pu4.a;
            case 18:
                if (((Boolean) ((sp4) ((ArrayList) this.T).get(((Number) obj).intValue())).c.invoke()).booleanValue()) {
                    ((u02) this.S).invoke();
                }
                return pu4.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                String str6 = (String) obj;
                xv1.f(str6, "entered");
                List list2 = ix2.a;
                ye0 ye0Var = (ye0) this.T;
                if (ix2.d(ye0Var, str6)) {
                    oi1.d(ye0Var, (ls4) this.S);
                } else {
                    df6.m(ye0Var, R.string.parental_pin_wrong, true);
                }
                return pu4.a;
            case 20:
                int iIntValue4 = ((Number) obj).intValue();
                TvProfileEditActivity tvProfileEditActivity = (TvProfileEditActivity) this.T;
                int iIntValue5 = ((Number) ((List) this.S).get(iIntValue4)).intValue();
                tvProfileEditActivity.t0 = iIntValue5;
                TextView textView = tvProfileEditActivity.s0;
                if (textView == null) {
                    xv1.q("ageLimitValue");
                    throw null;
                }
                textView.setText(ix2.i(tvProfileEditActivity, iIntValue5));
                tvProfileEditActivity.z();
                return pu4.a;
            case 21:
                int iIntValue6 = ((Number) obj).intValue();
                TvProfileEditActivity tvProfileEditActivity2 = (TvProfileEditActivity) this.T;
                if (iIntValue6 == 1) {
                    l46.c(pi5.a(tvProfileEditActivity2), null, new ul4(tvProfileEditActivity2, (xb3) this.S, inputMethodManager, i), 3);
                }
                return pu4.a;
            case 22:
                int iIntValue7 = ((Number) obj).intValue();
                TvProfileEditActivity tvProfileEditActivity3 = (TvProfileEditActivity) this.T;
                if (iIntValue7 == 1) {
                    l46.c(e86.a(jw0.b), null, new sb3((ArrayList) this.S, tvProfileEditActivity3.getApplicationContext(), inputMethodManager, i3), 3);
                }
                tvProfileEditActivity3.finish();
                return pu4.a;
            case 23:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                TextView textView2 = (TextView) this.T;
                textView2.setTextColor(((TvProfilesActivity) this.S).getColor(zBooleanValue ? R.color.tv_text_primary : R.color.tv_text_secondary));
                textView2.setTypeface(null, zBooleanValue ? 1 : 0);
                return pu4.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TmdbMovie tmdbMovie2 = (TmdbMovie) obj;
                xv1.f(tmdbMovie2, "m");
                ((lr4) this.T).f.invoke(tmdbMovie2, (gr4) this.S);
                return pu4.a;
            case 25:
                if (((Number) obj).intValue() == 1) {
                    ((u02) this.S).invoke();
                    TvSettingsActivity tvSettingsActivity = (TvSettingsActivity) this.T;
                    Integer num = TvSettingsActivity.H0;
                    tvSettingsActivity.G();
                }
                return pu4.a;
            default:
                ((zc) this.T).runOnUiThread(new oj((ProgressBar) this.S, ((Number) obj).intValue(), 10));
                return pu4.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z5(Dialog dialog, df1 df1Var) {
        super(1);
        this.R = 0;
        this.T = dialog;
        this.S = (u02) df1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z5(Context context, df1 df1Var) {
        super(1);
        this.R = 8;
        this.T = context;
        this.S = (u02) df1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z5(Object obj, Object obj2, int i) {
        super(1);
        this.R = i;
        this.T = obj;
        this.S = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z5(String str, df1 df1Var) {
        super(1);
        this.R = 1;
        this.T = str;
        this.S = (u02) df1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z5(ArrayList arrayList, bf1 bf1Var) {
        super(1);
        this.R = 18;
        this.T = arrayList;
        this.S = (u02) bf1Var;
    }
}
