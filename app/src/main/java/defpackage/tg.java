package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class tg extends vv3 implements Map {
    public td0 Y;
    public qg Z;
    public sg a0;

    public tg(tg tgVar) {
        k(tgVar);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        td0 td0Var = this.Y;
        if (td0Var != null) {
            return td0Var;
        }
        td0 td0Var2 = new td0(2, this);
        this.Y = td0Var2;
        return td0Var2;
    }

    @Override // java.util.Map
    public final Set keySet() {
        qg qgVar = this.Z;
        if (qgVar != null) {
            return qgVar;
        }
        qg qgVar2 = new qg(this);
        this.Z = qgVar2;
        return qgVar2;
    }

    public final Object[] o(int i, Object[] objArr) {
        int i2 = this.T;
        if (objArr.length < i2) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i2);
        }
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = this.S[(i3 << 1) + i];
        }
        if (objArr.length > i2) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.T);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        sg sgVar = this.a0;
        if (sgVar != null) {
            return sgVar;
        }
        sg sgVar2 = new sg(this);
        this.a0 = sgVar2;
        return sgVar2;
    }
}
