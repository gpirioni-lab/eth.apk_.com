package im.status.keycard.applet;

import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.util.SortedSet;
import java.util.TreeSet;
import org.bouncycastle.asn1.cmc.BodyPartID;

public class Metadata {
    private String cardName;
    private SortedSet wallets;

    public static Metadata fromData(byte[] bArr) {
        byte b = bArr[0];
        if (((b & 224) >> 5) == 1) {
            byte b2 = b & 31;
            String str = new String(bArr, 1, b2, Charset.forName("US-ASCII"));
            int i = b2 + 1;
            TreeSet treeSet = new TreeSet();
            while (i < bArr.length) {
                int[] readNum = TinyBERTLV.readNum(bArr, i);
                int[] readNum2 = TinyBERTLV.readNum(bArr, readNum[1]);
                int i2 = readNum2[1];
                long j = ((long) readNum[0]) & BodyPartID.bodyIdMax;
                buildRange(treeSet, j, ((long) readNum2[0]) + j);
                i = i2;
            }
            return new Metadata(str, treeSet);
        }
        throw new RuntimeException("Invalid version");
    }

    private static void buildRange(SortedSet sortedSet, long j, long j2) {
        while (j <= j2) {
            sortedSet.add(Long.valueOf(j));
            j++;
        }
    }

    Metadata(String str, SortedSet sortedSet) {
        this.cardName = str;
        this.wallets = sortedSet;
    }

    public Metadata(String str) {
        this(str, new TreeSet());
    }

    public String getCardName() {
        return this.cardName;
    }

    public byte[] toByteArray() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bytes = this.cardName.getBytes(Charset.forName("US-ASCII"));
        byteArrayOutputStream.write(bytes.length | 32);
        byteArrayOutputStream.write(bytes, 0, bytes.length);
        if (this.wallets.isEmpty()) {
            return byteArrayOutputStream.toByteArray();
        }
        long longValue = ((Long) this.wallets.first()).longValue();
        while (true) {
            int i = 0;
            for (Long l : this.wallets.tailSet(Long.valueOf(longValue + 1))) {
                if (l.longValue() == ((long) i) + longValue + 1) {
                    i++;
                } else {
                    TinyBERTLV.writeNum(byteArrayOutputStream, (int) longValue);
                    TinyBERTLV.writeNum(byteArrayOutputStream, i);
                    longValue = l.longValue();
                }
            }
            TinyBERTLV.writeNum(byteArrayOutputStream, (int) longValue);
            TinyBERTLV.writeNum(byteArrayOutputStream, i);
            return byteArrayOutputStream.toByteArray();
        }
    }
}
