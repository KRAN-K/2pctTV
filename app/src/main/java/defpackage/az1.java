package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class az1 extends jy1 implements Map<String, jy1>, a02 {
    public static final zy1 Companion = new zy1();
    public final Map R;

    public az1(Map map) {
        xv1.f(map, "content");
        this.R = map;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ jy1 compute(String str, BiFunction<? super String, ? super jy1, ? extends jy1> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ jy1 computeIfAbsent(String str, Function<? super String, ? extends jy1> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ jy1 computeIfPresent(String str, BiFunction<? super String, ? super jy1, ? extends jy1> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.R.containsKey((String) obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof jy1)) {
            return false;
        }
        return this.R.containsValue((jy1) obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, jy1>> entrySet() {
        return this.R.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return xv1.a(this.R, obj);
    }

    @Override // java.util.Map
    public final jy1 get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return (jy1) this.R.get((String) obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.R.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.R.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.R.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ jy1 merge(String str, jy1 jy1Var, BiFunction<? super jy1, ? super jy1, ? extends jy1> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ jy1 put(String str, jy1 jy1Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends jy1> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ jy1 putIfAbsent(String str, jy1 jy1Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final jy1 remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ jy1 replace(String str, jy1 jy1Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super String, ? super jy1, ? extends jy1> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.R.size();
    }

    public final String toString() {
        return ic0.a0(this.R.entrySet(), ",", "{", "}", jn1.U, 24);
    }

    @Override // java.util.Map
    public final Collection<jy1> values() {
        return this.R.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(String str, jy1 jy1Var, jy1 jy1Var2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
