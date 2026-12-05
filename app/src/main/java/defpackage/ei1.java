package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.Collections;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ei1 {
    protected final ki1 zaa;
    private final Context zab;
    private final String zac;
    private final mc zad;
    private final fc zae;
    private final sc zaf;
    private final Looper zag;
    private final int zah;

    @NotOnlyInitialized
    private final ji1 zai;
    private final l04 zaj;

    public ei1(Context context, mc mcVar, fc fcVar, di1 di1Var) {
        k26.i(context, "Null context is not permitted.");
        k26.i(mcVar, "Api must not be null.");
        k26.i(di1Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        k26.i(applicationContext, "The provided context did not have an application context.");
        this.zab = applicationContext;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : getApiFallbackAttributionTag(context);
        this.zac = attributionTag;
        this.zad = mcVar;
        this.zae = fcVar;
        this.zag = di1Var.b;
        this.zaf = new sc(mcVar, fcVar, attributionTag);
        this.zai = new m85();
        ki1 ki1VarF = ki1.f(applicationContext);
        this.zaa = ki1VarF;
        this.zah = ki1VarF.Y.getAndIncrement();
        this.zaj = di1Var.a;
        ui3 ui3Var = ki1VarF.d0;
        ui3Var.sendMessage(ui3Var.obtainMessage(7, this));
    }

    public final pi6 a(int i, h94 h94Var) {
        i94 i94Var = new i94();
        l04 l04Var = this.zaj;
        ki1 ki1Var = this.zaa;
        ki1Var.getClass();
        ki1Var.e(i94Var, h94Var.c, this);
        u85 u85Var = new u85(new j95(i, h94Var, i94Var, l04Var), ki1Var.Z.get(), this);
        ui3 ui3Var = ki1Var.d0;
        ui3Var.sendMessage(ui3Var.obtainMessage(4, u85Var));
        return i94Var.a;
    }

    public ji1 asGoogleApiClient() {
        return this.zai;
    }

    public lb0 createClientSettingsBuilder() {
        lb0 lb0Var = new lb0();
        Set set = Collections.EMPTY_SET;
        if (lb0Var.a == null) {
            lb0Var.a = new vg(0);
        }
        lb0Var.a.addAll(set);
        lb0Var.c = this.zab.getClass().getName();
        lb0Var.b = this.zab.getPackageName();
        return lb0Var;
    }

    public g94 disconnectService() {
        ki1 ki1Var = this.zaa;
        ki1Var.getClass();
        g85 g85Var = new g85(getApiKey());
        ui3 ui3Var = ki1Var.d0;
        ui3Var.sendMessage(ui3Var.obtainMessage(14, g85Var));
        return g85Var.b.a;
    }

    public <A extends hc, T extends bs> T doBestEffortWrite(T t) {
        throw null;
    }

    public <A extends hc, T extends bs> T doRead(T t) {
        throw null;
    }

    @ResultIgnorabilityUnspecified
    @Deprecated
    public <A extends hc, T extends qi3, U extends xu4> g94 doRegisterEventListener(T t, U u) {
        k26.h(t);
        k26.h(u);
        k26.i(t.a.b, "Listener has already been released.");
        k26.i(u.a, "Listener has already been released.");
        k26.a("Listener registration and unregistration methods must be constructed with the same ListenerHolder.", ga5.a(t.a.b, u.a));
        return this.zaa.g(this, t, u, w85.T);
    }

    @ResultIgnorabilityUnspecified
    public g94 doUnregisterEventListener(y42 y42Var) {
        return doUnregisterEventListener(y42Var, 0);
    }

    public <A extends hc, T extends bs> T doWrite(T t) {
        throw null;
    }

    public String getApiFallbackAttributionTag(Context context) {
        return null;
    }

    public final sc getApiKey() {
        return this.zaf;
    }

    public fc getApiOptions() {
        return this.zae;
    }

    public Context getApplicationContext() {
        return this.zab;
    }

    public String getContextAttributionTag() {
        return this.zac;
    }

    @Deprecated
    public String getContextFeatureId() {
        return this.zac;
    }

    public Looper getLooper() {
        return this.zag;
    }

    public <L> z42 registerListener(L l, String str) {
        Looper looper = this.zag;
        k26.i(l, "Listener must not be null");
        k26.i(looper, "Looper must not be null");
        k26.i(str, "Listener type must not be null");
        z42 z42Var = new z42();
        new jw1(looper);
        z42Var.a = l;
        k26.d(str);
        z42Var.b = new y42(l, str);
        return z42Var;
    }

    public final int zaa() {
        return this.zah;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final hc zab(Looper looper, k85 k85Var) {
        lb0 lb0VarCreateClientSettingsBuilder = createClientSettingsBuilder();
        mb0 mb0Var = new mb0(lb0VarCreateClientSettingsBuilder.a, lb0VarCreateClientSettingsBuilder.b, lb0VarCreateClientSettingsBuilder.c);
        dc dcVar = this.zad.a;
        k26.h(dcVar);
        hc hcVarBuildClient = dcVar.buildClient(this.zab, looper, mb0Var, (Object) this.zae, (hi1) k85Var, (ii1) k85Var);
        String contextAttributionTag = getContextAttributionTag();
        if (contextAttributionTag != null && (hcVarBuildClient instanceof tr)) {
            ((tr) hcVarBuildClient).setAttributionTag(contextAttributionTag);
        }
        if (contextAttributionTag == null || !(hcVarBuildClient instanceof xq2)) {
            return hcVarBuildClient;
        }
        cd2.z(hcVarBuildClient);
        throw null;
    }

    public final z85 zac(Context context, Handler handler) {
        lb0 lb0VarCreateClientSettingsBuilder = createClientSettingsBuilder();
        return new z85(context, handler, new mb0(lb0VarCreateClientSettingsBuilder.a, lb0VarCreateClientSettingsBuilder.b, lb0VarCreateClientSettingsBuilder.c));
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends hc> g94 doBestEffortWrite(h94 h94Var) {
        return a(2, h94Var);
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends hc> g94 doRead(h94 h94Var) {
        return a(0, h94Var);
    }

    @ResultIgnorabilityUnspecified
    public g94 doUnregisterEventListener(y42 y42Var, int i) {
        k26.i(y42Var, "Listener key cannot be null.");
        ki1 ki1Var = this.zaa;
        ki1Var.getClass();
        i94 i94Var = new i94();
        ki1Var.e(i94Var, i, this);
        u85 u85Var = new u85(new h95(y42Var, i94Var), ki1Var.Z.get(), this);
        ui3 ui3Var = ki1Var.d0;
        ui3Var.sendMessage(ui3Var.obtainMessage(13, u85Var));
        return i94Var.a;
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends hc> g94 doWrite(h94 h94Var) {
        return a(1, h94Var);
    }

    @ResultIgnorabilityUnspecified
    public <A extends hc> g94 doRegisterEventListener(aj3 aj3Var) {
        k26.h(aj3Var);
        k26.i(aj3Var.a.a.b, "Listener has already been released.");
        k26.i(aj3Var.b.a, "Listener has already been released.");
        return this.zaa.g(this, aj3Var.a, aj3Var.b, w85.S);
    }
}
