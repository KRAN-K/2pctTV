package com.google.ads.interactivemedia.v3.internal;

import com.streamflixreborn.streamflix.utils.TMDb3;
import java.io.IOException;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzyz extends zzuu {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final /* bridge */ /* synthetic */ Object read(zzaaq zzaaqVar) throws IOException {
        if (zzaaqVar.zzr() == 9) {
            zzaaqVar.zzm();
            return null;
        }
        zzaaqVar.zzj();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (zzaaqVar.zzr() != 4) {
            String strZzg = zzaaqVar.zzg();
            int iZzb = zzaaqVar.zzb();
            switch (strZzg.hashCode()) {
                case -1181204563:
                    if (strZzg.equals("dayOfMonth")) {
                        i3 = iZzb;
                    }
                    break;
                case -1074026988:
                    if (strZzg.equals("minute")) {
                        i5 = iZzb;
                    }
                    break;
                case -906279820:
                    if (strZzg.equals("second")) {
                        i6 = iZzb;
                    }
                    break;
                case 3704893:
                    if (strZzg.equals(TMDb3.Params.Key.YEAR)) {
                        i = iZzb;
                    }
                    break;
                case 104080000:
                    if (strZzg.equals("month")) {
                        i2 = iZzb;
                    }
                    break;
                case 985252545:
                    if (strZzg.equals("hourOfDay")) {
                        i4 = iZzb;
                    }
                    break;
            }
        }
        zzaaqVar.zzl();
        return new GregorianCalendar(i, i2, i3, i4, i5, i6);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final /* bridge */ /* synthetic */ void write(zzaas zzaasVar, Object obj) throws IOException {
        Calendar calendar = (Calendar) obj;
        if (calendar == null) {
            zzaasVar.zzg();
            return;
        }
        zzaasVar.zzc();
        zzaasVar.zzf(TMDb3.Params.Key.YEAR);
        zzaasVar.zzi(calendar.get(1));
        zzaasVar.zzf("month");
        zzaasVar.zzi(calendar.get(2));
        zzaasVar.zzf("dayOfMonth");
        zzaasVar.zzi(calendar.get(5));
        zzaasVar.zzf("hourOfDay");
        zzaasVar.zzi(calendar.get(11));
        zzaasVar.zzf("minute");
        zzaasVar.zzi(calendar.get(12));
        zzaasVar.zzf("second");
        zzaasVar.zzi(calendar.get(13));
        zzaasVar.zze();
    }
}
