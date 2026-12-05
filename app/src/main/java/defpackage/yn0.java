package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class yn0 {
    public static final char[] a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    public static void a(uw4 uw4Var, StringBuilder sb, int i, boolean z) {
        while (i > 1) {
            if (uw4Var.c() < 11) {
                throw nc1.a();
            }
            int iD = uw4Var.d(11);
            sb.append(f(iD / 45));
            sb.append(f(iD % 45));
            i -= 2;
        }
        if (i == 1) {
            if (uw4Var.c() < 6) {
                throw nc1.a();
            }
            sb.append(f(uw4Var.d(6)));
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        } else {
                            sb.setCharAt(length, (char) 29);
                        }
                    } else {
                        sb.setCharAt(length, (char) 29);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0147  */
    /* JADX WARN: Code duplicated, block: B:121:0x0153 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x0157  */
    /* JADX WARN: Code duplicated, block: B:125:0x015b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x0160  */
    /* JADX WARN: Code duplicated, block: B:129:0x0164 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x016d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x016f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0178  */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:140:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x017d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x018c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x018e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x0196  */
    /* JADX WARN: Code duplicated, block: B:155:0x0199  */
    /* JADX WARN: Code duplicated, block: B:23:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0083 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x009e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00be  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f1 A[PHI: r17
  0x00f1: PHI (r17v2 int) = (r17v1 int), (r17v1 int), (r17v4 int), (r17v1 int) binds: [B:68:0x00d5, B:74:0x00e1, B:81:0x00ef, B:80:0x00ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:93:0x0109 A[PHI: r28
  0x0109: PHI (r28v6 boolean) = (r28v5 boolean), (r28v5 boolean), (r28v5 boolean), (r28v7 boolean), (r28v7 boolean), (r28v7 boolean) binds: [B:95:0x010f, B:97:0x0113, B:99:0x0117, B:86:0x00fb, B:88:0x00ff, B:90:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x010b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    public static void b(uw4 uw4Var, StringBuilder sb, int i, t80 t80Var, ArrayList arrayList, Map map) {
        Charset charsetForName;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z4;
        boolean z5;
        boolean z6;
        Charset charset;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        byte b;
        int i9;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        byte b2;
        if (i * 8 > uw4Var.c()) {
            throw nc1.a();
        }
        byte[] bArr = new byte[i];
        int i11 = 0;
        for (int i12 = 0; i12 < i; i12++) {
            bArr[i12] = (byte) uw4Var.d(8);
        }
        if (t80Var == null) {
            Charset charset2 = b24.b;
            if (map != null) {
                vn0 vn0Var = vn0.U;
                if (map.containsKey(vn0Var)) {
                    charsetForName = Charset.forName(map.get(vn0Var).toString());
                } else {
                    z = true;
                    if (i > 2 || !(((b2 = bArr[0]) == -2 && bArr[1] == -1) || (b2 == -1 && bArr[1] == -2))) {
                        if (charset2 != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i <= 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        int i13 = 0;
                        int i14 = 0;
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                        int i15 = 0;
                        int i16 = 0;
                        z4 = z2;
                        z5 = true;
                        while (i2 < i && (z || z4 || z5)) {
                            z10 = z;
                            b = bArr[i2];
                            Charset charset3 = charset2;
                            i9 = b & 255;
                            if (z5) {
                                if (i3 > 0) {
                                    if ((b & 128) != 0) {
                                        i3--;
                                    }
                                    if (!z10) {
                                        z12 = z10;
                                    } else if (i9 > 127 || i9 >= 160) {
                                        if (i9 > 159 && (i9 < 192 || i9 == 215 || i9 == 247)) {
                                            i8++;
                                        }
                                        z12 = z10;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z4) {
                                        z13 = z12;
                                    } else if (i4 > 0) {
                                        z13 = z12;
                                        if (i9 >= 64 || i9 == 127 || i9 > 252) {
                                            z4 = false;
                                        } else {
                                            i4--;
                                        }
                                    } else {
                                        z13 = z12;
                                        if (i9 != 128 || i9 == 160 || i9 > 239) {
                                            z4 = false;
                                        } else if (i9 <= 160 || i9 >= 224) {
                                            if (i9 > 127) {
                                                i4++;
                                                int i17 = i15 + 1;
                                                if (i17 > i13) {
                                                    i13 = i17;
                                                    i15 = i13;
                                                } else {
                                                    i15 = i17;
                                                }
                                            } else {
                                                i15 = 0;
                                            }
                                            i16 = 0;
                                        } else {
                                            i14++;
                                            int i18 = i16 + 1;
                                            if (i18 > i11) {
                                                i11 = i18;
                                                i16 = i11;
                                            } else {
                                                i16 = i18;
                                            }
                                            i15 = 0;
                                        }
                                    }
                                    i2++;
                                    z = z13;
                                    charset2 = charset3;
                                } else {
                                    z11 = z5;
                                    if ((b & 128) != 0) {
                                        if ((b & 64) != 0) {
                                            i10 = i3 + 1;
                                            if ((b & 32) == 0) {
                                                i5++;
                                            } else {
                                                i10 = i3 + 2;
                                                if ((b & 16) == 0) {
                                                    i6++;
                                                } else {
                                                    i3 += 3;
                                                    if ((b & 8) == 0) {
                                                        i7++;
                                                    }
                                                    if (!z10) {
                                                        z12 = z10;
                                                    } else {
                                                        if (i9 > 127) {
                                                        }
                                                        if (i9 > 159) {
                                                            i8++;
                                                        }
                                                        z12 = z10;
                                                    }
                                                    if (z4) {
                                                        z13 = z12;
                                                    } else if (i4 > 0) {
                                                        z13 = z12;
                                                        if (i9 >= 64) {
                                                            z4 = false;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                        if (i9 != 128) {
                                                            z4 = false;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                    }
                                                    i2++;
                                                    z = z13;
                                                    charset2 = charset3;
                                                }
                                            }
                                            i3 = i10;
                                        }
                                    }
                                }
                                z5 = false;
                                if (!z10) {
                                    z12 = z10;
                                } else {
                                    if (i9 > 127) {
                                    }
                                    if (i9 > 159) {
                                        i8++;
                                    }
                                    z12 = z10;
                                }
                                if (z4) {
                                    z13 = z12;
                                } else if (i4 > 0) {
                                    z13 = z12;
                                    if (i9 >= 64) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                } else {
                                    z13 = z12;
                                    if (i9 != 128) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                }
                                i2++;
                                z = z13;
                                charset2 = charset3;
                            } else {
                                z11 = z5;
                            }
                            z5 = z11;
                            if (!z10) {
                                z12 = z10;
                            } else {
                                if (i9 > 127) {
                                }
                                if (i9 > 159) {
                                    i8++;
                                }
                                z12 = z10;
                            }
                            if (z4) {
                                z13 = z12;
                            } else if (i4 > 0) {
                                z13 = z12;
                                if (i9 >= 64) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                            } else {
                                z13 = z12;
                                if (i9 != 128) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                            }
                            i2++;
                            z = z13;
                            charset2 = charset3;
                        }
                        z6 = z;
                        charset = charset2;
                        z7 = z5;
                        if (z7 || i3 <= 0) {
                            z8 = z7;
                        } else {
                            z8 = false;
                        }
                        if (z4 || i4 <= 0) {
                            z9 = z4;
                        } else {
                            z9 = false;
                        }
                        if (!z8 && (z3 || i5 + i6 + i7 > 0)) {
                            charsetForName = StandardCharsets.UTF_8;
                        } else if (!z9 && (b24.d || i11 >= 3 || i13 >= 3)) {
                            charsetForName = charset;
                        } else if (z6 || !z9) {
                            if (z6) {
                                charsetForName = StandardCharsets.ISO_8859_1;
                            } else if (z9) {
                                charsetForName = charset;
                            } else if (z8) {
                                charsetForName = StandardCharsets.UTF_8;
                            } else {
                                charsetForName = b24.a;
                            }
                        } else if (!(i11 == 2 && i14 == 2) && i8 * 10 < i) {
                            charsetForName = StandardCharsets.ISO_8859_1;
                        } else {
                            charsetForName = charset;
                        }
                    } else {
                        charsetForName = StandardCharsets.UTF_16;
                    }
                }
            } else {
                z = true;
                if (i > 2) {
                    if (charset2 != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i <= 3) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    int i19 = 0;
                    int i110 = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                    i7 = 0;
                    i8 = 0;
                    int i111 = 0;
                    int i112 = 0;
                    z4 = z2;
                    z5 = true;
                    while (i2 < i) {
                        z10 = z;
                        b = bArr[i2];
                        Charset charset4 = charset2;
                        i9 = b & 255;
                        if (z5) {
                            if (i3 > 0) {
                                if ((b & 128) != 0) {
                                    i3--;
                                }
                                if (!z10) {
                                    z12 = z10;
                                } else {
                                    if (i9 > 127) {
                                    }
                                    if (i9 > 159) {
                                        i8++;
                                    }
                                    z12 = z10;
                                }
                                if (z4) {
                                    z13 = z12;
                                } else if (i4 > 0) {
                                    z13 = z12;
                                    if (i9 >= 64) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                } else {
                                    z13 = z12;
                                    if (i9 != 128) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                }
                                i2++;
                                z = z13;
                                charset2 = charset4;
                            } else {
                                z11 = z5;
                                if ((b & 128) != 0) {
                                    if ((b & 64) != 0) {
                                        i10 = i3 + 1;
                                        if ((b & 32) == 0) {
                                            i5++;
                                        } else {
                                            i10 = i3 + 2;
                                            if ((b & 16) == 0) {
                                                i6++;
                                            } else {
                                                i3 += 3;
                                                if ((b & 8) == 0) {
                                                    i7++;
                                                }
                                                if (!z10) {
                                                    z12 = z10;
                                                } else {
                                                    if (i9 > 127) {
                                                    }
                                                    if (i9 > 159) {
                                                        i8++;
                                                    }
                                                    z12 = z10;
                                                }
                                                if (z4) {
                                                    z13 = z12;
                                                } else if (i4 > 0) {
                                                    z13 = z12;
                                                    if (i9 >= 64) {
                                                        z4 = false;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                } else {
                                                    z13 = z12;
                                                    if (i9 != 128) {
                                                        z4 = false;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                i2++;
                                                z = z13;
                                                charset2 = charset4;
                                            }
                                        }
                                        i3 = i10;
                                    }
                                }
                            }
                            z5 = false;
                            if (!z10) {
                                z12 = z10;
                            } else {
                                if (i9 > 127) {
                                }
                                if (i9 > 159) {
                                    i8++;
                                }
                                z12 = z10;
                            }
                            if (z4) {
                                z13 = z12;
                            } else if (i4 > 0) {
                                z13 = z12;
                                if (i9 >= 64) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                            } else {
                                z13 = z12;
                                if (i9 != 128) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                            }
                            i2++;
                            z = z13;
                            charset2 = charset4;
                        } else {
                            z11 = z5;
                        }
                        z5 = z11;
                        if (!z10) {
                            z12 = z10;
                        } else {
                            if (i9 > 127) {
                            }
                            if (i9 > 159) {
                                i8++;
                            }
                            z12 = z10;
                        }
                        if (z4) {
                            z13 = z12;
                        } else if (i4 > 0) {
                            z13 = z12;
                            if (i9 >= 64) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                        } else {
                            z13 = z12;
                            if (i9 != 128) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                        }
                        i2++;
                        z = z13;
                        charset2 = charset4;
                    }
                    z6 = z;
                    charset = charset2;
                    z7 = z5;
                    if (z7) {
                        z8 = z7;
                    } else {
                        z8 = z7;
                    }
                    if (z4) {
                        z9 = z4;
                    } else {
                        z9 = z4;
                    }
                    if (!z8) {
                        if (!z9) {
                            if (z6) {
                                if (z6) {
                                    charsetForName = StandardCharsets.ISO_8859_1;
                                } else if (z9) {
                                    charsetForName = charset;
                                } else if (z8) {
                                    charsetForName = StandardCharsets.UTF_8;
                                } else {
                                    charsetForName = b24.a;
                                }
                            } else if (z6) {
                                charsetForName = StandardCharsets.ISO_8859_1;
                            } else if (z9) {
                                charsetForName = charset;
                            } else if (z8) {
                                charsetForName = StandardCharsets.UTF_8;
                            } else {
                                charsetForName = b24.a;
                            }
                        } else if (z6) {
                            if (z6) {
                                charsetForName = StandardCharsets.ISO_8859_1;
                            } else if (z9) {
                                charsetForName = charset;
                            } else if (z8) {
                                charsetForName = StandardCharsets.UTF_8;
                            } else {
                                charsetForName = b24.a;
                            }
                        } else if (z6) {
                            charsetForName = StandardCharsets.ISO_8859_1;
                        } else if (z9) {
                            charsetForName = charset;
                        } else if (z8) {
                            charsetForName = StandardCharsets.UTF_8;
                        } else {
                            charsetForName = b24.a;
                        }
                    } else if (!z9) {
                        if (z6) {
                            if (z6) {
                                charsetForName = StandardCharsets.ISO_8859_1;
                            } else if (z9) {
                                charsetForName = charset;
                            } else if (z8) {
                                charsetForName = StandardCharsets.UTF_8;
                            } else {
                                charsetForName = b24.a;
                            }
                        } else if (z6) {
                            charsetForName = StandardCharsets.ISO_8859_1;
                        } else if (z9) {
                            charsetForName = charset;
                        } else if (z8) {
                            charsetForName = StandardCharsets.UTF_8;
                        } else {
                            charsetForName = b24.a;
                        }
                    } else if (z6) {
                        if (z6) {
                            charsetForName = StandardCharsets.ISO_8859_1;
                        } else if (z9) {
                            charsetForName = charset;
                        } else if (z8) {
                            charsetForName = StandardCharsets.UTF_8;
                        } else {
                            charsetForName = b24.a;
                        }
                    } else if (z6) {
                        charsetForName = StandardCharsets.ISO_8859_1;
                    } else if (z9) {
                        charsetForName = charset;
                    } else if (z8) {
                        charsetForName = StandardCharsets.UTF_8;
                    } else {
                        charsetForName = b24.a;
                    }
                } else {
                    if (charset2 != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i <= 3) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    int i113 = 0;
                    int i114 = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                    i7 = 0;
                    i8 = 0;
                    int i115 = 0;
                    int i116 = 0;
                    z4 = z2;
                    z5 = true;
                    while (i2 < i) {
                        z10 = z;
                        b = bArr[i2];
                        Charset charset5 = charset2;
                        i9 = b & 255;
                        if (z5) {
                            if (i3 > 0) {
                                if ((b & 128) != 0) {
                                    i3--;
                                }
                                if (!z10) {
                                    z12 = z10;
                                } else {
                                    if (i9 > 127) {
                                    }
                                    if (i9 > 159) {
                                        i8++;
                                    }
                                    z12 = z10;
                                }
                                if (z4) {
                                    z13 = z12;
                                } else if (i4 > 0) {
                                    z13 = z12;
                                    if (i9 >= 64) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                } else {
                                    z13 = z12;
                                    if (i9 != 128) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                }
                                i2++;
                                z = z13;
                                charset2 = charset5;
                            } else {
                                z11 = z5;
                                if ((b & 128) != 0) {
                                    if ((b & 64) != 0) {
                                        i10 = i3 + 1;
                                        if ((b & 32) == 0) {
                                            i5++;
                                        } else {
                                            i10 = i3 + 2;
                                            if ((b & 16) == 0) {
                                                i6++;
                                            } else {
                                                i3 += 3;
                                                if ((b & 8) == 0) {
                                                    i7++;
                                                }
                                                if (!z10) {
                                                    z12 = z10;
                                                } else {
                                                    if (i9 > 127) {
                                                    }
                                                    if (i9 > 159) {
                                                        i8++;
                                                    }
                                                    z12 = z10;
                                                }
                                                if (z4) {
                                                    z13 = z12;
                                                } else if (i4 > 0) {
                                                    z13 = z12;
                                                    if (i9 >= 64) {
                                                        z4 = false;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                } else {
                                                    z13 = z12;
                                                    if (i9 != 128) {
                                                        z4 = false;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                i2++;
                                                z = z13;
                                                charset2 = charset5;
                                            }
                                        }
                                        i3 = i10;
                                    }
                                }
                            }
                            z5 = false;
                            if (!z10) {
                                z12 = z10;
                            } else {
                                if (i9 > 127) {
                                }
                                if (i9 > 159) {
                                    i8++;
                                }
                                z12 = z10;
                            }
                            if (z4) {
                                z13 = z12;
                            } else if (i4 > 0) {
                                z13 = z12;
                                if (i9 >= 64) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                            } else {
                                z13 = z12;
                                if (i9 != 128) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                            }
                            i2++;
                            z = z13;
                            charset2 = charset5;
                        } else {
                            z11 = z5;
                        }
                        z5 = z11;
                        if (!z10) {
                            z12 = z10;
                        } else {
                            if (i9 > 127) {
                            }
                            if (i9 > 159) {
                                i8++;
                            }
                            z12 = z10;
                        }
                        if (z4) {
                            z13 = z12;
                        } else if (i4 > 0) {
                            z13 = z12;
                            if (i9 >= 64) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                        } else {
                            z13 = z12;
                            if (i9 != 128) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                        }
                        i2++;
                        z = z13;
                        charset2 = charset5;
                    }
                    z6 = z;
                    charset = charset2;
                    z7 = z5;
                    if (z7) {
                        z8 = z7;
                    } else {
                        z8 = z7;
                    }
                    if (z4) {
                        z9 = z4;
                    } else {
                        z9 = z4;
                    }
                    if (!z8) {
                        if (!z9) {
                            if (z6) {
                                if (z6) {
                                    charsetForName = StandardCharsets.ISO_8859_1;
                                } else if (z9) {
                                    charsetForName = charset;
                                } else if (z8) {
                                    charsetForName = StandardCharsets.UTF_8;
                                } else {
                                    charsetForName = b24.a;
                                }
                            } else if (z6) {
                                charsetForName = StandardCharsets.ISO_8859_1;
                            } else if (z9) {
                                charsetForName = charset;
                            } else if (z8) {
                                charsetForName = StandardCharsets.UTF_8;
                            } else {
                                charsetForName = b24.a;
                            }
                        } else if (z6) {
                            if (z6) {
                                charsetForName = StandardCharsets.ISO_8859_1;
                            } else if (z9) {
                                charsetForName = charset;
                            } else if (z8) {
                                charsetForName = StandardCharsets.UTF_8;
                            } else {
                                charsetForName = b24.a;
                            }
                        } else if (z6) {
                            charsetForName = StandardCharsets.ISO_8859_1;
                        } else if (z9) {
                            charsetForName = charset;
                        } else if (z8) {
                            charsetForName = StandardCharsets.UTF_8;
                        } else {
                            charsetForName = b24.a;
                        }
                    } else if (!z9) {
                        if (z6) {
                            if (z6) {
                                charsetForName = StandardCharsets.ISO_8859_1;
                            } else if (z9) {
                                charsetForName = charset;
                            } else if (z8) {
                                charsetForName = StandardCharsets.UTF_8;
                            } else {
                                charsetForName = b24.a;
                            }
                        } else if (z6) {
                            charsetForName = StandardCharsets.ISO_8859_1;
                        } else if (z9) {
                            charsetForName = charset;
                        } else if (z8) {
                            charsetForName = StandardCharsets.UTF_8;
                        } else {
                            charsetForName = b24.a;
                        }
                    } else if (z6) {
                        if (z6) {
                            charsetForName = StandardCharsets.ISO_8859_1;
                        } else if (z9) {
                            charsetForName = charset;
                        } else if (z8) {
                            charsetForName = StandardCharsets.UTF_8;
                        } else {
                            charsetForName = b24.a;
                        }
                    } else if (z6) {
                        charsetForName = StandardCharsets.ISO_8859_1;
                    } else if (z9) {
                        charsetForName = charset;
                    } else if (z8) {
                        charsetForName = StandardCharsets.UTF_8;
                    } else {
                        charsetForName = b24.a;
                    }
                }
            }
        } else {
            charsetForName = Charset.forName(t80Var.name());
        }
        sb.append(new String(bArr, charsetForName));
        arrayList.add(bArr);
    }

    public static void c(uw4 uw4Var, StringBuilder sb, int i) {
        if (b24.c == null) {
            throw nc1.a();
        }
        if (i * 13 > uw4Var.c()) {
            throw nc1.a();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iD = uw4Var.d(13);
            int i3 = (iD % 96) | ((iD / 96) << 8);
            int i4 = i3 + (i3 < 2560 ? 41377 : 42657);
            bArr[i2] = (byte) ((i4 >> 8) & 255);
            bArr[i2 + 1] = (byte) (i4 & 255);
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, b24.c));
    }

    public static void d(uw4 uw4Var, StringBuilder sb, int i) {
        if (b24.b == null) {
            throw nc1.a();
        }
        if (i * 13 > uw4Var.c()) {
            throw nc1.a();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iD = uw4Var.d(13);
            int i3 = (iD % 192) | ((iD / 192) << 8);
            int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
            bArr[i2] = (byte) (i4 >> 8);
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, b24.b));
    }

    public static void e(uw4 uw4Var, StringBuilder sb, int i) {
        while (i >= 3) {
            if (uw4Var.c() < 10) {
                throw nc1.a();
            }
            int iD = uw4Var.d(10);
            if (iD >= 1000) {
                throw nc1.a();
            }
            sb.append(f(iD / 100));
            sb.append(f((iD / 10) % 10));
            sb.append(f(iD % 10));
            i -= 3;
        }
        if (i == 2) {
            if (uw4Var.c() < 7) {
                throw nc1.a();
            }
            int iD2 = uw4Var.d(7);
            if (iD2 >= 100) {
                throw nc1.a();
            }
            sb.append(f(iD2 / 10));
            sb.append(f(iD2 % 10));
            return;
        }
        if (i == 1) {
            if (uw4Var.c() < 4) {
                throw nc1.a();
            }
            int iD3 = uw4Var.d(4);
            if (iD3 >= 10) {
                throw nc1.a();
            }
            sb.append(f(iD3));
        }
    }

    public static char f(int i) throws nc1 {
        char[] cArr = a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw nc1.a();
    }
}
