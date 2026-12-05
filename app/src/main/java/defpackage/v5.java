package defpackage;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.LruCache;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.media3.ui.DefaultTimeBar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.e;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.clipbox.player.R;
import org.clipbox.player.api.CastMember;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.api.TmdbDetail;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.TvAccountActivity;
import org.clipbox.player.tv.TvDevicesActivity;
import org.clipbox.player.tv.TvPremiumActivity;
import org.clipbox.player.tv.TvProfileEditActivity;
import org.clipbox.player.tv.widget.TvNavBar;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.DetailActivity;
import org.clipbox.player.ui.HistoryActivity;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.PluginsActivity;
import org.clipbox.player.ui.PremiumActivity;
import org.clipbox.player.ui.ProfileEditActivity;
import org.clipbox.player.ui.SearchActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v5 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ v5(k9 k9Var, bf1 bf1Var) {
        this.R = 8;
        this.S = k9Var;
        this.T = (u02) bf1Var;
    }

    /* JADX WARN: Code duplicated, block: B:230:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:238:0x061c  */
    /* JADX WARN: Code duplicated, block: B:242:0x064c  */
    /* JADX WARN: Code duplicated, block: B:246:0x0671  */
    /* JADX WARN: Code duplicated, block: B:325:0x0648 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x0618 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x05f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:335:0x0663 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:0x05cb A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v132, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r0v134, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r15v9, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r2v37, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v15, types: [bf1, u02] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        Iterator it;
        Intent intentAddFlags;
        Intent intentPutExtra;
        Intent intentAddFlags2;
        Intent intentAddFlags3;
        Object objA;
        Object next;
        String string;
        int i = this.R;
        Object[] objArr = 0;
        int iC1 = 0;
        int i2 = 1;
        Object obj = this.T;
        Object obj2 = this.S;
        switch (i) {
            case 0:
                CastMember castMember = (CastMember) obj2;
                zc zcVar = (zc) obj;
                xv1.f(castMember, "$member");
                try {
                    zcVar.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(cd2.p("https://en.wikipedia.org/wiki/Special:Search?search=", Uri.encode(castMember.getName()), "&go=Go"))));
                    return;
                } catch (Throwable unused) {
                    df6.o(zcVar, R.string.actor_wikipedia_failed, false);
                    return;
                }
            case 1:
                BrowseActivity browseActivity = (BrowseActivity) obj2;
                View view2 = (View) obj;
                int i3 = BrowseActivity.p1;
                x4 x4Var = browseActivity.q0;
                if (x4Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                int childCount = x4Var.s.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    x4 x4Var2 = browseActivity.q0;
                    if (x4Var2 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    View childAt = x4Var2.s.getChildAt(i4);
                    ImageButton imageButton = childAt instanceof ImageButton ? (ImageButton) childAt : null;
                    if (imageButton != null) {
                        imageButton.setPressed(false);
                        imageButton.jumpDrawablesToCurrentState();
                    }
                }
                if (view2.getLayerType() != 2) {
                    view2.setLayerType(2, null);
                    view2.buildLayer();
                }
                x4 x4Var3 = browseActivity.q0;
                if (x4Var3 == null) {
                    xv1.q("binding");
                    throw null;
                }
                if (x4Var3.g.getLayerType() != 2) {
                    x4 x4Var4 = browseActivity.q0;
                    if (x4Var4 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    x4Var4.g.setLayerType(2, null);
                    x4 x4Var5 = browseActivity.q0;
                    if (x4Var5 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    x4Var5.g.buildLayer();
                }
                x4 x4Var6 = browseActivity.q0;
                if (x4Var6 == null) {
                    xv1.q("binding");
                    throw null;
                }
                DrawerLayout drawerLayout = x4Var6.e;
                View viewF = drawerLayout.f(8388611);
                if (viewF == null) {
                    throw new IllegalArgumentException("No drawer view found with gravity " + DrawerLayout.j(8388611));
                }
                drawerLayout.o(viewF);
                return;
            case 2:
                j50 j50Var = (j50) obj;
                int bindingAdapterPosition = ((i50) obj2).getBindingAdapterPosition();
                if (bindingAdapterPosition != -1) {
                    j50Var.b.invoke(j50Var.a.get(bindingAdapterPosition));
                    return;
                }
                return;
            case 3:
                CategoryActivity categoryActivity = (CategoryActivity) obj2;
                ArrayList arrayList = CategoryActivity.Z0;
                l46.c(pi5.a(categoryActivity), null, new c70(categoryActivity, view, (TextView) obj, (qj0) null), 3);
                return;
            case 4:
                CategoryActivity categoryActivity2 = (CategoryActivity) obj2;
                MaterialToolbar materialToolbar = (MaterialToolbar) obj;
                ArrayList arrayList2 = CategoryActivity.Z0;
                if (categoryActivity2.x0) {
                    categoryActivity2.z(materialToolbar);
                    return;
                } else {
                    pa.d(categoryActivity2);
                    return;
                }
            case 5:
                Activity activity = (Activity) obj2;
                k9 k9Var = (k9) obj;
                List list = wg0.a;
                PackageManager packageManager = activity.getPackageManager();
                Intent intentAddFlags4 = new Intent("android.settings.PRIVATE_DNS_SETTINGS").addFlags(268435456);
                xv1.e(intentAddFlags4, "addFlags(...)");
                if (Build.VERSION.SDK_INT >= 28 && intentAddFlags4.resolveActivity(packageManager) != null) {
                    try {
                        activity.startActivity(intentAddFlags4);
                    } catch (ActivityNotFoundException unused2) {
                        it = wg0.a.iterator();
                        while (it.hasNext()) {
                            intentAddFlags3 = new Intent("android.intent.action.MAIN").setClassName("com.android.settings", (String) it.next()).addFlags(268435456);
                            xv1.e(intentAddFlags3, "addFlags(...)");
                            if (intentAddFlags3.resolveActivity(packageManager) != null) {
                                activity.startActivity(intentAddFlags3);
                            }
                        }
                        intentAddFlags = new Intent("android.intent.action.MAIN").setClassName("com.android.settings.intelligence", "com.android.settings.intelligence.search.SearchActivity").putExtra("query", "DNS").addFlags(268435456);
                        xv1.e(intentAddFlags, "addFlags(...)");
                        if (intentAddFlags.resolveActivity(packageManager) != null) {
                            activity.startActivity(intentAddFlags);
                        } else {
                            Bundle bundle = new Bundle();
                            bundle.putString(":settings:fragment_args_key", "private_dns_settings");
                            intentPutExtra = new Intent("android.settings.WIRELESS_SETTINGS").addFlags(268435456).putExtra(":settings:fragment_args_key", "private_dns_settings").putExtra(":settings:show_fragment_args", bundle);
                            xv1.e(intentPutExtra, "putExtra(...)");
                            if (intentPutExtra.resolveActivity(packageManager) != null) {
                                activity.startActivity(intentPutExtra);
                            } else {
                                intentAddFlags2 = new Intent("android.settings.WIFI_SETTINGS").addFlags(268435456);
                                xv1.e(intentAddFlags2, "addFlags(...)");
                                if (intentAddFlags2.resolveActivity(packageManager) != null) {
                                    activity.startActivity(intentAddFlags2);
                                    String string2 = activity.getString(R.string.conn_help_dns_manual);
                                    xv1.e(string2, "getString(...)");
                                    df6.p(activity, string2, true);
                                } else {
                                    Intent intentAddFlags5 = new Intent("android.settings.SETTINGS").addFlags(268435456);
                                    xv1.e(intentAddFlags5, "addFlags(...)");
                                    activity.startActivity(intentAddFlags5);
                                    String string3 = activity.getString(R.string.conn_help_dns_manual);
                                    xv1.e(string3, "getString(...)");
                                    df6.p(activity, string3, true);
                                }
                            }
                        }
                    }
                    break;
                } else {
                    it = wg0.a.iterator();
                    while (it.hasNext()) {
                        intentAddFlags3 = new Intent("android.intent.action.MAIN").setClassName("com.android.settings", (String) it.next()).addFlags(268435456);
                        xv1.e(intentAddFlags3, "addFlags(...)");
                        if (intentAddFlags3.resolveActivity(packageManager) != null) {
                            activity.startActivity(intentAddFlags3);
                        }
                    }
                    intentAddFlags = new Intent("android.intent.action.MAIN").setClassName("com.android.settings.intelligence", "com.android.settings.intelligence.search.SearchActivity").putExtra("query", "DNS").addFlags(268435456);
                    xv1.e(intentAddFlags, "addFlags(...)");
                    if (intentAddFlags.resolveActivity(packageManager) != null) {
                        try {
                            activity.startActivity(intentAddFlags);
                        } catch (ActivityNotFoundException unused3) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putString(":settings:fragment_args_key", "private_dns_settings");
                            intentPutExtra = new Intent("android.settings.WIRELESS_SETTINGS").addFlags(268435456).putExtra(":settings:fragment_args_key", "private_dns_settings").putExtra(":settings:show_fragment_args", bundle2);
                            xv1.e(intentPutExtra, "putExtra(...)");
                            if (intentPutExtra.resolveActivity(packageManager) != null) {
                                try {
                                    activity.startActivity(intentPutExtra);
                                } catch (ActivityNotFoundException unused4) {
                                    intentAddFlags2 = new Intent("android.settings.WIFI_SETTINGS").addFlags(268435456);
                                    xv1.e(intentAddFlags2, "addFlags(...)");
                                    if (intentAddFlags2.resolveActivity(packageManager) != null) {
                                        try {
                                            activity.startActivity(intentAddFlags2);
                                            String string4 = activity.getString(R.string.conn_help_dns_manual);
                                            xv1.e(string4, "getString(...)");
                                            df6.p(activity, string4, true);
                                        } catch (ActivityNotFoundException unused5) {
                                            Intent intentAddFlags6 = new Intent("android.settings.SETTINGS").addFlags(268435456);
                                            xv1.e(intentAddFlags6, "addFlags(...)");
                                            try {
                                                activity.startActivity(intentAddFlags6);
                                                break;
                                            } catch (ActivityNotFoundException unused6) {
                                            }
                                            String string5 = activity.getString(R.string.conn_help_dns_manual);
                                            xv1.e(string5, "getString(...)");
                                            df6.p(activity, string5, true);
                                        }
                                    } else {
                                        Intent intentAddFlags7 = new Intent("android.settings.SETTINGS").addFlags(268435456);
                                        xv1.e(intentAddFlags7, "addFlags(...)");
                                        activity.startActivity(intentAddFlags7);
                                        String string6 = activity.getString(R.string.conn_help_dns_manual);
                                        xv1.e(string6, "getString(...)");
                                        df6.p(activity, string6, true);
                                    }
                                }
                            } else {
                                intentAddFlags2 = new Intent("android.settings.WIFI_SETTINGS").addFlags(268435456);
                                xv1.e(intentAddFlags2, "addFlags(...)");
                                if (intentAddFlags2.resolveActivity(packageManager) != null) {
                                    activity.startActivity(intentAddFlags2);
                                    String string7 = activity.getString(R.string.conn_help_dns_manual);
                                    xv1.e(string7, "getString(...)");
                                    df6.p(activity, string7, true);
                                } else {
                                    Intent intentAddFlags8 = new Intent("android.settings.SETTINGS").addFlags(268435456);
                                    xv1.e(intentAddFlags8, "addFlags(...)");
                                    activity.startActivity(intentAddFlags8);
                                    String string8 = activity.getString(R.string.conn_help_dns_manual);
                                    xv1.e(string8, "getString(...)");
                                    df6.p(activity, string8, true);
                                }
                            }
                        }
                    } else {
                        Bundle bundle3 = new Bundle();
                        bundle3.putString(":settings:fragment_args_key", "private_dns_settings");
                        intentPutExtra = new Intent("android.settings.WIRELESS_SETTINGS").addFlags(268435456).putExtra(":settings:fragment_args_key", "private_dns_settings").putExtra(":settings:show_fragment_args", bundle3);
                        xv1.e(intentPutExtra, "putExtra(...)");
                        if (intentPutExtra.resolveActivity(packageManager) != null) {
                            activity.startActivity(intentPutExtra);
                        } else {
                            intentAddFlags2 = new Intent("android.settings.WIFI_SETTINGS").addFlags(268435456);
                            xv1.e(intentAddFlags2, "addFlags(...)");
                            if (intentAddFlags2.resolveActivity(packageManager) != null) {
                                activity.startActivity(intentAddFlags2);
                                String string9 = activity.getString(R.string.conn_help_dns_manual);
                                xv1.e(string9, "getString(...)");
                                df6.p(activity, string9, true);
                            } else {
                                Intent intentAddFlags9 = new Intent("android.settings.SETTINGS").addFlags(268435456);
                                xv1.e(intentAddFlags9, "addFlags(...)");
                                activity.startActivity(intentAddFlags9);
                                String string10 = activity.getString(R.string.conn_help_dns_manual);
                                xv1.e(string10, "getString(...)");
                                df6.p(activity, string10, true);
                            }
                        }
                    }
                    break;
                }
                k9Var.dismiss();
                return;
            case 6:
                DetailActivity detailActivity = (DetailActivity) obj2;
                int iIntValue = ((TmdbDetail) obj).getSeasons().intValue();
                if (detailActivity.z0) {
                    return;
                }
                detailActivity.z0 = true;
                mv1 mv1Var = new mv1(1, iIntValue, 1);
                ArrayList arrayList3 = new ArrayList(kc0.B(mv1Var, 10));
                Iterator it2 = mv1Var.iterator();
                while (true) {
                    lv1 lv1Var = (lv1) it2;
                    if (!lv1Var.T) {
                        k9 k9VarM = new j9(detailActivity).setTitle(detailActivity.getString(R.string.season_title)).b((String[]) arrayList3.toArray(new String[0]), new i60(detailActivity, i2)).i(new zt0(detailActivity, iC1)).m();
                        int i5 = gv0.a;
                        gv0.b(k9VarM);
                        return;
                    }
                    arrayList3.add(detailActivity.getString(R.string.season_fmt, Integer.valueOf(lv1Var.nextInt())));
                }
                break;
            case 7:
                fv fvVar = (fv) obj2;
                xv1.f(fvVar, "$dialog");
                fvVar.dismiss();
                ((bf1) obj).invoke();
                return;
            case 8:
                ((k9) obj2).dismiss();
                ((u02) obj).invoke();
                return;
            case 9:
                HistoryActivity historyActivity = (HistoryActivity) obj2;
                MaterialToolbar materialToolbar2 = (MaterialToolbar) obj;
                int i6 = HistoryActivity.C0;
                if (!historyActivity.x0) {
                    pa.d(historyActivity);
                    return;
                }
                historyActivity.x0 = false;
                historyActivity.y0.clear();
                MenuItem menuItemFindItem = materialToolbar2.getMenu().findItem(R.id.action_select);
                if (menuItemFindItem != null) {
                    menuItemFindItem.setVisible(true);
                }
                MenuItem menuItemFindItem2 = materialToolbar2.getMenu().findItem(R.id.action_filter);
                if (menuItemFindItem2 != null) {
                    menuItemFindItem2.setVisible(true);
                }
                MenuItem menuItemFindItem3 = materialToolbar2.getMenu().findItem(R.id.action_select_all);
                if (menuItemFindItem3 != null) {
                    menuItemFindItem3.setVisible(false);
                }
                MenuItem menuItemFindItem4 = materialToolbar2.getMenu().findItem(R.id.action_delete);
                if (menuItemFindItem4 != null) {
                    menuItemFindItem4.setVisible(false);
                }
                materialToolbar2.setTitle(historyActivity.getString(R.string.nav_history));
                RecyclerView recyclerView = historyActivity.q0;
                if (recyclerView == null) {
                    xv1.q("rv");
                    throw null;
                }
                c adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                    return;
                }
                return;
            case 10:
                mi3 mi3Var = PlayerActivity.b9;
                ((u02) obj2).invoke();
                ((s) obj).invoke();
                return;
            case 11:
                PlayerActivity playerActivity = (PlayerActivity) obj2;
                Button button = (Button) obj;
                mi3 mi3Var2 = PlayerActivity.b9;
                String string11 = playerActivity.getString(R.string.subtitle_find_all_langs);
                xv1.e(string11, "getString(...)");
                r12 r12Var = new r12("*", string11);
                Set<String> setKeySet = playerActivity.R5.keySet();
                ArrayList arrayList4 = new ArrayList(kc0.B(setKeySet, 10));
                for (String str : setKeySet) {
                    arrayList4.add(new r12(str, PlayerActivity.w2(str)));
                }
                List list2 = g62.a;
                ArrayList arrayListI0 = ic0.i0(ic0.o0(g62.f(jn1.p0, jn1.q0), arrayList4), v66.p(r12Var));
                String str2 = playerActivity.U5;
                bi5.a(playerActivity, R.string.subtitle_languages, arrayListI0, str2 != null ? str2 : "*", new z5(playerActivity, button, 12));
                return;
            case 12:
                PluginsActivity pluginsActivity = (PluginsActivity) obj2;
                a83 a83Var = (a83) obj;
                int i7 = PluginsActivity.r0;
                String str3 = a83Var.b;
                if (c24.J(str3)) {
                    str3 = a83Var.a;
                }
                j9 j9Var = new j9(pluginsActivity);
                j9Var.l(R.string.plugins_remove_repo);
                j9Var.a.f = pluginsActivity.getString(R.string.plugins_remove_confirm, str3);
                j9Var.setPositiveButton(R.string.plugins_remove, new j60(pluginsActivity, a83Var, 5)).setNegativeButton(android.R.string.cancel, null).m();
                return;
            case 13:
                PremiumActivity premiumActivity = (PremiumActivity) obj2;
                int i8 = PremiumActivity.G0;
                String str4 = premiumActivity.z0;
                String str5 = ((no) obj).a;
                if (xv1.a(str4, str5)) {
                    return;
                }
                premiumActivity.z0 = str5;
                premiumActivity.A0 = null;
                premiumActivity.Q();
                return;
            case 14:
                String str6 = (String) obj2;
                ProfileEditActivity profileEditActivity = (ProfileEditActivity) obj;
                int i9 = ProfileEditActivity.G0;
                xv1.f(str6, "$code");
                if (!str6.equals("photo")) {
                    profileEditActivity.y0 = str6;
                    profileEditActivity.y();
                    return;
                }
                if (profileEditActivity.B0 != null) {
                    LruCache lruCache = ob3.a;
                    if (!ob3.c(profileEditActivity.y0)) {
                        String str7 = "photo-new";
                        if (profileEditActivity.A0 == null) {
                            ic3 ic3Var = ic3.a;
                            Iterator it3 = ic3.e(profileEditActivity).iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next = it3.next();
                                    int i10 = ((xb3) next).a;
                                    Integer num = profileEditActivity.x0;
                                    if (num != null && i10 == num.intValue()) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            xb3 xb3Var = (xb3) next;
                            if (xb3Var != null) {
                                String str8 = xb3Var.c;
                                String str9 = ob3.c(str8) ? str8 : null;
                                if (str9 != null) {
                                    str7 = str9;
                                }
                            }
                        }
                        profileEditActivity.y0 = str7;
                        profileEditActivity.y();
                        return;
                    }
                }
                try {
                    profileEditActivity.C0.a(x16.a());
                    objA = pu4.a;
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (em3.a(objA) != null) {
                    df6.o(profileEditActivity, R.string.tv_account_avatar_phone_only, true);
                    return;
                }
                return;
            case 15:
                xb3 xb3Var2 = (xb3) obj2;
                ProfileEditActivity profileEditActivity2 = (ProfileEditActivity) obj;
                int i11 = ProfileEditActivity.G0;
                if (xb3Var2 != null) {
                    c92 c92VarR = new c92(profileEditActivity2, 0).r(profileEditActivity2.getString(R.string.profile_delete_confirm_title, xb3Var2.b));
                    c92VarR.n();
                    c92VarR.o(android.R.string.cancel, null).p(R.string.profile_delete_yes, new j60(profileEditActivity2, xb3Var2, 6)).m();
                    return;
                }
                return;
            case 16:
                tn3 tn3Var = (tn3) obj2;
                pn3 pn3Var = (pn3) obj;
                xv1.f(tn3Var, "$h");
                int i12 = pn3Var.c;
                Context context = tn3Var.b.getContext();
                f74 f74Var = pa.a;
                xv1.c(context);
                Activity activityC = pa.c(context);
                String str10 = pn3Var.b;
                if (xv1.a(str10, "mylist") || xv1.a(str10, "userlist")) {
                    Intent intent = new Intent(context, (Class<?>) MyListActivity.class);
                    if (xv1.a(str10, "userlist")) {
                        intent.putExtra("user_list", i12);
                    }
                    if (activityC != null) {
                        pa.f(activityC, intent);
                        return;
                    } else {
                        context.startActivity(intent);
                        return;
                    }
                }
                ArrayList arrayList5 = CategoryActivity.Z0;
                ArrayList arrayList6 = pn3Var.g;
                ArrayList arrayList7 = new ArrayList();
                int size = arrayList6.size();
                while (iC1 < size) {
                    Object obj3 = arrayList6.get(iC1);
                    iC1++;
                    if (((TmdbMovie) obj3).getId() != -1) {
                        arrayList7.add(obj3);
                    }
                }
                CategoryActivity.Z0 = arrayList7;
                Intent intent2 = new Intent(context, (Class<?>) CategoryActivity.class);
                intent2.putExtra("kind", str10);
                intent2.putExtra("title", pn3Var.a);
                intent2.putExtra("genre_id", i12);
                intent2.putExtra("start_page", pn3Var.d + 1);
                String str11 = pn3Var.e;
                if (str11 != null) {
                    intent2.putExtra("side", str11);
                }
                if (activityC != null) {
                    pa.f(activityC, intent2);
                    return;
                } else {
                    context.startActivity(intent2);
                    return;
                }
            case 17:
                SearchActivity searchActivity = (SearchActivity) obj2;
                ImageButton imageButton2 = (ImageButton) obj;
                int i13 = SearchActivity.S0;
                kq3 kq3Var = searchActivity.u0;
                if (kq3Var == null) {
                    xv1.q("resultsAdapter");
                    throw null;
                }
                boolean z = !kq3Var.c;
                j93 j93Var = j93.a;
                j93.v(searchActivity).edit().putBoolean("search_grid", z).apply();
                RecyclerView recyclerView2 = searchActivity.A0;
                if (recyclerView2 == null) {
                    xv1.q("rvResults");
                    throw null;
                }
                e layoutManager = recyclerView2.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                iC1 = linearLayoutManager != null ? linearLayoutManager.c1() : 0;
                SearchActivity.D(searchActivity, imageButton2, z);
                kq3 kq3Var2 = searchActivity.u0;
                if (kq3Var2 == null) {
                    xv1.q("resultsAdapter");
                    throw null;
                }
                kq3Var2.notifyDataSetChanged();
                if (iC1 > 0) {
                    RecyclerView recyclerView3 = searchActivity.A0;
                    if (recyclerView3 != null) {
                        recyclerView3.i0(iC1);
                        return;
                    } else {
                        xv1.q("rvResults");
                        throw null;
                    }
                }
                return;
            case 18:
                SearchActivity searchActivity2 = (SearchActivity) obj2;
                iq3 iq3Var = (iq3) obj;
                int i14 = SearchActivity.S0;
                xv1.f(iq3Var, "$filter");
                if (searchActivity2.s0 == iq3Var) {
                    return;
                }
                searchActivity2.s0 = iq3Var;
                if (searchActivity2.r0.isEmpty()) {
                    searchActivity2.L0 = true;
                    return;
                } else {
                    searchActivity2.x(true);
                    return;
                }
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((z5) ((en1) obj2).c).invoke((rs3) obj);
                return;
            case 20:
                ((x2) obj).onClick(view);
                ((cx3) obj2).a(1);
                return;
            case 21:
                Context context2 = (Context) obj2;
                String str12 = (String) obj;
                xv1.f(str12, "$url");
                xv1.c(context2);
                try {
                    Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(str12));
                    intent3.addFlags(268435456);
                    context2.startActivity(intent3);
                    return;
                } catch (Throwable unused7) {
                    return;
                }
            case 22:
                EditText editText = (EditText) obj2;
                ImageView imageView = (ImageView) obj;
                int i15 = TvAccountActivity.T0;
                xv1.f(editText, "$field");
                xv1.f(imageView, "$toggle");
                i2 = (editText.getInputType() & 144) != 144 ? 0 : 1;
                int selectionEnd = editText.getSelectionEnd();
                if (i2 != 0) {
                    editText.setInputType(129);
                    imageView.setImageResource(R.drawable.ic_visibility_off);
                    imageView.setAlpha(0.45f);
                } else {
                    editText.setInputType(145);
                    imageView.setImageResource(R.drawable.ic_visibility);
                    imageView.setAlpha(0.9f);
                }
                editText.setTypeface(Typeface.DEFAULT);
                editText.setSelection(q46.d(selectionEnd, 0, editText.getText().length()));
                return;
            case 23:
                ((em4) obj).b.invoke((CastMember) obj2);
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TvDevicesActivity tvDevicesActivity = (TvDevicesActivity) obj2;
                xn xnVar = (xn) obj;
                int i16 = TvDevicesActivity.u0;
                String strD = j93.a.d(tvDevicesActivity);
                if (strD == null) {
                    return;
                }
                if (xnVar.f) {
                    string = tvDevicesActivity.getString(R.string.devices_sign_out_self);
                } else {
                    String string12 = xnVar.b;
                    if (c24.J(string12)) {
                        String str13 = xnVar.c;
                        string12 = str13.equals("tv") ? tvDevicesActivity.getString(R.string.devices_tv) : str13.equals("phone") ? tvDevicesActivity.getString(R.string.devices_phone) : tvDevicesActivity.getString(R.string.devices_unnamed);
                        xv1.c(string12);
                    }
                    string = tvDevicesActivity.getString(R.string.devices_sign_out_body_fmt, string12);
                }
                xv1.c(string);
                v01.A(tvDevicesActivity, string, jc0.v(tvDevicesActivity.getString(android.R.string.cancel), tvDevicesActivity.getString(R.string.devices_sign_out)), -1, null, null, null, new fp(xnVar, tvDevicesActivity, strD), 240);
                return;
            case 25:
                ((qn4) obj2).f.invoke((TmdbApi$TmdbEpisode) obj);
                return;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                lp4 lp4Var = (lp4) obj;
                int i17 = TvNavBar.C0;
                ?? r0 = ((TvNavBar) obj2).z0;
                if (r0 != 0) {
                    r0.invoke(lp4Var.a);
                    return;
                }
                return;
            case 27:
                rq4 rq4Var = (rq4) obj2;
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                xv1.f(rq4Var, "this$0");
                xv1.f(tmdbMovie, "$m");
                rq4Var.f.invoke(tmdbMovie);
                return;
            case 28:
                TvPremiumActivity tvPremiumActivity = (TvPremiumActivity) obj2;
                int i18 = TvPremiumActivity.g1;
                String str14 = tvPremiumActivity.W0;
                String str15 = ((no) obj).a;
                if (xv1.a(str14, str15)) {
                    return;
                }
                tvPremiumActivity.W0 = str15;
                tvPremiumActivity.X0 = null;
                tvPremiumActivity.K0 = null;
                tvPremiumActivity.L0 = false;
                tvPremiumActivity.B();
                String strD2 = j93.a.d(tvPremiumActivity);
                if (strD2 != null) {
                    l46.c(pi5.a(tvPremiumActivity), null, new ul4(tvPremiumActivity, strD2, objArr == true ? 1 : 0, 9), 3);
                    return;
                }
                return;
            default:
                xb3 xb3Var3 = (xb3) obj2;
                TvProfileEditActivity tvProfileEditActivity = (TvProfileEditActivity) obj;
                int i19 = TvProfileEditActivity.F0;
                if (xb3Var3 != null) {
                    v01.A(tvProfileEditActivity, sc0.f(tvProfileEditActivity.getString(R.string.profile_delete_confirm_title, xb3Var3.b), "\n", tvProfileEditActivity.getString(R.string.profile_delete_confirm_body)), jc0.v(tvProfileEditActivity.getString(android.R.string.cancel), tvProfileEditActivity.getString(R.string.profile_delete_yes)), -1, null, null, null, new z5(tvProfileEditActivity, xb3Var3, 21), 240);
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ v5(bf1 bf1Var, s sVar) {
        this.R = 10;
        this.S = (u02) bf1Var;
        this.T = sVar;
    }

    public /* synthetic */ v5(em4 em4Var, CastMember castMember) {
        this.R = 23;
        this.T = em4Var;
        this.S = castMember;
    }

    public /* synthetic */ v5(Object obj, Object obj2, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }
}
