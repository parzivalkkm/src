// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.codec;

import java.io.Serializable;

public class TIFFField
    implements Comparable, Serializable
{

    TIFFField()
    {
    }

    public TIFFField(int i, int j, int k, Object obj)
    {
        tag = i;
        type = j;
        count = k;
        data = obj;
    }

    public int getTag()
    {
        return tag;
    }

    public int getType()
    {
        return type;
    }

    public int getCount()
    {
        return count;
    }

    public byte[] getAsBytes()
    {
        return (byte[])data;
    }

    public char[] getAsChars()
    {
        return (char[])data;
    }

    public short[] getAsShorts()
    {
        return (short[])data;
    }

    public int[] getAsInts()
    {
        return (int[])data;
    }

    public long[] getAsLongs()
    {
        return (long[])data;
    }

    public float[] getAsFloats()
    {
        return (float[])data;
    }

    public double[] getAsDoubles()
    {
        return (double[])data;
    }

    public int[][] getAsSRationals()
    {
        return (int[][])data;
    }

    public long[][] getAsRationals()
    {
        return (long[][])data;
    }

    public int getAsInt(int i)
    {
        switch(type)
        {
        case 1: // '\001'
        case 7: // '\007'
            return ((byte[])data)[i] & 0xff;

        case 6: // '\006'
            return ((byte[])data)[i];

        case 3: // '\003'
            return ((char[])data)[i] & 0xffff;

        case 8: // '\b'
            return ((short[])data)[i];

        case 9: // '\t'
            return ((int[])data)[i];

        case 2: // '\002'
        case 4: // '\004'
        case 5: // '\005'
        default:
            throw new ClassCastException();
        }
    }

    public long getAsLong(int i)
    {
        switch(type)
        {
        case 1: // '\001'
        case 7: // '\007'
            return (long)(((byte[])data)[i] & 0xff);

        case 6: // '\006'
            return (long)((byte[])data)[i];

        case 3: // '\003'
            return (long)(((char[])data)[i] & 0xffff);

        case 8: // '\b'
            return (long)((short[])data)[i];

        case 9: // '\t'
            return (long)((int[])data)[i];

        case 4: // '\004'
            return ((long[])data)[i];

        case 2: // '\002'
        case 5: // '\005'
        default:
            throw new ClassCastException();
        }
    }

    public float getAsFloat(int i)
    {
        switch(type)
        {
        case 1: // '\001'
            return (float)(((byte[])data)[i] & 0xff);

        case 6: // '\006'
            return (float)((byte[])data)[i];

        case 3: // '\003'
            return (float)(((char[])data)[i] & 0xffff);

        case 8: // '\b'
            return (float)((short[])data)[i];

        case 9: // '\t'
            return (float)((int[])data)[i];

        case 4: // '\004'
            return (float)((long[])data)[i];

        case 11: // '\013'
            return ((float[])data)[i];

        case 12: // '\f'
            return (float)((double[])data)[i];

        case 10: // '\n'
            int ai[] = getAsSRational(i);
            return (float)((double)ai[0] / (double)ai[1]);

        case 5: // '\005'
            long al[] = getAsRational(i);
            return (float)((double)al[0] / (double)al[1]);

        case 2: // '\002'
        case 7: // '\007'
        default:
            throw new ClassCastException();
        }
    }

    public double getAsDouble(int i)
    {
        switch(type)
        {
        case 1: // '\001'
            return (double)(((byte[])data)[i] & 0xff);

        case 6: // '\006'
            return (double)((byte[])data)[i];

        case 3: // '\003'
            return (double)(((char[])data)[i] & 0xffff);

        case 8: // '\b'
            return (double)((short[])data)[i];

        case 9: // '\t'
            return (double)((int[])data)[i];

        case 4: // '\004'
            return (double)((long[])data)[i];

        case 11: // '\013'
            return (double)((float[])data)[i];

        case 12: // '\f'
            return ((double[])data)[i];

        case 10: // '\n'
            int ai[] = getAsSRational(i);
            return (double)ai[0] / (double)ai[1];

        case 5: // '\005'
            long al[] = getAsRational(i);
            return (double)al[0] / (double)al[1];

        case 2: // '\002'
        case 7: // '\007'
        default:
            throw new ClassCastException();
        }
    }

    public String getAsString(int i)
    {
        return ((String[])data)[i];
    }

    public int[] getAsSRational(int i)
    {
        return ((int[][])data)[i];
    }

    public long[] getAsRational(int i)
    {
        if(type == 4)
            return getAsLongs();
        else
            return ((long[][])data)[i];
    }

    public int compareTo(Object obj)
    {
        if(obj == null)
            throw new IllegalArgumentException();
        int i = ((TIFFField)obj).getTag();
        if(tag < i)
            return -1;
        return tag <= i ? 0 : 1;
    }

    private static final long serialVersionUID = 0x7e203e9f2d34e31aL;
    public static final int TIFF_BYTE = 1;
    public static final int TIFF_ASCII = 2;
    public static final int TIFF_SHORT = 3;
    public static final int TIFF_LONG = 4;
    public static final int TIFF_RATIONAL = 5;
    public static final int TIFF_SBYTE = 6;
    public static final int TIFF_UNDEFINED = 7;
    public static final int TIFF_SSHORT = 8;
    public static final int TIFF_SLONG = 9;
    public static final int TIFF_SRATIONAL = 10;
    public static final int TIFF_FLOAT = 11;
    public static final int TIFF_DOUBLE = 12;
    int tag;
    int type;
    int count;
    Object data;
}
