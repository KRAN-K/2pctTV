package defpackage;

import android.media.MediaRoute2Info;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class jk5 {
    public static final double[] a = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d};

    public static j34 a(ArrayList arrayList) {
        j34 j34Var = null;
        if (arrayList.size() >= 120) {
            Long l = (Long) ic0.d0(arrayList);
            long jLongValue = l != null ? l.longValue() : 0L;
            Long l2 = (Long) ic0.f0(arrayList);
            if (jLongValue - (l2 != null ? l2.longValue() : 0L) >= 1200000) {
                ArrayList arrayList2 = new ArrayList(5);
                int i = 0;
                for (int i2 = 5; i < i2; i2 = 5) {
                    double d = a[i];
                    Double dValueOf = Double.valueOf(d);
                    double d2 = 1000.0d / d;
                    int size = arrayList.size();
                    double dMin = 0.0d;
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        double dLongValue = ((Number) obj).longValue() % d2;
                        dMin += Math.min(dLongValue, d2 - dLongValue) / d2;
                        j34Var = j34Var;
                    }
                    arrayList2.add(new qw2(dValueOf, Double.valueOf(dMin / ((double) arrayList.size()))));
                    i++;
                    j34Var = j34Var;
                }
                j34 j34Var2 = j34Var;
                List listO0 = ic0.o0(new p42(23), arrayList2);
                qw2 qw2Var = (qw2) listO0.get(0);
                double dDoubleValue = ((Number) qw2Var.R).doubleValue();
                double dDoubleValue2 = ((Number) qw2Var.S).doubleValue();
                double dDoubleValue3 = ((Number) ((qw2) listO0.get(1)).S).doubleValue();
                if (dDoubleValue2 > 0.1d || dDoubleValue3 - dDoubleValue2 < 0.18d) {
                    String.format("%.3f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                    String.format("%.3f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue2)}, 1));
                    String.format("%.3f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue3)}, 1));
                    return j34Var2;
                }
                String.format("%.3f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                String.format("%.3f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue2)}, 1));
                String.format("%.3f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue3)}, 1));
                arrayList.size();
                return new j34(dDoubleValue, dDoubleValue2, dDoubleValue3);
            }
        }
        return null;
    }

    public static ArrayList b(List list) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2InfoH = s2.h(it.next());
            if (mediaRoute2InfoH != null) {
                arrayList.add(mediaRoute2InfoH.getId());
            }
        }
        return arrayList;
    }

    public static Double c(double d, double d2) {
        Object obj;
        if (d > 1.0d && d2 > 1.0d) {
            double d3 = d / d2;
            if (Math.abs(d3 - 1.0d) >= 5.0E-4d) {
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (int i2 = 0; i2 < 5; i2++) {
                    double[] dArr = a;
                    double d4 = dArr[i2];
                    ArrayList arrayList2 = new ArrayList(5);
                    for (int i3 = 0; i3 < 5; i3++) {
                        arrayList2.add(Double.valueOf(d4 / dArr[i3]));
                    }
                    oc0.F(arrayList2, arrayList);
                }
                int size = arrayList.size();
                do {
                    if (i >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i);
                    i++;
                } while (Math.abs(d3 - ((Number) obj).doubleValue()) >= 0.002d);
                Double d5 = (Double) obj;
                if (d5 != null) {
                    return d5;
                }
                String.format("%.5f", Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    public static oe2 d(MediaRoute2Info mediaRoute2Info) {
        int i;
        if (mediaRoute2Info != null) {
            ne2 ne2Var = new ne2(mediaRoute2Info.getId(), mediaRoute2Info.getName().toString());
            int connectionState = mediaRoute2Info.getConnectionState();
            Bundle bundle = ne2Var.a;
            bundle.putInt("connectionState", connectionState);
            bundle.putInt("volumeHandling", mediaRoute2Info.getVolumeHandling());
            bundle.putInt("volumeMax", mediaRoute2Info.getVolumeMax());
            bundle.putInt("volume", mediaRoute2Info.getVolume());
            Bundle extras = mediaRoute2Info.getExtras();
            if (extras == null) {
                bundle.putBundle("extras", null);
            } else {
                bundle.putBundle("extras", new Bundle(extras));
            }
            bundle.putBoolean("enabled", true);
            bundle.putBoolean("canDisconnect", false);
            if (Build.VERSION.SDK_INT >= 34) {
                bundle.putStringArrayList("deduplicationIds", new ArrayList<>(uf2.b(mediaRoute2Info)));
                int iC = uf2.c(mediaRoute2Info);
                if (iC != 2000) {
                    switch (iC) {
                        case 1001:
                            i = 1;
                            break;
                        case 1002:
                            i = 2;
                            break;
                        case 1003:
                            i = 4;
                            break;
                        case 1004:
                            i = 5;
                            break;
                        case 1005:
                            i = 6;
                            break;
                        case 1006:
                            i = 7;
                            break;
                        case 1007:
                            i = 8;
                            break;
                        case 1008:
                            i = 9;
                            break;
                        case 1009:
                            i = 10;
                            break;
                        default:
                            i = 0;
                            break;
                    }
                } else {
                    i = 1000;
                }
            } else {
                i = 0;
            }
            CharSequence description = mediaRoute2Info.getDescription();
            if (description != null) {
                bundle.putString("status", description.toString());
            }
            Uri iconUri = mediaRoute2Info.getIconUri();
            if (iconUri != null) {
                bundle.putString("iconUri", iconUri.toString());
            }
            Bundle extras2 = mediaRoute2Info.getExtras();
            if (extras2 != null && extras2.containsKey("androidx.mediarouter.media.KEY_EXTRAS") && extras2.containsKey("androidx.mediarouter.media.KEY_DEVICE_TYPE") && extras2.containsKey("androidx.mediarouter.media.KEY_CONTROL_FILTERS")) {
                Bundle bundle2 = extras2.getBundle("androidx.mediarouter.media.KEY_EXTRAS");
                if (bundle2 == null) {
                    bundle.putBundle("extras", null);
                } else {
                    bundle.putBundle("extras", new Bundle(bundle2));
                }
                if (i == 0) {
                    i = extras2.getInt("androidx.mediarouter.media.KEY_DEVICE_TYPE", 0);
                }
                bundle.putInt("deviceType", i);
                bundle.putInt("playbackType", extras2.getInt("androidx.mediarouter.media.KEY_PLAYBACK_TYPE", 1));
                ArrayList parcelableArrayList = extras2.getParcelableArrayList("androidx.mediarouter.media.KEY_CONTROL_FILTERS");
                if (parcelableArrayList != null) {
                    ne2Var.a(parcelableArrayList);
                }
                return ne2Var.b();
            }
        }
        return null;
    }

    public abstract gc6 e(oc6 oc6Var);

    public abstract lc6 f(oc6 oc6Var);

    public abstract void g(lc6 lc6Var, lc6 lc6Var2);

    public abstract void h(lc6 lc6Var, Thread thread);

    public abstract boolean i(oc6 oc6Var, gc6 gc6Var, gc6 gc6Var2);

    public abstract boolean j(oc6 oc6Var, Object obj, Object obj2);

    public abstract boolean k(oc6 oc6Var, lc6 lc6Var, lc6 lc6Var2);
}
