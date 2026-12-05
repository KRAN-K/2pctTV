package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzdy {
    private final Context zza;
    private final zzdx zzb;
    private final zzel zzc;

    public zzdy(Context context, zzdx zzdxVar, zzel zzelVar) {
        this.zza = context;
        this.zzb = zzdxVar;
        this.zzc = zzelVar;
    }

    public final Map zza() {
        HashMap map = new HashMap();
        Context context = this.zza;
        SharedPreferences sharedPreferences = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        if (sharedPreferences != null) {
            zzrl it = this.zzb.zzb.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (sharedPreferences.contains(str)) {
                    try {
                        int iHashCode = str2.hashCode();
                        if (iHashCode != -1950496919) {
                            if (iHashCode != -1808118735) {
                                if (iHashCode == 1729365000 && str2.equals("Boolean")) {
                                    map.put(str, String.valueOf(sharedPreferences.getBoolean(str, false)));
                                }
                            } else if (str2.equals("String")) {
                                map.put(str, sharedPreferences.getString(str, ""));
                            }
                        } else if (str2.equals("Number")) {
                            map.put(str, String.valueOf(sharedPreferences.getInt(str, -1)));
                        }
                    } catch (ClassCastException e) {
                        this.zzc.zzd(com.google.ads.interactivemedia.v3.impl.data.zzbx.IDENTITY_MANAGER, com.google.ads.interactivemedia.v3.impl.data.zzbz.GET_CONSENT_SETTINGS, e);
                    }
                }
            }
        }
        return map;
    }
}
