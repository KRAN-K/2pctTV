package com.google.ads.interactivemedia.v3.internal;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzha implements zzgz {
    protected static volatile zzih zza;
    protected MotionEvent zzb;
    protected double zzk;
    protected float zzl;
    protected float zzm;
    protected float zzn;
    protected float zzo;
    protected DisplayMetrics zzq;
    protected zzhz zzr;
    private double zzs;
    private double zzt;
    protected final LinkedList zzc = new LinkedList();
    protected long zzd = 0;
    protected long zze = 0;
    protected long zzf = 0;
    protected long zzg = 0;
    protected long zzh = 0;
    protected long zzi = 0;
    protected long zzj = 0;
    private boolean zzu = false;
    protected boolean zzp = false;

    public zzha(Context context) {
        try {
            zzfs.zzd();
            this.zzq = context.getResources().getDisplayMetrics();
            if (((Boolean) zzkq.zzc().zza(zzlg.zzcC)).booleanValue()) {
                this.zzr = new zzhz();
            }
        } catch (Throwable unused) {
        }
    }

    private final void zzj() {
        this.zzh = 0L;
        this.zzd = 0L;
        this.zze = 0L;
        this.zzf = 0L;
        this.zzg = 0L;
        this.zzi = 0L;
        this.zzj = 0L;
        if (this.zzc.isEmpty()) {
            MotionEvent motionEvent = this.zzb;
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        } else {
            Iterator it = this.zzc.iterator();
            while (it.hasNext()) {
                ((MotionEvent) it.next()).recycle();
            }
            this.zzc.clear();
        }
        this.zzb = null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0083  */
    /* JADX WARN: Code duplicated, block: B:40:0x0086  */
    private final String zzm(Context context, String str, int i, View view, Activity activity, byte[] bArr) {
        zzgy zzgyVarZzd;
        String str2;
        int i2;
        Exception exc;
        int i3;
        int i4;
        String strZza;
        int i5;
        int i6;
        zzaf zzafVarZzc;
        int i7;
        int i8;
        int i9 = i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zBooleanValue = ((Boolean) zzkq.zzc().zza(zzlg.zzcu)).booleanValue();
        zzaf zzafVarZzb = null;
        if (zBooleanValue) {
            zzgyVarZzd = zza != null ? zza.zzd() : null;
            str2 = TranslateLanguage.BELARUSIAN;
        } else {
            zzgyVarZzd = null;
            str2 = null;
        }
        try {
            if (i9 == 3) {
                zzafVarZzb = zzb(context, view, activity);
                try {
                    this.zzu = true;
                    i8 = 1002;
                } catch (Exception e) {
                    exc = e;
                    i2 = 3;
                    if (zBooleanValue) {
                        if (i9 == i2) {
                            i4 = 1003;
                        } else {
                            if (i9 == 2) {
                                i4 = 1009;
                            } else {
                                i3 = 1001;
                                i9 = 1;
                            }
                            zzgyVarZzd.zzc(i3, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, exc);
                        }
                        i3 = i4;
                        zzgyVarZzd.zzc(i3, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, exc);
                    }
                }
            } else {
                if (i9 == 2) {
                    zzafVarZzc = zzd(context, view, activity);
                    i7 = 1008;
                } else {
                    zzafVarZzc = zzc(context, null);
                    i7 = 1000;
                }
                zzafVarZzb = zzafVarZzc;
                i8 = i7;
            }
            if (!zBooleanValue || zzgyVarZzd == null) {
                i2 = 3;
            } else {
                i2 = 3;
                try {
                    zzgyVarZzd.zzc(i8, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, null);
                } catch (Exception e2) {
                    e = e2;
                    exc = e;
                    if (zBooleanValue && zzgyVarZzd != null) {
                        if (i9 == i2) {
                            i4 = 1003;
                        } else {
                            if (i9 == 2) {
                                i4 = 1009;
                            } else {
                                i3 = 1001;
                                i9 = 1;
                            }
                            zzgyVarZzd.zzc(i3, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, exc);
                        }
                        i3 = i4;
                        zzgyVarZzd.zzc(i3, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, exc);
                    }
                }
            }
        } catch (Exception e3) {
            e = e3;
            i2 = 3;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (zzafVarZzb != null) {
            try {
                if (((zzbc) zzafVarZzb.zzan()).zzax() == 0) {
                    strZza = Integer.toString(5);
                } else {
                    zzbc zzbcVar = (zzbc) zzafVarZzb.zzan();
                    int i10 = zzfs.zzc;
                    strZza = zzfs.zza(zzbcVar.zzav(), str);
                    if (zBooleanValue && zzgyVarZzd != null) {
                        if (i9 == i2) {
                            i5 = 1006;
                        } else {
                            i5 = i9 == 2 ? 1010 : 1004;
                        }
                        zzgyVarZzd.zzc(i5, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, null);
                    }
                }
            } catch (Exception e4) {
                strZza = Integer.toString(7);
                if (zBooleanValue && zzgyVarZzd != null) {
                    if (i9 == i2) {
                        i6 = 1007;
                    } else {
                        i6 = i9 == 2 ? 1011 : 1005;
                    }
                    zzgyVarZzd.zzc(i6, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, e4);
                }
            }
        } else {
            strZza = Integer.toString(5);
        }
        return strZza;
    }

    public abstract long zza(StackTraceElement[] stackTraceElementArr) throws zzhx;

    public abstract zzaf zzb(Context context, View view, Activity activity);

    public abstract zzaf zzc(Context context, zzy zzyVar);

    public abstract zzaf zzd(Context context, View view, Activity activity);

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final String zze(Context context, String str, View view, Activity activity) {
        return zzm(context, str, 3, view, activity, null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final String zzf(Context context) {
        if (zzik.zzc()) {
            throw new IllegalStateException("The caller must not be called from the UI thread.");
        }
        return zzm(context, null, 1, null, null, null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final String zzg(Context context, byte[] bArr) {
        throw null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final String zzh(Context context, View view, Activity activity) {
        return zzm(context, null, 2, view, activity, null);
    }

    public abstract zzij zzi(MotionEvent motionEvent) throws zzhx;

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final synchronized void zzk(MotionEvent motionEvent) {
        Long l;
        try {
            if (this.zzu) {
                zzj();
                this.zzu = false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.zzk = 0.0d;
                this.zzs = motionEvent.getRawX();
                this.zzt = motionEvent.getRawY();
            } else if (action == 1 || action == 2) {
                double rawX = motionEvent.getRawX();
                double rawY = motionEvent.getRawY();
                double d = rawX - this.zzs;
                double d2 = rawY - this.zzt;
                this.zzk += Math.sqrt((d2 * d2) + (d * d));
                this.zzs = rawX;
                this.zzt = rawY;
            }
            int action2 = motionEvent.getAction();
            if (action2 != 0) {
                try {
                    if (action2 == 1) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        this.zzb = motionEventObtain;
                        this.zzc.add(motionEventObtain);
                        if (this.zzc.size() > 6) {
                            ((MotionEvent) this.zzc.remove()).recycle();
                        }
                        this.zzf++;
                        this.zzh = zza(new Throwable().getStackTrace());
                    } else if (action2 == 2) {
                        this.zze += (long) (motionEvent.getHistorySize() + 1);
                        zzij zzijVarZzi = zzi(motionEvent);
                        Long l2 = zzijVarZzi.zzd;
                        if (l2 != null && zzijVarZzi.zzg != null) {
                            this.zzi = l2.longValue() + zzijVarZzi.zzg.longValue() + this.zzi;
                        }
                        if (this.zzq != null && (l = zzijVarZzi.zze) != null && zzijVarZzi.zzh != null) {
                            this.zzj = l.longValue() + zzijVarZzi.zzh.longValue() + this.zzj;
                        }
                    } else if (action2 == 3) {
                        this.zzg++;
                    }
                } catch (zzhx unused) {
                }
            } else {
                this.zzl = motionEvent.getX();
                this.zzm = motionEvent.getY();
                this.zzn = motionEvent.getRawX();
                this.zzo = motionEvent.getRawY();
                this.zzd++;
            }
            this.zzp = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final synchronized void zzl(int i, int i2, int i3) {
        try {
            if (this.zzb != null) {
                if (((Boolean) zzkq.zzc().zza(zzlg.zzcs)).booleanValue()) {
                    zzj();
                } else {
                    this.zzb.recycle();
                }
            }
            DisplayMetrics displayMetrics = this.zzq;
            if (displayMetrics != null) {
                float f = displayMetrics.density;
                this.zzb = MotionEvent.obtain(0L, i3, 1, i * f, i2 * f, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
            } else {
                this.zzb = null;
            }
            this.zzp = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final boolean zzq() {
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final boolean zzs() {
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public void zzn(View view) {
    }
}
