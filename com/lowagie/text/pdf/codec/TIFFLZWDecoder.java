// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.codec;


public class TIFFLZWDecoder
{

    public TIFFLZWDecoder(int i, int j, int k)
    {
        data = null;
        bitsToGet = 9;
        nextData = 0;
        nextBits = 0;
        w = i;
        predictor = j;
        samplesPerPixel = k;
    }

    public byte[] decode(byte abyte0[], byte abyte1[], int i)
    {
        if(abyte0[0] == 0 && abyte0[1] == 1)
            throw new UnsupportedOperationException("TIFF 5.0-style LZW codes are not supported.");
        initializeStringTable();
        data = abyte0;
        h = i;
        uncompData = abyte1;
        bytePointer = 0;
        bitPointer = 0;
        dstIndex = 0;
        nextData = 0;
        nextBits = 0;
        int k = 0;
        do
        {
            int j;
            if((j = getNextCode()) == 257 || dstIndex >= abyte1.length)
                break;
            if(j == 256)
            {
                initializeStringTable();
                j = getNextCode();
                if(j == 257)
                    break;
                writeString(stringTable[j]);
                k = j;
            } else
            if(j < tableIndex)
            {
                byte abyte2[] = stringTable[j];
                writeString(abyte2);
                addStringToTable(stringTable[k], abyte2[0]);
                k = j;
            } else
            {
                byte abyte3[] = stringTable[k];
                abyte3 = composeString(abyte3, abyte3[0]);
                writeString(abyte3);
                addStringToTable(abyte3);
                k = j;
            }
        } while(true);
        if(predictor == 2)
        {
            for(int i1 = 0; i1 < i; i1++)
            {
                int l = samplesPerPixel * (i1 * w + 1);
                for(int j1 = samplesPerPixel; j1 < w * samplesPerPixel; j1++)
                {
                    abyte1[l] += abyte1[l - samplesPerPixel];
                    l++;
                }

            }

        }
        return abyte1;
    }

    public void initializeStringTable()
    {
        stringTable = new byte[4096][];
        for(int i = 0; i < 256; i++)
        {
            stringTable[i] = new byte[1];
            stringTable[i][0] = (byte)i;
        }

        tableIndex = 258;
        bitsToGet = 9;
    }

    public void writeString(byte abyte0[])
    {
        int i = uncompData.length - dstIndex;
        if(abyte0.length < i)
            i = abyte0.length;
        System.arraycopy(abyte0, 0, uncompData, dstIndex, i);
        dstIndex += i;
    }

    public void addStringToTable(byte abyte0[], byte byte0)
    {
        int i = abyte0.length;
        byte abyte1[] = new byte[i + 1];
        System.arraycopy(abyte0, 0, abyte1, 0, i);
        abyte1[i] = byte0;
        stringTable[tableIndex++] = abyte1;
        if(tableIndex == 511)
            bitsToGet = 10;
        else
        if(tableIndex == 1023)
            bitsToGet = 11;
        else
        if(tableIndex == 2047)
            bitsToGet = 12;
    }

    public void addStringToTable(byte abyte0[])
    {
        stringTable[tableIndex++] = abyte0;
        if(tableIndex == 511)
            bitsToGet = 10;
        else
        if(tableIndex == 1023)
            bitsToGet = 11;
        else
        if(tableIndex == 2047)
            bitsToGet = 12;
    }

    public byte[] composeString(byte abyte0[], byte byte0)
    {
        int i = abyte0.length;
        byte abyte1[] = new byte[i + 1];
        System.arraycopy(abyte0, 0, abyte1, 0, i);
        abyte1[i] = byte0;
        return abyte1;
    }

    public int getNextCode()
    {
        try
        {
            nextData = nextData << 8 | data[bytePointer++] & 0xff;
            nextBits += 8;
            if(nextBits < bitsToGet)
            {
                nextData = nextData << 8 | data[bytePointer++] & 0xff;
                nextBits += 8;
            }
            int i = nextData >> nextBits - bitsToGet & andTable[bitsToGet - 9];
            nextBits -= bitsToGet;
            return i;
        }
        catch(ArrayIndexOutOfBoundsException arrayindexoutofboundsexception)
        {
            return 257;
        }
    }

    byte stringTable[][];
    byte data[];
    byte uncompData[];
    int tableIndex;
    int bitsToGet;
    int bytePointer;
    int bitPointer;
    int dstIndex;
    int w;
    int h;
    int predictor;
    int samplesPerPixel;
    int nextData;
    int nextBits;
    int andTable[] = {
        511, 1023, 2047, 4095
    };
}
