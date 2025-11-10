// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util.encoders;

import java.io.IOException;
import java.io.OutputStream;

// Referenced classes of package org.bouncycastle.util.encoders:
//            Encoder

public class HexEncoder
    implements Encoder
{

    protected void initialiseDecodingTable()
    {
        for(int i = 0; i < encodingTable.length; i++)
            decodingTable[encodingTable[i]] = (byte)i;

        decodingTable[65] = decodingTable[97];
        decodingTable[66] = decodingTable[98];
        decodingTable[67] = decodingTable[99];
        decodingTable[68] = decodingTable[100];
        decodingTable[69] = decodingTable[101];
        decodingTable[70] = decodingTable[102];
    }

    public HexEncoder()
    {
        initialiseDecodingTable();
    }

    public int encode(byte abyte0[], int i, int j, OutputStream outputstream)
        throws IOException
    {
        for(int k = i; k < i + j; k++)
        {
            int l = abyte0[k] & 0xff;
            outputstream.write(encodingTable[l >>> 4]);
            outputstream.write(encodingTable[l & 0xf]);
        }

        return j * 2;
    }

    private boolean ignore(char c)
    {
        return c == '\n' || c == '\r' || c == '\t' || c == ' ';
    }

    public int decode(byte abyte0[], int i, int j, OutputStream outputstream)
        throws IOException
    {
        int k = 0;
        int l;
        for(l = i + j; l > i && ignore((char)abyte0[l - 1]); l--);
        for(int i1 = i; i1 < l;)
        {
            for(; i1 < l && ignore((char)abyte0[i1]); i1++);
            byte byte0 = decodingTable[abyte0[i1++]];
            for(; i1 < l && ignore((char)abyte0[i1]); i1++);
            byte byte1 = decodingTable[abyte0[i1++]];
            outputstream.write(byte0 << 4 | byte1);
            k++;
        }

        return k;
    }

    public int decode(String s, OutputStream outputstream)
        throws IOException
    {
        int i = 0;
        int j;
        for(j = s.length(); j > 0 && ignore(s.charAt(j - 1)); j--);
        for(int k = 0; k < j;)
        {
            for(; k < j && ignore(s.charAt(k)); k++);
            byte byte0 = decodingTable[s.charAt(k++)];
            for(; k < j && ignore(s.charAt(k)); k++);
            byte byte1 = decodingTable[s.charAt(k++)];
            outputstream.write(byte0 << 4 | byte1);
            i++;
        }

        return i;
    }

    protected final byte encodingTable[] = {
        48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 
        97, 98, 99, 100, 101, 102
    };
    protected final byte decodingTable[] = new byte[128];
}
