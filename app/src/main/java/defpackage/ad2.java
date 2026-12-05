package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ad2 extends g2 {
    public static final z75 V;
    public final List R;
    public final Bundle S;
    public int T;
    public static final String[] U = {"none", "String", "int", "double", "ISO-8601 date String", "Time in milliseconds as long"};
    public static final Parcelable.Creator<ad2> CREATOR = new w95(22);

    static {
        z75 z75Var = new z75();
        z75Var.R = new HashMap();
        z75Var.S = new HashMap();
        z75Var.T = new HashMap();
        z75Var.c(4, "com.google.android.gms.cast.metadata.CREATION_DATE", "creationDateTime");
        z75Var.c(4, "com.google.android.gms.cast.metadata.RELEASE_DATE", "releaseDate");
        z75Var.c(4, "com.google.android.gms.cast.metadata.BROADCAST_DATE", "originalAirdate");
        z75Var.c(1, "com.google.android.gms.cast.metadata.TITLE", "title");
        z75Var.c(1, "com.google.android.gms.cast.metadata.SUBTITLE", "subtitle");
        z75Var.c(1, "com.google.android.gms.cast.metadata.ARTIST", "artist");
        z75Var.c(1, "com.google.android.gms.cast.metadata.ALBUM_ARTIST", "albumArtist");
        z75Var.c(1, "com.google.android.gms.cast.metadata.ALBUM_TITLE", "albumName");
        z75Var.c(1, "com.google.android.gms.cast.metadata.COMPOSER", "composer");
        z75Var.c(2, "com.google.android.gms.cast.metadata.DISC_NUMBER", "discNumber");
        z75Var.c(2, "com.google.android.gms.cast.metadata.TRACK_NUMBER", "trackNumber");
        z75Var.c(2, "com.google.android.gms.cast.metadata.SEASON_NUMBER", "season");
        z75Var.c(2, "com.google.android.gms.cast.metadata.EPISODE_NUMBER", "episode");
        z75Var.c(1, "com.google.android.gms.cast.metadata.SERIES_TITLE", "seriesTitle");
        z75Var.c(1, "com.google.android.gms.cast.metadata.STUDIO", "studio");
        z75Var.c(2, "com.google.android.gms.cast.metadata.WIDTH", "width");
        z75Var.c(2, "com.google.android.gms.cast.metadata.HEIGHT", "height");
        z75Var.c(1, "com.google.android.gms.cast.metadata.LOCATION_NAME", "location");
        z75Var.c(3, "com.google.android.gms.cast.metadata.LOCATION_LATITUDE", "latitude");
        z75Var.c(3, "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE", "longitude");
        z75Var.c(5, "com.google.android.gms.cast.metadata.SECTION_DURATION", "sectionDuration");
        z75Var.c(5, "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA", "sectionStartTimeInMedia");
        z75Var.c(5, "com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME", "sectionStartAbsoluteTime");
        z75Var.c(5, "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER", "sectionStartTimeInContainer");
        z75Var.c(2, "com.google.android.gms.cast.metadata.QUEUE_ITEM_ID", "queueItemId");
        z75Var.c(1, "com.google.android.gms.cast.metadata.BOOK_TITLE", "bookTitle");
        z75Var.c(2, "com.google.android.gms.cast.metadata.CHAPTER_NUMBER", "chapterNumber");
        z75Var.c(1, "com.google.android.gms.cast.metadata.CHAPTER_TITLE", "chapterTitle");
        V = z75Var;
    }

    public ad2(ArrayList arrayList, Bundle bundle, int i) {
        this.R = arrayList;
        this.S = bundle;
        this.T = i;
    }

    public static void d(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("null and empty keys are not allowed");
        }
        Integer num = (Integer) ((HashMap) V.T).get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue != i && iIntValue != 0) {
            throw new IllegalArgumentException(sc0.g("Value for ", str, " must be a ", U[i]));
        }
    }

    public static boolean g(Bundle bundle, Bundle bundle2) {
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if ((obj instanceof Bundle) && (obj2 instanceof Bundle) && !g((Bundle) obj, (Bundle) obj2)) {
                return false;
            }
            if (obj == null) {
                if (obj2 != null || !bundle2.containsKey(str)) {
                    return false;
                }
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }

    public final tw1 e() {
        Bundle bundle;
        tw1 tw1Var = new tw1();
        try {
            tw1Var.y(Integer.valueOf(this.T), "metadataType");
        } catch (sw1 unused) {
        }
        rw1 rw1VarB = z95.b(this.R);
        if (rw1VarB.R.size() != 0) {
            try {
                tw1Var.y(rw1VarB, "images");
            } catch (sw1 unused2) {
            }
        }
        ArrayList arrayList = new ArrayList();
        int i = this.T;
        if (i == 0) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.SUBTITLE", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i == 1) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.STUDIO", "com.google.android.gms.cast.metadata.SUBTITLE", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i == 2) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.SERIES_TITLE", "com.google.android.gms.cast.metadata.SEASON_NUMBER", "com.google.android.gms.cast.metadata.EPISODE_NUMBER", "com.google.android.gms.cast.metadata.BROADCAST_DATE");
        } else if (i == 3) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.ALBUM_TITLE", "com.google.android.gms.cast.metadata.ALBUM_ARTIST", "com.google.android.gms.cast.metadata.COMPOSER", "com.google.android.gms.cast.metadata.TRACK_NUMBER", "com.google.android.gms.cast.metadata.DISC_NUMBER", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i == 4) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.LOCATION_NAME", "com.google.android.gms.cast.metadata.LOCATION_LATITUDE", "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE", "com.google.android.gms.cast.metadata.WIDTH", "com.google.android.gms.cast.metadata.HEIGHT", "com.google.android.gms.cast.metadata.CREATION_DATE");
        } else if (i == 5) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.CHAPTER_TITLE", "com.google.android.gms.cast.metadata.CHAPTER_NUMBER", "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.BOOK_TITLE", "com.google.android.gms.cast.metadata.SUBTITLE");
        }
        Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.SECTION_DURATION", "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA", "com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME", "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER", "com.google.android.gms.cast.metadata.QUEUE_ITEM_ID");
        try {
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                bundle = this.S;
                if (i2 >= size) {
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                String str = (String) obj;
                if (str != null && bundle.containsKey(str)) {
                    z75 z75Var = V;
                    String str2 = (String) ((HashMap) z75Var.R).get(str);
                    if (str2 != null) {
                        Integer num = (Integer) ((HashMap) z75Var.T).get(str);
                        int iIntValue = num != null ? num.intValue() : 0;
                        if (iIntValue != 1) {
                            if (iIntValue == 2) {
                                tw1Var.y(Integer.valueOf(bundle.getInt(str)), str2);
                            } else if (iIntValue == 3) {
                                tw1Var.y(Double.valueOf(bundle.getDouble(str)), str2);
                            } else if (iIntValue != 4) {
                                if (iIntValue == 5) {
                                    long j = bundle.getLong(str);
                                    Pattern pattern = z50.a;
                                    tw1Var.y(Double.valueOf(j / 1000.0d), str2);
                                }
                            }
                        }
                        tw1Var.y(bundle.getString(str), str2);
                    }
                }
            }
            for (String str3 : bundle.keySet()) {
                if (!str3.startsWith("com.google.")) {
                    Object obj2 = bundle.get(str3);
                    if (obj2 instanceof String) {
                        tw1Var.y(obj2, str3);
                    } else if (obj2 instanceof Integer) {
                        tw1Var.y(obj2, str3);
                    } else if (obj2 instanceof Double) {
                        tw1Var.y(obj2, str3);
                    }
                }
            }
        } catch (sw1 unused3) {
        }
        return tw1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ad2)) {
            return false;
        }
        ad2 ad2Var = (ad2) obj;
        return g(this.S, ad2Var.S) && this.R.equals(ad2Var.R);
    }

    public final void f(tw1 tw1Var) {
        HashSet hashSet;
        Bundle bundle = this.S;
        bundle.clear();
        List list = this.R;
        list.clear();
        int i = 0;
        this.T = 0;
        try {
            this.T = tw1Var.g("metadataType");
        } catch (sw1 unused) {
        }
        rw1 rw1VarS = tw1Var.s("images");
        if (rw1VarS != null) {
            z95.c(list, rw1VarS);
        }
        ArrayList arrayList = new ArrayList();
        int i2 = this.T;
        if (i2 == 0) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.SUBTITLE", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i2 == 1) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.STUDIO", "com.google.android.gms.cast.metadata.SUBTITLE", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i2 == 2) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.SERIES_TITLE", "com.google.android.gms.cast.metadata.SEASON_NUMBER", "com.google.android.gms.cast.metadata.EPISODE_NUMBER", "com.google.android.gms.cast.metadata.BROADCAST_DATE");
        } else if (i2 == 3) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ALBUM_TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.ALBUM_ARTIST", "com.google.android.gms.cast.metadata.COMPOSER", "com.google.android.gms.cast.metadata.TRACK_NUMBER", "com.google.android.gms.cast.metadata.DISC_NUMBER", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i2 == 4) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.LOCATION_NAME", "com.google.android.gms.cast.metadata.LOCATION_LATITUDE", "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE", "com.google.android.gms.cast.metadata.WIDTH", "com.google.android.gms.cast.metadata.HEIGHT", "com.google.android.gms.cast.metadata.CREATION_DATE");
        } else if (i2 == 5) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.CHAPTER_TITLE", "com.google.android.gms.cast.metadata.CHAPTER_NUMBER", "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.BOOK_TITLE", "com.google.android.gms.cast.metadata.SUBTITLE");
        }
        Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.SECTION_DURATION", "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA", "com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME", "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER", "com.google.android.gms.cast.metadata.QUEUE_ITEM_ID");
        HashSet hashSet2 = new HashSet(arrayList);
        try {
            Iterator itN = tw1Var.n();
            while (itN.hasNext()) {
                String str = (String) itN.next();
                if (str != null && !"metadataType".equals(str)) {
                    z75 z75Var = V;
                    String str2 = (String) ((HashMap) z75Var.S).get(str);
                    if (str2 == null) {
                        hashSet = hashSet2;
                        Object objB = tw1Var.b(str);
                        if (objB instanceof String) {
                            bundle.putString(str, (String) objB);
                        } else if (objB instanceof Integer) {
                            bundle.putInt(str, ((Integer) objB).intValue());
                        } else if (objB instanceof Double) {
                            bundle.putDouble(str, ((Double) objB).doubleValue());
                        }
                    } else if (hashSet2.contains(str2)) {
                        try {
                            Object objB2 = tw1Var.b(str);
                            Integer num = (Integer) ((HashMap) z75Var.T).get(str2);
                            int iIntValue = num != null ? num.intValue() : i;
                            if (iIntValue == 1) {
                                hashSet = hashSet2;
                                if (objB2 instanceof String) {
                                    bundle.putString(str2, (String) objB2);
                                }
                            } else if (iIntValue == 2) {
                                hashSet = hashSet2;
                                if (objB2 instanceof Integer) {
                                    bundle.putInt(str2, ((Integer) objB2).intValue());
                                }
                            } else if (iIntValue == 3) {
                                hashSet = hashSet2;
                                double dQ = tw1Var.q(str, Double.NaN);
                                if (!Double.isNaN(dQ)) {
                                    bundle.putDouble(str2, dQ);
                                }
                            } else if (iIntValue == 4) {
                                hashSet = hashSet2;
                                if (objB2 instanceof String) {
                                    String str3 = (String) objB2;
                                    if (z95.a(str3) != null) {
                                        bundle.putString(str2, str3);
                                    }
                                }
                            } else if (iIntValue == 5) {
                                hashSet = hashSet2;
                                try {
                                    long jU = tw1Var.u(0L, str);
                                    Pattern pattern = z50.a;
                                    bundle.putLong(str2, jU * 1000);
                                } catch (sw1 unused2) {
                                }
                            }
                        } catch (sw1 unused3) {
                            hashSet = hashSet2;
                        }
                    }
                    hashSet2 = hashSet;
                    i = 0;
                }
            }
        } catch (sw1 unused4) {
        }
    }

    public final int hashCode() {
        int iHashCode = 17;
        Bundle bundle = this.S;
        if (bundle != null) {
            Iterator<String> it = bundle.keySet().iterator();
            while (it.hasNext()) {
                Object obj = bundle.get(it.next());
                iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
            }
        }
        return this.R.hashCode() + (iHashCode * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.o(parcel, 2, this.R);
        a66.f(parcel, 3, this.S);
        int i2 = this.T;
        a66.r(parcel, 4, 4);
        parcel.writeInt(i2);
        a66.q(iP, parcel);
    }

    public ad2(int i) {
        this(new ArrayList(), new Bundle(), i);
    }
}
