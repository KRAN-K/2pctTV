package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ai1 extends tr implements hc {
    private static volatile Executor zaa;
    private final mb0 zab;
    private final Set zac;
    private final Account zad;

    /* JADX WARN: Illegal instructions before constructor call */
    public ai1(Context context, Looper looper, int i, mb0 mb0Var, sg0 sg0Var, nu2 nu2Var) {
        wd6 wd6VarA = bi1.a(context);
        fi1 fi1Var = fi1.d;
        k26.h(sg0Var);
        k26.h(nu2Var);
        super(context, looper, wd6VarA, fi1Var, i, new yb4(sg0Var, 5), new f34(nu2Var, 9), mb0Var.e);
        this.zab = mb0Var;
        this.zad = null;
        Set<Scope> set = mb0Var.b;
        Set<Scope> setValidateScopes = validateScopes(set);
        Iterator<Scope> it = setValidateScopes.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.zac = setValidateScopes;
    }

    @Override // defpackage.tr
    public final Account getAccount() {
        return this.zad;
    }

    @Override // defpackage.tr
    public Executor getBindServiceExecutor() {
        return null;
    }

    public final mb0 getClientSettings() {
        return this.zab;
    }

    public g91[] getRequiredFeatures() {
        return new g91[0];
    }

    @Override // defpackage.tr
    public final Set<Scope> getScopes() {
        return this.zac;
    }

    @Override // defpackage.hc
    public Set<Scope> getScopesForConnectionlessNonSignIn() {
        return requiresSignIn() ? this.zac : Collections.EMPTY_SET;
    }

    public Set<Scope> validateScopes(Set<Scope> set) {
        return set;
    }
}
