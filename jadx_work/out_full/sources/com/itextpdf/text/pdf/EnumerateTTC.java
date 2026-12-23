package com.itextpdf.text.pdf;

import com.itextpdf.text.DocumentException;
import com.itextpdf.text.error_messages.MessageLocalization;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
class EnumerateTTC extends TrueTypeFont {
    protected String[] names;

    EnumerateTTC(String str) throws DocumentException, IOException {
        this.fileName = str;
        this.rf = new RandomAccessFileOrArray(str);
        findNames();
    }

    EnumerateTTC(byte[] bArr) throws DocumentException, IOException {
        this.fileName = "Byte array TTC";
        this.rf = new RandomAccessFileOrArray(bArr);
        findNames();
    }

    void findNames() throws DocumentException, IOException {
        this.tables = new HashMap<>();
        try {
            if (!readStandardString(4).equals("ttcf")) {
                throw new DocumentException(MessageLocalization.getComposedMessage("1.is.not.a.valid.ttc.file", this.fileName));
            }
            this.rf.skipBytes(4);
            int i = this.rf.readInt();
            this.names = new String[i];
            int filePointer = (int) this.rf.getFilePointer();
            for (int i2 = 0; i2 < i; i2++) {
                this.tables.clear();
                this.rf.seek(filePointer);
                this.rf.skipBytes(i2 * 4);
                this.directoryOffset = this.rf.readInt();
                this.rf.seek(this.directoryOffset);
                if (this.rf.readInt() != 65536) {
                    throw new DocumentException(MessageLocalization.getComposedMessage("1.is.not.a.valid.ttf.file", this.fileName));
                }
                int unsignedShort = this.rf.readUnsignedShort();
                this.rf.skipBytes(6);
                for (int i3 = 0; i3 < unsignedShort; i3++) {
                    String standardString = readStandardString(4);
                    this.rf.skipBytes(4);
                    this.tables.put(standardString, new int[]{this.rf.readInt(), this.rf.readInt()});
                }
                this.names[i2] = getBaseFont();
            }
            if (this.rf != null) {
                this.rf.close();
            }
        } catch (Throwable th) {
            if (this.rf != null) {
                this.rf.close();
            }
            throw th;
        }
    }

    String[] getNames() {
        return this.names;
    }
}
