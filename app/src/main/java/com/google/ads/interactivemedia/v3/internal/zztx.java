package com.google.ads.interactivemedia.v3.internal;

import defpackage.cd2;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zztx {
    static final zztr zza = zztr.zza;
    static final zztq zzb = zztp.IDENTITY;
    static final zzus zzc = zzur.DOUBLE;
    static final zzus zzd = zzur.LAZILY_PARSED_NUMBER;
    public static final /* synthetic */ int zzo = 0;
    final List zze;
    final zzvy zzf;
    final zztq zzg;
    final Map zzh;
    final zztr zzi;
    final List zzj;
    final List zzk;
    final zzus zzl;
    final zzus zzm;
    final List zzn;
    private final ThreadLocal zzp;
    private final ConcurrentMap zzq;
    private final zzvw zzr;
    private final zzxi zzs;

    /* JADX WARN: Illegal instructions before constructor call */
    public zztx() {
        zzvy zzvyVar = zzvy.zza;
        zztq zztqVar = zzb;
        Map map = Collections.EMPTY_MAP;
        zztr zztrVar = zza;
        List list = Collections.EMPTY_LIST;
        this(zzvyVar, zztqVar, map, false, false, false, true, zztrVar, null, false, true, 1, null, 2, 2, list, list, list, zzc, zzd, list);
    }

    public static void zzg(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public static final void zzi(zzuc zzucVar, zzaas zzaasVar) throws zzud {
        zzuq zzuqVarZzn = zzaasVar.zzn();
        boolean zZzt = zzaasVar.zzt();
        boolean zZzs = zzaasVar.zzs();
        zzaasVar.zzp(true);
        zzaasVar.zzq(false);
        if (zzaasVar.zzn() != zzuq.STRICT) {
            zzaasVar.zzr(zzuq.LENIENT);
        }
        try {
            try {
                try {
                    zzzt.zzV.write(zzaasVar, zzucVar);
                    zzaasVar.zzr(zzuqVarZzn);
                    zzaasVar.zzp(zZzt);
                    zzaasVar.zzq(zZzs);
                } catch (IOException e) {
                    throw new zzud(e);
                }
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e2.getMessage(), e2);
            }
        } catch (Throwable th) {
            zzaasVar.zzr(zzuqVarZzn);
            zzaasVar.zzp(zZzt);
            zzaasVar.zzq(zZzs);
            throw th;
        }
    }

    public final String toString() {
        return cd2.B("{serializeNulls:false,factories:", String.valueOf(this.zze), ",instanceCreators:", this.zzr.toString(), "}");
    }

    public final zzuu zza(zzaao zzaaoVar) {
        boolean z;
        Objects.requireNonNull(zzaaoVar, "type must not be null");
        zzuu zzuuVar = (zzuu) this.zzq.get(zzaaoVar);
        if (zzuuVar != null) {
            return zzuuVar;
        }
        Map map = (Map) this.zzp.get();
        boolean z2 = false;
        if (map == null) {
            map = new HashMap();
            this.zzp.set(map);
            z = true;
        } else {
            zzuu zzuuVar2 = (zzuu) map.get(zzaaoVar);
            if (zzuuVar2 != null) {
                return zzuuVar2;
            }
            z = false;
        }
        try {
            zztw zztwVar = new zztw();
            map.put(zzaaoVar, zztwVar);
            Iterator it = this.zze.iterator();
            zzuu zzuuVarZza = null;
            while (it.hasNext()) {
                zzuuVarZza = ((zzuv) it.next()).zza(this, zzaaoVar);
                if (zzuuVarZza != null) {
                    zztwVar.zzb(zzuuVarZza);
                    map.put(zzaaoVar, zzuuVarZza);
                    break;
                }
            }
            if (z) {
                this.zzp.remove();
                z2 = true;
            }
            if (zzuuVarZza == null) {
                throw new IllegalArgumentException("GSON (2.10.1) cannot handle ".concat(String.valueOf(zzaaoVar)));
            }
            if (z2) {
                this.zzq.putAll(map);
            }
            return zzuuVarZza;
        } catch (Throwable th) {
            if (z) {
                this.zzp.remove();
            }
            throw th;
        }
    }

    public final zzuu zzb(zzuv zzuvVar, zzaao zzaaoVar) {
        Objects.requireNonNull(zzuvVar, "skipPast must not be null");
        Objects.requireNonNull(zzaaoVar, "type must not be null");
        if (this.zzs.zzc(zzaaoVar, zzuvVar)) {
            zzuvVar = this.zzs;
        }
        boolean z = false;
        for (zzuv zzuvVar2 : this.zze) {
            if (z) {
                zzuu zzuuVarZza = zzuvVar2.zza(this, zzaaoVar);
                if (zzuuVarZza != null) {
                    return zzuuVarZza;
                }
            } else if (zzuvVar2 == zzuvVar) {
                z = true;
            }
        }
        if (z) {
            throw new IllegalArgumentException("GSON cannot serialize or deserialize ".concat(String.valueOf(zzaaoVar)));
        }
        return zza(zzaaoVar);
    }

    public final zzaas zzc(Writer writer) throws IOException {
        zzaas zzaasVar = new zzaas(writer);
        zzaasVar.zzo(this.zzi);
        zzaasVar.zzp(true);
        zzaasVar.zzr(zzuq.LEGACY_STRICT);
        zzaasVar.zzq(false);
        return zzaasVar;
    }

    public final Object zzd(zzaaq zzaaqVar, zzaao zzaaoVar) throws zzuk, zzud {
        boolean z;
        Object obj;
        zzuq zzuqVarZzt = zzaaqVar.zzt();
        if (zzaaqVar.zzt() != zzuq.STRICT) {
            zzaaqVar.zzw(zzuq.LENIENT);
        }
        try {
            try {
                try {
                    try {
                        try {
                            zzaaqVar.zzr();
                            z = false;
                            try {
                                obj = zza(zzaaoVar).read(zzaaqVar);
                            } catch (EOFException e) {
                                e = e;
                                if (!z) {
                                    throw new zzuk(e);
                                }
                                obj = null;
                            }
                        } catch (IOException e2) {
                            throw new zzuk(e2);
                        }
                    } catch (IllegalStateException e3) {
                        throw new zzuk(e3);
                    }
                } catch (AssertionError e4) {
                    throw new AssertionError("AssertionError (GSON 2.10.1): " + e4.getMessage(), e4);
                }
            } catch (Throwable th) {
                zzaaqVar.zzw(zzuqVarZzt);
                throw th;
            }
        } catch (EOFException e5) {
            e = e5;
            z = true;
        }
        zzaaqVar.zzw(zzuqVarZzt);
        return obj;
    }

    public final Object zze(String str, Class cls) throws zzuk {
        Object obj;
        zzaao zzaaoVarZza = zzaao.zza(cls);
        if (str == null) {
            obj = null;
        } else {
            zzaaq zzaaqVar = new zzaaq(new StringReader(str));
            zzaaqVar.zzw(zzuq.LEGACY_STRICT);
            Object objZzd = zzd(zzaaqVar, zzaaoVarZza);
            if (objZzd != null) {
                try {
                    if (zzaaqVar.zzr() != 10) {
                        throw new zzuk("JSON document was not fully consumed.");
                    }
                } catch (zzaat e) {
                    throw new zzuk(e);
                } catch (IOException e2) {
                    throw new zzud(e2);
                }
            }
            obj = objZzd;
        }
        if (cls == Integer.TYPE) {
            cls = Integer.class;
        } else if (cls == Float.TYPE) {
            cls = Float.class;
        } else if (cls == Byte.TYPE) {
            cls = Byte.class;
        } else if (cls == Double.TYPE) {
            cls = Double.class;
        } else if (cls == Long.TYPE) {
            cls = Long.class;
        } else if (cls == Character.TYPE) {
            cls = Character.class;
        } else if (cls == Boolean.TYPE) {
            cls = Boolean.class;
        } else if (cls == Short.TYPE) {
            cls = Short.class;
        } else if (cls == Void.TYPE) {
            cls = Void.class;
        }
        return cls.cast(obj);
    }

    public final String zzf(Object obj) {
        if (obj == null) {
            zzue zzueVar = zzue.zza;
            StringWriter stringWriter = new StringWriter();
            try {
                zzi(zzueVar, zzc(stringWriter));
                return stringWriter.toString();
            } catch (IOException e) {
                throw new zzud(e);
            }
        }
        StringWriter stringWriter2 = new StringWriter();
        try {
            zzh(obj, obj.getClass(), zzc(stringWriter2));
            return stringWriter2.toString();
        } catch (IOException e2) {
            throw new zzud(e2);
        }
    }

    public final void zzh(Object obj, Type type, zzaas zzaasVar) throws zzud {
        zzuu zzuuVarZza = zza(zzaao.zzb(type));
        zzuq zzuqVarZzn = zzaasVar.zzn();
        if (zzaasVar.zzn() != zzuq.STRICT) {
            zzaasVar.zzr(zzuq.LENIENT);
        }
        boolean zZzt = zzaasVar.zzt();
        boolean zZzs = zzaasVar.zzs();
        zzaasVar.zzp(true);
        zzaasVar.zzq(false);
        try {
            try {
                zzuuVarZza.write(zzaasVar, obj);
                zzaasVar.zzr(zzuqVarZzn);
                zzaasVar.zzp(zZzt);
                zzaasVar.zzq(zZzs);
            } catch (IOException e) {
                throw new zzud(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e2.getMessage(), e2);
            }
        } catch (Throwable th) {
            zzaasVar.zzr(zzuqVarZzn);
            zzaasVar.zzp(zZzt);
            zzaasVar.zzq(zZzs);
            throw th;
        }
    }

    public zztx(zzvy zzvyVar, zztq zztqVar, Map map, boolean z, boolean z2, boolean z3, boolean z4, zztr zztrVar, zzuq zzuqVar, boolean z5, boolean z6, int i, String str, int i2, int i3, List list, List list2, List list3, zzus zzusVar, zzus zzusVar2, List list4) {
        this.zzp = new ThreadLocal();
        this.zzq = new ConcurrentHashMap();
        this.zzf = zzvyVar;
        this.zzg = zztqVar;
        this.zzh = map;
        zzvw zzvwVar = new zzvw(map, true, list4);
        this.zzr = zzvwVar;
        this.zzi = zztrVar;
        this.zzj = list;
        this.zzk = list2;
        this.zzl = zzusVar;
        this.zzm = zzusVar2;
        this.zzn = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(zzzt.zzW);
        arrayList.add(zzxt.zza(zzusVar));
        arrayList.add(zzvyVar);
        arrayList.addAll(list3);
        arrayList.add(zzzt.zzC);
        arrayList.add(zzzt.zzm);
        arrayList.add(zzzt.zzg);
        arrayList.add(zzzt.zzi);
        arrayList.add(zzzt.zzk);
        zzuu zzuuVar = zzzt.zzt;
        arrayList.add(zzzt.zzc(Long.TYPE, Long.class, zzuuVar));
        arrayList.add(zzzt.zzc(Double.TYPE, Double.class, new zzts(this)));
        arrayList.add(zzzt.zzc(Float.TYPE, Float.class, new zztt(this)));
        arrayList.add(zzxq.zza(zzusVar2));
        arrayList.add(zzzt.zzo);
        arrayList.add(zzzt.zzq);
        arrayList.add(zzzt.zzb(AtomicLong.class, new zztu(zzuuVar).nullSafe()));
        arrayList.add(zzzt.zzb(AtomicLongArray.class, new zztv(zzuuVar).nullSafe()));
        arrayList.add(zzzt.zzs);
        arrayList.add(zzzt.zzx);
        arrayList.add(zzzt.zzE);
        arrayList.add(zzzt.zzG);
        arrayList.add(zzzt.zzb(BigDecimal.class, zzzt.zzz));
        arrayList.add(zzzt.zzb(BigInteger.class, zzzt.zzA));
        arrayList.add(zzzt.zzb(zzwb.class, zzzt.zzB));
        arrayList.add(zzzt.zzI);
        arrayList.add(zzzt.zzK);
        arrayList.add(zzzt.zzO);
        arrayList.add(zzzt.zzQ);
        arrayList.add(zzzt.zzU);
        arrayList.add(zzzt.zzM);
        arrayList.add(zzzt.zzd);
        arrayList.add(zzxf.zza);
        arrayList.add(zzzt.zzS);
        if (zzaan.zza) {
            arrayList.add(zzaan.zze);
            arrayList.add(zzaan.zzd);
            arrayList.add(zzaan.zzf);
        }
        arrayList.add(zzwy.zza);
        arrayList.add(zzzt.zzb);
        arrayList.add(new zzxa(zzvwVar));
        arrayList.add(new zzxo(zzvwVar, false));
        zzxi zzxiVar = new zzxi(zzvwVar);
        this.zzs = zzxiVar;
        arrayList.add(zzxiVar);
        arrayList.add(zzzt.zzX);
        arrayList.add(new zzyb(zzvwVar, zztqVar, zzvyVar, zzxiVar, list4));
        this.zze = Collections.unmodifiableList(arrayList);
    }
}
