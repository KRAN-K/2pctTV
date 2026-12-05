package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dz5 {
    public static final Charset b = Charset.forName("UTF-8");
    public final InputStream a;

    public dz5(InputStream inputStream) {
        this.a = inputStream;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x01ff A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0105  */
    /* JADX WARN: Code duplicated, block: B:48:0x010d  */
    /* JADX WARN: Code duplicated, block: B:49:0x010f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0117  */
    /* JADX WARN: Code duplicated, block: B:52:0x011a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0122  */
    /* JADX WARN: Code duplicated, block: B:55:0x0125  */
    /* JADX WARN: Code duplicated, block: B:57:0x012d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0140 A[Catch: all -> 0x005f, IllegalStateException -> 0x0062, rk6 -> 0x0065, TryCatch #2 {all -> 0x005f, blocks: (B:3:0x0016, B:5:0x003b, B:7:0x0049, B:9:0x0053, B:16:0x0068, B:17:0x006f, B:19:0x0077, B:21:0x008b, B:23:0x0091, B:25:0x0097, B:27:0x009d, B:43:0x00e6, B:58:0x012f, B:60:0x0140, B:62:0x0146, B:64:0x014c, B:66:0x0168, B:67:0x016e, B:69:0x017f, B:70:0x0184, B:85:0x01c6, B:87:0x01ca, B:89:0x01d2, B:90:0x01f3, B:91:0x01fe, B:92:0x01ff, B:93:0x0206, B:94:0x0207, B:95:0x0212, B:96:0x0213, B:97:0x021e, B:98:0x021f, B:99:0x0226, B:100:0x0227, B:103:0x0231, B:104:0x0238, B:105:0x0239, B:106:0x023e), top: B:110:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01ca A[Catch: all -> 0x005f, IllegalStateException -> 0x0062, rk6 -> 0x0065, TryCatch #2 {all -> 0x005f, blocks: (B:3:0x0016, B:5:0x003b, B:7:0x0049, B:9:0x0053, B:16:0x0068, B:17:0x006f, B:19:0x0077, B:21:0x008b, B:23:0x0091, B:25:0x0097, B:27:0x009d, B:43:0x00e6, B:58:0x012f, B:60:0x0140, B:62:0x0146, B:64:0x014c, B:66:0x0168, B:67:0x016e, B:69:0x017f, B:70:0x0184, B:85:0x01c6, B:87:0x01ca, B:89:0x01d2, B:90:0x01f3, B:91:0x01fe, B:92:0x01ff, B:93:0x0206, B:94:0x0207, B:95:0x0212, B:96:0x0213, B:97:0x021e, B:98:0x021f, B:99:0x0226, B:100:0x0227, B:103:0x0231, B:104:0x0238, B:105:0x0239, B:106:0x023e), top: B:110:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01d1  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final si6 a() {
        int i;
        String strE;
        int i2;
        xk6 xk6Var;
        int i3;
        String str = "status";
        InputStream inputStream = this.a;
        try {
            try {
                qk6 qk6VarF = d16.f(new na5(new StringReader(new String(h16.a(inputStream), b)))).f();
                xk6 xk6Var2 = qk6VarF.R;
                if (!xk6Var2.containsKey("key") || ((jk6) xk6Var2.get("key")).R.size() == 0) {
                    throw new rk6("invalid keyset");
                }
                ki6 ki6VarO = si6.o();
                if (xk6Var2.containsKey("primaryKeyId")) {
                    ki6VarO.j(qk6VarF.g("primaryKeyId").d());
                }
                jk6 jk6Var = (jk6) xk6Var2.get("key");
                int i4 = 0;
                while (i4 < jk6Var.R.size()) {
                    qk6 qk6VarF2 = ((kk6) jk6Var.R.get(i4)).f();
                    xk6 xk6Var3 = qk6VarF2.R;
                    if (!xk6Var3.containsKey("keyData") || !xk6Var3.containsKey(str) || !xk6Var3.containsKey("keyId") || !xk6Var3.containsKey("outputPrefixType")) {
                        throw new rk6("invalid key");
                    }
                    li6 li6VarO = qi6.o();
                    String strE2 = qk6VarF2.g(str).e();
                    String str2 = str;
                    int iHashCode = strE2.hashCode();
                    jk6 jk6Var2 = jk6Var;
                    int i5 = 3;
                    if (iHashCode == -891611359) {
                        if (!strE2.equals("ENABLED")) {
                            throw new rk6("unknown status: ".concat(strE2));
                        }
                        i = 3;
                        li6VarO.m(i);
                        li6VarO.j(qk6VarF2.g("keyId").d());
                        strE = qk6VarF2.g("outputPrefixType").e();
                        switch (strE.hashCode()) {
                            case -2053249079:
                                if (!strE.equals("LEGACY")) {
                                    throw new rk6("unknown output prefix type: ".concat(strE));
                                }
                                i2 = 4;
                                li6VarO.l(i2);
                                qk6 qk6Var = (qk6) xk6Var3.get("keyData");
                                xk6Var = qk6Var.R;
                                if (xk6Var.containsKey("typeUrl")) {
                                }
                                throw new rk6("invalid keyData");
                            case 80904:
                                if (!strE.equals("RAW")) {
                                    throw new rk6("unknown output prefix type: ".concat(strE));
                                }
                                i2 = 5;
                                li6VarO.l(i2);
                                qk6 qk6Var2 = (qk6) xk6Var3.get("keyData");
                                xk6Var = qk6Var2.R;
                                if (xk6Var.containsKey("typeUrl")) {
                                }
                                throw new rk6("invalid keyData");
                            case 2575090:
                                if (!strE.equals("TINK")) {
                                    throw new rk6("unknown output prefix type: ".concat(strE));
                                }
                                i2 = 3;
                                li6VarO.l(i2);
                                qk6 qk6Var3 = (qk6) xk6Var3.get("keyData");
                                xk6Var = qk6Var3.R;
                                if (xk6Var.containsKey("typeUrl")) {
                                }
                                throw new rk6("invalid keyData");
                            case 1761684556:
                                if (!strE.equals("CRUNCHY")) {
                                    throw new rk6("unknown output prefix type: ".concat(strE));
                                }
                                i2 = 6;
                                li6VarO.l(i2);
                                qk6 qk6Var4 = (qk6) xk6Var3.get("keyData");
                                xk6Var = qk6Var4.R;
                                if (xk6Var.containsKey("typeUrl")) {
                                }
                                throw new rk6("invalid keyData");
                            default:
                                throw new rk6("unknown output prefix type: ".concat(strE));
                        }
                    }
                    if (iHashCode == 478389753) {
                        if (!strE2.equals("DESTROYED")) {
                            throw new rk6("unknown status: ".concat(strE2));
                        }
                        i = 5;
                        li6VarO.m(i);
                        li6VarO.j(qk6VarF2.g("keyId").d());
                        strE = qk6VarF2.g("outputPrefixType").e();
                        switch (strE.hashCode()) {
                            case -2053249079:
                                if (!strE.equals("LEGACY")) {
                                    throw new rk6("unknown output prefix type: ".concat(strE));
                                }
                                i2 = 4;
                                li6VarO.l(i2);
                                qk6 qk6Var5 = (qk6) xk6Var3.get("keyData");
                                xk6Var = qk6Var5.R;
                                if (xk6Var.containsKey("typeUrl")) {
                                }
                                throw new rk6("invalid keyData");
                            case 80904:
                                if (!strE.equals("RAW")) {
                                    throw new rk6("unknown output prefix type: ".concat(strE));
                                }
                                i2 = 5;
                                li6VarO.l(i2);
                                qk6 qk6Var6 = (qk6) xk6Var3.get("keyData");
                                xk6Var = qk6Var6.R;
                                if (xk6Var.containsKey("typeUrl")) {
                                }
                                throw new rk6("invalid keyData");
                            case 2575090:
                                if (!strE.equals("TINK")) {
                                    throw new rk6("unknown output prefix type: ".concat(strE));
                                }
                                i2 = 3;
                                li6VarO.l(i2);
                                qk6 qk6Var7 = (qk6) xk6Var3.get("keyData");
                                xk6Var = qk6Var7.R;
                                if (xk6Var.containsKey("typeUrl")) {
                                }
                                throw new rk6("invalid keyData");
                            case 1761684556:
                                if (!strE.equals("CRUNCHY")) {
                                    throw new rk6("unknown output prefix type: ".concat(strE));
                                }
                                i2 = 6;
                                li6VarO.l(i2);
                                qk6 qk6Var8 = (qk6) xk6Var3.get("keyData");
                                xk6Var = qk6Var8.R;
                                if (xk6Var.containsKey("typeUrl")) {
                                }
                                throw new rk6("invalid keyData");
                            default:
                                throw new rk6("unknown output prefix type: ".concat(strE));
                        }
                    }
                    if (iHashCode != 1053567612 || !strE2.equals("DISABLED")) {
                        throw new rk6("unknown status: ".concat(strE2));
                    }
                    i = 4;
                    li6VarO.m(i);
                    li6VarO.j(qk6VarF2.g("keyId").d());
                    strE = qk6VarF2.g("outputPrefixType").e();
                    switch (strE.hashCode()) {
                        case -2053249079:
                            if (!strE.equals("LEGACY")) {
                                throw new rk6("unknown output prefix type: ".concat(strE));
                            }
                            i2 = 4;
                            li6VarO.l(i2);
                            qk6 qk6Var9 = (qk6) xk6Var3.get("keyData");
                            xk6Var = qk6Var9.R;
                            if (xk6Var.containsKey("typeUrl") || !xk6Var.containsKey("value") || !xk6Var.containsKey("keyMaterialType")) {
                                throw new rk6("invalid keyData");
                            }
                            byte[] bArrA = wj6.a(qk6Var9.g("value").e());
                            fi6 fi6VarM = gi6.m();
                            String strE3 = qk6Var9.g("typeUrl").e();
                            if (fi6VarM.T) {
                                fi6VarM.h();
                                fi6VarM.T = false;
                            }
                            gi6.r((gi6) fi6VarM.S, strE3);
                            ua5 ua5VarI = va5.i(0, bArrA, bArrA.length);
                            if (fi6VarM.T) {
                                fi6VarM.h();
                                fi6VarM.T = false;
                            }
                            ((gi6) fi6VarM.S).zzf = ua5VarI;
                            String strE4 = qk6Var9.g("keyMaterialType").e();
                            switch (strE4.hashCode()) {
                                case -1881281466:
                                    if (!strE4.equals("REMOTE")) {
                                        throw new rk6("unknown key material type: ".concat(strE4));
                                    }
                                    i3 = 5;
                                    if (fi6VarM.T) {
                                        fi6VarM.h();
                                        fi6VarM.T = false;
                                    }
                                    gi6.t((gi6) fi6VarM.S, i3);
                                    li6VarO.i((gi6) fi6VarM.e());
                                    ki6VarO.i((qi6) li6VarO.e());
                                    i4++;
                                    str = str2;
                                    jk6Var = jk6Var2;
                                    break;
                                    break;
                                case -1609477353:
                                    if (!strE4.equals("SYMMETRIC")) {
                                        throw new rk6("unknown key material type: ".concat(strE4));
                                    }
                                    i5 = 2;
                                    i3 = i5;
                                    if (fi6VarM.T) {
                                        fi6VarM.h();
                                        fi6VarM.T = false;
                                    }
                                    gi6.t((gi6) fi6VarM.S, i3);
                                    li6VarO.i((gi6) fi6VarM.e());
                                    ki6VarO.i((qi6) li6VarO.e());
                                    i4++;
                                    str = str2;
                                    jk6Var = jk6Var2;
                                    break;
                                    break;
                                case 249237018:
                                    if (!strE4.equals("ASYMMETRIC_PRIVATE")) {
                                        throw new rk6("unknown key material type: ".concat(strE4));
                                    }
                                    i3 = i5;
                                    if (fi6VarM.T) {
                                        fi6VarM.h();
                                        fi6VarM.T = false;
                                    }
                                    gi6.t((gi6) fi6VarM.S, i3);
                                    li6VarO.i((gi6) fi6VarM.e());
                                    ki6VarO.i((qi6) li6VarO.e());
                                    i4++;
                                    str = str2;
                                    jk6Var = jk6Var2;
                                    break;
                                case 1534613202:
                                    if (!strE4.equals("ASYMMETRIC_PUBLIC")) {
                                        throw new rk6("unknown key material type: ".concat(strE4));
                                    }
                                    i3 = 4;
                                    if (fi6VarM.T) {
                                        fi6VarM.h();
                                        fi6VarM.T = false;
                                    }
                                    gi6.t((gi6) fi6VarM.S, i3);
                                    li6VarO.i((gi6) fi6VarM.e());
                                    ki6VarO.i((qi6) li6VarO.e());
                                    i4++;
                                    str = str2;
                                    jk6Var = jk6Var2;
                                    break;
                                    break;
                                default:
                                    throw new rk6("unknown key material type: ".concat(strE4));
                            }
                            break;
                        case 80904:
                            if (!strE.equals("RAW")) {
                                throw new rk6("unknown output prefix type: ".concat(strE));
                            }
                            i2 = 5;
                            li6VarO.l(i2);
                            qk6 qk6Var10 = (qk6) xk6Var3.get("keyData");
                            xk6Var = qk6Var10.R;
                            if (xk6Var.containsKey("typeUrl")) {
                            }
                            throw new rk6("invalid keyData");
                        case 2575090:
                            if (!strE.equals("TINK")) {
                                throw new rk6("unknown output prefix type: ".concat(strE));
                            }
                            i2 = 3;
                            li6VarO.l(i2);
                            qk6 qk6Var11 = (qk6) xk6Var3.get("keyData");
                            xk6Var = qk6Var11.R;
                            if (xk6Var.containsKey("typeUrl")) {
                            }
                            throw new rk6("invalid keyData");
                        case 1761684556:
                            if (!strE.equals("CRUNCHY")) {
                                throw new rk6("unknown output prefix type: ".concat(strE));
                            }
                            i2 = 6;
                            li6VarO.l(i2);
                            qk6 qk6Var12 = (qk6) xk6Var3.get("keyData");
                            xk6Var = qk6Var12.R;
                            if (xk6Var.containsKey("typeUrl")) {
                            }
                            throw new rk6("invalid keyData");
                        default:
                            throw new rk6("unknown output prefix type: ".concat(strE));
                    }
                }
                si6 si6Var = (si6) ki6VarO.e();
                inputStream.close();
                return si6Var;
            } catch (Throwable th) {
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            e = e;
            throw new IOException(e);
        } catch (rk6 e2) {
            e = e2;
            throw new IOException(e);
        }
    }
}
