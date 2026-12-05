package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class cs2 {
    CharSequence mBigContentTitle;
    protected mr2 mBuilder;
    CharSequence mSummaryText;
    boolean mSummaryTextSet = false;

    public static cs2 constructCompatStyleByName(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle":
                return new tr2();
            case "androidx.core.app.NotificationCompat$BigPictureStyle":
                return new kr2();
            case "androidx.core.app.NotificationCompat$CallStyle":
                return new rr2();
            case "androidx.core.app.NotificationCompat$InboxStyle":
                return new lr2(1);
            case "androidx.core.app.NotificationCompat$BigTextStyle":
                return new lr2(0);
            case "androidx.core.app.NotificationCompat$MessagingStyle":
                return new bs2();
            default:
                return null;
        }
    }

    public static cs2 constructCompatStyleForBundle(Bundle bundle) {
        cs2 cs2VarConstructCompatStyleByName = constructCompatStyleByName(bundle.getString("androidx.core.app.extra.COMPAT_TEMPLATE"));
        if (cs2VarConstructCompatStyleByName != null) {
            return cs2VarConstructCompatStyleByName;
        }
        if (bundle.containsKey("android.selfDisplayName") || bundle.containsKey("android.messagingStyleUser")) {
            return new bs2();
        }
        if (bundle.containsKey("android.picture") || bundle.containsKey("android.pictureIcon")) {
            return new kr2();
        }
        if (bundle.containsKey("android.bigText")) {
            return new lr2(0);
        }
        if (bundle.containsKey("android.textLines")) {
            return new lr2(1);
        }
        if (bundle.containsKey("android.callType")) {
            return new rr2();
        }
        String string = bundle.getString("android.template");
        if (string == null) {
            return null;
        }
        if (string.equals(Notification.BigPictureStyle.class.getName())) {
            return new kr2();
        }
        if (string.equals(Notification.BigTextStyle.class.getName())) {
            return new lr2(0);
        }
        if (string.equals(Notification.InboxStyle.class.getName())) {
            return new lr2(1);
        }
        if (string.equals(Notification.MessagingStyle.class.getName())) {
            return new bs2();
        }
        if (string.equals(Notification.DecoratedCustomViewStyle.class.getName())) {
            return new tr2();
        }
        return null;
    }

    public static cs2 constructStyleForExtras(Bundle bundle) {
        cs2 cs2VarConstructCompatStyleForBundle = constructCompatStyleForBundle(bundle);
        if (cs2VarConstructCompatStyleForBundle == null) {
            return null;
        }
        try {
            cs2VarConstructCompatStyleForBundle.restoreFromCompatExtras(bundle);
            return cs2VarConstructCompatStyleForBundle;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public static cs2 extractStyleFromNotification(Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return null;
        }
        return constructStyleForExtras(bundle);
    }

    public final Bitmap a(IconCompat iconCompat, int i, int i2) {
        Object obj;
        Resources resourcesForApplication;
        Context context = this.mBuilder.a;
        if (iconCompat.a == 2 && (obj = iconCompat.b) != null) {
            String str = (String) obj;
            if (str.contains(":")) {
                String str2 = str.split(":", -1)[1];
                String str3 = str2.split("/", -1)[0];
                String str4 = str2.split("/", -1)[1];
                String str5 = str.split(":", -1)[0];
                if (!"0_resource_name_obfuscated".equals(str4)) {
                    String strF = iconCompat.f();
                    if ("android".equals(strF)) {
                        resourcesForApplication = Resources.getSystem();
                    } else {
                        PackageManager packageManager = context.getPackageManager();
                        try {
                            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(strF, 8192);
                            resourcesForApplication = applicationInfo != null ? packageManager.getResourcesForApplication(applicationInfo) : null;
                        } catch (PackageManager.NameNotFoundException e) {
                            Log.e("IconCompat", "Unable to find pkg=" + strF + " for icon", e);
                        }
                    }
                    int identifier = resourcesForApplication.getIdentifier(str4, str3, str5);
                    if (iconCompat.e != identifier) {
                        iconCompat.e = identifier;
                    }
                }
            }
        }
        Drawable drawableE = dr1.e(dr1.f(iconCompat, context), context);
        int intrinsicWidth = i2 == 0 ? drawableE.getIntrinsicWidth() : i2;
        if (i2 == 0) {
            i2 = drawableE.getIntrinsicHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, i2, Bitmap.Config.ARGB_8888);
        drawableE.setBounds(0, 0, intrinsicWidth, i2);
        if (i != 0) {
            drawableE.mutate().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        drawableE.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public void addCompatExtras(Bundle bundle) {
        if (this.mSummaryTextSet) {
            bundle.putCharSequence("android.summaryText", this.mSummaryText);
        }
        CharSequence charSequence = this.mBigContentTitle;
        if (charSequence != null) {
            bundle.putCharSequence("android.title.big", charSequence);
        }
        String className = getClassName();
        if (className != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", className);
        }
    }

    public abstract void apply(er2 er2Var);

    public RemoteViews applyStandardTemplate(boolean z, int i, boolean z2) {
        boolean z3;
        Resources resources = this.mBuilder.a.getResources();
        RemoteViews remoteViews = new RemoteViews(this.mBuilder.a.getPackageName(), i);
        mr2 mr2Var = this.mBuilder;
        int i2 = mr2Var.i;
        if (mr2Var.h != null) {
            remoteViews.setViewVisibility(R.id.icon, 0);
            remoteViews.setImageViewBitmap(R.id.icon, createColoredBitmap(this.mBuilder.h, 0));
            if (z && this.mBuilder.x.icon != 0) {
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_right_icon_size);
                int dimensionPixelSize2 = dimensionPixelSize - (resources.getDimensionPixelSize(R.dimen.notification_small_icon_background_padding) * 2);
                mr2 mr2Var2 = this.mBuilder;
                remoteViews.setImageViewBitmap(R.id.right_icon, b(mr2Var2.x.icon, dimensionPixelSize, dimensionPixelSize2, mr2Var2.s));
                remoteViews.setViewVisibility(R.id.right_icon, 0);
            }
        } else if (z && mr2Var.x.icon != 0) {
            remoteViews.setViewVisibility(R.id.icon, 0);
            int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.notification_large_icon_width) - resources.getDimensionPixelSize(R.dimen.notification_big_circle_margin);
            int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.notification_small_icon_size_as_large);
            mr2 mr2Var3 = this.mBuilder;
            remoteViews.setImageViewBitmap(R.id.icon, b(mr2Var3.x.icon, dimensionPixelSize3, dimensionPixelSize4, mr2Var3.s));
        }
        CharSequence charSequence = this.mBuilder.e;
        if (charSequence != null) {
            remoteViews.setTextViewText(R.id.title, charSequence);
        }
        CharSequence charSequence2 = this.mBuilder.f;
        boolean z4 = true;
        if (charSequence2 != null) {
            remoteViews.setTextViewText(R.id.text, charSequence2);
            z3 = true;
        } else {
            z3 = false;
        }
        this.mBuilder.getClass();
        this.mBuilder.getClass();
        remoteViews.setViewVisibility(R.id.info, 8);
        CharSequence charSequence3 = this.mBuilder.m;
        if (charSequence3 != null) {
            remoteViews.setTextViewText(R.id.text, charSequence3);
            CharSequence charSequence4 = this.mBuilder.f;
            if (charSequence4 != null) {
                remoteViews.setTextViewText(R.id.text2, charSequence4);
                remoteViews.setViewVisibility(R.id.text2, 0);
                if (z2) {
                    remoteViews.setTextViewTextSize(R.id.text, 0, resources.getDimensionPixelSize(R.dimen.notification_subtext_size));
                }
                remoteViews.setViewPadding(R.id.line1, 0, 0, 0, 0);
            } else {
                remoteViews.setViewVisibility(R.id.text2, 8);
            }
        }
        mr2 mr2Var4 = this.mBuilder;
        if ((mr2Var4.j ? mr2Var4.x.when : 0L) == 0) {
            z4 = false;
        } else if (mr2Var4.k) {
            remoteViews.setViewVisibility(R.id.chronometer, 0);
            mr2 mr2Var5 = this.mBuilder;
            remoteViews.setLong(R.id.chronometer, "setBase", (SystemClock.elapsedRealtime() - System.currentTimeMillis()) + (mr2Var5.j ? mr2Var5.x.when : 0L));
            remoteViews.setBoolean(R.id.chronometer, "setStarted", true);
            this.mBuilder.getClass();
        } else {
            remoteViews.setViewVisibility(R.id.time, 0);
            mr2 mr2Var6 = this.mBuilder;
            remoteViews.setLong(R.id.time, "setTime", mr2Var6.j ? mr2Var6.x.when : 0L);
        }
        remoteViews.setViewVisibility(R.id.right_side, z4 ? 0 : 8);
        remoteViews.setViewVisibility(R.id.line3, z3 ? 0 : 8);
        return remoteViews;
    }

    public final Bitmap b(int i, int i2, int i3, int i4) {
        if (i4 == 0) {
            i4 = 0;
        }
        Context context = this.mBuilder.a;
        PorterDuff.Mode mode = IconCompat.k;
        context.getClass();
        Bitmap bitmapA = a(IconCompat.d(context.getResources(), context.getPackageName(), R.drawable.notification_icon_background), i4, i2);
        Canvas canvas = new Canvas(bitmapA);
        Drawable drawableMutate = this.mBuilder.a.getResources().getDrawable(i).mutate();
        drawableMutate.setFilterBitmap(true);
        int i5 = (i2 - i3) / 2;
        int i6 = i3 + i5;
        drawableMutate.setBounds(i5, i5, i6, i6);
        drawableMutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
        drawableMutate.draw(canvas);
        return bitmapA;
    }

    public Notification build() {
        mr2 mr2Var = this.mBuilder;
        if (mr2Var != null) {
            return mr2Var.a();
        }
        return null;
    }

    public void buildIntoRemoteViews(RemoteViews remoteViews, RemoteViews remoteViews2) {
        remoteViews.setViewVisibility(R.id.title, 8);
        remoteViews.setViewVisibility(R.id.text2, 8);
        remoteViews.setViewVisibility(R.id.text, 8);
        remoteViews.removeAllViews(R.id.notification_main_column);
        remoteViews.addView(R.id.notification_main_column, remoteViews2.clone());
        remoteViews.setViewVisibility(R.id.notification_main_column, 0);
        Resources resources = this.mBuilder.a.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_top_pad);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.notification_top_pad_large_text);
        float f = resources.getConfiguration().fontScale;
        if (f < 1.0f) {
            f = 1.0f;
        } else if (f > 1.3f) {
            f = 1.3f;
        }
        float f2 = (f - 1.0f) / 0.29999995f;
        remoteViews.setViewPadding(R.id.notification_main_column_container, 0, Math.round((f2 * dimensionPixelSize2) + ((1.0f - f2) * dimensionPixelSize)), 0, 0);
    }

    public void clearCompatExtraKeys(Bundle bundle) {
        bundle.remove("android.summaryText");
        bundle.remove("android.title.big");
        bundle.remove("androidx.core.app.extra.COMPAT_TEMPLATE");
    }

    public Bitmap createColoredBitmap(IconCompat iconCompat, int i) {
        return a(iconCompat, i, 0);
    }

    public boolean displayCustomViewInline() {
        return false;
    }

    public String getClassName() {
        return null;
    }

    public RemoteViews makeBigContentView(er2 er2Var) {
        return null;
    }

    public RemoteViews makeContentView(er2 er2Var) {
        return null;
    }

    public RemoteViews makeHeadsUpContentView(er2 er2Var) {
        return null;
    }

    public void restoreFromCompatExtras(Bundle bundle) {
        if (bundle.containsKey("android.summaryText")) {
            this.mSummaryText = bundle.getCharSequence("android.summaryText");
            this.mSummaryTextSet = true;
        }
        this.mBigContentTitle = bundle.getCharSequence("android.title.big");
    }

    public void setBuilder(mr2 mr2Var) {
        if (this.mBuilder != mr2Var) {
            this.mBuilder = mr2Var;
            if (mr2Var != null) {
                mr2Var.e(this);
            }
        }
    }

    public Bitmap createColoredBitmap(int i, int i2) {
        Context context = this.mBuilder.a;
        PorterDuff.Mode mode = IconCompat.k;
        context.getClass();
        return a(IconCompat.d(context.getResources(), context.getPackageName(), i), i2, 0);
    }
}
