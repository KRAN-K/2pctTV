package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class od2 extends g2 {
    public static final Parcelable.Creator<od2> CREATOR = new w95(24);
    public String R;
    public String S;
    public int T;
    public String U;
    public nd2 V;
    public int W;
    public List X;
    public int Y;
    public long Z;
    public boolean a0;

    /* JADX WARN: Code duplicated, block: B:45:0x00a3 A[Catch: sw1 -> 0x0102, TryCatch #0 {sw1 -> 0x0102, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0014, B:8:0x001c, B:9:0x0023, B:13:0x002b, B:14:0x0031, B:15:0x0037, B:16:0x003d, B:17:0x0043, B:18:0x0049, B:19:0x004f, B:20:0x0055, B:21:0x005b, B:22:0x0060, B:24:0x0068, B:25:0x006f, B:27:0x0073, B:28:0x007c, B:45:0x00a3, B:46:0x00a8, B:48:0x00ac, B:50:0x00b2, B:51:0x00bd, B:53:0x00c3, B:54:0x00d1, B:55:0x00d6, B:57:0x00e9, B:58:0x00fb, B:31:0x0085), top: B:61:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c3 A[Catch: sw1 -> 0x0102, LOOP:0: B:51:0x00bd->B:53:0x00c3, LOOP_END, TryCatch #0 {sw1 -> 0x0102, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0014, B:8:0x001c, B:9:0x0023, B:13:0x002b, B:14:0x0031, B:15:0x0037, B:16:0x003d, B:17:0x0043, B:18:0x0049, B:19:0x004f, B:20:0x0055, B:21:0x005b, B:22:0x0060, B:24:0x0068, B:25:0x006f, B:27:0x0073, B:28:0x007c, B:45:0x00a3, B:46:0x00a8, B:48:0x00ac, B:50:0x00b2, B:51:0x00bd, B:53:0x00c3, B:54:0x00d1, B:55:0x00d6, B:57:0x00e9, B:58:0x00fb, B:31:0x0085), top: B:61:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e9 A[Catch: sw1 -> 0x0102, TryCatch #0 {sw1 -> 0x0102, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0014, B:8:0x001c, B:9:0x0023, B:13:0x002b, B:14:0x0031, B:15:0x0037, B:16:0x003d, B:17:0x0043, B:18:0x0049, B:19:0x004f, B:20:0x0055, B:21:0x005b, B:22:0x0060, B:24:0x0068, B:25:0x006f, B:27:0x0073, B:28:0x007c, B:45:0x00a3, B:46:0x00a8, B:48:0x00ac, B:50:0x00b2, B:51:0x00bd, B:53:0x00c3, B:54:0x00d1, B:55:0x00d6, B:57:0x00e9, B:58:0x00fb, B:31:0x0085), top: B:61:0x0005 }] */
    public final tw1 d() {
        String str;
        List list;
        long j;
        rw1 rw1Var;
        Iterator it;
        tw1 tw1Var = new tw1();
        try {
            if (!TextUtils.isEmpty(this.R)) {
                tw1Var.y(this.R, TranslateLanguage.INDONESIAN);
            }
            if (!TextUtils.isEmpty(this.S)) {
                tw1Var.y(this.S, "entity");
            }
            switch (this.T) {
                case 1:
                    tw1Var.y("ALBUM", "queueType");
                    break;
                case 2:
                    tw1Var.y("PLAYLIST", "queueType");
                    break;
                case 3:
                    tw1Var.y("AUDIOBOOK", "queueType");
                    break;
                case 4:
                    tw1Var.y("RADIO_STATION", "queueType");
                    break;
                case 5:
                    tw1Var.y("PODCAST_SERIES", "queueType");
                    break;
                case 6:
                    tw1Var.y("TV_SERIES", "queueType");
                    break;
                case 7:
                    tw1Var.y("VIDEO_PLAYLIST", "queueType");
                    break;
                case 8:
                    tw1Var.y("LIVE_TV", "queueType");
                    break;
                case 9:
                    tw1Var.y("MOVIE", "queueType");
                    break;
            }
            if (!TextUtils.isEmpty(this.U)) {
                tw1Var.y(this.U, "name");
            }
            nd2 nd2Var = this.V;
            if (nd2Var != null) {
                tw1Var.y(nd2Var.d(), "containerMetadata");
            }
            Integer numValueOf = Integer.valueOf(this.W);
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                if (iIntValue == 0) {
                    str = "REPEAT_OFF";
                } else if (iIntValue == 1) {
                    str = "REPEAT_ALL";
                } else if (iIntValue == 2) {
                    str = "REPEAT_SINGLE";
                } else if (iIntValue == 3) {
                    str = "REPEAT_ALL_AND_SHUFFLE";
                }
                if (str != null) {
                    tw1Var.y(str, "repeatMode");
                }
                list = this.X;
                if (list != null && !list.isEmpty()) {
                    rw1Var = new rw1();
                    it = this.X.iterator();
                    while (it.hasNext()) {
                        rw1Var.put(((pd2) it.next()).e());
                    }
                    tw1Var.y(rw1Var, "items");
                }
                tw1Var.y(Integer.valueOf(this.Y), "startIndex");
                j = this.Z;
                if (j != -1) {
                    Pattern pattern = z50.a;
                    tw1Var.y(Double.valueOf(j / 1000.0d), "startTime");
                }
                tw1Var.z("shuffle", this.a0);
                return tw1Var;
            }
            str = null;
            if (str != null) {
                tw1Var.y(str, "repeatMode");
            }
            list = this.X;
            if (list != null) {
                rw1Var = new rw1();
                it = this.X.iterator();
                while (it.hasNext()) {
                    rw1Var.put(((pd2) it.next()).e());
                }
                tw1Var.y(rw1Var, "items");
            }
            tw1Var.y(Integer.valueOf(this.Y), "startIndex");
            j = this.Z;
            if (j != -1) {
                Pattern pattern2 = z50.a;
                tw1Var.y(Double.valueOf(j / 1000.0d), "startTime");
            }
            tw1Var.z("shuffle", this.a0);
        } catch (sw1 unused) {
        }
        return tw1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof od2)) {
            return false;
        }
        od2 od2Var = (od2) obj;
        return TextUtils.equals(this.R, od2Var.R) && TextUtils.equals(this.S, od2Var.S) && this.T == od2Var.T && TextUtils.equals(this.U, od2Var.U) && ga5.a(this.V, od2Var.V) && this.W == od2Var.W && ga5.a(this.X, od2Var.X) && this.Y == od2Var.Y && this.Z == od2Var.Z && this.a0 == od2Var.a0;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.R, this.S, Integer.valueOf(this.T), this.U, this.V, Integer.valueOf(this.W), this.X, Integer.valueOf(this.Y), Long.valueOf(this.Z), Boolean.valueOf(this.a0)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.l(parcel, 2, this.R);
        a66.l(parcel, 3, this.S);
        int i2 = this.T;
        a66.r(parcel, 4, 4);
        parcel.writeInt(i2);
        a66.l(parcel, 5, this.U);
        a66.k(parcel, 6, this.V, i);
        int i3 = this.W;
        a66.r(parcel, 7, 4);
        parcel.writeInt(i3);
        List list = this.X;
        a66.o(parcel, 8, list == null ? null : Collections.unmodifiableList(list));
        int i4 = this.Y;
        a66.r(parcel, 9, 4);
        parcel.writeInt(i4);
        long j = this.Z;
        a66.r(parcel, 10, 8);
        parcel.writeLong(j);
        boolean z = this.a0;
        a66.r(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        a66.q(iP, parcel);
    }
}
