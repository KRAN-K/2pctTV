package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class d61 extends InputStream implements DataInput {
    public static final ByteOrder V = ByteOrder.LITTLE_ENDIAN;
    public static final ByteOrder W = ByteOrder.BIG_ENDIAN;
    public final DataInputStream R;
    public ByteOrder S;
    public int T;
    public byte[] U;

    public d61(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
    }

    public final void a(int i) throws IOException {
        int i2 = 0;
        while (i2 < i) {
            int i3 = i - i2;
            DataInputStream dataInputStream = this.R;
            int iSkip = (int) dataInputStream.skip(i3);
            if (iSkip <= 0) {
                if (this.U == null) {
                    this.U = new byte[8192];
                }
                iSkip = dataInputStream.read(this.U, 0, Math.min(8192, i3));
                if (iSkip == -1) {
                    throw new EOFException(t00.o("Reached EOF while skipping ", i, " bytes."));
                }
            }
            i2 += iSkip;
        }
        this.T += i2;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.R.available();
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.T++;
        return this.R.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.T++;
        return this.R.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        this.T++;
        int i = this.R.read();
        if (i >= 0) {
            return (byte) i;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.T += 2;
        return this.R.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i, int i2) throws IOException {
        this.T += i2;
        this.R.readFully(bArr, i, i2);
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        this.T += 4;
        DataInputStream dataInputStream = this.R;
        int i = dataInputStream.read();
        int i2 = dataInputStream.read();
        int i3 = dataInputStream.read();
        int i4 = dataInputStream.read();
        if ((i | i2 | i3 | i4) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.S;
        if (byteOrder == V) {
            return (i4 << 24) + (i3 << 16) + (i2 << 8) + i;
        }
        if (byteOrder == W) {
            return (i << 24) + (i2 << 16) + (i3 << 8) + i4;
        }
        throw new IOException("Invalid byte order: " + this.S);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        long j;
        long j2;
        this.T += 8;
        DataInputStream dataInputStream = this.R;
        int i = dataInputStream.read();
        int i2 = dataInputStream.read();
        int i3 = dataInputStream.read();
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        int i6 = dataInputStream.read();
        int i7 = dataInputStream.read();
        int i8 = dataInputStream.read();
        if ((i | i2 | i3 | i4 | i5 | i6 | i7 | i8) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.S;
        if (byteOrder == V) {
            j = (((long) i8) << 56) + (((long) i7) << 48) + (((long) i6) << 40) + (((long) i5) << 32) + (((long) i4) << 24) + (((long) i3) << 16) + (((long) i2) << 8);
            j2 = i;
        } else {
            if (byteOrder != W) {
                throw new IOException("Invalid byte order: " + this.S);
            }
            j = (((long) i) << 56) + (((long) i2) << 48) + (((long) i3) << 40) + (((long) i4) << 32) + (((long) i5) << 24) + (((long) i6) << 16) + (((long) i7) << 8);
            j2 = i8;
        }
        return j + j2;
    }

    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        this.T += 2;
        DataInputStream dataInputStream = this.R;
        int i = dataInputStream.read();
        int i2 = dataInputStream.read();
        if ((i | i2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.S;
        if (byteOrder == V) {
            return (short) ((i2 << 8) + i);
        }
        if (byteOrder == W) {
            return (short) ((i << 8) + i2);
        }
        throw new IOException("Invalid byte order: " + this.S);
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.T += 2;
        return this.R.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.T++;
        return this.R.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        this.T += 2;
        DataInputStream dataInputStream = this.R;
        int i = dataInputStream.read();
        int i2 = dataInputStream.read();
        if ((i | i2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.S;
        if (byteOrder == V) {
            return (i2 << 8) + i;
        }
        if (byteOrder == W) {
            return (i << 8) + i2;
        }
        throw new IOException("Invalid byte order: " + this.S);
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public d61(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    public d61(InputStream inputStream, ByteOrder byteOrder) {
        this.S = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.R = dataInputStream;
        dataInputStream.mark(0);
        this.T = 0;
        this.S = byteOrder;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.R.read(bArr, i, i2);
        this.T += i3;
        return i3;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        this.T += bArr.length;
        this.R.readFully(bArr);
    }
}
