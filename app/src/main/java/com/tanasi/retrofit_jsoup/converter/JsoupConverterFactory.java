package com.tanasi.retrofit_jsoup.converter;

import defpackage.bx0;
import defpackage.nm3;
import defpackage.tp0;
import defpackage.wj0;
import defpackage.xj0;
import defpackage.xv1;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class JsoupConverterFactory extends wj0 {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final JsoupConverterFactory create() {
            return new JsoupConverterFactory();
        }

        private Companion() {
        }
    }

    @Override // defpackage.wj0
    public xj0 responseBodyConverter(Type type, Annotation[] annotationArr, nm3 nm3Var) {
        xv1.f(type, "type");
        xv1.f(annotationArr, "annotations");
        xv1.f(nm3Var, "retrofit");
        if (type.equals(bx0.class)) {
            return new JsoupConverter(nm3Var.c.i);
        }
        return null;
    }
}
