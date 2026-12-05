package defpackage;

import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pm {
    public final int a;
    public final e54 b;
    public final long c;

    public pm(int i, e54 e54Var, long j) {
        if (i == 0) {
            throw new NullPointerException("Null configType");
        }
        this.a = i;
        this.b = e54Var;
        this.c = j;
    }

    public static int a(int i) {
        if (i == 35) {
            return 2;
        }
        if (i == 256) {
            return 3;
        }
        if (i == 4101) {
            return 4;
        }
        return i == 32 ? 5 : 1;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    public static pm b(int i, int i2, Size size, um umVar) {
        e54 e54Var;
        int iA = a(i2);
        int iA2 = qw3.a(size);
        if (i == 1) {
            if (iA2 <= qw3.a((Size) umVar.b.get(Integer.valueOf(i2)))) {
                e54Var = e54.s720p;
            } else if (iA2 <= qw3.a((Size) umVar.d.get(Integer.valueOf(i2)))) {
                e54Var = e54.s1440p;
            } else {
                e54Var = e54.NOT_SUPPORT;
            }
        } else if (iA2 <= qw3.a(umVar.a)) {
            e54Var = e54.VGA;
        } else if (iA2 <= qw3.a(umVar.c)) {
            e54Var = e54.PREVIEW;
        } else if (iA2 <= qw3.a(umVar.e)) {
            e54Var = e54.RECORD;
        } else if (iA2 <= qw3.a((Size) umVar.f.get(Integer.valueOf(i2)))) {
            e54Var = e54.MAXIMUM;
        } else {
            Size size2 = (Size) umVar.g.get(Integer.valueOf(i2));
            if (size2 != null) {
                if (iA2 <= size2.getHeight() * size2.getWidth()) {
                    e54Var = e54.ULTRA_MAXIMUM;
                } else {
                    e54Var = e54.NOT_SUPPORT;
                }
            } else {
                e54Var = e54.NOT_SUPPORT;
            }
        }
        return new pm(iA, e54Var, 0L);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pm)) {
            return false;
        }
        pm pmVar = (pm) obj;
        return t00.a(this.a, pmVar.a) && this.b.equals(pmVar.b) && this.c == pmVar.c;
    }

    public final int hashCode() {
        int iB = (((t00.B(this.a) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        long j = this.c;
        return iB ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("SurfaceConfig{configType=");
        int i = this.a;
        if (i == 1) {
            str = "PRIV";
        } else if (i == 2) {
            str = "YUV";
        } else if (i == 3) {
            str = "JPEG";
        } else if (i != 4) {
            str = i != 5 ? "null" : "RAW";
        } else {
            str = "JPEG_R";
        }
        sb.append(str);
        sb.append(", configSize=");
        sb.append(this.b);
        sb.append(", streamUseCase=");
        return cd2.t(sb, this.c, "}");
    }
}
