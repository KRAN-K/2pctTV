package com.google.ads.interactivemedia.v3.internal;

import defpackage.u95;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzacg {
    private static final zzacg zzb = new zzacg(true);
    final zzafg zza = new zzaew(16);
    private boolean zzc;
    private boolean zzd;

    private zzacg() {
    }

    public static int zza(zzaga zzagaVar, int i, Object obj) {
        zzabw.zzw(i << 3);
        if (zzaga.zzj == null) {
            byte[] bArr = zzacx.zzd;
            if (((zzadz) obj) instanceof zzaaw) {
                throw null;
            }
        }
        zzagb zzagbVar = zzagb.INT;
        throw null;
    }

    public static int zzb(zzacf zzacfVar, Object obj) {
        zzaga zzagaVarZzd = zzacfVar.zzd();
        int iZza = zzacfVar.zza();
        if (!zzacfVar.zzg()) {
            return zza(zzagaVarZzd, iZza, obj);
        }
        List list = (List) obj;
        int iZza2 = 0;
        if (!zzacfVar.zzf()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iZza2 += zza(zzagaVarZzd, iZza, it.next());
            }
            return iZza2;
        }
        if (list.isEmpty()) {
            return 0;
        }
        Iterator it2 = list.iterator();
        if (!it2.hasNext()) {
            return zzabw.zzw(0) + zzabw.zzw(iZza << 3);
        }
        it2.next();
        zzaga zzagaVar = zzaga.zza;
        zzagb zzagbVar = zzagb.INT;
        throw null;
    }

    public static zzacg zzd() {
        return zzb;
    }

    private static Object zzk(Object obj) {
        if (obj instanceof zzaee) {
            return ((zzaee) obj).zzc();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private final void zzl(Map.Entry entry) {
        zzacf zzacfVar = (zzacf) entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof zzade;
        if (zzacfVar.zzg()) {
            if (z) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            Object objZze = zze(zzacfVar);
            if (objZze == null) {
                objZze = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objZze).add(zzk(it.next()));
            }
            this.zza.put(zzacfVar, objZze);
            return;
        }
        if (zzacfVar.zze() != zzagb.MESSAGE) {
            if (z) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.zza.put(zzacfVar, zzk(value));
            return;
        }
        Object objZze2 = zze(zzacfVar);
        if (objZze2 != null) {
            if (z) {
                throw null;
            }
            this.zza.put(zzacfVar, objZze2 instanceof zzaee ? zzacfVar.zzc((zzaee) objZze2, (zzaee) value) : zzacfVar.zzb(((zzadz) objZze2).zzaQ(), (zzadz) value).zzan());
        } else {
            this.zza.put(zzacfVar, zzk(value));
            if (z) {
                this.zzd = true;
            }
        }
    }

    private static boolean zzm(Map.Entry entry) {
        zzacf zzacfVar = (zzacf) entry.getKey();
        if (zzacfVar.zze() != zzagb.MESSAGE) {
            return true;
        }
        if (!zzacfVar.zzg()) {
            return zzn(entry.getValue());
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!zzn(it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzn(Object obj) {
        if (obj instanceof zzaea) {
            return ((zzaea) obj).zzaT();
        }
        if (obj instanceof zzade) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzo(Map.Entry entry) {
        int i;
        int iZzw;
        int iA;
        zzacf zzacfVar = (zzacf) entry.getKey();
        Object value = entry.getValue();
        if (zzacfVar.zze() != zzagb.MESSAGE || zzacfVar.zzg() || zzacfVar.zzf()) {
            return zzb(zzacfVar, value);
        }
        if (value instanceof zzade) {
            int iZza = ((zzacf) entry.getKey()).zza();
            int iZzw2 = zzabw.zzw(8);
            i = iZzw2 + iZzw2;
            iZzw = zzabw.zzw(iZza) + zzabw.zzw(16);
            int iZzw3 = zzabw.zzw(24);
            int iZza2 = ((zzade) value).zza();
            iA = u95.a(iZza2, iZza2, iZzw3);
        } else {
            int iZza3 = ((zzacf) entry.getKey()).zza();
            int iZzw4 = zzabw.zzw(8);
            i = iZzw4 + iZzw4;
            iZzw = zzabw.zzw(iZza3) + zzabw.zzw(16);
            int iZzw5 = zzabw.zzw(24);
            int iZzax = ((zzadz) value).zzax();
            iA = u95.a(iZzax, iZzax, iZzw5);
        }
        return i + iZzw + iA;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0047 A[RETURN] */
    private static final void zzp(zzacf zzacfVar, Object obj) {
        boolean z;
        zzacfVar.zzd();
        byte[] bArr = zzacx.zzd;
        obj.getClass();
        zzaga zzagaVar = zzaga.zza;
        zzagb zzagbVar = zzagb.INT;
        switch (r0.zza()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzacfVar.zza()), zzacfVar.zzd().zza(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzacfVar.zza()), zzacfVar.zzd().zza(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzacfVar.zza()), zzacfVar.zzd().zza(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzacfVar.zza()), zzacfVar.zzd().zza(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzacfVar.zza()), zzacfVar.zzd().zza(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzacfVar.zza()), zzacfVar.zzd().zza(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof zzabn) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzacfVar.zza()), zzacfVar.zzd().zza(), obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzacs)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzacfVar.zza()), zzacfVar.zzd().zza(), obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof zzadz) || (obj instanceof zzade)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzacfVar.zza()), zzacfVar.zzd().zza(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzacfVar.zza()), zzacfVar.zzd().zza(), obj.getClass().getName()));
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzacg zzacgVar = new zzacg();
        for (int i = 0; i < this.zza.zzb(); i++) {
            Map.Entry entryZzg = this.zza.zzg(i);
            zzacgVar.zzi((zzacf) entryZzg.getKey(), entryZzg.getValue());
        }
        for (Map.Entry entry : this.zza.zzc()) {
            zzacgVar.zzi((zzacf) entry.getKey(), entry.getValue());
        }
        zzacgVar.zzd = this.zzd;
        return zzacgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzacg) {
            return this.zza.equals(((zzacg) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzc() {
        int iZzo = 0;
        for (int i = 0; i < this.zza.zzb(); i++) {
            iZzo += zzo(this.zza.zzg(i));
        }
        Iterator it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            iZzo += zzo((Map.Entry) it.next());
        }
        return iZzo;
    }

    public final Object zze(zzacf zzacfVar) {
        Object obj = this.zza.get(zzacfVar);
        if (obj instanceof zzade) {
            throw null;
        }
        return obj;
    }

    public final Iterator zzf() {
        return this.zzd ? new zzadd(this.zza.entrySet().iterator()) : this.zza.entrySet().iterator();
    }

    public final void zzg() {
        if (this.zzc) {
            return;
        }
        for (int i = 0; i < this.zza.zzb(); i++) {
            Map.Entry entryZzg = this.zza.zzg(i);
            if (entryZzg.getValue() instanceof zzacq) {
                ((zzacq) entryZzg.getValue()).zzaJ();
            }
        }
        this.zza.zza();
        this.zzc = true;
    }

    public final void zzh(zzacg zzacgVar) {
        for (int i = 0; i < zzacgVar.zza.zzb(); i++) {
            zzl(zzacgVar.zza.zzg(i));
        }
        Iterator it = zzacgVar.zza.zzc().iterator();
        while (it.hasNext()) {
            zzl((Map.Entry) it.next());
        }
    }

    public final void zzi(zzacf zzacfVar, Object obj) {
        if (!zzacfVar.zzg()) {
            zzp(zzacfVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                zzp(zzacfVar, arrayList.get(i));
            }
            obj = arrayList;
        }
        if (obj instanceof zzade) {
            this.zzd = true;
        }
        this.zza.put(zzacfVar, obj);
    }

    public final boolean zzj() {
        for (int i = 0; i < this.zza.zzb(); i++) {
            if (!zzm(this.zza.zzg(i))) {
                return false;
            }
        }
        Iterator it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            if (!zzm((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzacg(boolean z) {
        zzg();
        zzg();
    }
}
