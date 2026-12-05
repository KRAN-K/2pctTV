package defpackage;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import androidx.work.impl.WorkDatabase;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.spec.ECGenParameterSpec;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cn0 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cn0(en0 en0Var, byte[] bArr) {
        this.a = 0;
        this.b = bArr;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        i02 i02Var;
        i02 i02Var2;
        switch (this.a) {
            case 0:
                byte[] bArr = (byte[]) this.b;
                return c36.a(bArr.length, bArr);
            case 1:
                WorkDatabase workDatabase = ((rr1) this.b).a;
                Long lI = workDatabase.l().i("next_alarm_manager_id");
                int iLongValue = lI != null ? (int) lI.longValue() : 0;
                workDatabase.l().l(new g93("next_alarm_manager_id", Long.valueOf(iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0)));
                return Integer.valueOf(iLongValue);
            case 2:
                return new yw1((JsReplyProxyBoundaryInterface) this.b);
            default:
                String str = (String) this.b;
                String strZ = t00.z("cb_ka_", Integer.toHexString(str.hashCode()));
                try {
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    keyStore.load(null);
                    try {
                        byte[] bytes = str.getBytes(u80.a);
                        xv1.e(bytes, "getBytes(...)");
                        if (bytes.length > 128) {
                            i02Var2 = new i02("challenge-size", null);
                        } else {
                            KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(strZ, 4).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256").setAttestationChallenge(bytes).build();
                            xv1.e(keyGenParameterSpecBuild, "build(...)");
                            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
                            keyPairGenerator.initialize(keyGenParameterSpecBuild);
                            keyPairGenerator.generateKeyPair();
                            Certificate[] certificateChain = keyStore.getCertificateChain(strZ);
                            if (certificateChain == null || certificateChain.length < 2) {
                                i02Var2 = new i02("no-chain", null);
                            } else {
                                ArrayList arrayList = new ArrayList(certificateChain.length);
                                for (Certificate certificate : certificateChain) {
                                    arrayList.add(Base64.encodeToString(certificate.getEncoded(), 2));
                                }
                                i02Var2 = new i02(null, arrayList);
                            }
                        }
                        try {
                            keyStore.deleteEntry(strZ);
                            return i02Var2;
                        } catch (Throwable th) {
                            o56.a(th);
                            return i02Var2;
                        }
                    } catch (Throwable th2) {
                        try {
                            i02Var = new i02(th2.getClass().getName(), null);
                            try {
                                break;
                            } catch (Throwable th3) {
                            }
                            return i02Var;
                        } finally {
                            try {
                                keyStore.deleteEntry(strZ);
                                break;
                            } catch (Throwable th4) {
                                o56.a(th4);
                            }
                        }
                    }
                } catch (Throwable th5) {
                    i02Var = new i02(th5.getClass().getName(), null);
                }
                break;
        }
    }

    public /* synthetic */ cn0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
