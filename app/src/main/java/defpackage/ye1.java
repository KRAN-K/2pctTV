package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ye1 extends LinkedHashMap {
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ye1(int i, float f, boolean z, int i2) {
        super(i, f, z);
        this.R = i2;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ boolean containsKey(Object obj) {
        switch (this.R) {
            case 1:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
            case 2:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
            case 3:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
            case 4:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
            default:
                return super.containsKey(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ boolean containsValue(Object obj) {
        switch (this.R) {
            case 1:
                if (obj instanceof List) {
                    return super.containsValue((List) obj);
                }
                return false;
            case 2:
                if (obj instanceof List) {
                    return super.containsValue((List) obj);
                }
                return false;
            case 3:
                if (obj instanceof qw2) {
                    return super.containsValue((qw2) obj);
                }
                return false;
            case 4:
                if (obj instanceof List) {
                    return super.containsValue((List) obj);
                }
                return false;
            default:
                return super.containsValue(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ Object get(Object obj) {
        switch (this.R) {
            case 1:
                if (obj instanceof String) {
                    return (List) super.get((String) obj);
                }
                return null;
            case 2:
                if (obj instanceof String) {
                    return (List) super.get((String) obj);
                }
                return null;
            case 3:
                if (obj instanceof String) {
                    return (qw2) super.get((String) obj);
                }
                return null;
            case 4:
                if (obj instanceof String) {
                    return (List) super.get((String) obj);
                }
                return null;
            default:
                return super.get(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        switch (this.R) {
            case 1:
                return !(obj instanceof String) ? obj2 : (List) super.getOrDefault((String) obj, (List) obj2);
            case 2:
                return !(obj instanceof String) ? obj2 : (List) super.getOrDefault((String) obj, (List) obj2);
            case 3:
                return !(obj instanceof String) ? obj2 : (qw2) super.getOrDefault((String) obj, (qw2) obj2);
            case 4:
                return !(obj instanceof String) ? obj2 : (List) super.getOrDefault((String) obj, (List) obj2);
            default:
                return super.getOrDefault(obj, obj2);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ Object remove(Object obj) {
        switch (this.R) {
            case 1:
                if (obj instanceof String) {
                    return (List) super.remove((String) obj);
                }
                return null;
            case 2:
                if (obj instanceof String) {
                    return (List) super.remove((String) obj);
                }
                return null;
            case 3:
                if (obj instanceof String) {
                    return (qw2) super.remove((String) obj);
                }
                return null;
            case 4:
                if (obj instanceof String) {
                    return (List) super.remove((String) obj);
                }
                return null;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        switch (this.R) {
            case 0:
                return size() > 4;
            case 1:
                return super.size() > 8;
            case 2:
                return super.size() > 100;
            case 3:
                return super.size() > 400;
            default:
                xv1.f(entry, "eldest");
                return super.size() > 120;
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public /* bridge */ boolean remove(Object obj, Object obj2) {
        switch (this.R) {
            case 1:
                if ((obj instanceof String) && (obj2 instanceof List)) {
                    return super.remove((String) obj, (List) obj2);
                }
                return false;
            case 2:
                if ((obj instanceof String) && (obj2 instanceof List)) {
                    return super.remove((String) obj, (List) obj2);
                }
                return false;
            case 3:
                if ((obj instanceof String) && (obj2 instanceof qw2)) {
                    return super.remove((String) obj, (qw2) obj2);
                }
                return false;
            case 4:
                if ((obj instanceof String) && (obj2 instanceof List)) {
                    return super.remove((String) obj, (List) obj2);
                }
                return false;
            default:
                return super.remove(obj, obj2);
        }
    }
}
