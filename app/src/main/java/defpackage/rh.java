package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Surface;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import com.google.mlkit.common.MlKitException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class rh implements ra2 {
    public int R;
    public boolean S;
    public final Object T;
    public final Object U;
    public Object V;

    /* JADX WARN: Code duplicated, block: B:9:0x002e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public rh(int i, PlayerActivity playerActivity) {
        String strC;
        int[] iArr;
        int i2 = 24;
        switch (i) {
            case 2:
                this.T = playerActivity;
                this.U = new m35(playerActivity, i2);
                this.R = 0;
                this.V = eb2.z;
                break;
            default:
                this.T = playerActivity.getApplicationContext();
                int i3 = lw4.a;
                TelephonyManager telephonyManager = (TelephonyManager) playerActivity.getSystemService("phone");
                if (telephonyManager != null) {
                    String networkCountryIso = telephonyManager.getNetworkCountryIso();
                    if (TextUtils.isEmpty(networkCountryIso)) {
                        strC = p26.c(Locale.getDefault().getCountry());
                    } else {
                        strC = p26.c(networkCountryIso);
                    }
                } else {
                    strC = p26.c(Locale.getDefault().getCountry());
                }
                dj3 dj3Var = pp0.n;
                strC.getClass();
                switch (strC.hashCode()) {
                    case 2083:
                        i2 = !strC.equals("AD") ? -1 : 0;
                        break;
                    case 2084:
                        i2 = !strC.equals("AE") ? -1 : 1;
                        break;
                    case 2085:
                        i2 = !strC.equals("AF") ? -1 : 2;
                        break;
                    case 2086:
                        i2 = !strC.equals("AG") ? -1 : 3;
                        break;
                    case 2088:
                        i2 = !strC.equals("AI") ? -1 : 4;
                        break;
                    case 2091:
                        i2 = !strC.equals("AL") ? -1 : 5;
                        break;
                    case 2092:
                        i2 = !strC.equals("AM") ? -1 : 6;
                        break;
                    case 2094:
                        i2 = !strC.equals("AO") ? -1 : 7;
                        break;
                    case 2096:
                        i2 = !strC.equals("AQ") ? -1 : 8;
                        break;
                    case 2097:
                        i2 = !strC.equals("AR") ? -1 : 9;
                        break;
                    case 2098:
                        i2 = !strC.equals("AS") ? -1 : 10;
                        break;
                    case 2099:
                        i2 = !strC.equals("AT") ? -1 : 11;
                        break;
                    case 2100:
                        i2 = !strC.equals("AU") ? -1 : 12;
                        break;
                    case 2102:
                        i2 = !strC.equals("AW") ? -1 : 13;
                        break;
                    case 2103:
                        i2 = !strC.equals("AX") ? -1 : 14;
                        break;
                    case 2105:
                        i2 = !strC.equals("AZ") ? -1 : 15;
                        break;
                    case 2111:
                        i2 = !strC.equals("BA") ? -1 : 16;
                        break;
                    case 2112:
                        i2 = !strC.equals("BB") ? -1 : 17;
                        break;
                    case 2114:
                        i2 = !strC.equals("BD") ? -1 : 18;
                        break;
                    case 2115:
                        i2 = !strC.equals("BE") ? -1 : 19;
                        break;
                    case 2116:
                        i2 = !strC.equals("BF") ? -1 : 20;
                        break;
                    case 2117:
                        i2 = !strC.equals("BG") ? -1 : 21;
                        break;
                    case 2118:
                        i2 = !strC.equals("BH") ? -1 : 22;
                        break;
                    case 2119:
                        i2 = !strC.equals("BI") ? -1 : 23;
                        break;
                    case 2120:
                        if (!strC.equals("BJ")) {
                            i2 = -1;
                        }
                        break;
                    case 2122:
                        i2 = !strC.equals("BL") ? -1 : 25;
                        break;
                    case 2123:
                        i2 = !strC.equals("BM") ? -1 : 26;
                        break;
                    case 2124:
                        i2 = !strC.equals("BN") ? -1 : 27;
                        break;
                    case 2125:
                        i2 = !strC.equals("BO") ? -1 : 28;
                        break;
                    case 2127:
                        i2 = !strC.equals("BQ") ? -1 : 29;
                        break;
                    case 2128:
                        i2 = !strC.equals("BR") ? -1 : 30;
                        break;
                    case 2129:
                        i2 = !strC.equals("BS") ? -1 : 31;
                        break;
                    case 2130:
                        i2 = !strC.equals("BT") ? -1 : 32;
                        break;
                    case 2133:
                        i2 = !strC.equals("BW") ? -1 : 33;
                        break;
                    case 2135:
                        i2 = !strC.equals("BY") ? -1 : 34;
                        break;
                    case 2136:
                        i2 = !strC.equals("BZ") ? -1 : 35;
                        break;
                    case 2142:
                        i2 = !strC.equals("CA") ? -1 : 36;
                        break;
                    case 2145:
                        i2 = !strC.equals("CD") ? -1 : 37;
                        break;
                    case 2147:
                        i2 = !strC.equals("CF") ? -1 : 38;
                        break;
                    case 2148:
                        i2 = !strC.equals("CG") ? -1 : 39;
                        break;
                    case 2149:
                        i2 = !strC.equals("CH") ? -1 : 40;
                        break;
                    case 2150:
                        i2 = !strC.equals("CI") ? -1 : 41;
                        break;
                    case 2152:
                        i2 = !strC.equals("CK") ? -1 : 42;
                        break;
                    case 2153:
                        i2 = !strC.equals("CL") ? -1 : 43;
                        break;
                    case 2154:
                        i2 = !strC.equals("CM") ? -1 : 44;
                        break;
                    case 2155:
                        i2 = !strC.equals("CN") ? -1 : 45;
                        break;
                    case 2156:
                        i2 = !strC.equals("CO") ? -1 : 46;
                        break;
                    case 2159:
                        i2 = !strC.equals("CR") ? -1 : 47;
                        break;
                    case 2162:
                        i2 = !strC.equals("CU") ? -1 : 48;
                        break;
                    case 2163:
                        i2 = !strC.equals("CV") ? -1 : 49;
                        break;
                    case 2164:
                        i2 = !strC.equals("CW") ? -1 : 50;
                        break;
                    case 2165:
                        i2 = !strC.equals("CX") ? -1 : 51;
                        break;
                    case 2166:
                        i2 = !strC.equals("CY") ? -1 : 52;
                        break;
                    case 2167:
                        i2 = !strC.equals("CZ") ? -1 : 53;
                        break;
                    case 2177:
                        i2 = !strC.equals("DE") ? -1 : 54;
                        break;
                    case 2182:
                        i2 = !strC.equals("DJ") ? -1 : 55;
                        break;
                    case 2183:
                        i2 = !strC.equals("DK") ? -1 : 56;
                        break;
                    case 2185:
                        i2 = !strC.equals("DM") ? -1 : 57;
                        break;
                    case 2187:
                        i2 = !strC.equals("DO") ? -1 : 58;
                        break;
                    case 2198:
                        i2 = !strC.equals("DZ") ? -1 : 59;
                        break;
                    case 2206:
                        i2 = !strC.equals("EC") ? -1 : 60;
                        break;
                    case 2208:
                        i2 = !strC.equals("EE") ? -1 : 61;
                        break;
                    case 2210:
                        i2 = !strC.equals("EG") ? -1 : 62;
                        break;
                    case 2221:
                        i2 = !strC.equals("ER") ? -1 : 63;
                        break;
                    case 2222:
                        i2 = !strC.equals("ES") ? -1 : 64;
                        break;
                    case 2223:
                        i2 = !strC.equals("ET") ? -1 : 65;
                        break;
                    case 2243:
                        i2 = !strC.equals("FI") ? -1 : 66;
                        break;
                    case 2244:
                        i2 = !strC.equals("FJ") ? -1 : 67;
                        break;
                    case 2245:
                        i2 = !strC.equals("FK") ? -1 : 68;
                        break;
                    case 2247:
                        i2 = !strC.equals("FM") ? -1 : 69;
                        break;
                    case 2249:
                        i2 = !strC.equals("FO") ? -1 : 70;
                        break;
                    case 2252:
                        i2 = !strC.equals("FR") ? -1 : 71;
                        break;
                    case 2266:
                        i2 = !strC.equals("GA") ? -1 : 72;
                        break;
                    case 2267:
                        i2 = !strC.equals("GB") ? -1 : 73;
                        break;
                    case 2269:
                        i2 = !strC.equals("GD") ? -1 : 74;
                        break;
                    case 2270:
                        i2 = !strC.equals("GE") ? -1 : 75;
                        break;
                    case 2271:
                        i2 = !strC.equals("GF") ? -1 : 76;
                        break;
                    case 2272:
                        i2 = !strC.equals("GG") ? -1 : 77;
                        break;
                    case 2273:
                        i2 = !strC.equals("GH") ? -1 : 78;
                        break;
                    case 2274:
                        i2 = !strC.equals("GI") ? -1 : 79;
                        break;
                    case 2277:
                        i2 = !strC.equals("GL") ? -1 : 80;
                        break;
                    case 2278:
                        i2 = !strC.equals("GM") ? -1 : 81;
                        break;
                    case 2279:
                        i2 = !strC.equals("GN") ? -1 : 82;
                        break;
                    case 2281:
                        i2 = !strC.equals("GP") ? -1 : 83;
                        break;
                    case 2282:
                        i2 = !strC.equals("GQ") ? -1 : 84;
                        break;
                    case 2283:
                        i2 = !strC.equals("GR") ? -1 : 85;
                        break;
                    case 2285:
                        i2 = !strC.equals("GT") ? -1 : 86;
                        break;
                    case 2286:
                        i2 = !strC.equals("GU") ? -1 : 87;
                        break;
                    case 2288:
                        i2 = !strC.equals("GW") ? -1 : 88;
                        break;
                    case 2290:
                        i2 = !strC.equals("GY") ? -1 : 89;
                        break;
                    case 2307:
                        i2 = !strC.equals("HK") ? -1 : 90;
                        break;
                    case 2314:
                        i2 = !strC.equals("HR") ? -1 : 91;
                        break;
                    case 2316:
                        i2 = !strC.equals("HT") ? -1 : 92;
                        break;
                    case 2317:
                        i2 = !strC.equals("HU") ? -1 : 93;
                        break;
                    case 2331:
                        i2 = !strC.equals("ID") ? -1 : 94;
                        break;
                    case 2332:
                        i2 = !strC.equals("IE") ? -1 : 95;
                        break;
                    case 2339:
                        i2 = !strC.equals("IL") ? -1 : 96;
                        break;
                    case 2340:
                        i2 = !strC.equals("IM") ? -1 : 97;
                        break;
                    case 2341:
                        i2 = !strC.equals("IN") ? -1 : 98;
                        break;
                    case 2342:
                        i2 = !strC.equals("IO") ? -1 : 99;
                        break;
                    case 2344:
                        i2 = !strC.equals("IQ") ? -1 : 100;
                        break;
                    case 2345:
                        i2 = !strC.equals("IR") ? -1 : MlKitException.NOT_ENOUGH_SPACE;
                        break;
                    case 2346:
                        i2 = !strC.equals("IS") ? -1 : MlKitException.MODEL_HASH_MISMATCH;
                        break;
                    case 2347:
                        i2 = !strC.equals("IT") ? -1 : 103;
                        break;
                    case 2363:
                        i2 = !strC.equals("JE") ? -1 : 104;
                        break;
                    case 2371:
                        i2 = !strC.equals("JM") ? -1 : 105;
                        break;
                    case 2373:
                        i2 = !strC.equals("JO") ? -1 : 106;
                        break;
                    case 2374:
                        i2 = !strC.equals("JP") ? -1 : 107;
                        break;
                    case 2394:
                        i2 = !strC.equals("KE") ? -1 : 108;
                        break;
                    case 2396:
                        i2 = !strC.equals("KG") ? -1 : 109;
                        break;
                    case 2397:
                        i2 = !strC.equals("KH") ? -1 : 110;
                        break;
                    case 2398:
                        i2 = !strC.equals("KI") ? -1 : 111;
                        break;
                    case 2402:
                        i2 = !strC.equals("KM") ? -1 : 112;
                        break;
                    case 2403:
                        i2 = !strC.equals("KN") ? -1 : 113;
                        break;
                    case 2407:
                        i2 = !strC.equals("KR") ? -1 : 114;
                        break;
                    case 2412:
                        i2 = !strC.equals("KW") ? -1 : 115;
                        break;
                    case 2414:
                        i2 = !strC.equals("KY") ? -1 : 116;
                        break;
                    case 2415:
                        i2 = !strC.equals("KZ") ? -1 : 117;
                        break;
                    case 2421:
                        i2 = !strC.equals("LA") ? -1 : 118;
                        break;
                    case 2422:
                        i2 = !strC.equals("LB") ? -1 : 119;
                        break;
                    case 2423:
                        i2 = !strC.equals("LC") ? -1 : 120;
                        break;
                    case 2429:
                        i2 = !strC.equals("LI") ? -1 : 121;
                        break;
                    case 2431:
                        i2 = !strC.equals("LK") ? -1 : 122;
                        break;
                    case 2438:
                        i2 = !strC.equals("LR") ? -1 : 123;
                        break;
                    case 2439:
                        i2 = !strC.equals("LS") ? -1 : 124;
                        break;
                    case 2440:
                        i2 = !strC.equals("LT") ? -1 : 125;
                        break;
                    case 2441:
                        i2 = !strC.equals("LU") ? -1 : 126;
                        break;
                    case 2442:
                        i2 = !strC.equals("LV") ? -1 : 127;
                        break;
                    case 2445:
                        i2 = !strC.equals("LY") ? -1 : 128;
                        break;
                    case 2452:
                        i2 = !strC.equals("MA") ? -1 : 129;
                        break;
                    case 2454:
                        i2 = !strC.equals("MC") ? -1 : 130;
                        break;
                    case 2455:
                        i2 = !strC.equals("MD") ? -1 : 131;
                        break;
                    case 2456:
                        i2 = !strC.equals("ME") ? -1 : 132;
                        break;
                    case 2457:
                        i2 = !strC.equals("MF") ? -1 : 133;
                        break;
                    case 2458:
                        i2 = !strC.equals("MG") ? -1 : 134;
                        break;
                    case 2459:
                        i2 = !strC.equals("MH") ? -1 : 135;
                        break;
                    case 2462:
                        i2 = !strC.equals("MK") ? -1 : 136;
                        break;
                    case 2463:
                        i2 = !strC.equals("ML") ? -1 : 137;
                        break;
                    case 2464:
                        i2 = !strC.equals("MM") ? -1 : 138;
                        break;
                    case 2465:
                        i2 = !strC.equals("MN") ? -1 : 139;
                        break;
                    case 2466:
                        i2 = !strC.equals("MO") ? -1 : 140;
                        break;
                    case 2467:
                        i2 = !strC.equals("MP") ? -1 : 141;
                        break;
                    case 2468:
                        i2 = !strC.equals("MQ") ? -1 : 142;
                        break;
                    case 2469:
                        i2 = !strC.equals("MR") ? -1 : 143;
                        break;
                    case 2470:
                        i2 = !strC.equals("MS") ? -1 : 144;
                        break;
                    case 2471:
                        i2 = !strC.equals("MT") ? -1 : 145;
                        break;
                    case 2472:
                        i2 = !strC.equals("MU") ? -1 : 146;
                        break;
                    case 2473:
                        i2 = !strC.equals("MV") ? -1 : 147;
                        break;
                    case 2474:
                        i2 = !strC.equals("MW") ? -1 : 148;
                        break;
                    case 2475:
                        i2 = !strC.equals("MX") ? -1 : 149;
                        break;
                    case 2476:
                        i2 = !strC.equals("MY") ? -1 : 150;
                        break;
                    case 2477:
                        i2 = !strC.equals("MZ") ? -1 : 151;
                        break;
                    case 2483:
                        i2 = !strC.equals("NA") ? -1 : 152;
                        break;
                    case 2485:
                        i2 = !strC.equals("NC") ? -1 : 153;
                        break;
                    case 2487:
                        i2 = !strC.equals("NE") ? -1 : 154;
                        break;
                    case 2488:
                        i2 = !strC.equals("NF") ? -1 : 155;
                        break;
                    case 2489:
                        i2 = !strC.equals("NG") ? -1 : 156;
                        break;
                    case 2491:
                        i2 = !strC.equals("NI") ? -1 : 157;
                        break;
                    case 2494:
                        i2 = !strC.equals("NL") ? -1 : 158;
                        break;
                    case 2497:
                        i2 = !strC.equals("NO") ? -1 : 159;
                        break;
                    case 2498:
                        i2 = !strC.equals("NP") ? -1 : 160;
                        break;
                    case 2500:
                        i2 = !strC.equals("NR") ? -1 : 161;
                        break;
                    case 2503:
                        i2 = !strC.equals("NU") ? -1 : 162;
                        break;
                    case 2508:
                        i2 = !strC.equals("NZ") ? -1 : 163;
                        break;
                    case 2526:
                        i2 = !strC.equals("OM") ? -1 : 164;
                        break;
                    case 2545:
                        i2 = !strC.equals("PA") ? -1 : 165;
                        break;
                    case 2549:
                        i2 = !strC.equals("PE") ? -1 : 166;
                        break;
                    case 2550:
                        i2 = !strC.equals("PF") ? -1 : 167;
                        break;
                    case 2551:
                        i2 = !strC.equals("PG") ? -1 : 168;
                        break;
                    case 2552:
                        i2 = !strC.equals("PH") ? -1 : 169;
                        break;
                    case 2555:
                        i2 = !strC.equals("PK") ? -1 : 170;
                        break;
                    case 2556:
                        i2 = !strC.equals("PL") ? -1 : 171;
                        break;
                    case 2557:
                        i2 = !strC.equals("PM") ? -1 : 172;
                        break;
                    case 2562:
                        i2 = !strC.equals("PR") ? -1 : 173;
                        break;
                    case 2563:
                        i2 = !strC.equals("PS") ? -1 : 174;
                        break;
                    case 2564:
                        i2 = !strC.equals("PT") ? -1 : 175;
                        break;
                    case 2567:
                        i2 = !strC.equals("PW") ? -1 : 176;
                        break;
                    case 2569:
                        i2 = !strC.equals("PY") ? -1 : 177;
                        break;
                    case 2576:
                        i2 = !strC.equals("QA") ? -1 : 178;
                        break;
                    case 2611:
                        i2 = !strC.equals("RE") ? -1 : 179;
                        break;
                    case 2621:
                        i2 = !strC.equals("RO") ? -1 : 180;
                        break;
                    case 2625:
                        i2 = !strC.equals("RS") ? -1 : 181;
                        break;
                    case 2627:
                        i2 = !strC.equals("RU") ? -1 : 182;
                        break;
                    case 2629:
                        i2 = !strC.equals("RW") ? -1 : 183;
                        break;
                    case 2638:
                        i2 = !strC.equals("SA") ? -1 : 184;
                        break;
                    case 2639:
                        i2 = !strC.equals("SB") ? -1 : 185;
                        break;
                    case 2640:
                        i2 = !strC.equals("SC") ? -1 : 186;
                        break;
                    case 2641:
                        i2 = !strC.equals("SD") ? -1 : 187;
                        break;
                    case 2642:
                        i2 = !strC.equals("SE") ? -1 : 188;
                        break;
                    case 2644:
                        i2 = !strC.equals("SG") ? -1 : 189;
                        break;
                    case 2645:
                        i2 = !strC.equals("SH") ? -1 : 190;
                        break;
                    case 2646:
                        i2 = !strC.equals("SI") ? -1 : 191;
                        break;
                    case 2647:
                        i2 = !strC.equals("SJ") ? -1 : 192;
                        break;
                    case 2648:
                        i2 = !strC.equals("SK") ? -1 : 193;
                        break;
                    case 2649:
                        i2 = !strC.equals("SL") ? -1 : 194;
                        break;
                    case 2650:
                        i2 = !strC.equals("SM") ? -1 : 195;
                        break;
                    case 2651:
                        i2 = !strC.equals("SN") ? -1 : 196;
                        break;
                    case 2652:
                        i2 = !strC.equals("SO") ? -1 : 197;
                        break;
                    case 2655:
                        i2 = !strC.equals("SR") ? -1 : 198;
                        break;
                    case 2656:
                        i2 = !strC.equals("SS") ? -1 : 199;
                        break;
                    case 2657:
                        i2 = !strC.equals("ST") ? -1 : 200;
                        break;
                    case 2659:
                        i2 = !strC.equals("SV") ? -1 : MlKitException.CODE_SCANNER_CANCELLED;
                        break;
                    case 2661:
                        i2 = !strC.equals("SX") ? -1 : MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED;
                        break;
                    case 2662:
                        i2 = !strC.equals("SY") ? -1 : MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE;
                        break;
                    case 2663:
                        i2 = !strC.equals("SZ") ? -1 : MlKitException.CODE_SCANNER_TASK_IN_PROGRESS;
                        break;
                    case 2671:
                        i2 = !strC.equals("TC") ? -1 : MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR;
                        break;
                    case 2672:
                        i2 = !strC.equals("TD") ? -1 : MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR;
                        break;
                    case 2675:
                        i2 = !strC.equals("TG") ? -1 : MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD;
                        break;
                    case 2676:
                        i2 = !strC.equals("TH") ? -1 : 208;
                        break;
                    case 2678:
                        i2 = !strC.equals("TJ") ? -1 : 209;
                        break;
                    case 2680:
                        i2 = !strC.equals("TL") ? -1 : 210;
                        break;
                    case 2681:
                        i2 = !strC.equals("TM") ? -1 : 211;
                        break;
                    case 2682:
                        i2 = !strC.equals("TN") ? -1 : 212;
                        break;
                    case 2683:
                        i2 = !strC.equals("TO") ? -1 : 213;
                        break;
                    case 2686:
                        i2 = !strC.equals("TR") ? -1 : 214;
                        break;
                    case 2688:
                        i2 = !strC.equals("TT") ? -1 : 215;
                        break;
                    case 2690:
                        i2 = !strC.equals("TV") ? -1 : 216;
                        break;
                    case 2691:
                        i2 = !strC.equals("TW") ? -1 : 217;
                        break;
                    case 2694:
                        i2 = !strC.equals("TZ") ? -1 : 218;
                        break;
                    case 2700:
                        i2 = !strC.equals("UA") ? -1 : 219;
                        break;
                    case 2706:
                        i2 = !strC.equals("UG") ? -1 : 220;
                        break;
                    case 2718:
                        i2 = !strC.equals("US") ? -1 : 221;
                        break;
                    case 2724:
                        i2 = !strC.equals("UY") ? -1 : 222;
                        break;
                    case 2725:
                        i2 = !strC.equals("UZ") ? -1 : 223;
                        break;
                    case 2731:
                        i2 = !strC.equals("VA") ? -1 : 224;
                        break;
                    case 2733:
                        i2 = !strC.equals("VC") ? -1 : 225;
                        break;
                    case 2735:
                        i2 = !strC.equals("VE") ? -1 : 226;
                        break;
                    case 2737:
                        i2 = !strC.equals("VG") ? -1 : 227;
                        break;
                    case 2739:
                        i2 = !strC.equals("VI") ? -1 : 228;
                        break;
                    case 2744:
                        i2 = !strC.equals("VN") ? -1 : 229;
                        break;
                    case 2751:
                        i2 = !strC.equals("VU") ? -1 : 230;
                        break;
                    case 2767:
                        i2 = !strC.equals("WF") ? -1 : 231;
                        break;
                    case 2780:
                        i2 = !strC.equals("WS") ? -1 : 232;
                        break;
                    case 2803:
                        i2 = !strC.equals("XK") ? -1 : 233;
                        break;
                    case 2828:
                        i2 = !strC.equals("YE") ? -1 : 234;
                        break;
                    case 2843:
                        i2 = !strC.equals("YT") ? -1 : 235;
                        break;
                    case 2855:
                        i2 = !strC.equals("ZA") ? -1 : 236;
                        break;
                    case 2867:
                        i2 = !strC.equals("ZM") ? -1 : 237;
                        break;
                    case 2877:
                        i2 = !strC.equals("ZW") ? -1 : 238;
                        break;
                    default:
                        i2 = -1;
                        break;
                }
                switch (i2) {
                    case 0:
                    case 4:
                    case 17:
                    case 29:
                    case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    case 57:
                    case 113:
                    case 116:
                    case MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED /* 202 */:
                    case 225:
                        iArr = new int[]{1, 2, 0, 0, 2, 2};
                        break;
                    case 1:
                        iArr = new int[]{1, 4, 2, 3, 4, 1};
                        break;
                    case 2:
                    case MlKitException.CODE_SCANNER_TASK_IN_PROGRESS /* 204 */:
                        iArr = new int[]{4, 4, 3, 4, 2, 2};
                        break;
                    case 3:
                    case 41:
                        iArr = new int[]{2, 4, 3, 4, 2, 2};
                        break;
                    case 5:
                        iArr = new int[]{1, 1, 1, 2, 2, 2};
                        break;
                    case 6:
                    case 165:
                        iArr = new int[]{2, 3, 2, 3, 2, 2};
                        break;
                    case 7:
                        iArr = new int[]{3, 4, 4, 3, 2, 2};
                        break;
                    case 8:
                    case 63:
                    case 162:
                    case 186:
                    case 190:
                        iArr = new int[]{4, 2, 2, 2, 2, 2};
                        break;
                    case 9:
                        iArr = new int[]{2, 2, 2, 2, 1, 2};
                        break;
                    case 10:
                        iArr = new int[]{2, 2, 3, 3, 2, 2};
                        break;
                    case 11:
                    case 61:
                    case 93:
                    case MlKitException.MODEL_HASH_MISMATCH /* 102 */:
                    case 127:
                    case 145:
                    case 188:
                        iArr = new int[]{0, 0, 0, 0, 0, 2};
                        break;
                    case 12:
                        iArr = new int[]{0, 3, 1, 1, 3, 0};
                        break;
                    case 13:
                        iArr = new int[]{2, 2, 3, 4, 2, 2};
                        break;
                    case 14:
                    case 51:
                    case 121:
                    case 144:
                    case 172:
                    case 195:
                    case 224:
                        iArr = new int[]{0, 2, 2, 2, 2, 2};
                        break;
                    case 15:
                    case 55:
                    case 128:
                    case 194:
                        iArr = new int[]{4, 2, 3, 3, 2, 2};
                        break;
                    case 16:
                    case 106:
                    case 214:
                        iArr = new int[]{1, 1, 1, 1, 2, 2};
                        break;
                    case 18:
                        iArr = new int[]{2, 1, 3, 2, 4, 2};
                        break;
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        iArr = new int[]{0, 0, 1, 0, 1, 2};
                        break;
                    case 20:
                    case 187:
                    case MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE /* 203 */:
                    case MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR /* 206 */:
                        iArr = new int[]{4, 3, 4, 4, 2, 2};
                        break;
                    case 21:
                    case 175:
                    case 191:
                        iArr = new int[]{0, 0, 0, 0, 1, 2};
                        break;
                    case 22:
                        iArr = new int[]{1, 3, 1, 3, 4, 2};
                        break;
                    case 23:
                    case 84:
                    case 92:
                    case 154:
                    case 226:
                    case 234:
                        iArr = new int[]{4, 4, 4, 4, 2, 2};
                        break;
                    case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                        iArr = new int[]{4, 4, 2, 3, 2, 2};
                        break;
                    case 25:
                    case 141:
                    case 177:
                        iArr = new int[]{1, 2, 2, 2, 2, 2};
                        break;
                    case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                        iArr = new int[]{0, 2, 0, 0, 2, 2};
                        break;
                    case 27:
                        iArr = new int[]{3, 2, 0, 0, 2, 2};
                        break;
                    case 28:
                        iArr = new int[]{1, 2, 4, 4, 2, 2};
                        break;
                    case 30:
                        iArr = new int[]{1, 1, 1, 1, 2, 4};
                        break;
                    case 31:
                        iArr = new int[]{3, 2, 1, 1, 2, 2};
                        break;
                    case 32:
                        iArr = new int[]{3, 1, 2, 2, 3, 2};
                        break;
                    case 33:
                        iArr = new int[]{3, 2, 1, 0, 2, 2};
                        break;
                    case 34:
                        iArr = new int[]{1, 2, 3, 3, 2, 2};
                        break;
                    case 35:
                    case 42:
                        iArr = new int[]{2, 2, 2, 1, 2, 2};
                        break;
                    case 36:
                    case 219:
                        iArr = new int[]{0, 2, 1, 2, 3, 3};
                        break;
                    case 37:
                    case 137:
                        iArr = new int[]{3, 3, 2, 2, 2, 2};
                        break;
                    case 38:
                        iArr = new int[]{4, 2, 4, 2, 2, 2};
                        break;
                    case 39:
                    case 62:
                    case 134:
                        iArr = new int[]{3, 4, 3, 3, 2, 2};
                        break;
                    case 40:
                        iArr = new int[]{0, 1, 0, 0, 0, 2};
                        break;
                    case 43:
                    case 208:
                        iArr = new int[]{0, 1, 2, 2, 2, 2};
                        break;
                    case 44:
                    case 143:
                        iArr = new int[]{4, 3, 3, 4, 2, 2};
                        break;
                    case 45:
                        iArr = new int[]{2, 0, 1, 1, 3, 1};
                        break;
                    case 46:
                        iArr = new int[]{2, 3, 3, 2, 2, 2};
                        break;
                    case 47:
                    case 157:
                        iArr = new int[]{2, 4, 4, 4, 2, 2};
                        break;
                    case 48:
                    case 111:
                    case 161:
                    case 210:
                        iArr = new int[]{4, 2, 4, 4, 2, 2};
                        break;
                    case 49:
                        iArr = new int[]{2, 3, 0, 1, 2, 2};
                        break;
                    case 52:
                        iArr = new int[]{1, 0, 1, 0, 0, 2};
                        break;
                    case 53:
                        iArr = new int[]{0, 0, 2, 0, 1, 2};
                        break;
                    case 54:
                        iArr = new int[]{0, 1, 4, 2, 2, 1};
                        break;
                    case 56:
                        iArr = new int[]{0, 0, 2, 0, 0, 2};
                        break;
                    case 58:
                    case 123:
                        iArr = new int[]{3, 4, 4, 4, 2, 2};
                        break;
                    case 59:
                    case 209:
                        iArr = new int[]{3, 3, 4, 4, 2, 2};
                        break;
                    case 60:
                        iArr = new int[]{1, 3, 2, 1, 2, 2};
                        break;
                    case 64:
                        iArr = new int[]{0, 0, 0, 0, 1, 0};
                        break;
                    case 65:
                        iArr = new int[]{4, 3, 4, 4, 4, 2};
                        break;
                    case 66:
                        iArr = new int[]{0, 0, 0, 1, 0, 2};
                        break;
                    case 67:
                        iArr = new int[]{3, 2, 2, 3, 2, 2};
                        break;
                    case 68:
                    case 155:
                    case 192:
                        iArr = new int[]{3, 2, 2, 2, 2, 2};
                        break;
                    case 69:
                        iArr = new int[]{4, 2, 4, 0, 2, 2};
                        break;
                    case 70:
                        iArr = new int[]{0, 2, 2, 0, 2, 2};
                        break;
                    case 71:
                        iArr = new int[]{1, 1, 1, 1, 0, 2};
                        break;
                    case 72:
                        iArr = new int[]{3, 4, 0, 0, 2, 2};
                        break;
                    case 73:
                        iArr = new int[]{1, 1, 3, 2, 2, 2};
                        break;
                    case 74:
                        iArr = new int[]{2, 2, 0, 0, 2, 2};
                        break;
                    case 75:
                        iArr = new int[]{1, 1, 0, 2, 2, 2};
                        break;
                    case 76:
                        iArr = new int[]{3, 2, 3, 3, 2, 2};
                        break;
                    case 77:
                        iArr = new int[]{0, 2, 1, 1, 2, 2};
                        break;
                    case 78:
                        iArr = new int[]{3, 3, 3, 2, 2, 2};
                        break;
                    case 79:
                    case 97:
                    case 104:
                        iArr = new int[]{0, 2, 0, 1, 2, 2};
                        break;
                    case 80:
                    case 130:
                        iArr = new int[]{1, 2, 2, 0, 2, 2};
                        break;
                    case 81:
                    case 199:
                        iArr = new int[]{4, 3, 2, 4, 2, 2};
                        break;
                    case 82:
                        iArr = new int[]{3, 4, 4, 2, 2, 2};
                        break;
                    case 83:
                        iArr = new int[]{2, 1, 1, 3, 2, 2};
                        break;
                    case 85:
                        iArr = new int[]{1, 0, 0, 0, 1, 2};
                        break;
                    case 86:
                        iArr = new int[]{2, 1, 2, 1, 2, 2};
                        break;
                    case 87:
                        iArr = new int[]{2, 2, 4, 3, 3, 2};
                        break;
                    case 88:
                        iArr = new int[]{4, 4, 1, 2, 2, 2};
                        break;
                    case 89:
                        iArr = new int[]{3, 1, 1, 3, 2, 2};
                        break;
                    case 90:
                        iArr = new int[]{0, 1, 0, 1, 1, 0};
                        break;
                    case 91:
                    case 115:
                        iArr = new int[]{1, 0, 0, 0, 0, 2};
                        break;
                    case 94:
                        iArr = new int[]{3, 1, 3, 3, 2, 4};
                        break;
                    case 95:
                        iArr = new int[]{1, 1, 1, 1, 1, 2};
                        break;
                    case 96:
                        iArr = new int[]{1, 2, 2, 3, 4, 2};
                        break;
                    case 98:
                        iArr = new int[]{1, 1, 3, 2, 2, 3};
                        break;
                    case 99:
                        iArr = new int[]{3, 2, 2, 0, 2, 2};
                        break;
                    case 100:
                        iArr = new int[]{3, 2, 3, 2, 2, 2};
                        break;
                    case MlKitException.NOT_ENOUGH_SPACE /* 101 */:
                        iArr = new int[]{4, 2, 3, 3, 4, 3};
                        break;
                    case 103:
                        iArr = new int[]{0, 1, 1, 2, 1, 2};
                        break;
                    case 105:
                        iArr = new int[]{2, 4, 3, 1, 2, 2};
                        break;
                    case 107:
                        iArr = new int[]{0, 3, 2, 3, 4, 2};
                        break;
                    case 108:
                        iArr = new int[]{3, 2, 1, 1, 1, 2};
                        break;
                    case 109:
                        iArr = new int[]{2, 1, 1, 2, 2, 2};
                        break;
                    case 110:
                        iArr = new int[]{1, 0, 4, 2, 2, 2};
                        break;
                    case 112:
                    case 230:
                        iArr = new int[]{4, 3, 3, 2, 2, 2};
                        break;
                    case 114:
                        iArr = new int[]{0, 2, 2, 4, 4, 4};
                        break;
                    case 117:
                        iArr = new int[]{2, 1, 2, 2, 3, 2};
                        break;
                    case 118:
                        iArr = new int[]{1, 2, 1, 3, 2, 2};
                        break;
                    case 119:
                        iArr = new int[]{3, 1, 1, 2, 2, 2};
                        break;
                    case 120:
                        iArr = new int[]{2, 2, 1, 1, 2, 2};
                        break;
                    case 122:
                    case 138:
                        iArr = new int[]{3, 2, 3, 3, 4, 2};
                        break;
                    case 124:
                    case 168:
                        iArr = new int[]{4, 3, 3, 3, 2, 2};
                        break;
                    case 125:
                        iArr = new int[]{0, 1, 0, 1, 0, 2};
                        break;
                    case 126:
                        iArr = new int[]{4, 0, 3, 2, 1, 3};
                        break;
                    case 129:
                        iArr = new int[]{3, 3, 1, 1, 2, 2};
                        break;
                    case 131:
                        iArr = new int[]{1, 0, 0, 0, 2, 2};
                        break;
                    case 132:
                        iArr = new int[]{2, 0, 0, 1, 3, 2};
                        break;
                    case 133:
                        iArr = new int[]{1, 2, 2, 3, 2, 2};
                        break;
                    case 135:
                    case 211:
                    case 216:
                    case 231:
                        iArr = new int[]{4, 2, 2, 4, 2, 2};
                        break;
                    case 136:
                        iArr = new int[]{1, 0, 0, 1, 3, 2};
                        break;
                    case 139:
                        iArr = new int[]{2, 0, 2, 2, 2, 2};
                        break;
                    case 140:
                        iArr = new int[]{0, 2, 4, 4, 3, 1};
                        break;
                    case 142:
                        iArr = new int[]{2, 1, 2, 3, 2, 2};
                        break;
                    case 146:
                        iArr = new int[]{3, 1, 0, 2, 2, 2};
                        break;
                    case 147:
                        iArr = new int[]{3, 2, 1, 3, 4, 2};
                        break;
                    case 148:
                        iArr = new int[]{3, 2, 2, 1, 2, 2};
                        break;
                    case 149:
                        iArr = new int[]{2, 4, 4, 4, 3, 2};
                        break;
                    case 150:
                        iArr = new int[]{1, 0, 4, 1, 1, 0};
                        break;
                    case 151:
                    case 232:
                        iArr = new int[]{3, 1, 2, 2, 2, 2};
                        break;
                    case 152:
                        iArr = new int[]{3, 4, 3, 2, 2, 2};
                        break;
                    case 153:
                    case 235:
                        iArr = new int[]{2, 3, 3, 4, 2, 2};
                        break;
                    case 156:
                        iArr = new int[]{3, 4, 2, 1, 2, 2};
                        break;
                    case 158:
                        iArr = new int[]{2, 1, 4, 3, 0, 4};
                        break;
                    case 159:
                        iArr = new int[]{0, 0, 3, 0, 0, 2};
                        break;
                    case 160:
                        iArr = new int[]{2, 2, 4, 3, 2, 2};
                        break;
                    case 163:
                        iArr = new int[]{0, 0, 1, 2, 4, 2};
                        break;
                    case 164:
                        iArr = new int[]{2, 3, 1, 2, 4, 2};
                        break;
                    case 166:
                        iArr = new int[]{1, 2, 4, 4, 3, 2};
                        break;
                    case 167:
                        iArr = new int[]{2, 2, 3, 1, 2, 2};
                        break;
                    case 169:
                        iArr = new int[]{2, 1, 2, 3, 2, 1};
                        break;
                    case 170:
                        iArr = new int[]{3, 3, 3, 3, 2, 2};
                        break;
                    case 171:
                        iArr = new int[]{1, 0, 2, 2, 4, 4};
                        break;
                    case 173:
                        iArr = new int[]{2, 0, 2, 1, 2, 0};
                        break;
                    case 174:
                        iArr = new int[]{3, 4, 1, 3, 2, 2};
                        break;
                    case 176:
                        iArr = new int[]{2, 2, 4, 1, 2, 2};
                        break;
                    case 178:
                        iArr = new int[]{1, 4, 4, 4, 4, 2};
                        break;
                    case 179:
                        iArr = new int[]{0, 3, 2, 3, 1, 2};
                        break;
                    case 180:
                        iArr = new int[]{0, 0, 1, 1, 3, 2};
                        break;
                    case 181:
                        iArr = new int[]{1, 0, 0, 1, 2, 2};
                        break;
                    case 182:
                        iArr = new int[]{1, 0, 0, 1, 3, 3};
                        break;
                    case 183:
                        iArr = new int[]{3, 3, 2, 0, 2, 2};
                        break;
                    case 184:
                        iArr = new int[]{3, 1, 1, 2, 2, 0};
                        break;
                    case 185:
                    case 238:
                        iArr = new int[]{4, 2, 4, 3, 2, 2};
                        break;
                    case 189:
                        iArr = new int[]{2, 3, 3, 3, 1, 1};
                        break;
                    case 193:
                        iArr = new int[]{0, 1, 1, 1, 2, 2};
                        break;
                    case 196:
                        iArr = new int[]{4, 4, 3, 2, 2, 2};
                        break;
                    case 197:
                        iArr = new int[]{2, 2, 3, 4, 4, 2};
                        break;
                    case 198:
                        iArr = new int[]{2, 4, 4, 1, 2, 2};
                        break;
                    case 200:
                        iArr = new int[]{2, 2, 1, 2, 2, 2};
                        break;
                    case MlKitException.CODE_SCANNER_CANCELLED /* 201 */:
                        iArr = new int[]{2, 3, 2, 1, 2, 2};
                        break;
                    case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                        iArr = new int[]{3, 2, 1, 2, 2, 2};
                        break;
                    case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                        iArr = new int[]{3, 4, 1, 0, 2, 2};
                        break;
                    case 212:
                        iArr = new int[]{3, 1, 1, 1, 2, 2};
                        break;
                    case 213:
                        iArr = new int[]{3, 2, 4, 3, 2, 2};
                        break;
                    case 215:
                        iArr = new int[]{2, 4, 1, 0, 2, 2};
                        break;
                    case 217:
                        iArr = new int[]{0, 0, 0, 0, 0, 0};
                        break;
                    case 218:
                        iArr = new int[]{3, 4, 2, 1, 3, 2};
                        break;
                    case 220:
                        iArr = new int[]{3, 3, 2, 3, 4, 2};
                        break;
                    case 221:
                        iArr = new int[]{2, 2, 4, 1, 3, 1};
                        break;
                    case 222:
                        iArr = new int[]{2, 1, 1, 2, 1, 2};
                        break;
                    case 223:
                        iArr = new int[]{1, 2, 3, 4, 3, 2};
                        break;
                    case 227:
                        iArr = new int[]{2, 2, 1, 1, 2, 4};
                        break;
                    case 228:
                        iArr = new int[]{0, 2, 1, 2, 2, 2};
                        break;
                    case 229:
                        iArr = new int[]{0, 0, 1, 2, 2, 2};
                        break;
                    case 233:
                        iArr = new int[]{1, 2, 1, 1, 2, 2};
                        break;
                    case 236:
                        iArr = new int[]{2, 4, 2, 1, 1, 2};
                        break;
                    case 237:
                        iArr = new int[]{4, 4, 4, 3, 2, 2};
                        break;
                    default:
                        iArr = new int[]{2, 2, 2, 2, 2, 2};
                        break;
                }
                HashMap map = new HashMap(8);
                map.put(0, 1000000L);
                dj3 dj3Var2 = pp0.n;
                map.put(2, (Long) dj3Var2.get(iArr[0]));
                map.put(3, (Long) pp0.o.get(iArr[1]));
                map.put(4, (Long) pp0.p.get(iArr[2]));
                map.put(5, (Long) pp0.q.get(iArr[3]));
                map.put(10, (Long) pp0.r.get(iArr[4]));
                map.put(9, (Long) pp0.s.get(iArr[5]));
                map.put(7, (Long) dj3Var2.get(iArr[0]));
                this.U = map;
                this.R = 2000;
                this.V = yb0.a;
                this.S = true;
                break;
        }
    }

    public static void b(rh rhVar, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        vh vhVar = (vh) rhVar.U;
        MediaCodec mediaCodec = (MediaCodec) rhVar.T;
        HandlerThread handlerThread = vhVar.b;
        r26.g(vhVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(vhVar, handler);
        vhVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        ((ua2) rhVar.V).start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        rhVar.R = 1;
    }

    public static String i(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // defpackage.ra2
    public void a(int i, hg0 hg0Var, long j, int i2) {
        ((ua2) this.V).a(i, hg0Var, j, i2);
    }

    public np0 c(PlayerActivity playerActivity) {
        return new pf0(playerActivity).a();
    }

    @Override // defpackage.ra2
    public void d(Bundle bundle) {
        ((ua2) this.V).d(bundle);
    }

    @Override // defpackage.ra2
    public void e(int i, int i2, long j, int i3) {
        ((ua2) this.V).e(i, i2, j, i3);
    }

    @Override // defpackage.ra2
    public boolean f(bb2 bb2Var) {
        vh vhVar = (vh) this.U;
        synchronized (vhVar.a) {
            vhVar.o = bb2Var;
        }
        return true;
    }

    @Override // defpackage.ra2
    public void flush() {
        ((ua2) this.V).flush();
        ((MediaCodec) this.T).flush();
        vh vhVar = (vh) this.U;
        synchronized (vhVar.a) {
            vhVar.l++;
            Handler handler = vhVar.c;
            int i = lw4.a;
            handler.post(new d3(vhVar, 6));
        }
        ((MediaCodec) this.T).start();
    }

    public ms[] g(Handler handler, d71 d71Var, d71 d71Var2, d71 d71Var3, d71 d71Var4) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList = new ArrayList();
        PlayerActivity playerActivity = (PlayerActivity) this.T;
        int i6 = this.R;
        eb2 eb2Var = (eb2) this.V;
        boolean z = this.S;
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        m35 m35Var = (m35) this.U;
        arrayList.add(new nb2(playerActivity, m35Var, eb2Var, z, handler, d71Var));
        if (i6 != 0) {
            int size = arrayList.size();
            if (i6 == 2) {
                size--;
            }
            try {
                try {
                    i4 = size + 1;
                    try {
                        arrayList.add(size, (ms) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, d71.class, cls).newInstance(5000L, handler, d71Var, 50));
                        qi5.f("Loaded LibvpxVideoRenderer.");
                    } catch (ClassNotFoundException unused) {
                        size = i4;
                        i4 = size;
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating VP9 extension", e);
                }
            } catch (ClassNotFoundException unused2) {
            }
            try {
                try {
                    i5 = i4 + 1;
                    try {
                        arrayList.add(i4, (ms) Class.forName("androidx.media3.decoder.av1.Libgav1VideoRenderer").getConstructor(cls2, Handler.class, d71.class, cls).newInstance(5000L, handler, d71Var, 50));
                        qi5.f("Loaded Libgav1VideoRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i4 = i5;
                        i5 = i4;
                    }
                } catch (ClassNotFoundException unused4) {
                }
                try {
                    arrayList.add(i5, (ms) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(cls2, Handler.class, d71.class, cls).newInstance(5000L, handler, d71Var, 50));
                    qi5.f("Loaded FfmpegVideoRenderer.");
                } catch (ClassNotFoundException unused5) {
                } catch (Exception e2) {
                    throw new RuntimeException("Error instantiating FFmpeg extension", e2);
                }
            } catch (Exception e3) {
                throw new RuntimeException("Error instantiating AV1 extension", e3);
            }
        }
        np0 np0VarC = c(playerActivity);
        int i7 = this.R;
        arrayList.add(new ta2(playerActivity, m35Var, (eb2) this.V, this.S, handler, d71Var2, np0VarC));
        if (i7 != 0) {
            int size2 = arrayList.size();
            if (i7 == 2) {
                size2--;
            }
            try {
                try {
                    i = size2 + 1;
                    try {
                        arrayList.add(size2, (ms) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class).newInstance(playerActivity));
                        qi5.f("Loaded MidiRenderer.");
                    } catch (ClassNotFoundException unused6) {
                        size2 = i;
                        i = size2;
                    }
                } catch (Exception e4) {
                    throw new RuntimeException("Error instantiating MIDI extension", e4);
                }
            } catch (ClassNotFoundException unused7) {
            }
            try {
                try {
                    i2 = i + 1;
                    try {
                        arrayList.add(i, (ms) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, ck.class, ik.class).newInstance(handler, d71Var2, np0VarC));
                        qi5.f("Loaded LibopusAudioRenderer.");
                    } catch (ClassNotFoundException unused8) {
                        i = i2;
                        i2 = i;
                    }
                } catch (Exception e5) {
                    throw new RuntimeException("Error instantiating Opus extension", e5);
                }
            } catch (ClassNotFoundException unused9) {
            }
            try {
                try {
                    i3 = i2 + 1;
                    try {
                        arrayList.add(i2, (ms) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, ck.class, ik.class).newInstance(handler, d71Var2, np0VarC));
                        qi5.f("Loaded LibflacAudioRenderer.");
                    } catch (ClassNotFoundException unused10) {
                        i2 = i3;
                        i3 = i2;
                    }
                } catch (Exception e6) {
                    throw new RuntimeException("Error instantiating FLAC extension", e6);
                }
            } catch (ClassNotFoundException unused11) {
            }
            try {
                arrayList.add(i3, (ms) FfmpegAudioRenderer.class.getConstructor(Handler.class, ck.class, ik.class).newInstance(handler, d71Var2, np0VarC));
                qi5.f("Loaded FfmpegAudioRenderer.");
            } catch (ClassNotFoundException unused12) {
            } catch (Exception e7) {
                throw new RuntimeException("Error instantiating FFmpeg extension", e7);
            }
        }
        arrayList.add(new ia4(d71Var3, handler.getLooper()));
        arrayList.add(new fl2(d71Var4, handler.getLooper()));
        arrayList.add(new g30());
        arrayList.add(new ct1(ns1.k));
        return (ms[]) arrayList.toArray(new ms[0]);
    }

    @Override // defpackage.ra2
    public MediaFormat h() {
        MediaFormat mediaFormat;
        vh vhVar = (vh) this.U;
        synchronized (vhVar.a) {
            try {
                mediaFormat = vhVar.h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    public void j(int i, long j) {
        ((HashMap) this.U).put(Integer.valueOf(i), Long.valueOf(j));
    }

    @Override // defpackage.ra2
    public void l(int i, long j) {
        ((MediaCodec) this.T).releaseOutputBuffer(i, j);
    }

    @Override // defpackage.ra2
    public int m() {
        ((ua2) this.V).A();
        vh vhVar = (vh) this.U;
        synchronized (vhVar.a) {
            try {
                IllegalStateException illegalStateException = vhVar.n;
                if (illegalStateException != null) {
                    vhVar.n = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = vhVar.j;
                if (codecException != null) {
                    vhVar.j = null;
                    throw codecException;
                }
                MediaCodec.CryptoException cryptoException = vhVar.k;
                if (cryptoException != null) {
                    vhVar.k = null;
                    throw cryptoException;
                }
                int i = -1;
                if (vhVar.l > 0 || vhVar.m) {
                    return -1;
                }
                oa0 oa0Var = vhVar.d;
                int i2 = oa0Var.a;
                int i3 = oa0Var.b;
                if (!(i2 == i3)) {
                    if (i2 == i3) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    i = oa0Var.c[i2];
                    oa0Var.a = (i2 + 1) & oa0Var.d;
                }
                return i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ra2
    public void n(mb2 mb2Var, Handler handler) {
        ((MediaCodec) this.T).setOnFrameRenderedListener(new ph(this, mb2Var, 0), handler);
    }

    @Override // defpackage.ra2
    public int o(MediaCodec.BufferInfo bufferInfo) {
        ((ua2) this.V).A();
        vh vhVar = (vh) this.U;
        synchronized (vhVar.a) {
            try {
                IllegalStateException illegalStateException = vhVar.n;
                if (illegalStateException != null) {
                    vhVar.n = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = vhVar.j;
                if (codecException != null) {
                    vhVar.j = null;
                    throw codecException;
                }
                MediaCodec.CryptoException cryptoException = vhVar.k;
                if (cryptoException != null) {
                    vhVar.k = null;
                    throw cryptoException;
                }
                if (vhVar.l > 0 || vhVar.m) {
                    return -1;
                }
                oa0 oa0Var = vhVar.e;
                int i = oa0Var.a;
                int i2 = oa0Var.b;
                if (i == i2) {
                    return -1;
                }
                if (i == i2) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                int i3 = oa0Var.c[i];
                oa0Var.a = oa0Var.d & (i + 1);
                if (i3 >= 0) {
                    r26.h(vhVar.h);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) vhVar.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    vhVar.h = (MediaFormat) vhVar.g.remove();
                }
                return i3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ra2
    public void q(int i, boolean z) {
        ((MediaCodec) this.T).releaseOutputBuffer(i, z);
    }

    @Override // defpackage.ra2
    public void release() {
        try {
            if (this.R == 1) {
                ((ua2) this.V).shutdown();
                vh vhVar = (vh) this.U;
                synchronized (vhVar.a) {
                    vhVar.m = true;
                    vhVar.b.quit();
                    vhVar.a();
                }
            }
            this.R = 2;
            if (this.S) {
                return;
            }
            try {
                int i = lw4.a;
                if (i >= 30 && i < 33) {
                    ((MediaCodec) this.T).stop();
                }
            } finally {
                ((MediaCodec) this.T).release();
                this.S = true;
            }
        } catch (Throwable th) {
            if (!this.S) {
                try {
                    int i2 = lw4.a;
                    if (i2 >= 30 && i2 < 33) {
                        ((MediaCodec) this.T).stop();
                    }
                } finally {
                    ((MediaCodec) this.T).release();
                    this.S = true;
                }
            }
            throw th;
        }
    }

    @Override // defpackage.ra2
    public void s(int i) {
        ((MediaCodec) this.T).setVideoScalingMode(i);
    }

    @Override // defpackage.ra2
    public ByteBuffer w(int i) {
        return ((MediaCodec) this.T).getInputBuffer(i);
    }

    @Override // defpackage.ra2
    public void x(Surface surface) {
        ((MediaCodec) this.T).setOutputSurface(surface);
    }

    @Override // defpackage.ra2
    public ByteBuffer y(int i) {
        return ((MediaCodec) this.T).getOutputBuffer(i);
    }

    public rh(MediaCodec mediaCodec, HandlerThread handlerThread, ua2 ua2Var) {
        this.T = mediaCodec;
        this.U = new vh(handlerThread);
        this.V = ua2Var;
        this.R = 0;
    }
}
