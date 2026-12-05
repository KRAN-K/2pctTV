package defpackage;

import android.graphics.Bitmap;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.clipbox.player.R;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.scraper.Subtitle;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pg0 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ pg0(r74 r74Var, qg0 qg0Var, AtomicBoolean atomicBoolean, rg0 rg0Var, AtomicBoolean atomicBoolean2) {
        this.R = 0;
        this.S = r74Var;
        this.T = qg0Var;
        this.U = atomicBoolean;
        this.W = rg0Var;
        this.V = atomicBoolean2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:159:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:214:0x0388  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:214:0x0388, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        boolean z;
        String strM0;
        List<Subtitle> subtitles;
        String strM1;
        List<Subtitle> subtitles2;
        int i = 0;
        int i2 = -1;
        int i3 = 1;
        switch (this.R) {
            case 0:
                ((qg0) this.T).run().a(new p7((r74) this.S, (AtomicBoolean) this.U, (rg0) this.W, (AtomicBoolean) this.V, 4), qv0.R);
                return;
            case 1:
                AudioTrack audioTrack = (AudioTrack) this.S;
                fk fkVar = (fk) this.T;
                Handler handler = (Handler) this.U;
                jv5 jv5Var = (jv5) this.V;
                dg0 dg0Var = (dg0) this.W;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (fkVar != null && handler.getLooper().getThread().isAlive()) {
                        handler.post(new g(fkVar, jv5Var, 21));
                    }
                    dg0Var.c();
                    synchronized (np0.m0) {
                        try {
                            int i4 = np0.o0 - 1;
                            np0.o0 = i4;
                            if (i4 == 0) {
                                np0.n0.shutdown();
                                np0.n0 = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return;
                } catch (Throwable th2) {
                    if (fkVar != null && handler.getLooper().getThread().isAlive()) {
                        handler.post(new g(fkVar, jv5Var, 21));
                    }
                    dg0Var.c();
                    synchronized (np0.m0) {
                        try {
                            int i5 = np0.o0 - 1;
                            np0.o0 = i5;
                            if (i5 == 0) {
                                np0.n0.shutdown();
                                np0.n0 = null;
                            }
                            throw th2;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            case 2:
                fw0 fw0Var = (fw0) this.S;
                AtomicInteger atomicInteger = (AtomicInteger) this.T;
                ArrayList arrayList = (ArrayList) this.U;
                ArrayList arrayList2 = (ArrayList) this.V;
                qb4 qb4Var = (qb4) this.W;
                if (atomicInteger.incrementAndGet() == arrayList.size()) {
                    uh2 uh2Var = (uh2) fw0Var.V;
                    ArrayList arrayList3 = new ArrayList();
                    int i6 = 0;
                    while (i6 < arrayList2.size()) {
                        s42 s42Var = (s42) arrayList2.get(i6);
                        if (s42Var != null) {
                            try {
                                bitmap = (Bitmap) dc6.c(s42Var);
                            } catch (CancellationException | ExecutionException e) {
                                synchronized (qi5.a) {
                                    qi5.a("Failed to get bitmap", e);
                                    break;
                                }
                                bitmap = null;
                            }
                        } else {
                            bitmap = null;
                        }
                        tc2 tc2Var = (tc2) arrayList.get(i6);
                        int i7 = h22.a;
                        String str = tc2Var.a.equals("") ? null : tc2Var.a;
                        bd2 bd2Var = tc2Var.d;
                        Bitmap bitmap2 = bitmap != null ? bitmap : null;
                        Bundle bundle = bd2Var.I;
                        CharSequence charSequence4 = bd2Var.a;
                        Integer num = bd2Var.H;
                        int i8 = i3;
                        Integer num2 = bd2Var.p;
                        int i9 = i;
                        if (bundle != null) {
                            bundle = new Bundle(bundle);
                        }
                        int i10 = (num2 == null || num2.intValue() == i2) ? i9 : i8;
                        int i11 = num != null ? i8 : i9;
                        if (i10 != 0 || i11 != 0) {
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            if (i10 != 0) {
                                num2.getClass();
                                bundle.putLong("android.media.extra.BT_FOLDER_TYPE", h22.a(num2.intValue()));
                            }
                            if (i11 != 0) {
                                num.getClass();
                                bundle.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num.intValue());
                            }
                        }
                        CharSequence charSequence5 = bd2Var.e;
                        if (charSequence5 != null) {
                            CharSequence charSequence6 = bd2Var.f;
                            charSequence = bd2Var.g;
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            bundle.putCharSequence("androidx.media3.mediadescriptioncompat.title", charSequence4);
                            charSequence2 = charSequence6;
                        } else {
                            int i12 = 3;
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            int i13 = i9;
                            int i14 = i13;
                            while (true) {
                                int i15 = 2;
                                if (i13 < i12) {
                                    String[] strArr = ed2.U;
                                    if (i14 < strArr.length) {
                                        int i16 = i14 + 1;
                                        String str2 = strArr[i14];
                                        str2.getClass();
                                        switch (str2.hashCode()) {
                                            case -1853648227:
                                                if (!str2.equals("android.media.metadata.ARTIST")) {
                                                    i15 = -1;
                                                } else {
                                                    i15 = i9;
                                                }
                                                break;
                                            case -1224124471:
                                                if (!str2.equals("android.media.metadata.WRITER")) {
                                                    i15 = -1;
                                                } else {
                                                    i15 = i8;
                                                }
                                                break;
                                            case 1684534006:
                                                if (!str2.equals("android.media.metadata.COMPOSER")) {
                                                    i15 = -1;
                                                }
                                                break;
                                            case 1879671865:
                                                if (!str2.equals("android.media.metadata.ALBUM")) {
                                                    i15 = -1;
                                                } else {
                                                    i15 = 3;
                                                }
                                                break;
                                            case 1897146402:
                                                if (!str2.equals("android.media.metadata.TITLE")) {
                                                    i15 = -1;
                                                } else {
                                                    i15 = 4;
                                                }
                                                break;
                                            case 1965214221:
                                                if (!str2.equals("android.media.metadata.ALBUM_ARTIST")) {
                                                    i15 = -1;
                                                } else {
                                                    i15 = 5;
                                                }
                                                break;
                                            default:
                                                i15 = -1;
                                                break;
                                        }
                                        switch (i15) {
                                            case 0:
                                                charSequence3 = bd2Var.b;
                                                break;
                                            case 1:
                                                charSequence3 = bd2Var.z;
                                                break;
                                            case 2:
                                                charSequence3 = bd2Var.A;
                                                break;
                                            case 3:
                                                charSequence3 = bd2Var.c;
                                                break;
                                            case 4:
                                                charSequence3 = charSequence4;
                                                break;
                                            case 5:
                                                charSequence3 = bd2Var.d;
                                                break;
                                            default:
                                                charSequence3 = null;
                                                break;
                                        }
                                        if (!TextUtils.isEmpty(charSequence3)) {
                                            charSequenceArr[i13] = charSequence3;
                                            i13++;
                                        }
                                        i14 = i16;
                                        i12 = 3;
                                    }
                                }
                            }
                            charSequence5 = charSequenceArr[i9];
                            CharSequence charSequence7 = charSequenceArr[i8];
                            charSequence = charSequenceArr[2];
                            charSequence2 = charSequence7;
                        }
                        arrayList3.add(new wg2(new dc2(str, charSequence5, charSequence2, charSequence, bitmap2, bd2Var.m, bundle, tc2Var.f.a), i6 == -1 ? -1L : i6));
                        i6++;
                        i2 = -1;
                        i3 = i8;
                        i = i9;
                        break;
                    }
                    int i17 = i;
                    if (lw4.a >= 21) {
                        uh2.S(uh2Var.l, arrayList3);
                        return;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Parcel parcelObtain = Parcel.obtain();
                    int i18 = i17;
                    while (i18 < arrayList3.size()) {
                        try {
                            Parcelable parcelable = (Parcelable) arrayList3.get(i18);
                            int i19 = i17;
                            parcelObtain.writeParcelable(parcelable, i19);
                            if (parcelObtain.dataSize() >= 262144) {
                                parcelObtain.recycle();
                                if (arrayList4.size() != qb4Var.getWindowCount()) {
                                    qi5.f("Sending " + arrayList4.size() + " items out of " + qb4Var.getWindowCount());
                                }
                                uh2.S(uh2Var.l, arrayList4);
                                return;
                            }
                            arrayList4.add(parcelable);
                            i18++;
                            i17 = i19;
                        } catch (Throwable th4) {
                            parcelObtain.recycle();
                            throw th4;
                        }
                    }
                    parcelObtain.recycle();
                    if (arrayList4.size() != qb4Var.getWindowCount()) {
                        qi5.f("Sending " + arrayList4.size() + " items out of " + qb4Var.getWindowCount());
                    }
                    uh2.S(uh2Var.l, arrayList4);
                    return;
                }
                return;
            default:
                PlayerActivity playerActivity = (PlayerActivity) this.S;
                Subtitle subtitle = (Subtitle) this.T;
                yh3 yh3Var = (yh3) this.U;
                StreamSource streamSource = (StreamSource) this.V;
                String str3 = (String) this.W;
                mi3 mi3Var = PlayerActivity.b9;
                ArrayList arrayList5 = playerActivity.C0;
                int size = arrayList5.size();
                int i20 = 0;
                int i21 = 0;
                while (true) {
                    if (i21 < size) {
                        Object obj = arrayList5.get(i21);
                        i21++;
                        if (!xv1.a(((StreamSource) obj).getUrl(), streamSource.getUrl())) {
                            i20++;
                        }
                    } else {
                        i20 = -1;
                    }
                }
                if (i20 != -1) {
                    StreamSource streamSource2 = (StreamSource) arrayList5.get(i20);
                    List<Subtitle> subtitles3 = streamSource2.getSubtitles();
                    if (subtitles3 == null || !subtitles3.isEmpty()) {
                        Iterator<T> it = subtitles3.iterator();
                        while (it.hasNext()) {
                            if (xv1.a(((Subtitle) it.next()).getUrl(), str3)) {
                                return;
                            }
                        }
                    }
                    StreamSource streamSourceCopy$default = StreamSource.copy$default(streamSource2, null, null, null, null, null, ic0.j0(streamSource2.getSubtitles(), subtitle), 0, 95, null);
                    arrayList5.set(i20, streamSourceCopy$default);
                    if (playerActivity.D1 == i20) {
                        StreamSource streamSource3 = playerActivity.D0;
                        if (xv1.a(streamSource3 != null ? streamSource3.getUrl() : null, streamSource2.getUrl())) {
                            j93 j93Var = j93.a;
                            boolean z2 = j93.v(playerActivity).getBoolean("auto_enable_subtitles", true);
                            String strU1 = playerActivity.u1();
                            StreamSource streamSource4 = playerActivity.D0;
                            boolean z3 = (streamSource4 == null || (subtitles2 = streamSource4.getSubtitles()) == null || !(subtitles2.isEmpty() ^ true)) ? false : true;
                            StreamSource streamSource5 = playerActivity.D0;
                            if (streamSource5 == null || (subtitles = streamSource5.getSubtitles()) == null || subtitles.isEmpty()) {
                                z = false;
                            } else {
                                Iterator<T> it2 = subtitles.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        String strM2 = playerActivity.M0(((Subtitle) it2.next()).getLanguage());
                                        if ((strM2 == null || (strM1 = playerActivity.M0(strU1)) == null) ? false : strM2.equals(strM1)) {
                                            z = true;
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                            String strM3 = playerActivity.M0((String) yh3Var.R);
                            boolean zEquals = (strM3 == null || (strM0 = playerActivity.M0(strU1)) == null) ? false : strM3.equals(strM0);
                            playerActivity.D0 = streamSourceCopy$default;
                            String str4 = playerActivity.F7;
                            if (str4 != null) {
                                playerActivity.q0(str4, false);
                            }
                            if (z2) {
                                if (!z3 || (!z && zEquals)) {
                                    tz3 tz3Var = playerActivity.v5;
                                    if (tz3Var == null || !tz3Var.a()) {
                                        g71 g71Var = playerActivity.t0;
                                        long jP0 = g71Var != null ? g71Var.P0() : 0L;
                                        if (jP0 >= 2000) {
                                            String string = playerActivity.getString(R.string.subtitle_found_late, PlayerActivity.w2(subtitle.getLanguage()));
                                            xv1.e(string, "getString(...)");
                                            df6.p(playerActivity, string, true);
                                            return;
                                        } else {
                                            if (playerActivity.q2()) {
                                                playerActivity.D2(subtitle.getUrl(), subtitle.getLanguage(), PlayerActivity.w2(subtitle.getLanguage()));
                                                return;
                                            }
                                            Long lValueOf = jP0 > 1000 ? Long.valueOf(jP0) : null;
                                            playerActivity.R1 = lValueOf != null ? lValueOf.longValue() : 0L;
                                            playerActivity.m3(streamSourceCopy$default);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ pg0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
        this.V = obj4;
        this.W = obj5;
    }
}
