package com.google.android.gms.internal.mlkit_translate;

import defpackage.at2;
import defpackage.bt2;
import defpackage.j91;
import defpackage.o31;
import defpackage.sw4;
import defpackage.t00;
import defpackage.u95;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzbu implements bt2 {
    private static final Charset zza = Charset.forName("UTF-8");
    private static final j91 zzb;
    private static final j91 zzc;
    private static final at2 zzd;
    private OutputStream zze;
    private final Map zzf;
    private final Map zzg;
    private final at2 zzh;
    private final zzby zzi = new zzby(this);

    static {
        zzbs zzbsVarD = u95.d(1);
        HashMap map = new HashMap();
        map.put(zzbsVarD.annotationType(), zzbsVarD);
        zzb = new j91("key", t00.w(map));
        zzbs zzbsVarD2 = u95.d(2);
        HashMap map2 = new HashMap();
        map2.put(zzbsVarD2.annotationType(), zzbsVarD2);
        zzc = new j91("value", t00.w(map2));
        zzd = new at2() { // from class: com.google.android.gms.internal.mlkit_translate.zzbt
            @Override // defpackage.g31
            public final void encode(Object obj, Object obj2) throws IOException {
                zzbu.zzg((Map.Entry) obj, (bt2) obj2);
            }
        };
    }

    public zzbu(OutputStream outputStream, Map map, Map map2, at2 at2Var) {
        this.zze = outputStream;
        this.zzf = map;
        this.zzg = map2;
        this.zzh = at2Var;
    }

    public static /* synthetic */ void zzg(Map.Entry entry, bt2 bt2Var) throws IOException {
        bt2Var.add(zzb, entry.getKey());
        bt2Var.add(zzc, entry.getValue());
    }

    private static int zzh(j91 j91Var) {
        zzbs zzbsVar = (zzbs) j91Var.b(zzbs.class);
        if (zzbsVar != null) {
            return zzbsVar.zza();
        }
        throw new o31("Field has no @Protobuf config");
    }

    private final long zzi(at2 at2Var, Object obj) throws IOException {
        zzbp zzbpVar = new zzbp();
        try {
            OutputStream outputStream = this.zze;
            this.zze = zzbpVar;
            try {
                at2Var.encode(obj, this);
                this.zze = outputStream;
                long jZza = zzbpVar.zza();
                zzbpVar.close();
                return jZza;
            } catch (Throwable th) {
                this.zze = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                zzbpVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static zzbs zzj(j91 j91Var) {
        zzbs zzbsVar = (zzbs) j91Var.b(zzbs.class);
        if (zzbsVar != null) {
            return zzbsVar;
        }
        throw new o31("Field has no @Protobuf config");
    }

    private final zzbu zzk(at2 at2Var, j91 j91Var, Object obj, boolean z) throws IOException {
        long jZzi = zzi(at2Var, obj);
        if (z && jZzi == 0) {
            return this;
        }
        zzn((zzh(j91Var) << 3) | 2);
        zzo(jZzi);
        at2Var.encode(obj, this);
        return this;
    }

    private final zzbu zzl(sw4 sw4Var, j91 j91Var, Object obj, boolean z) throws IOException {
        this.zzi.zza(j91Var, z);
        sw4Var.encode(obj, this.zzi);
        return this;
    }

    private static ByteBuffer zzm(int i) {
        return ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void zzn(int i) throws IOException {
        while (true) {
            int i2 = i & 127;
            if ((i & (-128)) == 0) {
                this.zze.write(i2);
                return;
            } else {
                this.zze.write(i2 | 128);
                i >>>= 7;
            }
        }
    }

    private final void zzo(long j) throws IOException {
        while (true) {
            int i = ((int) j) & 127;
            if (((-128) & j) == 0) {
                this.zze.write(i);
                return;
            } else {
                this.zze.write(i | 128);
                j >>>= 7;
            }
        }
    }

    public final bt2 add(j91 j91Var, double d) throws IOException {
        zza(j91Var, d, true);
        return this;
    }

    public final bt2 inline(Object obj) throws IOException {
        zzf(obj);
        return this;
    }

    public final bt2 nested(j91 j91Var) throws IOException {
        throw new o31("nested() is not implemented for protobuf encoding.");
    }

    public final bt2 zza(j91 j91Var, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return this;
        }
        zzn((zzh(j91Var) << 3) | 1);
        this.zze.write(zzm(8).putDouble(d).array());
        return this;
    }

    public final bt2 zzb(j91 j91Var, float f, boolean z) throws IOException {
        if (z && f == 0.0f) {
            return this;
        }
        zzn((zzh(j91Var) << 3) | 5);
        this.zze.write(zzm(4).putFloat(f).array());
        return this;
    }

    public final bt2 zzc(j91 j91Var, Object obj, boolean z) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    zzn((zzh(j91Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(zza);
                    zzn(bytes.length);
                    this.zze.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    zzc(j91Var, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    zzk(zzd, j91Var, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    zza(j91Var, ((Double) obj).doubleValue(), z);
                    return this;
                }
                if (obj instanceof Float) {
                    zzb(j91Var, ((Float) obj).floatValue(), z);
                    return this;
                }
                if (obj instanceof Number) {
                    zze(j91Var, ((Number) obj).longValue(), z);
                    return this;
                }
                if (obj instanceof Boolean) {
                    zzd(j91Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    at2 at2Var = (at2) this.zzf.get(obj.getClass());
                    if (at2Var != null) {
                        zzk(at2Var, j91Var, obj, z);
                        return this;
                    }
                    sw4 sw4Var = (sw4) this.zzg.get(obj.getClass());
                    if (sw4Var != null) {
                        zzl(sw4Var, j91Var, obj, z);
                        return this;
                    }
                    if (obj instanceof zzbq) {
                        zzd(j91Var, ((zzbq) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        zzd(j91Var, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    zzk(this.zzh, j91Var, obj, z);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z || bArr.length != 0) {
                    zzn((zzh(j91Var) << 3) | 2);
                    zzn(bArr.length);
                    this.zze.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    public final zzbu zzd(j91 j91Var, int i, boolean z) throws IOException {
        if (!z || i != 0) {
            zzbs zzbsVarZzj = zzj(j91Var);
            int iOrdinal = zzbsVarZzj.zzb().ordinal();
            if (iOrdinal == 0) {
                zzn(zzbsVarZzj.zza() << 3);
                zzn(i);
                return this;
            }
            if (iOrdinal == 1) {
                zzn(zzbsVarZzj.zza() << 3);
                zzn((i + i) ^ (i >> 31));
                return this;
            }
            if (iOrdinal == 2) {
                zzn((zzbsVarZzj.zza() << 3) | 5);
                this.zze.write(zzm(4).putInt(i).array());
                return this;
            }
        }
        return this;
    }

    public final zzbu zze(j91 j91Var, long j, boolean z) throws IOException {
        if (!z || j != 0) {
            zzbs zzbsVarZzj = zzj(j91Var);
            int iOrdinal = zzbsVarZzj.zzb().ordinal();
            if (iOrdinal == 0) {
                zzn(zzbsVarZzj.zza() << 3);
                zzo(j);
                return this;
            }
            if (iOrdinal == 1) {
                zzn(zzbsVarZzj.zza() << 3);
                zzo((j >> 63) ^ (j + j));
                return this;
            }
            if (iOrdinal == 2) {
                zzn((zzbsVarZzj.zza() << 3) | 1);
                this.zze.write(zzm(8).putLong(j).array());
                return this;
            }
        }
        return this;
    }

    public final zzbu zzf(Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        at2 at2Var = (at2) this.zzf.get(obj.getClass());
        if (at2Var == null) {
            throw new o31("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        at2Var.encode(obj, this);
        return this;
    }

    public final bt2 add(j91 j91Var, float f) throws IOException {
        zzb(j91Var, f, true);
        return this;
    }

    public final /* synthetic */ bt2 add(j91 j91Var, int i) throws IOException {
        zzd(j91Var, i, true);
        return this;
    }

    @Override // defpackage.bt2
    public final /* synthetic */ bt2 add(j91 j91Var, long j) throws IOException {
        zze(j91Var, j, true);
        return this;
    }

    public final bt2 nested(String str) throws IOException {
        return nested(j91.c(str));
    }

    @Override // defpackage.bt2
    public final bt2 add(j91 j91Var, Object obj) throws IOException {
        zzc(j91Var, obj, true);
        return this;
    }

    public final /* synthetic */ bt2 add(j91 j91Var, boolean z) throws IOException {
        zzd(j91Var, z ? 1 : 0, true);
        return this;
    }

    public final bt2 add(String str, double d) throws IOException {
        zza(j91.c(str), d, true);
        return this;
    }

    public final bt2 add(String str, int i) throws IOException {
        zzd(j91.c(str), i, true);
        return this;
    }

    public final bt2 add(String str, long j) throws IOException {
        zze(j91.c(str), j, true);
        return this;
    }

    public final bt2 add(String str, Object obj) throws IOException {
        zzc(j91.c(str), obj, true);
        return this;
    }

    public final bt2 add(String str, boolean z) throws IOException {
        zzd(j91.c(str), z ? 1 : 0, true);
        return this;
    }
}
