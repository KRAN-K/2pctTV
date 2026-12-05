package defpackage;

import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ax2 extends l16 {
    public final Method a;
    public final int b;
    public final String c;
    public final xj0 d;
    public final boolean e;

    public ax2(Method method, int i, String str, xj0 xj0Var, boolean z) {
        this.a = method;
        this.b = i;
        Objects.requireNonNull(str, "name == null");
        this.c = str;
        this.d = xj0Var;
        this.e = z;
    }

    @Override // defpackage.l16
    public final void e(ik3 ik3Var, Object obj) {
        String strL;
        String str = this.c;
        if (obj == null) {
            throw k06.k(this.a, this.b, cd2.p("Path parameter \"", str, "\" value must not be null."), new Object[0]);
        }
        String str2 = (String) this.d.convert(obj);
        if (ik3Var.c == null) {
            throw new AssertionError();
        }
        int length = str2.length();
        int iCharCount = 0;
        while (true) {
            if (iCharCount >= length) {
                strL = str2;
                break;
            }
            int iCodePointAt = str2.codePointAt(iCharCount);
            boolean z = this.e;
            int i = 47;
            int i2 = -1;
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z && (iCodePointAt == 47 || iCodePointAt == 37))) {
                hx hxVar = new hx();
                hxVar.d0(0, iCharCount, str2);
                hx hxVar2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str2.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 < 32 || iCodePointAt2 >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt2) != i2 || (!z && (iCodePointAt2 == i || iCodePointAt2 == 37))) {
                            if (hxVar2 == null) {
                                hxVar2 = new hx();
                            }
                            hxVar2.f0(iCodePointAt2);
                            while (!hxVar2.v()) {
                                byte b = hxVar2.readByte();
                                hxVar.Y(37);
                                char[] cArr = ik3.l;
                                hxVar.Y(cArr[((b & 255) >> 4) & 15]);
                                hxVar.Y(cArr[b & 15]);
                            }
                        } else {
                            hxVar.f0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i = 47;
                    i2 = -1;
                }
                strL = hxVar.L();
                break;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strReplace = ik3Var.c.replace("{" + str + "}", strL);
        if (ik3.m.matcher(strReplace).matches()) {
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(str2));
        }
        ik3Var.c = strReplace;
    }
}
