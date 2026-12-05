package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zg5 extends mb5 {
    public static final a72 l = new a72("MediaRouterProxy", null);
    public final vf2 g;
    public final w50 h;
    public final HashMap i;
    public final th5 j;
    public final boolean k;

    public zg5(Context context, vf2 vf2Var, w50 w50Var, n95 n95Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", 1);
        this.i = new HashMap();
        this.g = vf2Var;
        this.h = w50Var;
        int i = Build.VERSION.SDK_INT;
        a72 a72Var = l;
        if (i <= 32) {
            a72Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]);
            return;
        }
        a72Var.a("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.j = new th5(w50Var);
        Intent intent = new Intent(context, (Class<?>) sj2.class);
        intent.setPackage(context.getPackageName());
        boolean zIsEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.k = !zIsEmpty;
        if (!zIsEmpty) {
            u56.a(t26.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        n95Var.d(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).b(new t65(19, this, w50Var, false));
    }

    public final void B0(ah2 ah2Var) {
        this.g.getClass();
        vf2.b();
        qf2 qf2VarC = vf2.c();
        qf2VarC.E = ah2Var;
        l65 l65Var = ah2Var != null ? new l65(qf2VarC, ah2Var) : null;
        l65 l65Var2 = qf2VarC.D;
        if (l65Var2 != null) {
            l65Var2.f();
        }
        qf2VarC.D = l65Var;
        if (l65Var != null) {
            qf2VarC.m();
        }
    }

    public final void C0(jf2 jf2Var, int i) {
        Set set = (Set) this.i.get(jf2Var);
        if (set == null) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            this.g.a(jf2Var, (kf2) it.next(), i);
        }
    }

    public final void D0(jf2 jf2Var) {
        Set set = (Set) this.i.get(jf2Var);
        if (set == null) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            this.g.i((kf2) it.next());
        }
    }
}
