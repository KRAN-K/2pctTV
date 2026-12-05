package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.os.Trace;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.view.Surface;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.zip.Adler32;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ah2 implements kl3, xz, xs1, vu1, sq3, w71, ra2, ok4 {
    public static int U;
    public static volatile ah2 V;
    public static final Object W = new Object();
    public static final byte[] X = new byte[0];
    public static ah2 Y;
    public Object R;
    public Object S;
    public Object T;

    public /* synthetic */ ah2(Object obj, Object obj2, Object obj3) {
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
    }

    public static void H(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(ah2.class.getClassLoader());
        }
    }

    public static ah2 K(Context context) {
        if (V == null) {
            synchronized (W) {
                try {
                    if (V == null) {
                        ah2 ah2Var = new ah2();
                        ah2Var.T = context.getApplicationContext();
                        ah2Var.S = new HashSet();
                        ah2Var.R = new HashMap();
                        V = ah2Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return V;
    }

    public static PlaybackStateCompat L(PlaybackStateCompat playbackStateCompat, MediaMetadataCompat mediaMetadataCompat) {
        long j;
        if (playbackStateCompat != null) {
            float f = playbackStateCompat.U;
            long j2 = playbackStateCompat.Y;
            int i = playbackStateCompat.R;
            long j3 = playbackStateCompat.S;
            long j4 = -1;
            if (j3 != -1 && ((i == 3 || i == 4 || i == 5) && j2 > 0)) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j5 = ((long) (f * (jElapsedRealtime - j2))) + j3;
                if (mediaMetadataCompat != null) {
                    Bundle bundle = mediaMetadataCompat.R;
                    if (bundle.containsKey("android.media.metadata.DURATION")) {
                        j4 = bundle.getLong("android.media.metadata.DURATION", 0L);
                    }
                }
                if (j4 < 0 || j5 <= j4) {
                    j = j5 < 0 ? 0L : j5;
                } else {
                    j = j4;
                }
                ArrayList arrayList = new ArrayList();
                long j6 = playbackStateCompat.T;
                long j7 = playbackStateCompat.V;
                int i2 = playbackStateCompat.W;
                CharSequence charSequence = playbackStateCompat.X;
                ArrayList arrayList2 = playbackStateCompat.Z;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                return new PlaybackStateCompat(playbackStateCompat.R, j, j6, playbackStateCompat.U, j7, i2, charSequence, jElapsedRealtime, arrayList, playbackStateCompat.a0, playbackStateCompat.b0);
            }
        }
        return playbackStateCompat;
    }

    public static void Q(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    public static Bundle X(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        H(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    @Override // defpackage.w71
    public void A(vq3 vq3Var) {
        ((w71) this.R).A(vq3Var);
    }

    @Override // defpackage.xs1
    public ImageHeaderParser$ImageType B() {
        List list = (List) this.T;
        tg3 tg3Var = (tg3) ((ze1) this.R).S;
        tg3Var.reset();
        return wv1.c(list, tg3Var, (b96) this.S);
    }

    public void C(k54 k54Var, Map.Entry entry) {
        k54 k54Var2 = (k54) entry.getValue();
        qm qmVar = null;
        qm qmVar2 = new qm(k54Var.g.a, ((gm) entry.getKey()).d, k54Var.c ? (x20) this.S : null, ((gm) entry.getKey()).f, ((gm) entry.getKey()).g);
        int i = ((gm) entry.getKey()).c;
        k54Var2.getClass();
        a96.a();
        k54Var2.a();
        n26.f("Consumer can only be linked once.", !k54Var2.j);
        k54Var2.j = true;
        j54 j54Var = k54Var2.l;
        s70 s70VarH = di5.h(j54Var.c(), new i54(k54Var2, j54Var, i, qmVar2, qmVar), a66.d());
        s70VarH.a(new lg1(s70VarH, new rt0(16, this, k54Var2, false), 0), a66.d());
    }

    @Override // defpackage.xz
    public Object D(wz wzVar) {
        s4 s4Var = new s4(this, 13);
        rv0 rv0VarA = a66.a();
        zk3 zk3Var = wzVar.c;
        if (zk3Var != null) {
            zk3Var.a(s4Var, rv0VarA);
        }
        ((yj1) this.T).R.set(wzVar);
        return "HandlerScheduledFuture-" + ((Callable) this.S).toString();
    }

    public void E(Bundle bundle) {
        HashSet hashSet = (HashSet) this.S;
        String string = ((Context) this.T).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (mu1.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    F((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new ke0(e);
            }
        }
    }

    public Object F(Class cls, HashSet hashSet) {
        Object objB;
        HashMap map = (HashMap) this.R;
        if (j96.a()) {
            try {
                Trace.beginSection(j96.d(cls.getSimpleName()));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                mu1 mu1Var = (mu1) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = mu1Var.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            F(cls2, hashSet);
                        }
                    }
                }
                objB = mu1Var.b((Context) this.T);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th2) {
                throw new ke0(th2);
            }
        }
        Trace.endSection();
        return objB;
    }

    public void G(kb0 kb0Var, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap map = (HashMap) this.R;
        cd3 cd3Var = new cd3(byteArrayOutputStream, map, (HashMap) this.S, (at2) this.T);
        at2 at2Var = (at2) map.get(kb0.class);
        if (at2Var != null) {
            at2Var.encode(kb0Var, cd3Var);
        } else {
            throw new o31("No encoder for " + kb0.class);
        }
    }

    public void I(FileOutputStream fileOutputStream) {
        File file = (File) this.S;
        try {
            fileOutputStream.getFD().sync();
        } catch (IOException unused) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e) {
            Log.e("AtomicFile", "Failed to close file output stream", e);
        }
        if (file.delete()) {
            return;
        }
        Log.e("AtomicFile", "Failed to delete new file " + file);
    }

    public void J(FileOutputStream fileOutputStream) {
        try {
            fileOutputStream.getFD().sync();
        } catch (IOException unused) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e) {
            Log.e("AtomicFile", "Failed to close file output stream", e);
        }
        Q((File) this.S, (File) this.R);
    }

    public pk4 M(String str, n31 n31Var, vj4 vj4Var) {
        Set set = (Set) this.R;
        if (set.contains(n31Var)) {
            return new pk4((wm) this.S, str, n31Var, vj4Var, (qk4) this.T);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", n31Var, set));
    }

    public boolean N(int i, ii0 ii0Var, yc3 yc3Var) {
        ht htVar = (ht) this.R;
        int[] iArr = ii0Var.p0;
        int[] iArr2 = ii0Var.t;
        htVar.a = iArr[0];
        htVar.b = iArr[1];
        htVar.c = ii0Var.q();
        htVar.d = ii0Var.k();
        htVar.i = false;
        htVar.j = i;
        boolean z = htVar.a == 3;
        boolean z2 = htVar.b == 3;
        boolean z3 = z && ii0Var.W > 0.0f;
        boolean z4 = z2 && ii0Var.W > 0.0f;
        if (z3 && iArr2[0] == 4) {
            htVar.a = 1;
        }
        if (z4 && iArr2[1] == 4) {
            htVar.b = 1;
        }
        yc3Var.d(ii0Var, htVar);
        ii0Var.O(htVar.e);
        ii0Var.L(htVar.f);
        ii0Var.E = htVar.h;
        ii0Var.I(htVar.g);
        htVar.j = 0;
        return htVar.i;
    }

    public void O(q22 q22Var) {
        v00 v00Var = (v00) this.T;
        if (v00Var != null) {
            v00Var.run();
        }
        v00 v00Var2 = new v00((f32) this.R, q22Var);
        this.T = v00Var2;
        ((Handler) this.S).postAtFrontOfQueue(v00Var2);
    }

    public byte[] P() throws IOException {
        File file = (File) this.S;
        File file2 = (File) this.R;
        File file3 = (File) this.T;
        if (file3.exists()) {
            Q(file3, file2);
        }
        if (file.exists() && file2.exists() && !file.delete()) {
            Log.e("AtomicFile", "Failed to delete outdated new file " + file);
        }
        FileInputStream fileInputStream = new FileInputStream(file2);
        try {
            byte[] bArr = new byte[fileInputStream.available()];
            int i = 0;
            while (true) {
                int i2 = fileInputStream.read(bArr, i, bArr.length - i);
                if (i2 <= 0) {
                    fileInputStream.close();
                    return bArr;
                }
                i += i2;
                int iAvailable = fileInputStream.available();
                if (iAvailable > bArr.length - i) {
                    byte[] bArr2 = new byte[iAvailable + i];
                    System.arraycopy(bArr, 0, bArr2, 0, i);
                    bArr = bArr2;
                }
            }
        } catch (Throwable th) {
            fileInputStream.close();
            throw th;
        }
    }

    public void R(wm wmVar, int i, boolean z) {
        jm jmVar = (jm) this.T;
        Context context = (Context) this.R;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = wmVar.a;
        String str2 = wmVar.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        ra3 ra3Var = wmVar.c;
        adler32.update(byteBufferAllocate.putInt(ua3.a(ra3Var)).array());
        byte[] bArr = wmVar.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i2 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i2 < i) {
                        break;
                    }
                    gj5.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", wmVar);
                    return;
                }
            }
        }
        Cursor cursorRawQuery = ((bo3) ((p51) this.S)).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str2, String.valueOf(ua3.a(ra3Var))});
        try {
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(jmVar.a(ra3Var, jLongValue, i));
            Set set = ((km) jmVar.b.get(ra3Var)).c;
            if (set.contains(kp3.R)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(kp3.T)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(kp3.S)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str2);
            persistableBundle.putInt("priority", ua3.a(ra3Var));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {wmVar, Integer.valueOf(value), Long.valueOf(jmVar.a(ra3Var, jLongValue, i)), lValueOf, Integer.valueOf(i)};
            if (Log.isLoggable(gj5.c("JobInfoScheduler"), 3)) {
                String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr);
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    public void S(boolean z) {
        ((pg2) this.R).a.setActive(z);
        ArrayList arrayList = (ArrayList) this.T;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mf2) obj).getClass();
        }
    }

    public void T(mg2 mg2Var, Handler handler) {
        pg2 pg2Var = (pg2) this.R;
        if (mg2Var == null) {
            pg2Var.e(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        pg2Var.e(mg2Var, handler);
    }

    public void U(MediaMetadataCompat mediaMetadataCompat) {
        pg2 pg2Var = (pg2) this.R;
        pg2Var.g = mediaMetadataCompat;
        MediaSession mediaSession = pg2Var.a;
        if (mediaMetadataCompat.S == null) {
            Parcel parcelObtain = Parcel.obtain();
            mediaMetadataCompat.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            mediaMetadataCompat.S = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(parcelObtain);
            parcelObtain.recycle();
        }
        mediaSession.setMetadata(mediaMetadataCompat.S);
    }

    public void V(ji0 ji0Var, int i, int i2, int i3) {
        ji0Var.getClass();
        int i4 = ji0Var.b0;
        int i5 = ji0Var.c0;
        ji0Var.b0 = 0;
        ji0Var.c0 = 0;
        ji0Var.O(i2);
        ji0Var.L(i3);
        if (i4 < 0) {
            ji0Var.b0 = 0;
        } else {
            ji0Var.b0 = i4;
        }
        if (i5 < 0) {
            ji0Var.c0 = 0;
        } else {
            ji0Var.c0 = i5;
        }
        ji0 ji0Var2 = (ji0) this.S;
        ji0Var2.t0 = i;
        ji0Var2.U();
    }

    public FileOutputStream W() throws IOException {
        File file = (File) this.S;
        File file2 = (File) this.T;
        if (file2.exists()) {
            Q(file2, (File) this.R);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                throw new IOException("Failed to create directory for " + file);
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e) {
                throw new IOException("Failed to create new file " + file, e);
            }
        }
    }

    public void Y(ji0 ji0Var) {
        ArrayList arrayList = (ArrayList) this.T;
        arrayList.clear();
        int size = ji0Var.q0.size();
        for (int i = 0; i < size; i++) {
            ii0 ii0Var = (ii0) ji0Var.q0.get(i);
            int[] iArr = ii0Var.p0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(ii0Var);
            }
        }
        ji0Var.s0.b = true;
    }

    @Override // defpackage.ra2
    public void a(int i, hg0 hg0Var, long j, int i2) {
        ((MediaCodec) this.R).queueSecureInputBuffer(i, 0, (MediaCodec.CryptoInfo) hg0Var.i, j, i2);
    }

    @Override // defpackage.sq3
    public void b(jx2 jx2Var) {
        long jD;
        long j;
        r26.h((xb4) this.S);
        int i = lw4.a;
        xb4 xb4Var = (xb4) this.S;
        synchronized (xb4Var) {
            try {
                long j2 = xb4Var.c;
                jD = j2 != -9223372036854775807L ? j2 + xb4Var.b : xb4Var.d();
            } catch (Throwable th) {
                throw th;
            }
        }
        xb4 xb4Var2 = (xb4) this.S;
        synchronized (xb4Var2) {
            j = xb4Var2.b;
        }
        if (jD == -9223372036854775807L || j == -9223372036854775807L) {
            return;
        }
        mc1 mc1Var = (mc1) this.R;
        if (j != mc1Var.r) {
            lc1 lc1VarA = mc1Var.a();
            lc1VarA.q = j;
            mc1 mc1Var2 = new mc1(lc1VarA);
            this.R = mc1Var2;
            ((dj4) this.T).d(mc1Var2);
        }
        int iA = jx2Var.a();
        ((dj4) this.T).b(jx2Var, iA, 0);
        ((dj4) this.T).a(jD, 1, iA, 0, null);
    }

    @Override // defpackage.sq3
    public void c(xb4 xb4Var, w71 w71Var, cl4 cl4Var) {
        this.S = xb4Var;
        cl4Var.a();
        cl4Var.b();
        dj4 dj4VarZ = w71Var.z(cl4Var.d, 5);
        this.T = dj4VarZ;
        dj4VarZ.d((mc1) this.R);
    }

    @Override // defpackage.ra2
    public void d(Bundle bundle) {
        ((MediaCodec) this.R).setParameters(bundle);
    }

    @Override // defpackage.ra2
    public void e(int i, int i2, long j, int i3) {
        ((MediaCodec) this.R).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // defpackage.ra2
    public void flush() {
        ((MediaCodec) this.R).flush();
    }

    @Override // defpackage.vu1
    public Uri g() {
        return (Uri) this.R;
    }

    @Override // defpackage.vu1
    public ClipDescription getDescription() {
        return (ClipDescription) this.S;
    }

    @Override // defpackage.ra2
    public MediaFormat h() {
        return ((MediaCodec) this.R).getOutputFormat();
    }

    @Override // defpackage.xs1
    public int i() {
        List list = (List) this.T;
        tg3 tg3Var = (tg3) ((ze1) this.R).S;
        tg3Var.reset();
        return wv1.b(list, tg3Var, (b96) this.S);
    }

    @Override // defpackage.vu1
    public Uri k() {
        return (Uri) this.T;
    }

    @Override // defpackage.ra2
    public void l(int i, long j) {
        ((MediaCodec) this.R).releaseOutputBuffer(i, j);
    }

    @Override // defpackage.ra2
    public int m() {
        return ((MediaCodec) this.R).dequeueInputBuffer(0L);
    }

    @Override // defpackage.ra2
    public void n(mb2 mb2Var, Handler handler) {
        ((MediaCodec) this.R).setOnFrameRenderedListener(new ph(this, mb2Var, 1), handler);
    }

    @Override // defpackage.ra2
    public int o(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        MediaCodec mediaCodec = (MediaCodec) this.R;
        do {
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && lw4.a < 21) {
                this.T = mediaCodec.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // defpackage.xs1
    public Bitmap p(BitmapFactory.Options options) {
        tg3 tg3Var = (tg3) ((ze1) this.R).S;
        tg3Var.reset();
        return BitmapFactory.decodeStream(tg3Var, null, options);
    }

    @Override // defpackage.ra2
    public void q(int i, boolean z) {
        ((MediaCodec) this.R).releaseOutputBuffer(i, z);
    }

    @Override // defpackage.w71
    public void r() {
        ((w71) this.R).r();
    }

    @Override // defpackage.ra2
    public void release() {
        MediaCodec mediaCodec = (MediaCodec) this.R;
        this.S = null;
        this.T = null;
        try {
            int i = lw4.a;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
        } finally {
            mediaCodec.release();
        }
    }

    @Override // defpackage.ra2
    public void s(int i) {
        ((MediaCodec) this.R).setVideoScalingMode(i);
    }

    @Override // defpackage.vu1
    public Object t() {
        return null;
    }

    @Override // defpackage.xs1
    public void u() {
        tg3 tg3Var = (tg3) ((ze1) this.R).S;
        synchronized (tg3Var) {
            tg3Var.T = tg3Var.R.length;
        }
    }

    @Override // defpackage.kl3
    public al3 v(al3 al3Var, lv2 lv2Var) {
        Drawable drawable = (Drawable) al3Var.get();
        if (drawable instanceof BitmapDrawable) {
            return ((jf4) this.S).v(ku.e((ju) this.R, ((BitmapDrawable) drawable).getBitmap()), lv2Var);
        }
        if (drawable instanceof dh1) {
            return ((im0) this.T).v(al3Var, lv2Var);
        }
        return null;
    }

    @Override // defpackage.ra2
    public ByteBuffer w(int i) {
        return lw4.a >= 21 ? ((MediaCodec) this.R).getInputBuffer(i) : ((ByteBuffer[]) this.S)[i];
    }

    @Override // defpackage.ra2
    public void x(Surface surface) {
        ((MediaCodec) this.R).setOutputSurface(surface);
    }

    @Override // defpackage.ra2
    public ByteBuffer y(int i) {
        return lw4.a >= 21 ? ((MediaCodec) this.R).getOutputBuffer(i) : ((ByteBuffer[]) this.T)[i];
    }

    @Override // defpackage.w71
    public dj4 z(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.T;
        w71 w71Var = (w71) this.R;
        if (i2 != 3) {
            return w71Var.z(i, i2);
        }
        z34 z34Var = (z34) sparseArray.get(i);
        if (z34Var != null) {
            return z34Var;
        }
        z34 z34Var2 = new z34(w71Var.z(i, i2), (o34) this.S);
        sparseArray.put(i, z34Var2);
        return z34Var2;
    }

    public ah2(InputStream inputStream, ArrayList arrayList, b96 b96Var) {
        j26.c(b96Var, "Argument must not be null");
        this.S = b96Var;
        j26.c(arrayList, "Argument must not be null");
        this.T = arrayList;
        this.R = new ze1(inputStream, b96Var);
    }

    public ah2(String str) {
        lc1 lc1Var = new lc1();
        lc1Var.l = nl2.n(str);
        this.R = new mc1(lc1Var);
    }

    public ah2(w71 w71Var, o34 o34Var) {
        this.R = w71Var;
        this.S = o34Var;
        this.T = new SparseArray();
    }

    public ah2(File file) {
        this.R = file;
        this.S = new File(file.getPath() + ".new");
        this.T = new File(file.getPath() + ".bak");
    }

    @Override // defpackage.vu1
    public void j() {
    }

    public ah2(Runnable runnable) {
        this.S = new CopyOnWriteArrayList();
        this.T = new HashMap();
        this.R = runnable;
    }

    public ah2(wj... wjVarArr) {
        tv3 tv3Var = new tv3();
        qx3 qx3Var = new qx3();
        qx3Var.c = 1.0f;
        qx3Var.d = 1.0f;
        uj ujVar = uj.e;
        qx3Var.e = ujVar;
        qx3Var.f = ujVar;
        qx3Var.g = ujVar;
        qx3Var.h = ujVar;
        ByteBuffer byteBuffer = wj.a;
        qx3Var.k = byteBuffer;
        qx3Var.l = byteBuffer.asShortBuffer();
        qx3Var.m = byteBuffer;
        qx3Var.b = -1;
        wj[] wjVarArr2 = new wj[wjVarArr.length + 2];
        this.R = wjVarArr2;
        System.arraycopy(wjVarArr, 0, wjVarArr2, 0, wjVarArr.length);
        this.S = tv3Var;
        this.T = qx3Var;
        wjVarArr2[wjVarArr.length] = tv3Var;
        wjVarArr2[wjVarArr.length + 1] = qx3Var;
    }

    public ah2(t31 t31Var, aw3 aw3Var, w31 w31Var) {
        this.T = t31Var;
        this.S = aw3Var;
        this.R = w31Var;
    }
}
