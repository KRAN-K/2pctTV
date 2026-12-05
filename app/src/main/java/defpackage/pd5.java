package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class pd5 implements Comparable {
    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = ((od5) this).R;
        long j2 = ((od5) ((pd5) obj)).R;
        if (j < j2) {
            return -1;
        }
        return j > j2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pd5) && ((od5) this).R == ((od5) ((pd5) obj)).R;
    }

    public final int hashCode() {
        long j = ((od5) this).R;
        return (int) (j ^ (j >>> 32));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code duplicated, block: B:14:0x0039  */
    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    public final String toString() {
        long j = ((od5) this).R;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("PT");
        int i = qd5.a;
        int i2 = (int) j;
        if (i2 != j) {
            stringBuffer.append(Long.toString(j));
        } else if (i2 < 0) {
            stringBuffer.append('-');
            if (i2 != Integer.MIN_VALUE) {
                i2 = -i2;
                if (i2 < 10) {
                    stringBuffer.append((char) (i2 + 48));
                } else if (i2 < 100) {
                    int i3 = ((i2 + 1) * 13421772) >> 27;
                    stringBuffer.append((char) (i3 + 48));
                    stringBuffer.append((char) (((i2 - (i3 << 3)) - (i3 + i3)) + 48));
                } else {
                    stringBuffer.append(Integer.toString(i2));
                }
            } else {
                stringBuffer.append("2147483648");
            }
        } else if (i2 < 10) {
            stringBuffer.append((char) (i2 + 48));
        } else if (i2 < 100) {
            int i4 = ((i2 + 1) * 13421772) >> 27;
            stringBuffer.append((char) (i4 + 48));
            stringBuffer.append((char) (((i2 - (i4 << 3)) - (i4 + i4)) + 48));
        } else {
            stringBuffer.append(Integer.toString(i2));
        }
        while (true) {
            if (stringBuffer.length() >= (j < 0 ? 7 : 6)) {
                break;
            }
            stringBuffer.insert(j < 0 ? 3 : 2, "0");
        }
        if ((j / 1000) * 1000 == j) {
            stringBuffer.setLength(stringBuffer.length() - 3);
        } else {
            stringBuffer.insert(stringBuffer.length() - 3, ".");
        }
        stringBuffer.append('S');
        return stringBuffer.toString();
    }
}
