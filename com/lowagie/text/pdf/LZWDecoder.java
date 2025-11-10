// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import java.io.IOException;
import java.io.OutputStream;

public class LZWDecoder
{

    public LZWDecoder()
    {
        data = null;
        bitsToGet = 9;
        nextData = 0;
        nextBits = 0;
    }

    public void decode(byte abyte0[], OutputStream outputstream)
    {
        if(abyte0[0] == 0 && abyte0[1] == 1)
            throw new RuntimeException("LZW flavour not supported.");
        initializeStringTable();
        data = abyte0;
        uncompData = outputstream;
        bytePointer = 0;
        bitPointer = 0;
        nextData = 0;
        nextBits = 0;
        int j = 0;
        do
        {
            int i;
            if((i = getNextCode()) == 257)
                break;
            if(i == 256)
            {
                initializeStringTable();
                i = getNextCode();
                if(i == 257)
                    break;
                writeString(stringTable[i]);
                j = i;
            } else
            if(i < tableIndex)
            {
                byte abyte1[] = stringTable[i];
                writeString(abyte1);
                addStringToTable(stringTable[j], abyte1[0]);
                j = i;
            } else
            {
                byte abyte2[] = stringTable[j];
                abyte2 = composeString(abyte2, abyte2[0]);
                writeString(abyte2);
                addStringToTable(abyte2);
                j = i;
            }
        } while(true);
    }

    public void initializeStringTable()
    {
        stringTable = new byte[8192][];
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
        try
        {
            uncompData.write(abyte0);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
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
    OutputStream uncompData;
    int tableIndex;
    int bitsToGet;
    int bytePointer;
    int bitPointer;
    int nextData;
    int nextBits;
    int andTable[] = {
        511, 1023, 2047, 4095
    };
}
