package defpackage;

import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ih implements hm2 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ ih(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.hm2
    public final boolean a(Object obj) {
        switch (this.a) {
            case 0:
                Uri uri = (Uri) obj;
                return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
            case 1:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (((hm2) obj2).a(obj)) {
                        return true;
                    }
                }
                return false;
            default:
                return true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [hh, java.lang.Object] */
    @Override // defpackage.hm2
    public final gm2 b(Object obj, int i, int i2, lv2 lv2Var) {
        gm2 gm2VarB;
        Uri uri;
        switch (this.a) {
            case 0:
                Uri uri2 = (Uri) obj;
                return new gm2(new ct2(uri2), this.c.C((AssetManager) this.b, uri2.toString().substring(22)));
            case 1:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                h02 h02Var = null;
                for (int i3 = 0; i3 < size; i3++) {
                    hm2 hm2Var = (hm2) arrayList.get(i3);
                    if (hm2Var.a(obj) && (gm2VarB = hm2Var.b(obj, i, i2, lv2Var)) != null) {
                        h02Var = gm2VarB.a;
                        arrayList2.add(gm2VarB.c);
                    }
                }
                if (arrayList2.isEmpty() || h02Var == null) {
                    return null;
                }
                return new gm2(h02Var, new qn2(arrayList2, (l83) this.c));
            default:
                Integer num = (Integer) obj;
                Resources resources = (Resources) this.c;
                try {
                    uri = Uri.parse("android.resource://" + resources.getResourcePackageName(num.intValue()) + '/' + resources.getResourceTypeName(num.intValue()) + '/' + resources.getResourceEntryName(num.intValue()));
                    break;
                } catch (Resources.NotFoundException unused) {
                    Log.isLoggable("ResourceLoader", 5);
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((hm2) this.b).b(uri, i, i2, lv2Var);
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.b).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    public ih(Resources resources, hm2 hm2Var) {
        this.a = 2;
        this.c = resources;
        this.b = hm2Var;
    }
}
