package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gc3 extends v54 implements df1 {
    public int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ sk0 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc3(boolean z, sk0 sk0Var, Context context, int i, int i2, int i3, qj0 qj0Var) {
        super(1, qj0Var);
        this.S = z;
        this.T = sk0Var;
        this.U = context;
        this.V = i;
        this.W = i2;
        this.X = i3;
    }

    @Override // defpackage.nr
    public final qj0 create(qj0 qj0Var) {
        return new gc3(this.S, this.T, this.U, this.V, this.W, this.X, qj0Var);
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        return ((gc3) create((qj0) obj)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x00da A[LOOP:1: B:27:0x00d3->B:29:0x00da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x0119  */
    /* JADX WARN: Code duplicated, block: B:48:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0113 A[SYNTHETIC] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        LinkedHashMap linkedHashMap;
        Context context;
        tw1 tw1Var;
        LinkedHashMap linkedHashMap2;
        String key;
        Object objJ;
        tk0 tk0Var = tk0.R;
        int i = this.R;
        try {
            try {
                if (i == 0) {
                    o56.d(obj);
                    if (this.S) {
                        Context context2 = this.U;
                        x64 x64Var = x64.a;
                        this.R = 1;
                        objJ = x64Var.j(context2, this);
                        if (objJ == tk0Var) {
                            return tk0Var;
                        }
                    }
                    j93 j93Var = j93.a;
                    Map<String, ?> all = j93.v(this.U).getAll();
                    xv1.e(all, "getAll(...)");
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        if (xv1.a(entry.getKey(), TMDb3.Params.Key.LANGUAGE)) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    j93 j93Var2 = j93.a;
                    SharedPreferences sharedPreferencesV = j93.v(this.U);
                    SharedPreferences.Editor editorEdit = sharedPreferencesV.edit();
                    tw1 tw1Var2 = new tw1();
                    tw1Var2.y(Integer.valueOf(this.V), "from");
                    tw1Var2.y(Integer.valueOf(this.W), "to");
                    tw1Var2.y(Integer.valueOf(this.X), "limit");
                    tw1Var2.y("archive", "phase");
                    editorEdit.putString("profile_switch_journal", tw1Var2.toString()).commit();
                    List list = ub3.a;
                    context = this.U;
                    int i2 = this.V;
                    tw1Var = new tw1();
                    for (String str : ub3.a) {
                        String strZ = t00.z("f:", str);
                        Map<String, ?> all2 = context.getSharedPreferences(str, 0).getAll();
                        xv1.e(all2, "getAll(...)");
                        tw1Var.y(ub3.b(all2), strZ);
                    }
                    Map<String, ?> all3 = context.getSharedPreferences("clipbox_prefs", 0).getAll();
                    xv1.e(all3, "getAll(...)");
                    linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry<String, ?> entry2 : all3.entrySet()) {
                        key = entry2.getKey();
                        List list2 = ub3.a;
                        xv1.c(key);
                        if (ub3.c(key)) {
                            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    tw1Var.y(ub3.b(linkedHashMap2), "p");
                    context.getSharedPreferences("clipbox_profile_" + i2, 0).edit().clear().putString("v", tw1Var.toString()).putLong("at", System.currentTimeMillis()).commit();
                    SharedPreferences.Editor editorEdit2 = sharedPreferencesV.edit();
                    tw1 tw1Var3 = new tw1();
                    tw1Var3.y(Integer.valueOf(this.V), "from");
                    tw1Var3.y(Integer.valueOf(this.W), "to");
                    tw1Var3.y(Integer.valueOf(this.X), "limit");
                    tw1Var3.y("restore", "phase");
                    editorEdit2.putString("profile_switch_journal", tw1Var3.toString()).commit();
                    ub3.e(this.U, this.W, linkedHashMap);
                    ic3 ic3Var = ic3.a;
                    SharedPreferences.Editor editorPutInt = sharedPreferencesV.edit().putInt("profile_active_id", this.W);
                    xv1.e(editorPutInt, "putInt(...)");
                    editorPutInt.putInt("profile_active_limit", this.X).remove("profile_active_kids").remove("profile_switch_journal").commit();
                    cr crVar = cr.a;
                    cr.m = this.W;
                    x64 x64Var2 = x64.a;
                    x64.n.clear();
                    x64.l = null;
                    x64.p = null;
                    x64.q = false;
                    x64.d.clear();
                    ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
                    x64.y(r66.c());
                    x64.g = false;
                    return pu4.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
                objJ = obj;
                ClipBoxApplication clipBoxApplication2 = ClipBoxApplication.Z;
                x64.y(r66.c());
            } catch (Throwable th) {
                o56.a(th);
            }
            ((Boolean) objJ).getClass();
        } catch (Throwable th2) {
            o56.a(th2);
        }
        j93 j93Var3 = j93.a;
        Map<String, ?> all4 = j93.v(this.U).getAll();
        xv1.e(all4, "getAll(...)");
        linkedHashMap = new LinkedHashMap();
        while (r0.hasNext()) {
            if (xv1.a(entry.getKey(), TMDb3.Params.Key.LANGUAGE)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        j93 j93Var4 = j93.a;
        SharedPreferences sharedPreferencesV2 = j93.v(this.U);
        SharedPreferences.Editor editorEdit3 = sharedPreferencesV2.edit();
        tw1 tw1Var4 = new tw1();
        tw1Var4.y(Integer.valueOf(this.V), "from");
        tw1Var4.y(Integer.valueOf(this.W), "to");
        tw1Var4.y(Integer.valueOf(this.X), "limit");
        tw1Var4.y("archive", "phase");
        editorEdit3.putString("profile_switch_journal", tw1Var4.toString()).commit();
        List list3 = ub3.a;
        context = this.U;
        int i3 = this.V;
        tw1Var = new tw1();
        while (r12.hasNext()) {
            String strZ2 = t00.z("f:", str);
            Map<String, ?> all5 = context.getSharedPreferences(str, 0).getAll();
            xv1.e(all5, "getAll(...)");
            tw1Var.y(ub3.b(all5), strZ2);
        }
        Map<String, ?> all6 = context.getSharedPreferences("clipbox_prefs", 0).getAll();
        xv1.e(all6, "getAll(...)");
        linkedHashMap2 = new LinkedHashMap();
        while (r12.hasNext()) {
            key = entry2.getKey();
            List list4 = ub3.a;
            xv1.c(key);
            if (ub3.c(key)) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        tw1Var.y(ub3.b(linkedHashMap2), "p");
        context.getSharedPreferences("clipbox_profile_" + i3, 0).edit().clear().putString("v", tw1Var.toString()).putLong("at", System.currentTimeMillis()).commit();
        SharedPreferences.Editor editorEdit4 = sharedPreferencesV2.edit();
        tw1 tw1Var5 = new tw1();
        tw1Var5.y(Integer.valueOf(this.V), "from");
        tw1Var5.y(Integer.valueOf(this.W), "to");
        tw1Var5.y(Integer.valueOf(this.X), "limit");
        tw1Var5.y("restore", "phase");
        editorEdit4.putString("profile_switch_journal", tw1Var5.toString()).commit();
        ub3.e(this.U, this.W, linkedHashMap);
        ic3 ic3Var2 = ic3.a;
        SharedPreferences.Editor editorPutInt2 = sharedPreferencesV2.edit().putInt("profile_active_id", this.W);
        xv1.e(editorPutInt2, "putInt(...)");
        editorPutInt2.putInt("profile_active_limit", this.X).remove("profile_active_kids").remove("profile_switch_journal").commit();
        cr crVar2 = cr.a;
        cr.m = this.W;
        x64 x64Var3 = x64.a;
        x64.n.clear();
        x64.l = null;
        x64.p = null;
        x64.q = false;
        x64.d.clear();
        x64.g = false;
        return pu4.a;
    }
}
