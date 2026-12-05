package com.google.android.gms.internal.mlkit_translate;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import defpackage.b75;
import defpackage.gi5;
import defpackage.rw1;
import defpackage.sw1;
import defpackage.tw1;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzvr {
    private static final Pattern zza = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");
    private final Context zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final zzwb zzf;

    public zzvr(Context context, String str, String str2, String str3, long j, long j2, zzwb zzwbVar) {
        this.zzb = context;
        this.zzc = str;
        this.zzd = str2;
        Matcher matcher = zza.matcher(str);
        this.zze = matcher.matches() ? matcher.group(1) : null;
        this.zzf = zzwbVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0073  */
    public final zzvt zza(HttpURLConnection httpURLConnection, String str, String str2, Map map, String str3, Map map2, Date date, String str4, String str5, zzud zzudVar) throws zzwa {
        String string;
        String str6;
        InputStream errorStream;
        tw1 tw1VarI;
        zzvt zzvtVarZzc;
        byte[] bArrDigest;
        MessageDigest messageDigest;
        httpURLConnection.setDoOutput(true);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(5L));
        httpURLConnection.setReadTimeout((int) timeUnit.toMillis(5L));
        rw1 rw1VarH = null;
        httpURLConnection.setRequestProperty("If-None-Match", null);
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.zzd);
        httpURLConnection.setRequestProperty("X-Android-Package", this.zzb.getPackageName());
        try {
            Context context = this.zzb;
            PackageInfo packageInfo = b75.a(context).R.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr == null || signatureArr.length != 1) {
                bArrDigest = null;
            } else {
                int i = 0;
                while (true) {
                    if (i >= 2) {
                        messageDigest = null;
                        break;
                    }
                    try {
                        messageDigest = MessageDigest.getInstance("SHA1");
                        if (messageDigest != null) {
                            break;
                        }
                        i++;
                    } catch (NoSuchAlgorithmException unused) {
                    }
                }
                if (messageDigest == null) {
                    bArrDigest = null;
                } else {
                    bArrDigest = messageDigest.digest(packageInfo.signatures[0].toByteArray());
                }
            }
            if (bArrDigest == null) {
                Log.e("MLKitRemoteConfigFetch", "Could not get fingerprint hash for package: " + this.zzb.getPackageName());
                string = null;
            } else {
                int length = bArrDigest.length;
                StringBuilder sb = new StringBuilder(length + length);
                for (int i2 = 0; i2 < length; i2++) {
                    char[] cArr = gi5.a;
                    sb.append(cArr[(bArrDigest[i2] & 240) >>> 4]);
                    sb.append(cArr[bArrDigest[i2] & 15]);
                }
                string = sb.toString();
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("MLKitRemoteConfigFetch", "No such package: ".concat(String.valueOf(this.zzb.getPackageName())), e);
        }
        httpURLConnection.setRequestProperty("X-Android-Cert", string);
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        for (Map.Entry entry : ((zzw) map2).entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (Log.isLoggable("MLKitRemoteConfigFetch", 3)) {
            for (Map.Entry<String, List<String>> entry2 : httpURLConnection.getRequestProperties().entrySet()) {
                String key = entry2.getKey();
                if (!zzb.zza(key).contains("api-key") && !zzb.zza(key).contains("android-cert")) {
                    for (String str7 : entry2.getValue()) {
                    }
                }
            }
        }
        HashMap map3 = new HashMap();
        if (str == null) {
            throw new zzvz("Fetch failed: Firebase instance id is null.");
        }
        map3.put("appInstanceId", str);
        map3.put("appInstanceIdToken", str2);
        map3.put("appId", this.zzc);
        Locale locale = this.zzb.getResources().getConfiguration().locale;
        map3.put("countryCode", locale.getCountry());
        map3.put("languageCode", locale.toString());
        map3.put("platformVersion", Integer.toString(Build.VERSION.SDK_INT));
        map3.put("timeZone", TimeZone.getDefault().getID());
        try {
            PackageInfo packageInfo2 = this.zzb.getPackageManager().getPackageInfo(this.zzb.getPackageName(), 0);
            str6 = packageInfo2 != null ? packageInfo2.versionName : null;
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        String str8 = str6 + "-MLKit-null";
        "APP_VERSION: ".concat(str8);
        map3.put("appVersion", str8);
        map3.put("packageName", this.zzb.getPackageName());
        map3.put("sdkVersion", "o:a:mlkit:1.0.0");
        map3.put("analyticsUserProperties", new tw1(map));
        tw1 tw1Var = new tw1(map3);
        if (Log.isLoggable("MLKitRemoteConfigFetch", 3)) {
            tw1 tw1Var2 = new tw1();
            Iterator itN = tw1Var.n();
            while (itN.hasNext()) {
                String str9 = (String) itN.next();
                try {
                    tw1Var2.y(tw1Var.b(str9), str9);
                } catch (sw1 e2) {
                    throw new IllegalStateException("shallowCopyJsonObject: concurrent mutation?", e2);
                }
            }
            tw1Var2.a.remove("appInstanceIdToken");
            "HTTP Request Body: ".concat(tw1Var2.toString());
        }
        byte[] bytes = tw1Var.toString().getBytes(StandardCharsets.UTF_8);
        zzud zzudVar2 = new zzud();
        zzudVar2.zzg();
        try {
            "Connecting: ".concat(String.valueOf(httpURLConnection));
            try {
                httpURLConnection.setFixedLengthStreamingMode(bytes.length);
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                bufferedOutputStream.write(bytes);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                try {
                    zzudVar2.zzf(responseCode);
                    if (responseCode != 200) {
                        zzsi zzsiVar = zzsi.RPC_ERROR;
                        zzudVar2.zzd(zzsiVar);
                        zzudVar.zzb(zzsiVar);
                        if (Log.isLoggable("MLKitRemoteConfigFetch", 4)) {
                            for (Map.Entry<String, List<String>> entry3 : httpURLConnection.getHeaderFields().entrySet()) {
                                for (String str10 : entry3.getValue()) {
                                    entry3.getKey();
                                }
                            }
                        }
                        if (Log.isLoggable("MLKitRemoteConfigFetch", 5) && (errorStream = httpURLConnection.getErrorStream()) != null) {
                            Scanner scannerUseDelimiter = new Scanner(errorStream).useDelimiter("\\A");
                            if (scannerUseDelimiter.hasNext()) {
                                "HTTP Error Stream: ".concat(String.valueOf(scannerUseDelimiter.next()));
                            }
                        }
                        try {
                            throw new zzwe(responseCode, httpURLConnection.getResponseMessage());
                        } catch (IOException e3) {
                            throw new zzwe(responseCode, "<error reading HTTP response>", e3);
                        }
                    }
                    if (Log.isLoggable("MLKitRemoteConfigFetch", 3)) {
                        for (Map.Entry<String, List<String>> entry4 : httpURLConnection.getHeaderFields().entrySet()) {
                            for (String str11 : entry4.getValue()) {
                                entry4.getKey();
                            }
                        }
                    }
                    String headerField = httpURLConnection.getHeaderField("ETag");
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), StandardCharsets.UTF_8));
                        StringBuilder sb2 = new StringBuilder();
                        while (true) {
                            int i3 = bufferedReader.read();
                            if (i3 == -1) {
                                break;
                            }
                            sb2.append((char) i3);
                        }
                        tw1 tw1Var3 = new tw1(sb2.toString());
                        tw1Var3.toString();
                        httpURLConnection.disconnect();
                        try {
                            if (tw1Var3.b("state").equals("NO_CHANGE")) {
                                zzvtVarZzc = zzvt.zzb(date);
                            } else {
                                try {
                                    zzvp zzvpVar = new zzvp(null);
                                    zzvpVar.zzc(date);
                                    try {
                                        tw1VarI = tw1Var3.i("entries");
                                    } catch (sw1 unused3) {
                                        tw1VarI = null;
                                    }
                                    if (tw1VarI != null) {
                                        zzvpVar.zza(tw1VarI);
                                    }
                                    try {
                                        rw1VarH = tw1Var3.h("experimentDescriptions");
                                    } catch (sw1 unused4) {
                                    }
                                    if (rw1VarH != null) {
                                        zzvpVar.zzb(rw1VarH);
                                    }
                                    zzvtVarZzc = zzvt.zzc(zzvpVar.zzd(), headerField);
                                } catch (sw1 e4) {
                                    zzsi zzsiVar2 = zzsi.RPC_RETURNED_INVALID_RESULT;
                                    zzudVar2.zzd(zzsiVar2);
                                    zzudVar.zzb(zzsiVar2);
                                    throw new zzvz("Fetch failed: fetch response could not be parsed.", e4);
                                }
                            }
                        } catch (sw1 unused5) {
                        }
                        zzudVar2.zze();
                        this.zzf.zzd(zzudVar2);
                        return zzvtVarZzc;
                    } catch (IOException e5) {
                        zzsi zzsiVar3 = zzsi.RPC_ERROR;
                        zzudVar2.zzd(zzsiVar3);
                        zzudVar.zzb(zzsiVar3);
                        throw new zzvz("The client had an error while calling the backend!", e5);
                    } catch (sw1 e6) {
                        zzsi zzsiVar4 = zzsi.RPC_RETURNED_MALFORMED_RESULT;
                        zzudVar2.zzd(zzsiVar4);
                        zzudVar.zzb(zzsiVar4);
                        throw new zzvz("Error parsing the server output", e6);
                    }
                } catch (Throwable th) {
                    httpURLConnection.disconnect();
                    throw th;
                }
            } catch (IOException e7) {
                zzsi zzsiVar5 = zzsi.NO_CONNECTION;
                zzudVar2.zzd(zzsiVar5);
                zzudVar.zzb(zzsiVar5);
                throw new zzvz("Error connecting to ".concat(String.valueOf(httpURLConnection)), e7);
            }
        } catch (Throwable th2) {
            zzudVar2.zze();
            this.zzf.zzd(zzudVar2);
            throw th2;
        }
    }

    public final HttpURLConnection zzb() throws zzwa {
        try {
            return (HttpURLConnection) new URL("https://firebaseremoteconfig.googleapis.com/v1/projects/" + this.zze + "/namespaces/firebase:fetch").openConnection();
        } catch (IOException e) {
            throw new zzwa(e.getMessage());
        }
    }
}
