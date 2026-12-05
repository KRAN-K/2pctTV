package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jz5 {
    public static final a72 j = new a72("ApplicationAnalytics", null);
    public final gs5 a;
    public final sc5 b;
    public final i26 c;
    public final SharedPreferences f;
    public w06 g;
    public y50 h;
    public boolean i;
    public final ui3 e = new ui3(Looper.getMainLooper(), 4);
    public final ii4 d = new ii4(this, 15);

    public jz5(SharedPreferences sharedPreferences, gs5 gs5Var, sc5 sc5Var, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = gs5Var;
        this.b = sc5Var;
        this.c = new i26(str, bundle);
    }

    public static void a(jz5 jz5Var, int i) {
        j.a("log session ended with error = %d", Integer.valueOf(i));
        jz5Var.c();
        jz5Var.a.a(jz5Var.c.a(jz5Var.g, i), 228);
        jz5Var.e.removeCallbacks(jz5Var.d);
        if (jz5Var.i) {
            return;
        }
        jz5Var.g = null;
    }

    public static void b(jz5 jz5Var) {
        w06 w06Var = jz5Var.g;
        SharedPreferences sharedPreferences = jz5Var.f;
        w06Var.getClass();
        if (sharedPreferences == null) {
            return;
        }
        w06.k.a("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("application_id", w06Var.b);
        editorEdit.putString("receiver_metrics_id", w06Var.c);
        editorEdit.putLong("analytics_session_id", w06Var.d);
        editorEdit.putInt("event_sequence_number", w06Var.e);
        editorEdit.putString("receiver_session_id", w06Var.f);
        editorEdit.putInt("device_capabilities", w06Var.g);
        editorEdit.putString("device_model_name", w06Var.h);
        editorEdit.putInt("analytics_session_start_type", w06Var.j);
        editorEdit.putBoolean("is_output_switcher_enabled", w06Var.i);
        editorEdit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        w06 w06Var;
        if (!f()) {
            j.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]);
            d();
            return;
        }
        y50 y50Var = this.h;
        if (y50Var != null) {
            k26.c();
            castDevice = y50Var.k;
        } else {
            castDevice = null;
        }
        if (castDevice != null) {
            String str = castDevice.c0;
            if (!TextUtils.equals(this.g.c, str) && (w06Var = this.g) != null) {
                w06Var.c = str;
                w06Var.g = castDevice.Z;
                w06Var.h = castDevice.V;
            }
        }
        k26.h(this.g);
    }

    public final void d() {
        CastDevice castDevice;
        w06 w06Var;
        j.a("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        w06 w06Var2 = new w06(this.b);
        w06.l++;
        this.g = w06Var2;
        y50 y50Var = this.h;
        w06Var2.i = y50Var != null && y50Var.g.k;
        a72 a72Var = l50.l;
        k26.c();
        l50 l50Var = l50.n;
        k26.h(l50Var);
        k26.c();
        w06Var2.b = l50Var.e.R;
        y50 y50Var2 = this.h;
        if (y50Var2 == null) {
            castDevice = null;
        } else {
            k26.c();
            castDevice = y50Var2.k;
        }
        if (castDevice != null && (w06Var = this.g) != null) {
            w06Var.c = castDevice.c0;
            w06Var.g = castDevice.Z;
            w06Var.h = castDevice.V;
        }
        w06 w06Var3 = this.g;
        k26.h(w06Var3);
        y50 y50Var3 = this.h;
        w06Var3.j = y50Var3 != null ? y50Var3.c() : 0;
        k26.h(this.g);
    }

    public final void e() {
        ui3 ui3Var = this.e;
        k26.h(ui3Var);
        ii4 ii4Var = this.d;
        k26.h(ii4Var);
        ui3Var.postDelayed(ii4Var, 300000L);
    }

    public final boolean f() {
        String str;
        a72 a72Var = j;
        if (this.g == null) {
            a72Var.a("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        a72 a72Var2 = l50.l;
        k26.c();
        l50 l50Var = l50.n;
        k26.h(l50Var);
        k26.c();
        String str2 = l50Var.e.R;
        if (str2 == null || (str = this.g.b) == null || !TextUtils.equals(str, str2)) {
            a72Var.a("The analytics session doesn't match the application ID %s", str2);
            return false;
        }
        k26.h(this.g);
        return true;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        k26.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.a("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
