package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.media3.ui.TrackSelectionDialogBuilder;
import androidx.media3.ui.TrackSelectionView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.slider.Slider;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvPluginsActivity;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.PluginsActivity;
import org.clipbox.player.ui.ProfileEditActivity;
import org.clipbox.player.ui.SettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j60 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ j60(wh3 wh3Var, SettingsActivity settingsActivity) {
        this.R = 9;
        List list = ix2.a;
        this.S = wh3Var;
        this.T = settingsActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v8, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r7v0, types: [qj0] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        String string;
        String string2;
        String string3;
        String string4;
        ?? r7 = 0;
        string = null;
        String string5 = null;
        switch (this.R) {
            case 0:
                CategoryActivity categoryActivity = (CategoryActivity) this.S;
                MaterialToolbar materialToolbar = (MaterialToolbar) this.T;
                ArrayList arrayList = CategoryActivity.Z0;
                LinkedHashSet linkedHashSet = categoryActivity.y0;
                Set setB0 = ic0.B0(linkedHashSet);
                j93 j93Var = j93.a;
                if (!j93.v(categoryActivity).getBoolean("cw_progress_seen", false)) {
                    j93.v(categoryActivity).edit().putBoolean("cw_progress_seen", true).apply();
                }
                Iterator it = setB0.iterator();
                while (it.hasNext()) {
                    Integer numK = j24.k(c24.j0((String) it.next(), '_'));
                    if (numK != null) {
                        int iIntValue = numK.intValue();
                        j93 j93Var2 = j93.a;
                        j93.p(categoryActivity, iIntValue);
                    }
                }
                d35 d35Var = d35.a;
                d35.h(categoryActivity, setB0);
                Set setB1 = ic0.B0(linkedHashSet);
                oc0.H(categoryActivity.q0, new q60(0, setB1));
                oc0.H(categoryActivity.F0, new q60(1, setB1));
                categoryActivity.z(materialToolbar);
                return;
            case 1:
                ((bd0) this.S).invoke(Integer.valueOf(((wh3) this.T).R));
                return;
            case 2:
                EditText editText = (EditText) this.S;
                ?? r10 = (u02) this.T;
                Editable text = editText.getText();
                if (text == null || (string = text.toString()) == null || (string2 = c24.p0(string).toString()) == null) {
                    return;
                }
                r7 = string2.length() > 0 ? string2 : 0;
                if (r7 != 0) {
                    r10.invoke(r7);
                    return;
                }
                return;
            case 3:
                EditText editText2 = (EditText) this.S;
                PlayerActivity playerActivity = (PlayerActivity) this.T;
                mi3 mi3Var = PlayerActivity.b9;
                String string6 = c24.p0(editText2.getText().toString()).toString();
                if (string6.length() > 0) {
                    playerActivity.T5 = true;
                    View viewFindViewById = playerActivity.findViewById(R.id.blockingOverlay);
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(0);
                    }
                    l46.c(pi5.a(playerActivity), jw0.b, new pp(playerActivity, string6, (qj0) null), 2);
                    return;
                }
                return;
            case 4:
                EditText editText3 = (EditText) this.S;
                PluginsActivity pluginsActivity = (PluginsActivity) this.T;
                int i2 = PluginsActivity.r0;
                Editable text2 = editText3.getText();
                String string7 = (text2 == null || (string3 = text2.toString()) == null) ? null : c24.p0(string3).toString();
                if (string7 == null) {
                    string7 = "";
                }
                if (string7.length() > 0) {
                    LinearLayout linearLayout = pluginsActivity.q0;
                    if (linearLayout == null) {
                        xv1.q("container");
                        throw null;
                    }
                    int[] iArr = cx3.B;
                    cx3 cx3VarG = cx3.g(linearLayout, linearLayout.getResources().getText(R.string.plugins_adding), -2);
                    cx3VarG.h();
                    new Thread(new q7(pluginsActivity, string7, cx3VarG, 28)).start();
                    return;
                }
                return;
            case 5:
                PluginsActivity pluginsActivity2 = (PluginsActivity) this.S;
                a83 a83Var = (a83) this.T;
                int i3 = PluginsActivity.r0;
                f74 f74Var = c83.a;
                c83.f(pluginsActivity2, a83Var.a);
                y73 y73Var = y73.a;
                y73.b.post(new z8(7));
                pluginsActivity2.x();
                return;
            case 6:
                ProfileEditActivity profileEditActivity = (ProfileEditActivity) this.S;
                xb3 xb3Var = (xb3) this.T;
                int i4 = ProfileEditActivity.G0;
                xv1.f(xb3Var, "$p");
                l46.c(pi5.a(profileEditActivity), null, new rq(profileEditActivity, xb3Var, (qj0) r7, 23), 3);
                return;
            case 7:
                ProfileEditActivity profileEditActivity2 = (ProfileEditActivity) this.S;
                List list = (List) this.T;
                int i5 = ProfileEditActivity.G0;
                xv1.f(list, "$levels");
                int iIntValue2 = ((Number) list.get(i)).intValue();
                profileEditActivity2.u0 = iIntValue2;
                TextView textView = profileEditActivity2.t0;
                if (textView == null) {
                    xv1.q("ageLimitValue");
                    throw null;
                }
                textView.setText(ix2.i(profileEditActivity2, iIntValue2));
                if (profileEditActivity2.D0 != null) {
                    profileEditActivity2.findViewById(R.id.profileEditLock).setVisibility(profileEditActivity2.u0 < 0 ? 0 : 8);
                }
                dialogInterface.dismiss();
                return;
            case 8:
                l46.c(tb3.e, null, new sb3((ArrayList) this.S, (Context) this.T, null, 0), 3);
                return;
            case 9:
                List list2 = ix2.a;
                wh3 wh3Var = (wh3) this.S;
                SettingsActivity settingsActivity = (SettingsActivity) this.T;
                int i6 = SettingsActivity.z0;
                int iIntValue3 = ((Number) ix2.a.get(wh3Var.R)).intValue();
                if (iIntValue3 < 0) {
                    ix2.e(settingsActivity);
                    settingsActivity.A();
                    return;
                } else {
                    if (!ix2.f(settingsActivity)) {
                        df6.o(settingsActivity, R.string.parental_needs_pin, true);
                        settingsActivity.w(new ru3(settingsActivity, iIntValue3));
                        return;
                    }
                    ix2.l(settingsActivity, iIntValue3);
                    settingsActivity.A();
                    try {
                        j93.j(settingsActivity);
                        return;
                    } catch (Throwable th) {
                        o56.a(th);
                        return;
                    }
                }
            case 10:
                SettingsActivity settingsActivity2 = (SettingsActivity) this.S;
                float[] fArr = (float[]) this.T;
                int i7 = SettingsActivity.z0;
                dialogInterface.dismiss();
                j93 j93Var3 = j93.a;
                j93.d0(settingsActivity2, fArr[i]);
                r5 r5Var = settingsActivity2.s0;
                if (r5Var != null) {
                    r5Var.P0.setText(SettingsActivity.x(settingsActivity2, fArr[i]));
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            case 11:
                SettingsActivity settingsActivity3 = (SettingsActivity) this.S;
                Slider slider = (Slider) this.T;
                int i8 = SettingsActivity.z0;
                j93 j93Var4 = j93.a;
                j93.b0(settingsActivity3, (int) slider.getValue());
                settingsActivity3.E();
                return;
            case 12:
                SettingsActivity settingsActivity4 = (SettingsActivity) this.S;
                ArrayList arrayList2 = (ArrayList) this.T;
                int i9 = SettingsActivity.z0;
                j93 j93Var5 = j93.a;
                SharedPreferences.Editor editorEdit = j93.v(settingsActivity4).edit();
                String str = (String) ((qw2) arrayList2.get(i)).R;
                if (str == null) {
                    str = "";
                }
                editorEdit.putString("preferred_server", str).apply();
                settingsActivity4.B();
                dialogInterface.dismiss();
                return;
            case 13:
                zc zcVar = (zc) this.S;
                String str2 = (String) this.T;
                zcVar.getSharedPreferences("clipbox_prefs", 0).edit().putBoolean("lang_hint_settled", true).apply();
                j93 j93Var6 = j93.a;
                j93.v(zcVar).edit().putString(TMDb3.Params.Key.LANGUAGE, str2).apply();
                jd.i(j62.a(str2));
                me4 me4Var = me4.a;
                me4.f.clear();
                ye1 ye1Var = me4.I;
                synchronized (ye1Var) {
                    ye1Var.clear();
                }
                zcVar.recreate();
                return;
            case 14:
                ((TrackSelectionDialogBuilder) this.S).lambda$setUpDialogView$1((TrackSelectionView) this.T, dialogInterface, i);
                return;
            case 15:
                EditText editText4 = (EditText) this.S;
                TvPluginsActivity tvPluginsActivity = (TvPluginsActivity) this.T;
                int i10 = TvPluginsActivity.v0;
                Editable text3 = editText4.getText();
                if (text3 != null && (string4 = text3.toString()) != null) {
                    string5 = c24.p0(string4).toString();
                }
                if (string5 == null) {
                    string5 = "";
                }
                if (string5.length() > 0) {
                    Toast.makeText(tvPluginsActivity, R.string.plugins_adding, 0).show();
                    new Thread(new my3(tvPluginsActivity, string5, 8)).start();
                    return;
                }
                return;
            case 16:
                TvPluginsActivity tvPluginsActivity2 = (TvPluginsActivity) this.S;
                a83 a83Var2 = (a83) this.T;
                int i11 = TvPluginsActivity.v0;
                f74 f74Var2 = c83.a;
                c83.f(tvPluginsActivity2, a83Var2.a);
                y73 y73Var2 = y73.a;
                y73.b.post(new z8(7));
                tvPluginsActivity2.y();
                return;
            default:
                Activity activity = (Activity) this.S;
                Intent intent = (Intent) this.T;
                xv1.f(activity, "$activity");
                try {
                    activity.startActivity(intent);
                    return;
                } catch (Throwable th2) {
                    o56.a(th2);
                    return;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ j60(EditText editText, df1 df1Var) {
        this.R = 2;
        this.S = editText;
        this.T = (u02) df1Var;
    }

    public /* synthetic */ j60(Object obj, Object obj2, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }
}
