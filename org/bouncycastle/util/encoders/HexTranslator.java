// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util.encoders;


// Referenced classes of package org.bouncycastle.util.encoders:
//            Translator

public class HexTranslator
    implements Translator
{

    public HexTranslator()
    {
    }

    public int getEncodedBlockSize()
    {
        return 2;
    }

    public int encode(byte abyte0[], int i, int j, byte abyte1[], int k)
    {
        int l = 0;
        for(int i1 = 0; l < j; i1 += 2)
        {
            abyte1[k + i1] = hexTable[abyte0[i] >> 4 & 0xf];
            abyte1[k + i1 + 1] = hexTable[abyte0[i] & 0xf];
            i++;
            l++;
        }

        return j * 2;
    }

    public int getDecodedBlockSize()
    {
        return 1;
    }

    public int decode(byte abyte0[], int i, int j, byte abyte1[], int k)
    {
        int l = j / 2;
        for(int i1 = 0; i1 < l; i1++)
        {
            byte byte0 = abyte0[i + i1 * 2];
            byte byte1 = abyte0[i + i1 * 2 + 1];
            if(byte0 < 97)
                abyte1[k] = (byte)(byte0 - 48 << 4);
            else
                abyte1[k] = (byte)((byte0 - 97) + 10 << 4);
            if(byte1 < 97)
                abyte1[k] += (byte)(byte1 - 48);
            else
                abyte1[k] += (byte)((byte1 - 97) + 10);
            k++;
        }

        return l;
    }

    private static final byte hexTable[] = {
        48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 
        97, 98, 99, 100, 101, 102
    };

}
