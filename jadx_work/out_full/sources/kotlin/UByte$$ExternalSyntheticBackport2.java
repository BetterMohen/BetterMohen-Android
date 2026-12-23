package kotlin;

import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UByte$$ExternalSyntheticBackport2 {
    public static /* synthetic */ int m(int i, int i2) {
        return (int) ((((long) i) & BodyPartID.bodyIdMax) % (((long) i2) & BodyPartID.bodyIdMax));
    }
}
