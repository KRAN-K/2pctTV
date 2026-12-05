package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzaae extends zzuu {
    static final zzuv zza = new zzaac();
    private final DateFormat zzb = new SimpleDateFormat("MMM d, yyyy");

    private zzaae() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final /* bridge */ /* synthetic */ void write(zzaas zzaasVar, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            zzaasVar.zzg();
            return;
        }
        synchronized (this) {
            str = this.zzb.format((java.util.Date) date);
        }
        zzaasVar.zzl(str);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Date read(zzaaq zzaaqVar) throws IOException {
        Date date;
        if (zzaaqVar.zzr() == 9) {
            zzaaqVar.zzm();
            return null;
        }
        String strZzh = zzaaqVar.zzh();
        synchronized (this) {
            TimeZone timeZone = this.zzb.getTimeZone();
            try {
                try {
                    date = new Date(this.zzb.parse(strZzh).getTime());
                    this.zzb.setTimeZone(timeZone);
                } catch (ParseException e) {
                    throw new zzuk("Failed parsing '" + strZzh + "' as SQL Date; at path " + zzaaqVar.zzf(), e);
                }
            } catch (Throwable th) {
                this.zzb.setTimeZone(timeZone);
                throw th;
            }
        }
        return date;
    }

    public /* synthetic */ zzaae(zzaad zzaadVar) {
    }
}
