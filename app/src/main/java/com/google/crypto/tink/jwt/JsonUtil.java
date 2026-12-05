package com.google.crypto.tink.jwt;

import com.google.crypto.tink.internal.JsonParser;
import defpackage.bz1;
import defpackage.ez1;
import defpackage.ux1;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class JsonUtil {
    private JsonUtil() {
    }

    public static boolean isValidString(String str) {
        return JsonParser.isValidString(str);
    }

    public static bz1 parseJson(String str) throws JwtInvalidException {
        try {
            return JsonParser.parse(str).h();
        } catch (ez1 | IOException | IllegalStateException e) {
            throw new JwtInvalidException("invalid JSON: " + e);
        }
    }

    public static ux1 parseJsonArray(String str) throws JwtInvalidException {
        try {
            return JsonParser.parse(str).g();
        } catch (ez1 | IOException | IllegalStateException e) {
            throw new JwtInvalidException("invalid JSON: " + e);
        }
    }
}
