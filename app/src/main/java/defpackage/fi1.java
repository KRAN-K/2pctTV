package defpackage;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fi1 extends gi1 {
    public static final Object c = new Object();
    public static final fi1 d = new fi1();

    public static AlertDialog e(Activity activity, int i, b95 b95Var, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(o85.b(activity, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i == 1) {
            string = resources.getString(org.clipbox.player.R.string.common_google_play_services_install_button);
        } else if (i != 2) {
            string = i != 3 ? resources.getString(R.string.ok) : resources.getString(org.clipbox.player.R.string.common_google_play_services_enable_button);
        } else {
            string = resources.getString(org.clipbox.player.R.string.common_google_play_services_update_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, b95Var);
        }
        String strC = o85.c(activity, i);
        if (strC != null) {
            builder.setTitle(strC);
        }
        new IllegalArgumentException();
        return builder.create();
    }

    public static void f(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof zc) {
                vd1 vd1VarN = ((zc) activity).n();
                r44 r44Var = new r44();
                k26.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                r44Var.Z0 = alertDialog;
                if (onCancelListener != null) {
                    r44Var.a1 = onCancelListener;
                }
                r44Var.W0 = false;
                r44Var.X0 = true;
                vd1VarN.getClass();
                ln lnVar = new ln(vd1VarN);
                lnVar.q = true;
                lnVar.e(0, r44Var, str, 1);
                lnVar.d(false);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        q41 q41Var = new q41();
        k26.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        q41Var.R = alertDialog;
        if (onCancelListener != null) {
            q41Var.S = onCancelListener;
        }
        q41Var.show(fragmentManager, str);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogE = e(googleApiActivity, i, new b95(super.b(googleApiActivity, i, "d"), googleApiActivity, 0), googleApiActivity2);
        if (alertDialogE == null) {
            return;
        }
        f(googleApiActivity, alertDialogE, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        new IllegalArgumentException();
        if (i == 18) {
            new d95(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            return;
        }
        String strE = i == 6 ? o85.e(context, "common_google_play_services_resolution_required_title") : o85.c(context, i);
        if (strE == null) {
            strE = context.getResources().getString(org.clipbox.player.R.string.common_google_play_services_notification_ticker);
        }
        String strD = (i == 6 || i == 19) ? o85.d(context, "common_google_play_services_resolution_required_text", o85.a(context)) : o85.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        k26.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        mr2 mr2Var = new mr2(context, null);
        mr2Var.o = true;
        mr2Var.c(16, true);
        mr2Var.e = mr2.b(strE);
        lr2 lr2Var = new lr2(0);
        lr2Var.b = mr2.b(strD);
        mr2Var.e(lr2Var);
        PackageManager packageManager = context.getPackageManager();
        if (a96.a == null) {
            a96.a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (a96.a.booleanValue()) {
            mr2Var.x.icon = context.getApplicationInfo().icon;
            mr2Var.i = 2;
            if (a96.c(context)) {
                mr2Var.b.add(new fr2(org.clipbox.player.R.drawable.common_full_open_on_phone, resources.getString(org.clipbox.player.R.string.common_open_on_phone), pendingIntent));
            } else {
                mr2Var.g = pendingIntent;
            }
        } else {
            mr2Var.x.icon = R.drawable.stat_sys_warning;
            mr2Var.x.tickerText = mr2.b(resources.getString(org.clipbox.player.R.string.common_google_play_services_notification_ticker));
            mr2Var.x.when = System.currentTimeMillis();
            mr2Var.g = pendingIntent;
            mr2Var.f = mr2.b(strD);
        }
        if (y16.d()) {
            k26.k(y16.d());
            synchronized (c) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(org.clipbox.player.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(sr0.c(string));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            mr2Var.u = "com.google.android.gms.availability";
        }
        Notification notificationA = mr2Var.a();
        if (i == 1 || i == 2 || i == 3) {
            ni1.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationA);
    }

    public final void h(Activity activity, a32 a32Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogE = e(activity, i, new b95(super.b(activity, i, "d"), a32Var, 1), onCancelListener);
        if (alertDialogE == null) {
            return;
        }
        f(activity, alertDialogE, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
