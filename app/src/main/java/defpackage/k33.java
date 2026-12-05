package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.google.ads.interactivemedia.v3.impl.data.zzck;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class k33 implements qz2 {
    public final /* synthetic */ PlayerActivity R;
    public final /* synthetic */ g71 S;

    public k33(PlayerActivity playerActivity, g71 g71Var) {
        this.R = playerActivity;
        this.S = g71Var;
    }

    @Override // defpackage.qz2
    public final void onCues(il0 il0Var) {
        xv1.f(il0Var, "cues");
    }

    @Override // defpackage.qz2
    public final void onIsPlayingChanged(boolean z) {
        k9 k9Var;
        PlayerActivity playerActivity = this.R;
        if (z && ((k9Var = playerActivity.b7) == null || !k9Var.isShowing())) {
            tz3 tz3Var = playerActivity.c7;
            if (tz3Var != null) {
                tz3Var.d(null);
            }
            playerActivity.c7 = null;
        }
        if (z) {
            playerActivity.S3 = false;
        }
        if (z && playerActivity.X1) {
            playerActivity.V3(3500L);
        }
        mi3 mi3Var = PlayerActivity.b9;
        playerActivity.N5();
        playerActivity.M5();
        playerActivity.J3();
    }

    @Override // defpackage.qz2
    public final void onPlayWhenReadyChanged(boolean z, int i) {
        PlayerActivity playerActivity = this.R;
        if (!playerActivity.P2 || playerActivity.s0 || playerActivity.isFinishing() || playerActivity.isDestroyed() || playerActivity.q2()) {
            return;
        }
        playerActivity.r0 = z;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x02de A[PHI: r13
  0x02de: PHI (r13v5 h81) = (r13v4 h81), (r13v7 h81) binds: [B:155:0x02a4, B:165:0x02db] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.qz2
    public final void onPlaybackStateChanged(int i) {
        StreamSource streamSource;
        MovieInfo movieInfo;
        long j;
        Object obj;
        Object obj2;
        String provider;
        g71 g71Var;
        StreamSource streamSource2;
        String url;
        String provider2;
        String url2;
        a63 a63Var;
        long j2;
        long j3 = 0;
        if (i != 3) {
            if (i == 4) {
                PlayerActivity playerActivity = this.R;
                mi3 mi3Var = PlayerActivity.b9;
                String str = playerActivity.T1;
                if (str != null) {
                    j93 j93Var = j93.a;
                    j93.n(playerActivity, str);
                }
                this.R.G4();
                this.R.o0();
            }
            j = 0;
        } else {
            PlayerActivity playerActivity2 = this.R;
            g71 g71Var2 = this.S;
            if (!playerActivity2.p2 && !playerActivity2.q2() && playerActivity2.M4 != playerActivity2.p4) {
                MovieInfo movieInfo2 = playerActivity2.c3;
                String type = movieInfo2 != null ? movieInfo2.getType() : null;
                if (xv1.a(type, "movie") || xv1.a(type, "tv")) {
                    long duration = g71Var2.getDuration();
                    if (duration != -9223372036854775807L && duration > 0 && duration < 20000) {
                        playerActivity2.M4 = playerActivity2.p4;
                        StreamSource streamSource3 = playerActivity2.D0;
                        if (streamSource3 != null) {
                            streamSource3.getProvider();
                        }
                        g71Var2.Z(false);
                        StreamSource streamSource4 = playerActivity2.D0;
                        if (streamSource4 != null && (url2 = streamSource4.getUrl()) != null && oc0.H(playerActivity2.a1, new hp(url2, 7)) && (a63Var = playerActivity2.G0) != null) {
                            a63Var.invoke();
                        }
                        playerActivity2.D5("placeholder-clip");
                        return;
                    }
                }
            }
            PlayerActivity playerActivity3 = this.R;
            v03 v03Var = playerActivity3.y3;
            Object systemService = playerActivity3.getSystemService("audio");
            xv1.d(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager audioManager = (AudioManager) systemService;
            if (Build.VERSION.SDK_INT < 26) {
                try {
                    audioManager.requestAudioFocus(v03Var, 3, 1);
                } catch (Throwable th) {
                    o56.a(th);
                }
            } else if (playerActivity3.w3 == null) {
                AudioFocusRequest audioFocusRequestBuild = uz1.j().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build()).setWillPauseWhenDucked(false).setOnAudioFocusChangeListener(v03Var).build();
                playerActivity3.w3 = audioFocusRequestBuild;
                try {
                    audioManager.requestAudioFocus(audioFocusRequestBuild);
                } catch (Throwable th2) {
                    o56.a(th2);
                }
            }
            PlayerActivity playerActivity4 = this.R;
            long j4 = playerActivity4.X4;
            kg kgVar = playerActivity4.R4;
            tz3 tz3Var = playerActivity4.T4;
            if (tz3Var != null) {
                tz3Var.d(null);
            }
            long j5 = playerActivity4.Q4;
            playerActivity4.Q4 = 0L;
            if (j5 != 0 && playerActivity4.L1()) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - j5 >= 1000) {
                    kgVar.addLast(Long.valueOf(jElapsedRealtime));
                    while (!kgVar.isEmpty()) {
                        if (!kgVar.isEmpty()) {
                            if (jElapsedRealtime - ((Number) kgVar.S[kgVar.R]).longValue() <= j4) {
                                break;
                            } else {
                                kgVar.removeFirst();
                            }
                        } else {
                            throw new NoSuchElementException("ArrayDeque is empty.");
                        }
                    }
                    int i2 = kgVar.T;
                    if (i2 >= playerActivity4.W4) {
                        playerActivity4.K1(i2 + " stalls in " + (j4 / ((long) 1000)) + "s", false);
                    }
                }
            }
            tz3 tz3Var2 = this.R.n4;
            if (tz3Var2 != null) {
                tz3Var2.d(null);
            }
            tz3 tz3Var3 = this.R.G2;
            if (tz3Var3 != null) {
                tz3Var3.d(null);
            }
            this.R.m2();
            PlayerActivity playerActivity5 = this.R;
            if (!playerActivity5.l1) {
                playerActivity5.l1 = true;
                SystemClock.uptimeMillis();
                StreamSource streamSource5 = this.R.D0;
                if (streamSource5 != null) {
                    streamSource5.getProvider();
                }
                if (this.R.k1 > 0) {
                    SystemClock.elapsedRealtime();
                }
                this.S.getDuration();
            }
            PlayerActivity playerActivity6 = this.R;
            playerActivity6.p2 = true;
            playerActivity6.q2 = true;
            PlayerActivity playerActivity7 = this.R;
            StreamSource streamSource6 = playerActivity7.D0;
            if (streamSource6 != null && !xv1.a(playerActivity7.r6, streamSource6.getUrl())) {
                tz3 tz3Var4 = playerActivity7.s6;
                if (tz3Var4 != null) {
                    tz3Var4.d(null);
                }
                playerActivity7.r6 = streamSource6.getUrl();
                playerActivity7.t6 = j21.R;
                playerActivity7.u6 = false;
                playerActivity7.v6 = false;
                playerActivity7.x6 = false;
                playerActivity7.D6 = 0;
                if (!playerActivity7.q2() && playerActivity7.g2 == null && mj3.d(playerActivity7).N) {
                    j93 j93Var2 = j93.a;
                    if (j93.v(playerActivity7).getBoolean("data_saver", false)) {
                        playerActivity7.u6 = true;
                    } else {
                        playerActivity7.s6 = l46.c(pi5.a(playerActivity7), null, new j3(playerActivity7, playerActivity7.getApplicationContext(), streamSource6, null, 15), 3);
                    }
                }
            }
            if (this.R.r3() != null) {
                this.R.W6 = true;
            }
            PlayerActivity playerActivity8 = this.R;
            if (playerActivity8.x2 == 0 && playerActivity8.s2 > 0) {
                playerActivity8.x2 = System.currentTimeMillis() - this.R.s2;
            }
            PlayerActivity playerActivity9 = this.R;
            StreamSource streamSource7 = playerActivity9.D0;
            if (streamSource7 != null && (provider2 = streamSource7.getProvider()) != null && !PlayerActivity.s2(provider2)) {
                playerActivity9.F1 = provider2;
            }
            PlayerActivity playerActivity10 = this.R;
            if (playerActivity10.e1 == playerActivity10.p4 || (streamSource = playerActivity10.D0) == null || (movieInfo = playerActivity10.c3) == null) {
                j = 0;
            } else {
                ArrayList arrayList = playerActivity10.a1;
                int size = arrayList.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        j = j3;
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i3);
                    i3++;
                    j = j3;
                    if (xv1.a(((h81) obj).a.getUrl(), streamSource.getUrl())) {
                        break;
                    } else {
                        j3 = j;
                    }
                }
                h81 h81Var = (h81) obj;
                if (h81Var == null) {
                    ArrayList arrayList2 = playerActivity10.a1;
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size2) {
                            obj2 = null;
                            break;
                        }
                        obj2 = arrayList2.get(i4);
                        i4++;
                        h81 h81Var2 = (h81) obj2;
                        if (xv1.a(h81Var2.a.getUrl(), playerActivity10.d1) && xv1.a(h81Var2.a.getProvider(), streamSource.getProvider())) {
                            break;
                        }
                    }
                    h81Var = (h81) obj2;
                    if (h81Var != null) {
                        playerActivity10.e1 = playerActivity10.p4;
                        z81.a.C(playerActivity10, movieInfo, h81Var.a, PlayerActivity.J1(h81Var));
                    }
                } else {
                    playerActivity10.e1 = playerActivity10.p4;
                    z81.a.C(playerActivity10, movieInfo, h81Var.a, PlayerActivity.J1(h81Var));
                }
            }
            PlayerActivity playerActivity11 = this.R;
            StreamSource streamSource8 = playerActivity11.D0;
            if (xv1.a(streamSource8 != null ? streamSource8.getProvider() : null, "VidZee") && playerActivity11.L4 != playerActivity11.p4) {
                playerActivity11.L4 = playerActivity11.p4;
                MovieInfo movieInfo3 = playerActivity11.c3;
                if (movieInfo3 != null) {
                    MovieInfo movieInfo4 = xv1.a(movieInfo3.getType(), "movie") ? movieInfo3 : null;
                    if (movieInfo4 != null) {
                        g71 g71Var3 = playerActivity11.t0;
                        long duration2 = g71Var3 != null ? g71Var3.getDuration() : j;
                        Long lValueOf = Long.valueOf(duration2);
                        if (duration2 <= j) {
                            lValueOf = null;
                        }
                        if (lValueOf != null) {
                            l46.c(pi5.a(playerActivity11), null, new j23(movieInfo4, playerActivity11.p4, playerActivity11, (int) (lValueOf.longValue() / 60000), null), 3);
                        }
                    }
                }
            }
            PlayerActivity.M(this.R);
            this.R.N5();
            this.R.O5();
            this.R.Q5();
            PlayerActivity playerActivity12 = this.R;
            if (!playerActivity12.r2) {
                playerActivity12.r2 = true;
                playerActivity12.G4();
            }
            this.R.N2();
            this.R.M5();
            PlayerActivity playerActivity13 = this.R;
            if (playerActivity13.F7 != null && !playerActivity13.Z5 && playerActivity13.N1 && (streamSource2 = playerActivity13.D0) != null && (url = streamSource2.getUrl()) != null && !url.equals(playerActivity13.K1)) {
                g71 g71Var4 = playerActivity13.t0;
                long duration3 = g71Var4 != null ? g71Var4.getDuration() : j;
                if (duration3 > j) {
                    long j6 = playerActivity13.L1;
                    playerActivity13.K1 = url;
                    if (j6 <= j || Math.abs(duration3 - j6) <= 1500) {
                        playerActivity13.L1 = duration3;
                        playerActivity13.T3();
                    } else {
                        playerActivity13.T3();
                        playerActivity13.i8 = false;
                        playerActivity13.L1 = duration3;
                        playerActivity13.O1 = true;
                        playerActivity13.f5();
                    }
                }
            }
            PlayerActivity.Q(this.R);
            this.R.f5();
            b34 b34Var = this.R.K7;
            if (b34Var != null && b34Var.f() && (g71Var = this.R.t0) != null && !g71Var.G0().B.contains(3)) {
                qs0 qs0Var = (qs0) g71Var.G0();
                qs0Var.getClass();
                ps0 ps0Var = new ps0(qs0Var);
                ps0Var.m(3, true);
                g71Var.O(new qs0(ps0Var));
            }
            PlayerActivity playerActivity14 = this.R;
            playerActivity14.B2 = -1L;
            StreamSource streamSource9 = playerActivity14.D0;
            if (streamSource9 != null && (provider = streamSource9.getProvider()) != null && c24.w(provider, "Videasy", true)) {
                PlayerActivity playerActivity15 = this.R;
                if (!playerActivity15.Z1.contains(Integer.valueOf(playerActivity15.p4))) {
                    PlayerActivity playerActivity16 = this.R;
                    playerActivity16.Z1.add(Integer.valueOf(playerActivity16.p4));
                    new Handler(Looper.getMainLooper()).postDelayed(new e03(this.R.p4, this.R), 4000L);
                }
            }
        }
        boolean z = i == 2;
        if (z) {
            PlayerActivity playerActivity17 = this.R;
            mi3 mi3Var2 = PlayerActivity.b9;
            if (playerActivity17.L1() && playerActivity17.Q4 <= j) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                if (jElapsedRealtime2 - playerActivity17.O4 >= 2500) {
                    playerActivity17.Q4 = jElapsedRealtime2;
                    tz3 tz3Var5 = playerActivity17.T4;
                    if (tz3Var5 != null) {
                        tz3Var5.d(null);
                    }
                    int i5 = playerActivity17.p4;
                    StreamSource streamSource10 = playerActivity17.D0;
                    playerActivity17.T4 = l46.c(pi5.a(playerActivity17), null, new m23(playerActivity17, i5, streamSource10 != null ? streamSource10.getUrl() : null, (qj0) null), 3);
                }
            }
        }
        if (!z) {
            tz3 tz3Var6 = this.R.F2;
            if (tz3Var6 != null) {
                tz3Var6.d(null);
            }
            PlayerActivity playerActivity18 = this.R;
            playerActivity18.F2 = null;
            c5 c5Var = playerActivity18.q0;
            if (c5Var == null) {
                xv1.q("binding");
                throw null;
            }
            if (c5Var.N.getVisibility() != 0) {
                c5 c5Var2 = this.R.q0;
                if (c5Var2 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var2.K.setVisibility(8);
            }
            c5 c5Var3 = this.R.q0;
            if (c5Var3 != null) {
                c5Var3.g.setVisibility(8);
                return;
            } else {
                xv1.q("binding");
                throw null;
            }
        }
        c5 c5Var4 = this.R.q0;
        if (c5Var4 == null) {
            xv1.q("binding");
            throw null;
        }
        c5Var4.K.setVisibility(0);
        c5 c5Var5 = this.R.q0;
        if (c5Var5 == null) {
            xv1.q("binding");
            throw null;
        }
        if (c5Var5.N.getVisibility() != 0) {
            c5 c5Var6 = this.R.q0;
            if (c5Var6 == null) {
                xv1.q("binding");
                throw null;
            }
            c5Var6.g.setVisibility(0);
        }
        PlayerActivity playerActivity19 = this.R;
        if (playerActivity19.F2 == null) {
            if (playerActivity19.p2) {
                j2 = 15000;
            } else {
                j2 = PlayerActivity.F(playerActivity19) ? this.R.V4 : 12000L;
            }
            PlayerActivity playerActivity20 = this.R;
            w22 w22VarA = pi5.a(playerActivity20);
            yr0 yr0Var = jw0.a;
            playerActivity20.F2 = l46.c(w22VarA, r72.a, new j33(this.R, j2, null), 2);
        }
    }

    @Override // defpackage.qz2
    public final void onPlayerError(ez2 ez2Var) {
        String provider;
        Object objA;
        String str;
        int i;
        ab2 ab2Var;
        String str2;
        xv1.f(ez2Var, "error");
        Iterator it = as3.i(ez2Var, jn1.h0).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        Throwable th = (Throwable) next;
        rp1 rp1Var = th instanceof rp1 ? (rp1) th : null;
        Object objValueOf = rp1Var != null ? Integer.valueOf(rp1Var.V) : null;
        StreamSource streamSource = this.R.D0;
        if (streamSource == null || (provider = streamSource.getProvider()) == null) {
            provider = zzck.UNKNOWN_CONTENT_TYPE;
        }
        String strA = ez2Var.a();
        String simpleName = th.getClass().getSimpleName();
        if (objValueOf == null) {
            objValueOf = "-";
        }
        String message = th.getMessage();
        StringBuilder sbT = t00.t("Player error on ", provider, ": errName=", strA, " root=");
        sbT.append(simpleName);
        sbT.append(" httpCode=");
        sbT.append(objValueOf);
        sbT.append(" msg=");
        sbT.append(message);
        Log.e("PlayerActivity", sbT.toString());
        rp1 rp1Var2 = th instanceof rp1 ? (rp1) th : null;
        if (rp1Var2 != null) {
            try {
                byte[] bArr = rp1Var2.X;
                xv1.e(bArr, "responseBody");
                objA = new String(bArr, u80.a);
            } catch (Throwable th2) {
                objA = o56.a(th2);
            }
            if (objA instanceof dm3) {
                objA = "";
            }
            Pattern patternCompile = Pattern.compile("<[^>]*>");
            xv1.e(patternCompile, "compile(...)");
            String strReplaceAll = patternCompile.matcher((CharSequence) objA).replaceAll(" ");
            xv1.e(strReplaceAll, "replaceAll(...)");
            Pattern patternCompile2 = Pattern.compile("\\s+");
            xv1.e(patternCompile2, "compile(...)");
            String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll(" ");
            xv1.e(strReplaceAll2, "replaceAll(...)");
            String strM0 = c24.m0(120, c24.p0(strReplaceAll2).toString());
            String host = rp1Var2.T.a.getHost();
            String path = rp1Var2.T.a.getPath();
            String strN0 = path != null ? c24.n0(48, path) : null;
            List list = (List) rp1Var2.W.get("server");
            if (list == null || (str = (String) ic0.V(list)) == null) {
                List list2 = (List) rp1Var2.W.get("Server");
                str = list2 != null ? (String) ic0.V(list2) : null;
                if (str == null) {
                    str = "?";
                }
            }
            StringBuilder sbT2 = t00.t("  refused: ", host, strN0, " server=", str);
            sbT2.append(" said='");
            sbT2.append(strM0);
            sbT2.append("'");
            Log.e("PlayerActivity", sbT2.toString());
        }
        PlayerActivity playerActivity = this.R;
        if (playerActivity.I2 != playerActivity.p4) {
            return;
        }
        PlayerActivity playerActivity2 = this.R;
        StreamSource streamSource2 = playerActivity2.D0;
        if (streamSource2 != null && (ab2Var = (ab2) as3.g(as3.e(as3.i(ez2Var, jn1.j0), jn1.i0))) != null && (str2 = ab2Var.R) != null && k24.u(str2, "audio/", false)) {
            ConcurrentHashMap.KeySetView keySetView = dz2.b;
            if (str2.equals("audio/eac3-joc")) {
                keySetView.add("audio/eac3");
            }
            if (keySetView.add(str2)) {
                streamSource2.getProvider();
                bz2.a.b(cd2.B("audio decoder for ", str2, " would not start: replaying ", streamSource2.getProvider(), " without it"));
                g71 g71Var = playerActivity2.t0;
                if (g71Var != null) {
                    long jP0 = g71Var.P0();
                    Long lValueOf = jP0 > 1000 ? Long.valueOf(jP0) : null;
                    if (lValueOf != null) {
                        playerActivity2.R1 = lValueOf.longValue();
                    }
                }
                playerActivity2.q3(streamSource2, playerActivity2.o4);
                return;
            }
        }
        int i2 = ez2Var.R;
        boolean z = i2 == 2001 || i2 == 2002;
        PlayerActivity playerActivity3 = this.R;
        StreamSource streamSource3 = playerActivity3.D0;
        if (playerActivity3.p2 && z && !playerActivity3.q2() && streamSource3 != null && this.R.f1.add(streamSource3.getUrl())) {
            g71 g71Var2 = this.R.t0;
            long jP1 = g71Var2 != null ? g71Var2.P0() : 0L;
            PlayerActivity playerActivity4 = this.R;
            playerActivity4.p2 = false;
            playerActivity4.q2 = false;
            if (jP1 > 1000) {
                this.R.R1 = jP1;
            }
            l46.c(pi5.a(this.R), null, new wb(this.R.p4, this.R, streamSource3, (qj0) null), 3);
            return;
        }
        PlayerActivity playerActivity5 = this.R;
        if (playerActivity5.p2) {
            g71 g71Var3 = playerActivity5.t0;
            if (g71Var3 != null) {
                g71Var3.P0();
            }
            PlayerActivity playerActivity6 = this.R;
            playerActivity6.p2 = false;
            playerActivity6.q2 = false;
        }
        PlayerActivity playerActivity7 = this.R;
        StreamSource streamSource4 = playerActivity7.D0;
        if (streamSource4 == null || (((i = ez2Var.R) != 3003 && i != 3002) || k24.n(streamSource4.getType(), "Dash") || !playerActivity7.w0.add(streamSource4.getUrl()))) {
            this.R.D5("player-error");
            return;
        }
        String str3 = k24.n(streamSource4.getType(), "Hls") ? "Mp4" : "Hls";
        streamSource4.getProvider();
        playerActivity7.q3(StreamSource.copy$default(streamSource4, null, null, null, str3, null, null, 0, 119, null), playerActivity7.o4);
    }

    @Override // defpackage.qz2
    public final void onPositionDiscontinuity(rz2 rz2Var, rz2 rz2Var2, int i) {
        if (i == 1) {
            this.R.z5 = SystemClock.elapsedRealtime();
        }
        if (i == 1) {
            b34 b34Var = this.R.K7;
            if (b34Var != null) {
                b34Var.g();
            }
            this.R.O4 = SystemClock.elapsedRealtime();
        }
        if (i == 1 || i == 2) {
            nj njVar = this.R.N7;
            long j = rz2Var2.f;
            synchronized (njVar.a) {
                njVar.e = Long.MIN_VALUE;
                njVar.c = j;
                njVar.d = SystemClock.uptimeMillis();
            }
        }
        if (i != 1 || Math.abs(rz2Var2.f - rz2Var.f) <= 20000) {
            return;
        }
        this.R.A8 = false;
    }

    @Override // defpackage.qz2
    public final void onTrackSelectionParametersChanged(jj4 jj4Var) {
        xv1.f(jj4Var, "parameters");
        this.R.O4 = SystemClock.elapsedRealtime();
    }

    @Override // defpackage.qz2
    public final void onTracksChanged(mj4 mj4Var) {
        mc1 mc1VarA;
        String strJ;
        String strJ0;
        Object next;
        mc1 mc1VarA2;
        Object next2;
        String url;
        g71 g71Var;
        xv1.f(mj4Var, "tracks");
        PlayerActivity playerActivity = this.R;
        HashSet hashSet = playerActivity.l6;
        mi3 mi3Var = PlayerActivity.b9;
        playerActivity.i3();
        b34 b34Var = playerActivity.K7;
        if (b34Var != null && b34Var.f() && (g71Var = playerActivity.t0) != null && !g71Var.G0().B.contains(3)) {
            qs0 qs0Var = (qs0) g71Var.G0();
            qs0Var.getClass();
            ps0 ps0Var = new ps0(qs0Var);
            ps0Var.m(3, true);
            g71Var.O(new qs0(ps0Var));
        }
        if (playerActivity.x3()) {
            StreamSource streamSource = playerActivity.D0;
            if (!ic0.N(hashSet, streamSource != null ? streamSource.getUrl() : null)) {
                StreamSource streamSource2 = playerActivity.D0;
                if (streamSource2 != null && (url = streamSource2.getUrl()) != null) {
                    hashSet.add(url);
                }
                g71 g71Var2 = playerActivity.t0;
                if (g71Var2 != null) {
                    qs0 qs0Var2 = (qs0) g71Var2.G0();
                    qs0Var2.getClass();
                    ps0 ps0Var2 = new ps0(qs0Var2);
                    ps0Var2.m(3, true);
                    g71Var2.O(new qs0(ps0Var2));
                }
            }
        }
        g71 g71Var3 = playerActivity.t0;
        if (g71Var3 != null) {
            StreamSource streamSource3 = playerActivity.D0;
            String strY2 = PlayerActivity.y2(streamSource3 != null ? streamSource3.getProvider() : null);
            if (strY2 != null) {
                Locale locale = Locale.US;
                String strJ2 = sc0.j(locale, "US", strY2, locale, "toLowerCase(...)");
                st1 st1Var = g71Var3.i0().a;
                xv1.e(st1Var, "getGroups(...)");
                ArrayList arrayList = new ArrayList();
                int size = st1Var.size();
                int i = 0;
                while (i < size) {
                    Object obj = st1Var.get(i);
                    i++;
                    lj4 lj4Var = (lj4) obj;
                    if (lj4Var.b.c == 1 && lj4Var.a > 0) {
                        arrayList.add(obj);
                    }
                }
                int size2 = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    i2 += ((lj4) obj2).a;
                }
                if (i2 >= 2) {
                    int size3 = arrayList.size();
                    int i4 = 0;
                    do {
                        if (i4 >= size3) {
                            mc1VarA2 = null;
                            break;
                        }
                        Object obj3 = arrayList.get(i4);
                        i4++;
                        lj4 lj4Var2 = (lj4) obj3;
                        Iterator it = q46.h(0, lj4Var2.a).iterator();
                        do {
                            lv1 lv1Var = (lv1) it;
                            if (!lv1Var.T) {
                                next2 = null;
                                break;
                            }
                            next2 = lv1Var.next();
                        } while (!lj4Var2.e[((Number) next2).intValue()]);
                        Integer num = (Integer) next2;
                        mc1VarA2 = num != null ? lj4Var2.a(num.intValue()) : null;
                    } while (mc1VarA2 == null);
                    if (mc1VarA2 == null || !playerActivity.I2(mc1VarA2, strJ2)) {
                        int size4 = arrayList.size();
                        int i5 = 0;
                        loop4: while (i5 < size4) {
                            Object obj4 = arrayList.get(i5);
                            i5++;
                            lj4 lj4Var3 = (lj4) obj4;
                            int i6 = lj4Var3.a;
                            for (int i7 = 0; i7 < i6; i7++) {
                                mc1 mc1VarA3 = lj4Var3.a(i7);
                                xv1.e(mc1VarA3, "getTrackFormat(...)");
                                if (playerActivity.I2(mc1VarA3, strJ2) && lj4Var3.c(i7)) {
                                    qs0 qs0Var3 = (qs0) g71Var3.G0();
                                    qs0Var3.getClass();
                                    ps0 ps0Var3 = new ps0(qs0Var3);
                                    ps0Var3.j(new fj4(lj4Var3.b, i7));
                                    g71Var3.O(new qs0(ps0Var3));
                                    String str = lj4Var3.a(i7).b;
                                    break loop4;
                                }
                            }
                        }
                    }
                }
            }
        }
        g71 g71Var4 = playerActivity.t0;
        if (g71Var4 != null && !playerActivity.M6) {
            st1 st1Var2 = g71Var4.i0().a;
            xv1.e(st1Var2, "getGroups(...)");
            ArrayList arrayList2 = new ArrayList();
            int size5 = st1Var2.size();
            int i8 = 0;
            while (i8 < size5) {
                Object obj5 = st1Var2.get(i8);
                i8++;
                lj4 lj4Var4 = (lj4) obj5;
                if (lj4Var4.b.c == 1 && lj4Var4.a > 0) {
                    arrayList2.add(obj5);
                }
            }
            int size6 = arrayList2.size();
            int i9 = 0;
            int i10 = 0;
            while (i10 < size6) {
                Object obj6 = arrayList2.get(i10);
                i10++;
                i9 += ((lj4) obj6).a;
            }
            if (i9 >= 2) {
                StreamSource streamSource4 = playerActivity.D0;
                String url2 = streamSource4 != null ? streamSource4.getUrl() : null;
                int i11 = 10;
                if (!xv1.a(playerActivity.N6, url2)) {
                    playerActivity.N6 = url2;
                    ArrayList arrayList3 = new ArrayList();
                    int size7 = arrayList2.size();
                    int i12 = 0;
                    while (i12 < size7) {
                        Object obj7 = arrayList2.get(i12);
                        i12++;
                        lj4 lj4Var5 = (lj4) obj7;
                        mv1 mv1VarH = q46.h(0, lj4Var5.a);
                        ArrayList arrayList4 = new ArrayList(kc0.B(mv1VarH, i11));
                        Iterator it2 = mv1VarH.iterator();
                        while (true) {
                            lv1 lv1Var2 = (lv1) it2;
                            if (lv1Var2.T) {
                                int iNextInt = lv1Var2.nextInt();
                                mc1 mc1VarA4 = lj4Var5.a(iNextInt);
                                xv1.e(mc1VarA4, "getTrackFormat(...)");
                                String str2 = mc1VarA4.b;
                                if (str2 == null) {
                                    str2 = "-";
                                }
                                String str3 = mc1VarA4.d;
                                if (str3 == null) {
                                    str3 = "-";
                                }
                                int i13 = size7;
                                int i14 = mc1VarA4.A;
                                String str4 = "";
                                String str5 = playerActivity.r2(mc1VarA4) ? "/commentary" : "";
                                int i15 = i12;
                                if (lj4Var5.e[iNextInt]) {
                                    str4 = "*";
                                }
                                arrayList4.add(str2 + "/" + str3 + "/" + i14 + "ch" + str5 + str4);
                                size7 = i13;
                                i12 = i15;
                            }
                        }
                        oc0.F(arrayList4, arrayList3);
                        i11 = 10;
                    }
                    ic0.a0(arrayList3, ", ", null, null, null, 62);
                }
                int size8 = arrayList2.size();
                int i16 = 0;
                do {
                    if (i16 >= size8) {
                        mc1VarA = null;
                        break;
                    }
                    Object obj8 = arrayList2.get(i16);
                    i16++;
                    lj4 lj4Var6 = (lj4) obj8;
                    Iterator it3 = q46.h(0, lj4Var6.a).iterator();
                    do {
                        lv1 lv1Var3 = (lv1) it3;
                        if (!lv1Var3.T) {
                            next = null;
                            break;
                        }
                        next = lv1Var3.next();
                    } while (!lj4Var6.e[((Number) next).intValue()]);
                    Integer num2 = (Integer) next;
                    mc1VarA = num2 != null ? lj4Var6.a(num2.intValue()) : null;
                } while (mc1VarA == null);
                if (mc1VarA != null && playerActivity.r2(mc1VarA)) {
                    String language = Locale.getDefault().getLanguage();
                    if (c24.J(language)) {
                        language = TranslateLanguage.ENGLISH;
                    }
                    StreamSource streamSource5 = playerActivity.D0;
                    String strY3 = PlayerActivity.y2(streamSource5 != null ? streamSource5.getProvider() : null);
                    if (strY3 != null) {
                        Locale locale2 = Locale.US;
                        strJ = sc0.j(locale2, "US", strY3, locale2, "toLowerCase(...)");
                    } else {
                        strJ = null;
                    }
                    String str6 = mc1VarA.d;
                    if (str6 != null) {
                        Locale locale3 = Locale.US;
                        strJ0 = c24.j0(sc0.j(locale3, "US", str6, locale3, "toLowerCase(...)"), '-');
                    } else {
                        strJ0 = null;
                    }
                    ArrayList arrayListI0 = ic0.i0(playerActivity.H0(strJ, language), jc0.w(strJ0));
                    ArrayList arrayList5 = new ArrayList();
                    int size9 = arrayList2.size();
                    int i17 = 0;
                    while (i17 < size9) {
                        Object obj9 = arrayList2.get(i17);
                        i17++;
                        lj4 lj4Var7 = (lj4) obj9;
                        mv1 mv1VarH2 = q46.h(0, lj4Var7.a);
                        ArrayList arrayList6 = new ArrayList(kc0.B(mv1VarH2, 10));
                        Iterator it4 = mv1VarH2.iterator();
                        while (true) {
                            lv1 lv1Var4 = (lv1) it4;
                            if (lv1Var4.T) {
                                arrayList6.add(new qw2(lj4Var7, Integer.valueOf(lv1Var4.nextInt())));
                            }
                        }
                        oc0.F(arrayList6, arrayList5);
                    }
                    ArrayList arrayList7 = new ArrayList();
                    int size10 = arrayList5.size();
                    int i18 = 0;
                    while (i18 < size10) {
                        Object obj10 = arrayList5.get(i18);
                        i18++;
                        qw2 qw2Var = (qw2) obj10;
                        lj4 lj4Var8 = (lj4) qw2Var.R;
                        int iIntValue = ((Number) qw2Var.S).intValue();
                        if (lj4Var8.c(iIntValue)) {
                            mc1 mc1VarA5 = lj4Var8.a(iIntValue);
                            xv1.e(mc1VarA5, "getTrackFormat(...)");
                            if (!playerActivity.r2(mc1VarA5)) {
                                arrayList7.add(obj10);
                            }
                        }
                    }
                    if (!arrayList7.isEmpty()) {
                        qw2 qw2Var2 = (qw2) ic0.U(ic0.o0(new dx(new bh(arrayListI0, playerActivity, 3), 9), arrayList7));
                        lj4 lj4Var9 = (lj4) qw2Var2.R;
                        int iIntValue2 = ((Number) qw2Var2.S).intValue();
                        qs0 qs0Var4 = (qs0) g71Var4.G0();
                        qs0Var4.getClass();
                        ps0 ps0Var4 = new ps0(qs0Var4);
                        ps0Var4.j(new fj4(lj4Var9.b, iIntValue2));
                        g71Var4.O(new qs0(ps0Var4));
                        if (lj4Var9.a(iIntValue2).b == null) {
                            String str7 = lj4Var9.a(iIntValue2).d;
                        }
                    }
                }
            }
        }
        playerActivity.Q5();
        b34 b34Var2 = playerActivity.K7;
        if (b34Var2 != null) {
            b34Var2.g();
        }
    }

    @Override // defpackage.qz2
    public final void onVideoSizeChanged(bz4 bz4Var) {
        int i;
        xv1.f(bz4Var, "videoSize");
        PlayerActivity playerActivity = this.R;
        g71 g71Var = playerActivity.t0;
        if (g71Var != null) {
            g71Var.F1();
            mc1 mc1Var = g71Var.G0;
        }
        int i2 = bz4Var.a;
        if (i2 > 0 && (i = bz4Var.b) > 0) {
            float f = i2 / i;
            float f2 = playerActivity.A3;
            if (f2 != 0.0f && Math.abs((f / f2) - 1.0f) > 0.01f) {
                playerActivity.z3 = 0.0f;
                playerActivity.A3 = 0.0f;
                playerActivity.v0();
            }
            if (playerActivity.b2() != 0 && playerActivity.A3 == 0.0f) {
                c5 c5Var = playerActivity.q0;
                if (c5Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var.a.postDelayed(new vz2(18, playerActivity), 1500L);
            }
        }
        playerActivity.i3();
        c5 c5Var2 = playerActivity.q0;
        if (c5Var2 == null) {
            xv1.q("binding");
            throw null;
        }
        c5Var2.d0.setText(playerActivity.A3());
        c5 c5Var3 = playerActivity.q0;
        if (c5Var3 != null) {
            c5Var3.B0.a();
        } else {
            xv1.q("binding");
            throw null;
        }
    }
}
