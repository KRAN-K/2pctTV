package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvProfileEditActivity;
import org.clipbox.player.tv.TvProfilesActivity;
import org.clipbox.player.ui.ProfileEditActivity;
import org.clipbox.player.ui.ProfilesActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tb3 {
    public static final List a;
    public static final ArrayList b;
    public static final Object c;
    public static volatile boolean d;
    public static final nj0 e;

    static {
        List listV = jc0.v("a01", "a02", "a03", "a04", "a05", "a06", "a07", "a08", "a09", "a10", "a11", "a12", "a13", "a14", "a15", "a16");
        a = listV;
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV) {
            if (!xv1.a((String) obj, "a16")) {
                arrayList.add(obj);
            }
        }
        b = arrayList;
        c = q82.e(new qw2("a01", Integer.valueOf(R.drawable.avatar_a01)), new qw2("a02", Integer.valueOf(R.drawable.avatar_a02)), new qw2("a03", Integer.valueOf(R.drawable.avatar_a03)), new qw2("a04", Integer.valueOf(R.drawable.avatar_a04)), new qw2("a05", Integer.valueOf(R.drawable.avatar_a05)), new qw2("a06", Integer.valueOf(R.drawable.avatar_a06)), new qw2("a07", Integer.valueOf(R.drawable.avatar_a07)), new qw2("a08", Integer.valueOf(R.drawable.avatar_a08)), new qw2("a09", Integer.valueOf(R.drawable.avatar_a09)), new qw2("a10", Integer.valueOf(R.drawable.avatar_a10)), new qw2("a11", Integer.valueOf(R.drawable.avatar_a11)), new qw2("a12", Integer.valueOf(R.drawable.avatar_a12)), new qw2("a13", Integer.valueOf(R.drawable.avatar_a13)), new qw2("a14", Integer.valueOf(R.drawable.avatar_a14)), new qw2("a15", Integer.valueOf(R.drawable.avatar_a15)), new qw2("a16", Integer.valueOf(R.drawable.avatar_a16)));
        l44 l44Var = new l44();
        yr0 yr0Var = jw0.a;
        e = e86.a(y76.c(l44Var, r72.a));
    }

    public static void a(Activity activity) {
        xv1.f(activity, "act");
        l46.c(e, null, new q3(activity.getApplicationContext(), activity, (qj0) null, 16), 3);
    }

    public static Drawable b(Context context, xb3 xb3Var) {
        xv1.f(xb3Var, "p");
        Bitmap bitmapA = ob3.a(context, xb3Var);
        BitmapDrawable bitmapDrawable = bitmapA != null ? new BitmapDrawable(context.getResources(), bitmapA) : null;
        if (bitmapDrawable == null) {
            return gj0.b(context, c(xb3Var.a, xb3Var.c));
        }
        return bitmapDrawable;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public static int c(int i, String str) {
        xv1.f(str, "code");
        ?? r0 = c;
        Integer num = (Integer) r0.get(str);
        return num != null ? num.intValue() : ((Number) q82.a(r0, d(i))).intValue();
    }

    public static String d(int i) {
        List list = a;
        return (String) list.get(Math.floorMod(i, list.size()));
    }

    public static Intent e(Context context, Integer num) {
        Intent intent = new Intent(context, (Class<?>) (wa6.b(context) ? TvProfileEditActivity.class : ProfileEditActivity.class));
        if (num != null) {
            intent.putExtra("profile_id", num.intValue());
        }
        return intent;
    }

    public static String f(Context context, Throwable th) {
        int iK;
        String str;
        Object objA;
        cr crVar = cr.a;
        String strP = cr.p(th);
        if (strP != null) {
            int iHashCode = strP.hashCode();
            if (iHashCode != -182676854) {
                if (iHashCode != 996402675) {
                    if (iHashCode == 1563985619 && strP.equals("NAME_REQUIRED")) {
                        String string = context.getString(R.string.profile_error_name_required);
                        xv1.e(string, "getString(...)");
                        return string;
                    }
                } else if (strP.equals("NAME_TAKEN")) {
                    String string2 = context.getString(R.string.profile_error_name_taken);
                    xv1.e(string2, "getString(...)");
                    return string2;
                }
            } else if (strP.equals("TOO_MANY")) {
                Integer num = null;
                pn pnVar = th instanceof pn ? (pn) th : null;
                if (pnVar != null && (str = pnVar.T) != null) {
                    try {
                        objA = Integer.valueOf(new tw1(str).r(0, "max"));
                    } catch (Throwable th2) {
                        objA = o56.a(th2);
                    }
                    if (objA instanceof dm3) {
                        objA = null;
                    }
                    Integer num2 = (Integer) objA;
                    if (num2 != null && num2.intValue() > 0) {
                        num = num2;
                    }
                }
                if (num != null) {
                    iK = num.intValue();
                } else {
                    ic3 ic3Var = ic3.a;
                    iK = ic3.k(context);
                }
                String string3 = context.getString(R.string.profile_error_too_many, Integer.valueOf(iK));
                xv1.e(string3, "getString(...)");
                return string3;
            }
        }
        String string4 = context.getString(R.string.profile_error_generic);
        xv1.e(string4, "getString(...)");
        return string4;
    }

    public static String g(List list) {
        Object obj;
        ArrayList arrayList = new ArrayList(kc0.B(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xb3 xb3Var = (xb3) it.next();
            arrayList.add(c24.J(xb3Var.c) ? d(xb3Var.a) : xb3Var.c);
        }
        Set setB0 = ic0.B0(arrayList);
        ArrayList arrayList2 = b;
        int size = arrayList2.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i);
            i++;
        } while (setB0.contains((String) obj));
        String str = (String) obj;
        return str == null ? (String) ic0.U(arrayList2) : str;
    }

    public static void h(Activity activity) {
        if (d) {
            d = false;
            ic3 ic3Var = ic3.a;
            xb3 xb3VarA = ic3.a(activity);
            if (xb3VarA == null) {
                return;
            }
            Window window = activity.getWindow();
            View decorView = window != null ? window.getDecorView() : null;
            ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
            if (viewGroup == null) {
                return;
            }
            float f = activity.getResources().getDisplayMetrics().density;
            boolean zB = wa6.b(activity);
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.setBackgroundResource(R.drawable.profile_greet_bg);
            int i = (int) ((zB ? 22 : 16) * f);
            int i2 = (int) ((zB ? 14 : 10) * f);
            linearLayout.setPadding(i, i2, ((int) (6 * f)) + i, i2);
            linearLayout.setElevation(12 * f);
            linearLayout.setAlpha(0.0f);
            int i3 = (int) ((zB ? 52 : 40) * f);
            ImageView imageView = new ImageView(activity);
            imageView.setImageDrawable(b(activity, xb3VarA));
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setClipToOutline(true);
            imageView.setOutlineProvider(new u3(1));
            linearLayout.addView(imageView, new LinearLayout.LayoutParams(i3, i3));
            TextView textView = new TextView(activity);
            textView.setText(activity.getString(R.string.profile_now_watching_fmt, xb3VarA.b));
            textView.setTextSize(zB ? 20.0f : 15.0f);
            textView.setTextColor(-1);
            textView.setTypeface(textView.getTypeface(), 1);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginStart((int) (14 * f));
            linearLayout.addView(textView, layoutParams);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 49);
            layoutParams2.topMargin = (int) ((zB ? 40 : 96) * f);
            viewGroup.addView(linearLayout, layoutParams2);
            linearLayout.setTranslationY((-12) * f);
            linearLayout.animate().alpha(1.0f).translationY(0.0f).setDuration(260L).withEndAction(new rb3(linearLayout, viewGroup)).start();
        }
    }

    public static Intent i(Context context, boolean z, boolean z2) {
        xv1.f(context, "ctx");
        Intent intentPutExtra = new Intent(context, (Class<?>) (wa6.b(context) ? TvProfilesActivity.class : ProfilesActivity.class)).putExtra("profiles_at_start", z).putExtra("profiles_manage", z2);
        xv1.e(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    public static void j(ImageView imageView, xb3 xb3Var) {
        xv1.f(xb3Var, "p");
        Context context = imageView.getContext();
        xv1.e(context, "getContext(...)");
        imageView.setImageDrawable(b(context, xb3Var));
    }

    public static void k(ImageView imageView, xb3 xb3Var) {
        xv1.f(xb3Var, "p");
        j(imageView, xb3Var);
        imageView.setClipToOutline(true);
        imageView.setOutlineProvider(new u3(2));
    }

    public static xb3 l(Context context) {
        if (!j93.a.z(context)) {
            return null;
        }
        ic3 ic3Var = ic3.a;
        xb3 xb3VarA = ic3.a(context);
        if (xb3VarA == null) {
            return null;
        }
        if (ic3.e(context).size() > 1 || !c24.J(xb3VarA.c)) {
            return xb3VarA;
        }
        return null;
    }
}
