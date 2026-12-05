package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rr2 extends cs2 {
    public int a;
    public dy2 b;
    public PendingIntent c;
    public PendingIntent d;
    public PendingIntent e;
    public boolean f;
    public Integer g;
    public Integer h;
    public IconCompat i;
    public CharSequence j;

    @Override // defpackage.cs2
    public final void addCompatExtras(Bundle bundle) {
        super.addCompatExtras(bundle);
        bundle.putInt("android.callType", this.a);
        bundle.putBoolean("android.callIsVideo", this.f);
        dy2 dy2Var = this.b;
        if (dy2Var != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                dy2Var.getClass();
                bundle.putParcelable("android.callPerson", pr2.b(cy2.b(dy2Var)));
            } else {
                bundle.putParcelable("android.callPersonCompat", dy2Var.b());
            }
        }
        IconCompat iconCompat = this.i;
        if (iconCompat != null) {
            Context context = this.mBuilder.a;
            iconCompat.getClass();
            bundle.putParcelable("android.verificationIcon", or2.a(dr1.f(iconCompat, context)));
        }
        bundle.putCharSequence("android.verificationText", this.j);
        bundle.putParcelable("android.answerIntent", this.c);
        bundle.putParcelable("android.declineIntent", this.d);
        bundle.putParcelable("android.hangUpIntent", this.e);
        Integer num = this.g;
        if (num != null) {
            bundle.putInt("android.answerColor", num.intValue());
        }
        Integer num2 = this.h;
        if (num2 != null) {
            bundle.putInt("android.declineColor", num2.intValue());
        }
    }

    @Override // defpackage.cs2
    public final void apply(er2 er2Var) {
        int i = Build.VERSION.SDK_INT;
        String string = null;
        callStyleA = null;
        Notification.CallStyle callStyleA = null;
        if (i < 31) {
            Notification.Builder builder = (Notification.Builder) ((r74) er2Var).T;
            dy2 dy2Var = this.b;
            builder.setContentTitle(dy2Var != null ? dy2Var.a : null);
            Bundle bundle = this.mBuilder.r;
            CharSequence charSequence = (bundle == null || !bundle.containsKey("android.text")) ? null : this.mBuilder.r.getCharSequence("android.text");
            if (charSequence == null) {
                int i2 = this.a;
                if (i2 == 1) {
                    string = this.mBuilder.a.getResources().getString(R.string.call_notification_incoming_text);
                } else if (i2 == 2) {
                    string = this.mBuilder.a.getResources().getString(R.string.call_notification_ongoing_text);
                } else if (i2 == 3) {
                    string = this.mBuilder.a.getResources().getString(R.string.call_notification_screening_text);
                }
                charSequence = string;
            }
            builder.setContentText(charSequence);
            dy2 dy2Var2 = this.b;
            if (dy2Var2 != null) {
                IconCompat iconCompat = dy2Var2.b;
                if (iconCompat != null) {
                    or2.c(builder, dr1.f(iconCompat, this.mBuilder.a));
                }
                if (i >= 28) {
                    dy2 dy2Var3 = this.b;
                    dy2Var3.getClass();
                    pr2.a(builder, cy2.b(dy2Var3));
                } else {
                    nr2.a(builder, this.b.c);
                }
            }
            nr2.b(builder, "call");
            return;
        }
        int i3 = this.a;
        if (i3 == 1) {
            dy2 dy2Var4 = this.b;
            dy2Var4.getClass();
            callStyleA = qr2.a(cy2.b(dy2Var4), this.d, this.c);
        } else if (i3 == 2) {
            dy2 dy2Var5 = this.b;
            dy2Var5.getClass();
            callStyleA = qr2.b(cy2.b(dy2Var5), this.e);
        } else if (i3 == 3) {
            dy2 dy2Var6 = this.b;
            dy2Var6.getClass();
            callStyleA = qr2.c(cy2.b(dy2Var6), this.e, this.c);
        } else if (Log.isLoggable("NotifCompat", 3)) {
            String.valueOf(this.a);
        }
        if (callStyleA != null) {
            callStyleA.setBuilder((Notification.Builder) ((r74) er2Var).T);
            Integer num = this.g;
            if (num != null) {
                qr2.d(callStyleA, num.intValue());
            }
            Integer num2 = this.h;
            if (num2 != null) {
                qr2.f(callStyleA, num2.intValue());
            }
            qr2.i(callStyleA, this.j);
            IconCompat iconCompat2 = this.i;
            if (iconCompat2 != null) {
                qr2.h(callStyleA, dr1.f(iconCompat2, this.mBuilder.a));
            }
            qr2.g(callStyleA, this.f);
        }
    }

    public final fr2 c(int i, int i2, Integer num, int i3, PendingIntent pendingIntent) {
        if (num == null) {
            num = Integer.valueOf(hj0.a(this.mBuilder.a, i3));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.mBuilder.a.getResources().getString(i2));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
        Context context = this.mBuilder.a;
        PorterDuff.Mode mode = IconCompat.k;
        context.getClass();
        fr2 fr2VarA = new e00(IconCompat.d(context.getResources(), context.getPackageName(), i), spannableStringBuilder, pendingIntent, new Bundle()).a();
        fr2VarA.a.putBoolean("key_action_priority", true);
        return fr2VarA;
    }

    @Override // defpackage.cs2
    public final boolean displayCustomViewInline() {
        return true;
    }

    @Override // defpackage.cs2
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }

    @Override // defpackage.cs2
    public final void restoreFromCompatExtras(Bundle bundle) {
        super.restoreFromCompatExtras(bundle);
        this.a = bundle.getInt("android.callType");
        this.f = bundle.getBoolean("android.callIsVideo");
        if (Build.VERSION.SDK_INT >= 28 && bundle.containsKey("android.callPerson")) {
            this.b = cy2.a(q2.c(bundle.getParcelable("android.callPerson")));
        } else if (bundle.containsKey("android.callPersonCompat")) {
            this.b = dy2.a(bundle.getBundle("android.callPersonCompat"));
        }
        if (bundle.containsKey("android.verificationIcon")) {
            this.i = IconCompat.b((Icon) bundle.getParcelable("android.verificationIcon"));
        } else if (bundle.containsKey("android.verificationIconCompat")) {
            this.i = IconCompat.a(bundle.getBundle("android.verificationIconCompat"));
        }
        this.j = bundle.getCharSequence("android.verificationText");
        this.c = (PendingIntent) bundle.getParcelable("android.answerIntent");
        this.d = (PendingIntent) bundle.getParcelable("android.declineIntent");
        this.e = (PendingIntent) bundle.getParcelable("android.hangUpIntent");
        this.g = bundle.containsKey("android.answerColor") ? Integer.valueOf(bundle.getInt("android.answerColor")) : null;
        this.h = bundle.containsKey("android.declineColor") ? Integer.valueOf(bundle.getInt("android.declineColor")) : null;
    }
}
