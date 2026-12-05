package androidx.work;

import defpackage.lm0;
import defpackage.mm0;
import defpackage.wu1;
import defpackage.xv1;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ArrayCreatingInputMerger extends wu1 {
    @Override // defpackage.wu1
    public final mm0 a(ArrayList arrayList) throws Throwable {
        Object objNewInstance;
        lm0 lm0Var = new lm0(0);
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Map mapUnmodifiableMap = Collections.unmodifiableMap(((mm0) obj).a);
            xv1.e(mapUnmodifiableMap, "input.keyValueMap");
            for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                Class<?> cls = value != null ? value.getClass() : String.class;
                Object obj2 = map.get(str);
                xv1.e(str, "key");
                if (obj2 != null) {
                    Class<?> cls2 = obj2.getClass();
                    if (cls2.equals(cls)) {
                        xv1.e(value, "value");
                        int length = Array.getLength(obj2);
                        int length2 = Array.getLength(value);
                        Class<?> componentType = obj2.getClass().getComponentType();
                        xv1.c(componentType);
                        Object objNewInstance2 = Array.newInstance(componentType, length + length2);
                        System.arraycopy(obj2, 0, objNewInstance2, 0, length);
                        System.arraycopy(value, 0, objNewInstance2, length, length2);
                        xv1.e(objNewInstance2, "newArray");
                        value = objNewInstance2;
                    } else {
                        if (!xv1.a(cls2.getComponentType(), cls)) {
                            throw new IllegalArgumentException();
                        }
                        int length3 = Array.getLength(obj2);
                        objNewInstance = Array.newInstance(cls, length3 + 1);
                        System.arraycopy(obj2, 0, objNewInstance, 0, length3);
                        Array.set(objNewInstance, length3, value);
                        xv1.e(objNewInstance, "newArray");
                        value = objNewInstance;
                    }
                } else if (!cls.isArray()) {
                    objNewInstance = Array.newInstance(cls, 1);
                    Array.set(objNewInstance, 0, value);
                    xv1.e(objNewInstance, "newArray");
                    value = objNewInstance;
                }
                xv1.e(value, "if (existingValue == nul…      }\n                }");
                map.put(str, value);
            }
        }
        lm0Var.a(map);
        mm0 mm0Var = new mm0(lm0Var.a);
        mm0.b(mm0Var);
        return mm0Var;
    }
}
