package com.google.ads.interactivemedia.v3.internal;

import android.view.View;
import defpackage.sw1;
import defpackage.tw1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzcl implements zzcj {
    private final zzcj zza;

    public zzcl(zzcj zzcjVar) {
        this.zza = zzcjVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzcj
    public final tw1 zza(View view) {
        tw1 tw1VarZza = zzct.zza(0, 0, 0, 0);
        int iZzb = zzcw.zzb();
        int i = iZzb - 1;
        if (iZzb == 0) {
            throw null;
        }
        try {
            tw1VarZza.z("noOutputDevice", i == 0);
            return tw1VarZza;
        } catch (sw1 e) {
            zzcu.zza("Error with setting output device status", e);
            return tw1VarZza;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzcj
    public final void zzb(View view, tw1 tw1Var, zzci zzciVar, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        zzbz zzbzVarZza = zzbz.zza();
        if (zzbzVarZza != null) {
            Collection collectionZzb = zzbzVarZza.zzb();
            int size = collectionZzb.size();
            IdentityHashMap identityHashMap = new IdentityHashMap(size + size + 3);
            Iterator it = collectionZzb.iterator();
            while (it.hasNext()) {
                View viewZzg = ((com.google.ads.interactivemedia.omid.library.adsession.zze) it.next()).zzg();
                if (viewZzg != null && viewZzg.isAttachedToWindow() && viewZzg.isShown()) {
                    View view2 = viewZzg;
                    while (true) {
                        if (view2 == null) {
                            View rootView = viewZzg.getRootView();
                            if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                identityHashMap.put(rootView, rootView);
                                float fZza = zzcz.zza(rootView);
                                int size2 = arrayList.size();
                                while (size2 > 0) {
                                    int i = size2 - 1;
                                    if (zzcz.zza((View) arrayList.get(i)) <= fZza) {
                                        break;
                                    } else {
                                        size2 = i;
                                    }
                                }
                                arrayList.add(size2, rootView);
                                break;
                            }
                            break;
                        }
                        if (view2.getAlpha() == 0.0f) {
                            break;
                        }
                        Object parent = view2.getParent();
                        view2 = parent instanceof View ? (View) parent : null;
                    }
                }
            }
        }
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            zzciVar.zza((View) arrayList.get(i2), this.zza, tw1Var, z2);
        }
    }
}
