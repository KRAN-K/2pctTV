package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.TvPluginsActivity;
import org.clipbox.player.tv.TvSettingsActivity;
import org.clipbox.player.ui.AccountActivity;
import org.clipbox.player.ui.DetailActivity;
import org.clipbox.player.ui.ForceUpdateActivity;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f3 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f3(df1 df1Var, r12 r12Var, yh3 yh3Var) {
        this.R = 7;
        this.S = (u02) df1Var;
        this.T = r12Var;
        this.U = yh3Var;
    }

    /* JADX WARN: Type inference failed for: r0v45, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r0v52, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r0v91, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r2v14, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r3v20, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r3v22, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r4v33, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r5v15, types: [bf1, u02] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object objA;
        int i = 6;
        int i2 = 8;
        int i3 = 0;
        switch (this.R) {
            case 0:
                jl2 jl2Var = (jl2) this.S;
                AccountActivity accountActivity = (AccountActivity) this.T;
                Dialog dialog = (Dialog) this.U;
                int i4 = AccountActivity.x0;
                String string = ((EditText) jl2Var.b).getText().toString();
                String string2 = ((EditText) jl2Var.d).getText().toString();
                String string3 = ((EditText) jl2Var.a).getText().toString();
                int iA = t46.a(accountActivity, "change_pw_attempts");
                if (iA > 0) {
                    String string4 = accountActivity.getString(R.string.msg_too_many_attempts_fmt, Integer.valueOf(iA));
                    xv1.e(string4, "getString(...)");
                    AccountActivity.E(jl2Var, string4);
                    break;
                } else if (!c24.J(string) && !c24.J(string2)) {
                    if (string2.length() < 8) {
                        String string5 = accountActivity.getString(R.string.msg_password_min);
                        xv1.e(string5, "getString(...)");
                        AccountActivity.E(jl2Var, string5);
                        break;
                    } else if (!string2.equals(string3)) {
                        String string6 = accountActivity.getString(R.string.msg_passwords_no_match);
                        xv1.e(string6, "getString(...)");
                        AccountActivity.E(jl2Var, string6);
                        break;
                    } else {
                        String strD = j93.a.d(accountActivity);
                        if (strD != null) {
                            ((TextView) jl2Var.f).setText("…");
                            ((LinearLayout) jl2Var.e).setEnabled(false);
                            l46.c(pi5.a(accountActivity), null, new h3(strD, string, string2, accountActivity, dialog, jl2Var, (qj0) null), 3);
                            break;
                        }
                    }
                } else {
                    String string7 = accountActivity.getString(R.string.msg_all_fields_required);
                    xv1.e(string7, "getString(...)");
                    AccountActivity.E(jl2Var, string7);
                    break;
                }
                break;
            case 1:
                FrameLayout frameLayout = (FrameLayout) this.S;
                LinearLayout linearLayout = (LinearLayout) this.T;
                v7 v7Var = (v7) this.U;
                frameLayout.removeView(linearLayout);
                v7Var.z = null;
                LinearLayout linearLayout2 = v7Var.t;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
                FrameLayout frameLayout2 = v7Var.A;
                if (frameLayout2 != null) {
                    frameLayout2.requestFocus();
                }
                break;
            case 2:
                DetailActivity detailActivity = (DetailActivity) this.S;
                String str = (String) this.T;
                String str2 = (String) this.U;
                int i5 = DetailActivity.P0;
                xv1.f(detailActivity, "this$0");
                xv1.f(str, "$type");
                xv1.f(str2, "$title");
                detailActivity.A(str, str2);
                break;
            case 3:
                yh3 yh3Var = (yh3) this.S;
                ?? r2 = (u02) this.T;
                xn xnVar = (xn) this.U;
                Dialog dialog2 = (Dialog) yh3Var.R;
                if (dialog2 != null) {
                    dialog2.dismiss();
                }
                r2.invoke(xnVar);
                break;
            case 4:
                ForceUpdateActivity forceUpdateActivity = (ForceUpdateActivity) this.S;
                nj3 nj3Var = (nj3) this.T;
                l65 l65Var = (l65) this.U;
                int i6 = ForceUpdateActivity.q0;
                oi1.i(forceUpdateActivity, new m3(nj3Var, l65Var, forceUpdateActivity, i));
                break;
            case 5:
                fn1 fn1Var = (fn1) this.S;
                en1 en1Var = (en1) this.T;
                TmdbMovie tmdbMovie = (TmdbMovie) this.U;
                xv1.f(fn1Var, "$h");
                Context context = fn1Var.itemView.getContext();
                f74 f74Var = pa.a;
                xv1.c(context);
                Activity activityC = pa.c(context);
                if (activityC != null) {
                    j93 j93Var = j93.a;
                    if (j93.g0(context)) {
                        View view2 = fn1Var.itemView;
                        xv1.e(view2, "itemView");
                        if (bd6.e(activityC, view2, new s(en1Var, tmdbMovie, 9), new dn1(context, tmdbMovie, i3))) {
                        }
                    }
                }
                en1Var.c.invoke(tmdbMovie);
                break;
            case 6:
                zc zcVar = (zc) this.S;
                th3 th3Var = (th3) this.T;
                k9 k9Var = (k9) this.U;
                Uri uri = Uri.parse("package:" + zcVar.getPackageName());
                a42 a42VarD = v66.d();
                if (Build.VERSION.SDK_INT >= 26) {
                    a42VarD.add(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", uri));
                    a42VarD.add(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES"));
                }
                a42VarD.add(new Intent("android.settings.SECURITY_SETTINGS"));
                a42VarD.add(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", uri));
                a42VarD.add(new Intent("android.settings.SETTINGS"));
                ListIterator listIterator = v66.a(a42VarD).listIterator(0);
                while (true) {
                    y32 y32Var = (y32) listIterator;
                    if (!y32Var.hasNext()) {
                        df6.o(zcVar, R.string.update_permission_not_opened, true);
                        break;
                    } else {
                        try {
                            zcVar.startActivity((Intent) y32Var.next());
                            th3Var.R = true;
                            try {
                                k9Var.dismiss();
                            } catch (Throwable th) {
                                o56.a(th);
                                return;
                            }
                            break;
                        } catch (ActivityNotFoundException | SecurityException unused) {
                        }
                    }
                }
                break;
            case 7:
                ?? r0 = (u02) this.S;
                r12 r12Var = (r12) this.T;
                yh3 yh3Var2 = (yh3) this.U;
                r0.invoke(r12Var.a);
                k9 k9Var2 = (k9) yh3Var2.R;
                if (k9Var2 != null) {
                    k9Var2.dismiss();
                }
                break;
            case 8:
                so2 so2Var = (so2) this.S;
                MyListActivity myListActivity = (MyListActivity) this.T;
                to2 to2Var = (to2) this.U;
                int bindingAdapterPosition = so2Var.getBindingAdapterPosition();
                if (bindingAdapterPosition != -1) {
                    if (bindingAdapterPosition != 0) {
                        int i7 = ((bw4) to2Var.b.get(bindingAdapterPosition - 1)).a;
                        int i8 = MyListActivity.G0;
                        f74 f74Var2 = pa.a;
                        Intent intentPutExtra = new Intent(myListActivity, (Class<?>) MyListActivity.class).putExtra("user_list", i7);
                        xv1.e(intentPutExtra, "putExtra(...)");
                        pa.f(myListActivity, intentPutExtra);
                    } else {
                        w16.c(myListActivity, new qo2(myListActivity, i3));
                    }
                    break;
                }
                break;
            case 9:
                uo2 uo2Var = (uo2) this.S;
                to2 to2Var2 = (to2) this.T;
                MyListActivity myListActivity2 = (MyListActivity) this.U;
                LinkedHashSet linkedHashSet = myListActivity2.A0;
                int bindingAdapterPosition2 = uo2Var.getBindingAdapterPosition();
                if (bindingAdapterPosition2 != -1) {
                    TmdbMovie tmdbMovie2 = (TmdbMovie) to2Var2.b.get(bindingAdapterPosition2);
                    if (!myListActivity2.z0) {
                        myListActivity2.B0.invoke(tmdbMovie2);
                        break;
                    } else {
                        String strL = t00.l(tmdbMovie2.getId(), "_", tmdbMovie2.getMediaType());
                        if (linkedHashSet.contains(strL)) {
                            linkedHashSet.remove(strL);
                        } else {
                            linkedHashSet.add(strL);
                        }
                        to2Var2.notifyItemChanged(bindingAdapterPosition2);
                        MaterialToolbar materialToolbar = (MaterialToolbar) myListActivity2.findViewById(R.id.toolbar);
                        if (materialToolbar != null) {
                            materialToolbar.setTitle(linkedHashSet.isEmpty() ? myListActivity2.getString(R.string.select_items_to_remove) : myListActivity2.getString(R.string.items_selected_fmt, Integer.valueOf(linkedHashSet.size())));
                            break;
                        }
                    }
                }
                break;
            case 10:
                th3 th3Var2 = (th3) this.S;
                k9 k9Var3 = (k9) this.T;
                ?? r3 = (u02) this.U;
                mi3 mi3Var = PlayerActivity.b9;
                th3Var2.R = true;
                k9Var3.dismiss();
                r3.invoke();
                break;
            case 11:
                th3 th3Var3 = (th3) this.S;
                ImageButton imageButton = (ImageButton) this.T;
                ?? r4 = (u02) this.U;
                mi3 mi3Var2 = PlayerActivity.b9;
                boolean z = th3Var3.R;
                th3Var3.R = !z;
                imageButton.setImageResource(!z ? R.drawable.ic_volume_off : R.drawable.ic_volume_up);
                r4.invoke(Boolean.valueOf(th3Var3.R));
                break;
            case 12:
                PlayerActivity playerActivity = (PlayerActivity) this.S;
                m13 m13Var = (m13) this.T;
                yh3 yh3Var3 = (yh3) this.U;
                mi3 mi3Var3 = PlayerActivity.b9;
                String str3 = m13Var.c;
                String str4 = m13Var.b;
                playerActivity.D2(str3, str4, PlayerActivity.w2(str4));
                k9 k9Var4 = (k9) yh3Var3.R;
                if (k9Var4 != null) {
                    k9Var4.dismiss();
                }
                break;
            case 13:
                yh3 yh3Var4 = (yh3) this.S;
                PlayerActivity playerActivity2 = (PlayerActivity) this.T;
                String str5 = (String) this.U;
                mi3 mi3Var4 = PlayerActivity.b9;
                xv1.f(yh3Var4, "$dialog");
                xv1.f(playerActivity2, "this$0");
                xv1.f(str5, "$code");
                k9 k9Var5 = (k9) yh3Var4.R;
                if (k9Var5 != null) {
                    k9Var5.dismiss();
                }
                playerActivity2.W3(str5);
                break;
            case 14:
                Activity activity = (Activity) this.S;
                xb3 xb3Var = (xb3) this.T;
                v01.i(new m3((fv) this.U, activity, xb3Var, 13), xb3Var, activity);
                break;
            case 15:
                kq4 kq4Var = (kq4) this.S;
                mq4 mq4Var = (mq4) this.T;
                TvPluginsActivity tvPluginsActivity = (TvPluginsActivity) this.U;
                xv1.f(mq4Var, "this$0");
                kq4Var.d.invoke(Boolean.valueOf(!((Boolean) kq4Var.c.invoke()).booleanValue()));
                mq4.a(mq4Var, tvPluginsActivity, kq4Var);
                break;
            case 16:
                TvSettingsActivity tvSettingsActivity = (TvSettingsActivity) this.S;
                js4 js4Var = (js4) this.T;
                ds4 ds4Var = (ds4) this.U;
                xv1.f(js4Var, "this$1");
                tvSettingsActivity.G0 = js4Var.getBindingAdapterPosition();
                ds4Var.e.invoke();
                break;
            case 17:
                hs4 hs4Var = (hs4) this.S;
                TvSettingsActivity tvSettingsActivity2 = (TvSettingsActivity) this.T;
                js4 js4Var2 = (js4) this.U;
                xv1.f(js4Var2, "this$1");
                boolean z2 = j93.v(tvSettingsActivity2).getBoolean(hs4Var.a, hs4Var.d);
                boolean z3 = !z2;
                if (!z2 && hs4Var.a.equals("show_adult")) {
                    ic3 ic3Var = ic3.a;
                    if (ic3.b(tvSettingsActivity2) >= 0 && SystemClock.elapsedRealtime() >= s26.a) {
                        oi1.p(tvSettingsActivity2, null, new m3(tvSettingsActivity2, hs4Var, js4Var2, 23), 6);
                    }
                }
                j93 j93Var2 = j93.a;
                j93.v(tvSettingsActivity2).edit().putBoolean(hs4Var.a, z3).apply();
                if (hs4Var.a.equals("subtitle_auto_sync")) {
                    if (z2) {
                        k45 k45Var = k45.a;
                        k45.d(tvSettingsActivity2);
                    } else {
                        k45 k45Var2 = k45.a;
                        k45.e(tvSettingsActivity2);
                    }
                }
                js4.a(js4Var2, tvSettingsActivity2, hs4Var);
                break;
            default:
                Activity activity2 = (Activity) this.S;
                hx3 hx3Var = (hx3) this.T;
                String str6 = (String) this.U;
                xv1.f(str6, "$url");
                String str7 = hx3Var.a;
                Intent intentAddFlags = new Intent("android.intent.action.VIEW", Uri.parse(str6)).addFlags(268435456);
                xv1.e(intentAddFlags, "addFlags(...)");
                try {
                    List<ResolveInfo> listQueryIntentActivities = activity2.getPackageManager().queryIntentActivities(intentAddFlags, 0);
                    xv1.e(listQueryIntentActivities, "queryIntentActivities(...)");
                    objA = Boolean.valueOf(!listQueryIntentActivities.isEmpty());
                } catch (Throwable th2) {
                    objA = o56.a(th2);
                }
                Object obj = Boolean.FALSE;
                if (objA instanceof dm3) {
                    objA = obj;
                }
                boolean zBooleanValue = ((Boolean) objA).booleanValue();
                try {
                    Object systemService = activity2.getSystemService("clipboard");
                    ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText(str7, str6));
                    }
                } catch (Throwable th3) {
                    o56.a(th3);
                }
                ye0 ye0Var = activity2 instanceof ye0 ? (ye0) activity2 : null;
                if (ye0Var != null) {
                    FrameLayout frameLayoutT = oi1.t(activity2, str6);
                    String string8 = zBooleanValue ? activity2.getString(R.string.action_open_in_browser) : activity2.getString(android.R.string.ok);
                    xv1.c(string8);
                    df6.r(ye0Var, str7, str6, frameLayoutT, string8, zBooleanValue ? new ko4(activity2, intentAddFlags, i2) : null, zBooleanValue ? activity2.getString(android.R.string.ok) : null, null, null, null, null, 3968);
                } else {
                    try {
                        activity2.startActivity(intentAddFlags);
                    } catch (Throwable th4) {
                        o56.a(th4);
                        return;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f3(th3 th3Var, k9 k9Var, bf1 bf1Var) {
        this.R = 10;
        this.S = th3Var;
        this.T = k9Var;
        this.U = (u02) bf1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f3(th3 th3Var, ImageButton imageButton, df1 df1Var) {
        this.R = 11;
        this.S = th3Var;
        this.T = imageButton;
        this.U = (u02) df1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f3(yh3 yh3Var, df1 df1Var, xn xnVar) {
        this.R = 3;
        this.S = yh3Var;
        this.T = (u02) df1Var;
        this.U = xnVar;
    }

    public /* synthetic */ f3(Object obj, Object obj2, Object obj3, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
    }
}
