package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class d96 {
    public static String a(Context context, xn xnVar) {
        String string;
        xv1.f(context, "ctx");
        xv1.f(xnVar, "d");
        String str = xnVar.b;
        if (!c24.J(str)) {
            return str;
        }
        String str2 = xnVar.c;
        if (str2.equals("tv")) {
            string = context.getString(R.string.devices_tv);
        } else {
            string = str2.equals("phone") ? context.getString(R.string.devices_phone) : context.getString(R.string.devices_unnamed);
        }
        xv1.c(string);
        return string;
    }

    public static String b(Context context, xn xnVar) {
        xv1.f(context, "ctx");
        xv1.f(xnVar, "d");
        long j = xnVar.e * 1000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = jCurrentTimeMillis - j < 300000 ? context.getString(R.string.devices_now) : DateUtils.getRelativeTimeSpanString(j, jCurrentTimeMillis, 60000L).toString();
        xv1.c(string);
        String string2 = context.getString(R.string.devices_last_active_fmt, string);
        xv1.e(string2, "getString(...)");
        return string2;
    }

    public static void c(Activity activity, wn wnVar, df1 df1Var) {
        xv1.f(activity, "act");
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        textView.setText(activity.getString(R.string.devices_limit_body_fmt, Integer.valueOf(wnVar.a)));
        textView.setTextColor(activity.getColor(R.color.text_secondary));
        textView.setTextSize(14.0f);
        textView.setLineSpacing(0.0f, 1.3f);
        textView.setPadding(0, 0, 0, (int) (14 * activity.getResources().getDisplayMetrics().density));
        linearLayout.addView(textView);
        yh3 yh3Var = new yh3();
        ArrayList arrayList = wnVar.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xn xnVar = (xn) obj;
            k65 k65VarD = d(activity, linearLayout, xnVar, activity.getString(R.string.devices_sign_out), new m3(yh3Var, df1Var, xnVar));
            LinearLayout linearLayout2 = (LinearLayout) k65VarD.S;
            linearLayout2.setClickable(true);
            linearLayout2.setFocusable(c96.c(activity));
            linearLayout2.setForeground(activity.getDrawable(R.drawable.ripple_rounded_10));
            linearLayout2.setOnClickListener(new f3(yh3Var, df1Var, xnVar));
            ((TextView) k65VarD.T).setFocusable(false);
        }
        String string = activity.getString(R.string.devices_limit_title);
        xv1.e(string, "getString(...)");
        String string2 = activity.getString(android.R.string.cancel);
        xv1.e(string2, "getString(...)");
        Dialog dialogU = df6.u(activity, string, null, linearLayout, string2, null, false, null, null, null, null, false, 4068);
        yh3Var.R = dialogU;
        dialogU.show();
        xn4.h(linearLayout, 0.0f, 6);
    }

    public static k65 d(Context context, LinearLayout linearLayout, xn xnVar, String str, bf1 bf1Var) {
        xv1.f(context, "ctx");
        xv1.f(xnVar, "d");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.item_device, (ViewGroup) linearLayout, false);
        int i = R.id.deviceAction;
        TextView textView = (TextView) bc6.a(R.id.deviceAction, viewInflate);
        if (textView != null) {
            i = R.id.deviceIcon;
            ImageView imageView = (ImageView) bc6.a(R.id.deviceIcon, viewInflate);
            if (imageView != null) {
                i = R.id.deviceMeta;
                TextView textView2 = (TextView) bc6.a(R.id.deviceMeta, viewInflate);
                if (textView2 != null) {
                    i = R.id.deviceName;
                    TextView textView3 = (TextView) bc6.a(R.id.deviceName, viewInflate);
                    if (textView3 != null) {
                        i = R.id.thisDevice;
                        TextView textView4 = (TextView) bc6.a(R.id.thisDevice, viewInflate);
                        if (textView4 != null) {
                            LinearLayout linearLayout2 = (LinearLayout) viewInflate;
                            k65 k65Var = new k65(linearLayout2, textView, imageView, textView2, textView3, textView4);
                            imageView.setImageResource(xnVar.c.equals("tv") ? R.drawable.ic_device_tv : R.drawable.ic_device_phone);
                            textView3.setText(a(context, xnVar));
                            textView4.setVisibility(xnVar.f ? 0 : 8);
                            textView2.setText(b(context, xnVar));
                            if (str == null) {
                                textView.setVisibility(8);
                            } else {
                                textView.setText(str);
                                textView.setOnClickListener(new yv(bf1Var, 1));
                            }
                            linearLayout.addView(linearLayout2);
                            return k65Var;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    public static final Object e(ub4 ub4Var, rf1 rf1Var) throws Throwable {
        Object ie0Var;
        Object objS;
        qw4.d(ub4Var, new pw0(x86.b(ub4Var.U.getContext()).E(ub4Var.V, ub4Var, ub4Var.T), 0), 3);
        try {
            if (rf1Var instanceof nr) {
                ft4.b(2, rf1Var);
                ie0Var = rf1Var.invoke(ub4Var, ub4Var);
            } else {
                ie0Var = bv2.e(rf1Var, ub4Var, ub4Var);
            }
        } catch (Throwable th) {
            ie0Var = new ie0(false, th);
        }
        tk0 tk0Var = tk0.R;
        if (ie0Var == tk0Var || (objS = ub4Var.S(ie0Var)) == ki5.b) {
            return tk0Var;
        }
        if (objS instanceof ie0) {
            Throwable th2 = ((ie0) objS).a;
            if (!(th2 instanceof tb4) || ((tb4) th2).R != ub4Var) {
                throw th2;
            }
            if (ie0Var instanceof ie0) {
                throw ((ie0) ie0Var).a;
            }
        } else {
            ie0Var = ki5.c(objS);
        }
        return ie0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(long j, rf1 rf1Var, qj0 qj0Var) {
        vb4 vb4Var;
        yh3 yh3Var;
        if (qj0Var instanceof vb4) {
            vb4Var = (vb4) qj0Var;
            int i = vb4Var.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                vb4Var.T = i - Integer.MIN_VALUE;
            } else {
                vb4Var = new vb4(qj0Var);
            }
        } else {
            vb4Var = new vb4(qj0Var);
        }
        Object obj = vb4Var.S;
        tk0 tk0Var = tk0.R;
        int i2 = vb4Var.T;
        if (i2 == 0) {
            o56.d(obj);
            if (j <= 0) {
                return null;
            }
            yh3 yh3Var2 = new yh3();
            try {
                vb4Var.R = yh3Var2;
                vb4Var.T = 1;
                ub4 ub4Var = new ub4(j, vb4Var);
                yh3Var2.R = ub4Var;
                Object objE = e(ub4Var, rf1Var);
                return objE == tk0Var ? tk0Var : objE;
            } catch (tb4 e) {
                e = e;
                yh3Var = yh3Var2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            yh3Var = vb4Var.R;
            try {
                o56.d(obj);
                return obj;
            } catch (tb4 e2) {
                e = e2;
            }
        }
        if (e.R == yh3Var.R) {
            return null;
        }
        throw e;
    }
}
