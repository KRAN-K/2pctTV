package defpackage;

import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.e;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class j11 {
    public int a;
    public final Object b;
    public final Object c;

    public j11(Object obj, String str, int i) {
        this.a = i;
        this.b = str;
        this.c = obj;
        ((ArrayList) pr5.d.a.S).add(this);
    }

    public static j11 a(e eVar, int i) {
        if (i == 0) {
            return new pv2(eVar, 0);
        }
        if (i == 1) {
            return new pv2(eVar, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static void s(int i, String str) {
        new sr5(1, str, Integer.valueOf(i), 1);
    }

    public static sr5 t(long j, String str) {
        return new sr5(1, str, Long.valueOf(j), 2);
    }

    public static sr5 u(int i, String str, Boolean bool) {
        return new sr5(i, str, bool, 0);
    }

    public static sr5 v(String str, String str2) {
        return new sr5(1, str, str2, 4);
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m(View view);

    public abstract int n(View view);

    public abstract void o(int i);

    public abstract Object p(tw1 tw1Var);

    public abstract Object q(Bundle bundle);

    public abstract Object r(SharedPreferences sharedPreferences);

    public j11(e eVar) {
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = eVar;
    }

    public j11(m11 m11Var) {
        this.a = 0;
        this.c = new oq0();
        this.b = m11Var;
    }
}
