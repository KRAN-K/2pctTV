package defpackage;

import java.util.Iterator;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class a92 extends z {
    public final /* synthetic */ b92 R;

    public a92(b92 b92Var) {
        this.R = b92Var;
    }

    @Override // defpackage.z, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof x82) {
            return super.contains((x82) obj);
        }
        return false;
    }

    @Override // defpackage.z
    public final int d() {
        return this.R.a.groupCount() + 1;
    }

    public final x82 e(int i) {
        Matcher matcher = this.R.a;
        mv1 mv1VarH = q46.h(matcher.start(i), matcher.end(i));
        if (mv1VarH.R < 0) {
            return null;
        }
        String strGroup = matcher.group(i);
        xv1.e(strGroup, "group(...)");
        return new x82(strGroup, mv1VarH);
    }

    @Override // defpackage.z, java.util.Collection
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new wj4(as3.k(ic0.L(jc0.t(this)), new y(this, 5)));
    }
}
