package com.itextpdf.text.pdf.codec;

import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.pdf.RandomAccessFileOrArray;
import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes.dex */
public class TIFFDirectory implements Serializable {
    private static final long serialVersionUID = -168636766193675380L;
    private static final int[] sizeOfType = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};
    TIFFField[] fields;
    boolean isBigEndian;
    int numEntries;
    Hashtable<Integer, Integer> fieldIndex = new Hashtable<>();
    long IFDOffset = 8;
    long nextIFDOffset = 0;

    private static boolean isValidEndianTag(int i) {
        return i == 18761 || i == 19789;
    }

    TIFFDirectory() {
    }

    public TIFFDirectory(RandomAccessFileOrArray randomAccessFileOrArray, int i) throws IOException {
        long filePointer = randomAccessFileOrArray.getFilePointer();
        randomAccessFileOrArray.seek(0L);
        int unsignedShort = randomAccessFileOrArray.readUnsignedShort();
        if (!isValidEndianTag(unsignedShort)) {
            throw new IllegalArgumentException(MessageLocalization.getComposedMessage("bad.endianness.tag.not.0x4949.or.0x4d4d", new Object[0]));
        }
        this.isBigEndian = unsignedShort == 19789;
        if (readUnsignedShort(randomAccessFileOrArray) != 42) {
            throw new IllegalArgumentException(MessageLocalization.getComposedMessage("bad.magic.number.should.be.42", new Object[0]));
        }
        long unsignedInt = readUnsignedInt(randomAccessFileOrArray);
        for (int i2 = 0; i2 < i; i2++) {
            if (unsignedInt == 0) {
                throw new IllegalArgumentException(MessageLocalization.getComposedMessage("directory.number.too.large", new Object[0]));
            }
            randomAccessFileOrArray.seek(unsignedInt);
            randomAccessFileOrArray.skip(readUnsignedShort(randomAccessFileOrArray) * 12);
            unsignedInt = readUnsignedInt(randomAccessFileOrArray);
        }
        randomAccessFileOrArray.seek(unsignedInt);
        initialize(randomAccessFileOrArray);
        randomAccessFileOrArray.seek(filePointer);
    }

    public TIFFDirectory(RandomAccessFileOrArray randomAccessFileOrArray, long j, int i) throws IOException {
        long filePointer = randomAccessFileOrArray.getFilePointer();
        randomAccessFileOrArray.seek(0L);
        int unsignedShort = randomAccessFileOrArray.readUnsignedShort();
        if (!isValidEndianTag(unsignedShort)) {
            throw new IllegalArgumentException(MessageLocalization.getComposedMessage("bad.endianness.tag.not.0x4949.or.0x4d4d", new Object[0]));
        }
        this.isBigEndian = unsignedShort == 19789;
        randomAccessFileOrArray.seek(j);
        for (int i2 = 0; i2 < i; i2++) {
            randomAccessFileOrArray.seek(j + ((long) (readUnsignedShort(randomAccessFileOrArray) * 12)));
            j = readUnsignedInt(randomAccessFileOrArray);
            randomAccessFileOrArray.seek(j);
        }
        initialize(randomAccessFileOrArray);
        randomAccessFileOrArray.seek(filePointer);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:19:0x0065  */
    /* JADX WARN: Code duplicated, block: B:21:0x006a A[LOOP:1: B:20:0x0068->B:21:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX WARN: Code duplicated, block: B:24:0x0078 A[LOOP:2: B:23:0x0076->B:24:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0081  */
    /* JADX WARN: Code duplicated, block: B:27:0x0092 A[LOOP:3: B:26:0x0090->B:27:0x0092, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa A[LOOP:4: B:29:0x00a8->B:30:0x00aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b8 A[LOOP:5: B:32:0x00b6->B:33:0x00b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d2 A[LOOP:6: B:35:0x00d0->B:36:0x00d2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea A[LOOP:7: B:38:0x00e8->B:39:0x00ea, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f8 A[LOOP:8: B:41:0x00f6->B:42:0x00f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0102  */
    /* JADX WARN: Code duplicated, block: B:45:0x0109  */
    /* JADX WARN: Code duplicated, block: B:47:0x0112 A[ADDED_TO_REGION, LOOP:10: B:47:0x0112->B:50:0x011a, LOOP_START, PHI: r13
      0x0112: PHI (r13v6 int) = (r13v3 int), (r13v10 int) binds: [B:46:0x0110, B:50:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x0114  */
    /* JADX WARN: Code duplicated, block: B:50:0x011a A[LOOP:10: B:47:0x0112->B:50:0x011a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x0133 A[LOOP:11: B:54:0x0131->B:55:0x0133, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x011c A[SYNTHETIC] */
    /* JADX WARN: Incorrect type for immutable var: ssa=byte[], code=short[], for r4v6, types: [byte[]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12, types: [long[][]] */
    /* JADX WARN: Type inference failed for: r4v14, types: [int[]] */
    /* JADX WARN: Type inference failed for: r4v17, types: [int[][]] */
    /* JADX WARN: Type inference failed for: r4v18, types: [float[]] */
    /* JADX WARN: Type inference failed for: r4v19, types: [double[]] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r4v9, types: [long[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void initialize(RandomAccessFileOrArray randomAccessFileOrArray) throws IOException {
        int i;
        short[] sArr;
        ArrayList arrayList;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        long length = randomAccessFileOrArray.length();
        this.IFDOffset = randomAccessFileOrArray.getFilePointer();
        int unsignedShort = readUnsignedShort(randomAccessFileOrArray);
        this.numEntries = unsignedShort;
        this.fields = new TIFFField[unsignedShort];
        int i14 = 0;
        int i15 = 0;
        long j = 0;
        while (i15 < this.numEntries && j < length) {
            int unsignedShort2 = readUnsignedShort(randomAccessFileOrArray);
            int unsignedShort3 = readUnsignedShort(randomAccessFileOrArray);
            int unsignedInt = (int) readUnsignedInt(randomAccessFileOrArray);
            long filePointer = randomAccessFileOrArray.getFilePointer() + 4;
            try {
                if (sizeOfType[unsignedShort3] * unsignedInt > 4) {
                    long unsignedInt2 = readUnsignedInt(randomAccessFileOrArray);
                    if (unsignedInt2 < length) {
                        randomAccessFileOrArray.seek(unsignedInt2);
                    } else {
                        i = i14;
                    }
                    if (i != 0) {
                        this.fieldIndex.put(Integer.valueOf(unsignedShort2), Integer.valueOf(i15));
                        sArr = 0;
                        switch (unsignedShort3) {
                            case 1:
                            case 2:
                            case 6:
                            case 7:
                                sArr = new byte[unsignedInt];
                                randomAccessFileOrArray.readFully(sArr, i14, unsignedInt);
                                if (unsignedShort3 == 2) {
                                    arrayList = new ArrayList();
                                    i2 = i14;
                                    i3 = i2;
                                    while (i2 < unsignedInt) {
                                        while (i2 < unsignedInt) {
                                            i5 = i2 + 1;
                                            if (sArr[i2] != 0) {
                                                i2 = i5;
                                            }
                                            i2 = i5;
                                            break;
                                        }
                                        arrayList.add(new String(sArr, i3, i2 - i3));
                                        i3 = i2;
                                    }
                                    unsignedInt = arrayList.size();
                                    sArr = new String[unsignedInt];
                                    for (i4 = 0; i4 < unsignedInt; i4++) {
                                        sArr[i4] = (String) arrayList.get(i4);
                                    }
                                }
                                break;
                            case 3:
                                sArr = new char[unsignedInt];
                                for (i6 = i14; i6 < unsignedInt; i6++) {
                                    sArr[i6] = (char) readUnsignedShort(randomAccessFileOrArray);
                                }
                                break;
                            case 4:
                                sArr = new long[unsignedInt];
                                for (i7 = i14; i7 < unsignedInt; i7++) {
                                    sArr[i7] = readUnsignedInt(randomAccessFileOrArray);
                                }
                                break;
                            case 5:
                                int[] iArr = new int[2];
                                iArr[1] = 2;
                                iArr[i14] = unsignedInt;
                                sArr = (long[][]) Array.newInstance((Class<?>) long.class, iArr);
                                for (i8 = i14; i8 < unsignedInt; i8++) {
                                    sArr[i8][i14] = readUnsignedInt(randomAccessFileOrArray);
                                    sArr[i8][1] = readUnsignedInt(randomAccessFileOrArray);
                                }
                                break;
                            case 8:
                                sArr = new short[unsignedInt];
                                for (i9 = i14; i9 < unsignedInt; i9++) {
                                    sArr[i9] = readShort(randomAccessFileOrArray);
                                }
                                break;
                            case 9:
                                sArr = new int[unsignedInt];
                                for (i10 = i14; i10 < unsignedInt; i10++) {
                                    sArr[i10] = readInt(randomAccessFileOrArray);
                                }
                                break;
                            case 10:
                                int[] iArr2 = new int[2];
                                iArr2[1] = 2;
                                iArr2[i14] = unsignedInt;
                                sArr = (int[][]) Array.newInstance((Class<?>) int.class, iArr2);
                                for (i11 = i14; i11 < unsignedInt; i11++) {
                                    sArr[i11][i14] = readInt(randomAccessFileOrArray);
                                    sArr[i11][1] = readInt(randomAccessFileOrArray);
                                }
                                break;
                            case 11:
                                sArr = new float[unsignedInt];
                                for (i12 = i14; i12 < unsignedInt; i12++) {
                                    sArr[i12] = readFloat(randomAccessFileOrArray);
                                }
                                break;
                            case 12:
                                sArr = new double[unsignedInt];
                                for (i13 = i14; i13 < unsignedInt; i13++) {
                                    sArr[i13] = readDouble(randomAccessFileOrArray);
                                }
                                break;
                        }
                        this.fields[i15] = new TIFFField(unsignedShort2, unsignedShort3, unsignedInt, sArr);
                    }
                    randomAccessFileOrArray.seek(filePointer);
                    i15++;
                    j = filePointer;
                    i14 = 0;
                }
                i = 1;
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            if (i != 0) {
                this.fieldIndex.put(Integer.valueOf(unsignedShort2), Integer.valueOf(i15));
                sArr = 0;
                switch (unsignedShort3) {
                    case 1:
                    case 2:
                    case 6:
                    case 7:
                        sArr = new byte[unsignedInt];
                        randomAccessFileOrArray.readFully(sArr, i14, unsignedInt);
                        if (unsignedShort3 == 2) {
                            arrayList = new ArrayList();
                            i2 = i14;
                            i3 = i2;
                            while (i2 < unsignedInt) {
                                while (i2 < unsignedInt) {
                                    i5 = i2 + 1;
                                    if (sArr[i2] != 0) {
                                        i2 = i5;
                                    }
                                    i2 = i5;
                                    break;
                                }
                                arrayList.add(new String(sArr, i3, i2 - i3));
                                i3 = i2;
                            }
                            unsignedInt = arrayList.size();
                            sArr = new String[unsignedInt];
                            while (i4 < unsignedInt) {
                                sArr[i4] = (String) arrayList.get(i4);
                            }
                        }
                        break;
                    case 3:
                        sArr = new char[unsignedInt];
                        while (i6 < unsignedInt) {
                            sArr[i6] = (char) readUnsignedShort(randomAccessFileOrArray);
                        }
                        break;
                    case 4:
                        sArr = new long[unsignedInt];
                        while (i7 < unsignedInt) {
                            sArr[i7] = readUnsignedInt(randomAccessFileOrArray);
                        }
                        break;
                    case 5:
                        int[] iArr3 = new int[2];
                        iArr3[1] = 2;
                        iArr3[i14] = unsignedInt;
                        sArr = (long[][]) Array.newInstance((Class<?>) long.class, iArr3);
                        while (i8 < unsignedInt) {
                            sArr[i8][i14] = readUnsignedInt(randomAccessFileOrArray);
                            sArr[i8][1] = readUnsignedInt(randomAccessFileOrArray);
                        }
                        break;
                    case 8:
                        sArr = new short[unsignedInt];
                        while (i9 < unsignedInt) {
                            sArr[i9] = readShort(randomAccessFileOrArray);
                        }
                        break;
                    case 9:
                        sArr = new int[unsignedInt];
                        while (i10 < unsignedInt) {
                            sArr[i10] = readInt(randomAccessFileOrArray);
                        }
                        break;
                    case 10:
                        int[] iArr4 = new int[2];
                        iArr4[1] = 2;
                        iArr4[i14] = unsignedInt;
                        sArr = (int[][]) Array.newInstance((Class<?>) int.class, iArr4);
                        while (i11 < unsignedInt) {
                            sArr[i11][i14] = readInt(randomAccessFileOrArray);
                            sArr[i11][1] = readInt(randomAccessFileOrArray);
                        }
                        break;
                    case 11:
                        sArr = new float[unsignedInt];
                        while (i12 < unsignedInt) {
                            sArr[i12] = readFloat(randomAccessFileOrArray);
                        }
                        break;
                    case 12:
                        sArr = new double[unsignedInt];
                        while (i13 < unsignedInt) {
                            sArr[i13] = readDouble(randomAccessFileOrArray);
                        }
                        break;
                }
                this.fields[i15] = new TIFFField(unsignedShort2, unsignedShort3, unsignedInt, sArr);
            }
            randomAccessFileOrArray.seek(filePointer);
            i15++;
            j = filePointer;
            i14 = 0;
        }
        try {
            this.nextIFDOffset = readUnsignedInt(randomAccessFileOrArray);
        } catch (Exception unused2) {
            this.nextIFDOffset = 0L;
        }
    }

    public int getNumEntries() {
        return this.numEntries;
    }

    public TIFFField getField(int i) {
        Integer num = this.fieldIndex.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return this.fields[num.intValue()];
    }

    public boolean isTagPresent(int i) {
        return this.fieldIndex.containsKey(Integer.valueOf(i));
    }

    public int[] getTags() {
        int[] iArr = new int[this.fieldIndex.size()];
        Enumeration<Integer> enumerationKeys = this.fieldIndex.keys();
        int i = 0;
        while (enumerationKeys.hasMoreElements()) {
            iArr[i] = enumerationKeys.nextElement().intValue();
            i++;
        }
        return iArr;
    }

    public TIFFField[] getFields() {
        return this.fields;
    }

    public byte getFieldAsByte(int i, int i2) {
        return this.fields[this.fieldIndex.get(Integer.valueOf(i)).intValue()].getAsBytes()[i2];
    }

    public byte getFieldAsByte(int i) {
        return getFieldAsByte(i, 0);
    }

    public long getFieldAsLong(int i, int i2) {
        return this.fields[this.fieldIndex.get(Integer.valueOf(i)).intValue()].getAsLong(i2);
    }

    public long getFieldAsLong(int i) {
        return getFieldAsLong(i, 0);
    }

    public float getFieldAsFloat(int i, int i2) {
        return this.fields[this.fieldIndex.get(Integer.valueOf(i)).intValue()].getAsFloat(i2);
    }

    public float getFieldAsFloat(int i) {
        return getFieldAsFloat(i, 0);
    }

    public double getFieldAsDouble(int i, int i2) {
        return this.fields[this.fieldIndex.get(Integer.valueOf(i)).intValue()].getAsDouble(i2);
    }

    public double getFieldAsDouble(int i) {
        return getFieldAsDouble(i, 0);
    }

    private short readShort(RandomAccessFileOrArray randomAccessFileOrArray) throws IOException {
        if (this.isBigEndian) {
            return randomAccessFileOrArray.readShort();
        }
        return randomAccessFileOrArray.readShortLE();
    }

    private int readUnsignedShort(RandomAccessFileOrArray randomAccessFileOrArray) throws IOException {
        if (this.isBigEndian) {
            return randomAccessFileOrArray.readUnsignedShort();
        }
        return randomAccessFileOrArray.readUnsignedShortLE();
    }

    private int readInt(RandomAccessFileOrArray randomAccessFileOrArray) throws IOException {
        if (this.isBigEndian) {
            return randomAccessFileOrArray.readInt();
        }
        return randomAccessFileOrArray.readIntLE();
    }

    private long readUnsignedInt(RandomAccessFileOrArray randomAccessFileOrArray) throws IOException {
        if (this.isBigEndian) {
            return randomAccessFileOrArray.readUnsignedInt();
        }
        return randomAccessFileOrArray.readUnsignedIntLE();
    }

    private long readLong(RandomAccessFileOrArray randomAccessFileOrArray) throws IOException {
        if (this.isBigEndian) {
            return randomAccessFileOrArray.readLong();
        }
        return randomAccessFileOrArray.readLongLE();
    }

    private float readFloat(RandomAccessFileOrArray randomAccessFileOrArray) throws IOException {
        if (this.isBigEndian) {
            return randomAccessFileOrArray.readFloat();
        }
        return randomAccessFileOrArray.readFloatLE();
    }

    private double readDouble(RandomAccessFileOrArray randomAccessFileOrArray) throws IOException {
        if (this.isBigEndian) {
            return randomAccessFileOrArray.readDouble();
        }
        return randomAccessFileOrArray.readDoubleLE();
    }

    private static int readUnsignedShort(RandomAccessFileOrArray randomAccessFileOrArray, boolean z) throws IOException {
        if (z) {
            return randomAccessFileOrArray.readUnsignedShort();
        }
        return randomAccessFileOrArray.readUnsignedShortLE();
    }

    private static long readUnsignedInt(RandomAccessFileOrArray randomAccessFileOrArray, boolean z) throws IOException {
        if (z) {
            return randomAccessFileOrArray.readUnsignedInt();
        }
        return randomAccessFileOrArray.readUnsignedIntLE();
    }

    public static int getNumDirectories(RandomAccessFileOrArray randomAccessFileOrArray) throws IOException {
        long filePointer = randomAccessFileOrArray.getFilePointer();
        randomAccessFileOrArray.seek(0L);
        int unsignedShort = randomAccessFileOrArray.readUnsignedShort();
        int i = 0;
        if (!isValidEndianTag(unsignedShort)) {
            throw new IllegalArgumentException(MessageLocalization.getComposedMessage("bad.endianness.tag.not.0x4949.or.0x4d4d", new Object[0]));
        }
        boolean z = unsignedShort == 19789;
        if (readUnsignedShort(randomAccessFileOrArray, z) != 42) {
            throw new IllegalArgumentException(MessageLocalization.getComposedMessage("bad.magic.number.should.be.42", new Object[0]));
        }
        randomAccessFileOrArray.seek(4L);
        long unsignedInt = readUnsignedInt(randomAccessFileOrArray, z);
        while (unsignedInt != 0) {
            i++;
            try {
                randomAccessFileOrArray.seek(unsignedInt);
                randomAccessFileOrArray.skip(readUnsignedShort(randomAccessFileOrArray, z) * 12);
                unsignedInt = readUnsignedInt(randomAccessFileOrArray, z);
            } catch (EOFException unused) {
                i--;
            }
        }
        randomAccessFileOrArray.seek(filePointer);
        return i;
    }

    public boolean isBigEndian() {
        return this.isBigEndian;
    }

    public long getIFDOffset() {
        return this.IFDOffset;
    }

    public long getNextIFDOffset() {
        return this.nextIFDOffset;
    }
}
