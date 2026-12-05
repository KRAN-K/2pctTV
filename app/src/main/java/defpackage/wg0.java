package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.InsetDrawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wg0 {
    public static final List a = jc0.v("com.android.settings.Settings$PrivateDnsSettingsActivity", "com.android.settings.network.PrivateDnsSettingsActivity", "com.android.settings.Settings$NetworkDashboardActivity");
    public static volatile boolean b;

    public static boolean a(Context context) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        xv1.f(context, "ctx");
        Object systemService = context.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        return (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(12) || !networkCapabilities.hasCapability(16)) ? false : true;
    }

    public static boolean b(Activity activity, bf1 bf1Var) {
        if (!activity.isFinishing() && !activity.isDestroyed() && !b && me4.p0(me4.a) && a(activity)) {
            nj0 nj0Var = mj3.a;
            if (mj3.d) {
                b = true;
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    Object obj = null;
                    View viewInflate = LayoutInflater.from(activity).inflate(R.layout.dialog_connection_help, (ViewGroup) null);
                    ((TextView) viewInflate.findViewById(R.id.helpDnsBody)).setText(activity.getString(R.string.conn_help_dns_body, "one.one.one.one", "1.1.1.1"));
                    c92 c92VarT = new c92(activity, R.style.ClipBoxDialog).t(viewInflate);
                    c92VarT.a.m = true;
                    k9 k9VarCreate = c92VarT.create();
                    Window window = k9VarCreate.getWindow();
                    if (window != null) {
                        window.setBackgroundDrawable(new InsetDrawable(gj0.b(activity, R.drawable.bg_dialog_rounded), (int) (activity.getResources().getDisplayMetrics().density * 20)));
                    }
                    Button button = (Button) viewInflate.findViewById(R.id.btnOpenDns);
                    Button button2 = (Button) viewInflate.findViewById(R.id.btnRetry);
                    Button button3 = (Button) viewInflate.findViewById(R.id.btnDismiss);
                    PackageManager packageManager = activity.getPackageManager();
                    if ((Build.VERSION.SDK_INT < 28 || new Intent("android.settings.PRIVATE_DNS_SETTINGS").resolveActivity(packageManager) == null) && new Intent("android.intent.action.MAIN").setClassName("com.android.settings.intelligence", "com.android.settings.intelligence.search.SearchActivity").resolveActivity(packageManager) == null && new Intent("android.settings.WIRELESS_SETTINGS").resolveActivity(packageManager) == null && new Intent("android.settings.WIFI_SETTINGS").resolveActivity(packageManager) == null && new Intent("android.settings.SETTINGS").resolveActivity(packageManager) == null) {
                        button.setVisibility(8);
                    } else {
                        button.setOnClickListener(new v5(activity, k9VarCreate, 5));
                    }
                    button2.setOnClickListener(new tg0(k9VarCreate, bf1Var, 0));
                    if (bf1Var == null) {
                        button2.setVisibility(8);
                    }
                    button3.setOnClickListener(new ug0(k9VarCreate, 0));
                    if (c96.c(activity)) {
                        List listV = jc0.v(button, button2, button3);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listV) {
                            if (((Button) obj2).getVisibility() == 0) {
                                arrayList.add(obj2);
                            }
                        }
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj3 = arrayList.get(i);
                            i++;
                            Button button4 = (Button) obj3;
                            boolean z = xn4.a;
                            xv1.c(button4);
                            xn4.b(button4, 10.0f, false, 8);
                        }
                        for (Object obj4 : jc0.v(button, button2, button3)) {
                            if (((Button) obj4).getVisibility() == 0) {
                                obj = obj4;
                                break;
                            }
                        }
                        Button button5 = (Button) obj;
                        if (button5 != null) {
                            button5.setFocusableInTouchMode(true);
                        }
                        k9VarCreate.setOnShowListener(new vg0(button5, 0));
                        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
                        View viewFindViewById = viewInflate.findViewById(R.id.helpRoot);
                        if (viewFindViewById != null) {
                            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom() + ((int) (displayMetrics.heightPixels * 0.05f)));
                        }
                    }
                    k9VarCreate.show();
                }
                return true;
            }
        }
        return false;
    }
}
