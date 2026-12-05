package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.view.MenuItem;
import android.widget.EditText;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.LinkedHashSet;
import java.util.concurrent.CopyOnWriteArrayList;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.HistoryActivity;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sx implements DialogInterface.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ sx(EditText editText, zc zcVar, EditText editText2) {
        this.R = 0;
        this.S = editText;
        this.U = zcVar;
        this.T = editText2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.R;
        int i3 = 3;
        Object obj = this.U;
        Object obj2 = this.T;
        Object obj3 = this.S;
        switch (i2) {
            case 0:
                zc zcVar = (zc) obj;
                EditText editText = (EditText) obj2;
                String string = c24.p0(((EditText) obj3).getText().toString()).toString();
                if (string.length() == 0) {
                    return;
                }
                ut2 ut2Var = tx.a;
                df6.o(zcVar, R.string.bug_report_sending, false);
                l46.c(pi5.a(zcVar), null, new q3(string, (Object) editText, (Object) zcVar, (qj0) null, 3), 3);
                return;
            case 1:
                HistoryActivity historyActivity = (HistoryActivity) obj3;
                MaterialToolbar materialToolbar = (MaterialToolbar) obj2;
                MenuItem menuItem = (MenuItem) obj;
                int i4 = HistoryActivity.C0;
                d35 d35Var = d35.a;
                LinkedHashSet linkedHashSet = historyActivity.y0;
                d35.h(historyActivity, linkedHashSet);
                historyActivity.x0 = false;
                linkedHashSet.clear();
                MenuItem menuItemFindItem = materialToolbar.getMenu().findItem(R.id.action_select);
                if (menuItemFindItem != null) {
                    menuItemFindItem.setVisible(true);
                }
                MenuItem menuItemFindItem2 = materialToolbar.getMenu().findItem(R.id.action_filter);
                if (menuItemFindItem2 != null) {
                    menuItemFindItem2.setVisible(true);
                }
                MenuItem menuItemFindItem3 = materialToolbar.getMenu().findItem(R.id.action_select_all);
                if (menuItemFindItem3 != null) {
                    menuItemFindItem3.setVisible(false);
                }
                menuItem.setVisible(false);
                materialToolbar.setTitle(historyActivity.getString(R.string.nav_history));
                historyActivity.x();
                return;
            case 2:
                TmdbMovie tmdbMovie = (TmdbMovie) obj2;
                xv1.f(tmdbMovie, "$m");
                d35 d35Var2 = d35.a;
                Context context = ((il1) obj3).a.getContext();
                xv1.e(context, "getContext(...)");
                d35.g(context, tmdbMovie.getId(), tmdbMovie.getMediaType());
                int i5 = HistoryActivity.C0;
                ((HistoryActivity) obj).x();
                return;
            case 3:
                MyListActivity myListActivity = (MyListActivity) obj3;
                MaterialToolbar materialToolbar2 = (MaterialToolbar) obj2;
                MenuItem menuItem2 = (MenuItem) obj;
                int i6 = MyListActivity.G0;
                LinkedHashSet linkedHashSet2 = myListActivity.A0;
                bw4 bw4VarA = myListActivity.A();
                if (bw4VarA != null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
                    cw4.g(myListActivity, bw4VarA.a, ic0.B0(linkedHashSet2));
                } else {
                    ViewPager2 viewPager2 = myListActivity.q0;
                    if (viewPager2 == null) {
                        xv1.q("viewPager");
                        throw null;
                    }
                    if (viewPager2.getCurrentItem() == 1) {
                        f91 f91Var = f91.a;
                        f91.d(myListActivity, linkedHashSet2);
                    } else {
                        oo2 oo2Var = oo2.a;
                        oo2.g(myListActivity, linkedHashSet2);
                    }
                }
                myListActivity.z0 = false;
                linkedHashSet2.clear();
                MenuItem menuItemFindItem4 = materialToolbar2.getMenu().findItem(R.id.action_select);
                if (menuItemFindItem4 != null) {
                    menuItemFindItem4.setVisible(true);
                }
                MenuItem menuItemFindItem5 = materialToolbar2.getMenu().findItem(R.id.action_filter);
                if (menuItemFindItem5 != null) {
                    menuItemFindItem5.setVisible(true);
                }
                MenuItem menuItemFindItem6 = materialToolbar2.getMenu().findItem(R.id.action_select_all);
                if (menuItemFindItem6 != null) {
                    menuItemFindItem6.setVisible(false);
                }
                menuItem2.setVisible(false);
                materialToolbar2.setTitle(myListActivity.F());
                myListActivity.D();
                return;
            case 4:
                Context context2 = (Context) obj3;
                xv1.f(context2, "$ctx");
                String string2 = context2.getString(R.string.lists_new);
                xv1.e(string2, "getString(...)");
                w16.a(context2, string2, "", new fp(context2, (mo2) obj2, (bf1) obj, i3));
                return;
            default:
                PlayerActivity playerActivity = (PlayerActivity) obj2;
                StreamSource streamSource = (StreamSource) obj;
                mi3 mi3Var = PlayerActivity.b9;
                xv1.f(streamSource, "$src");
                String string3 = c24.p0(((EditText) obj3).getText().toString()).toString();
                if (!c24.J(string3)) {
                    l46.c(pi5.a(playerActivity), null, new v33(playerActivity, string3, streamSource, null, 1), 3);
                    return;
                } else {
                    String string4 = playerActivity.getString(R.string.cast_enter_ip);
                    xv1.e(string4, "getString(...)");
                    df6.p(playerActivity, string4, false);
                    return;
                }
        }
    }

    public /* synthetic */ sx(Object obj, Object obj2, Object obj3, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
    }
}
