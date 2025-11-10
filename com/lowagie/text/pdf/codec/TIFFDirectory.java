// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.codec;

import com.lowagie.text.pdf.RandomAccessFileOrArray;
import java.io.*;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf.codec:
//            TIFFField

public class TIFFDirectory
    implements Serializable
{

    TIFFDirectory()
    {
        fieldIndex = new Hashtable();
        IFDOffset = 8L;
        nextIFDOffset = 0L;
    }

    private static boolean isValidEndianTag(int i)
    {
        return i == 18761 || i == 19789;
    }

    public TIFFDirectory(RandomAccessFileOrArray randomaccessfileorarray, int i)
        throws IOException
    {
        fieldIndex = new Hashtable();
        IFDOffset = 8L;
        nextIFDOffset = 0L;
        long l = randomaccessfileorarray.getFilePointer();
        randomaccessfileorarray.seek(0L);
        int j = randomaccessfileorarray.readUnsignedShort();
        if(!isValidEndianTag(j))
            throw new IllegalArgumentException("Bad endianness tag (not 0x4949 or 0x4d4d).");
        isBigEndian = j == 19789;
        int k = readUnsignedShort(randomaccessfileorarray);
        if(k != 42)
            throw new IllegalArgumentException("Bad magic number, should be 42.");
        long l1 = readUnsignedInt(randomaccessfileorarray);
        for(int i1 = 0; i1 < i; i1++)
        {
            if(l1 == 0L)
                throw new IllegalArgumentException("Directory number too large.");
            randomaccessfileorarray.seek(l1);
            int j1 = readUnsignedShort(randomaccessfileorarray);
            randomaccessfileorarray.skip(12 * j1);
            l1 = readUnsignedInt(randomaccessfileorarray);
        }

        randomaccessfileorarray.seek(l1);
        initialize(randomaccessfileorarray);
        randomaccessfileorarray.seek(l);
    }

    public TIFFDirectory(RandomAccessFileOrArray randomaccessfileorarray, long l, int i)
        throws IOException
    {
        fieldIndex = new Hashtable();
        IFDOffset = 8L;
        nextIFDOffset = 0L;
        long l1 = randomaccessfileorarray.getFilePointer();
        randomaccessfileorarray.seek(0L);
        int j = randomaccessfileorarray.readUnsignedShort();
        if(!isValidEndianTag(j))
            throw new IllegalArgumentException("Bad endianness tag (not 0x4949 or 0x4d4d).");
        isBigEndian = j == 19789;
        randomaccessfileorarray.seek(l);
        for(int k = 0; k < i; k++)
        {
            int i1 = readUnsignedShort(randomaccessfileorarray);
            randomaccessfileorarray.seek(l + (long)(12 * i1));
            l = readUnsignedInt(randomaccessfileorarray);
            randomaccessfileorarray.seek(l);
        }

        initialize(randomaccessfileorarray);
        randomaccessfileorarray.seek(l1);
    }

    private void initialize(RandomAccessFileOrArray randomaccessfileorarray)
        throws IOException
    {
        long l = 0L;
        long l1 = randomaccessfileorarray.length();
        IFDOffset = randomaccessfileorarray.getFilePointer();
        numEntries = readUnsignedShort(randomaccessfileorarray);
        fields = new TIFFField[numEntries];
        for(int i = 0; i < numEntries && l < l1; i++)
        {
            int l2 = readUnsignedShort(randomaccessfileorarray);
            int i3 = readUnsignedShort(randomaccessfileorarray);
            int j3 = (int)readUnsignedInt(randomaccessfileorarray);
            boolean flag = true;
            l = randomaccessfileorarray.getFilePointer() + 4;
            try
            {
                if(j3 * sizeOfType[i3] > 4)
                {
                    long l3 = readUnsignedInt(randomaccessfileorarray);
                    if(l3 < l1)
                        randomaccessfileorarray.seek(l3);
                    else
                        flag = false;
                }
            }
            catch(ArrayIndexOutOfBoundsException arrayindexoutofboundsexception)
            {
                flag = false;
            }
            if(flag)
            {
                fieldIndex.put(new Integer(l2), new Integer(i));
                Object obj = null;
                switch(i3)
                {
                default:
                    break;

                case 1: // '\001'
                case 2: // '\002'
                case 6: // '\006'
                case 7: // '\007'
                    byte abyte0[] = new byte[j3];
                    randomaccessfileorarray.readFully(abyte0, 0, j3);
                    if(i3 == 2)
                    {
                        int k3 = 0;
                        int i4 = 0;
                        ArrayList arraylist = new ArrayList();
                        while(k3 < j3) 
                        {
                            while(k3 < j3 && abyte0[k3++] != 0) ;
                            arraylist.add(new String(abyte0, i4, k3 - i4));
                            i4 = k3;
                        }
                        j3 = arraylist.size();
                        String as[] = new String[j3];
                        for(int j4 = 0; j4 < j3; j4++)
                            as[j4] = (String)arraylist.get(j4);

                        obj = as;
                    } else
                    {
                        obj = abyte0;
                    }
                    break;

                case 3: // '\003'
                    char ac[] = new char[j3];
                    for(int j = 0; j < j3; j++)
                        ac[j] = (char)readUnsignedShort(randomaccessfileorarray);

                    obj = ac;
                    break;

                case 4: // '\004'
                    long al[] = new long[j3];
                    for(int k = 0; k < j3; k++)
                        al[k] = readUnsignedInt(randomaccessfileorarray);

                    obj = al;
                    break;

                case 5: // '\005'
                    long al1[][] = new long[j3][2];
                    for(int i1 = 0; i1 < j3; i1++)
                    {
                        al1[i1][0] = readUnsignedInt(randomaccessfileorarray);
                        al1[i1][1] = readUnsignedInt(randomaccessfileorarray);
                    }

                    obj = al1;
                    break;

                case 8: // '\b'
                    short aword0[] = new short[j3];
                    for(int j1 = 0; j1 < j3; j1++)
                        aword0[j1] = readShort(randomaccessfileorarray);

                    obj = aword0;
                    break;

                case 9: // '\t'
                    int ai[] = new int[j3];
                    for(int k1 = 0; k1 < j3; k1++)
                        ai[k1] = readInt(randomaccessfileorarray);

                    obj = ai;
                    break;

                case 10: // '\n'
                    int ai1[][] = new int[j3][2];
                    for(int i2 = 0; i2 < j3; i2++)
                    {
                        ai1[i2][0] = readInt(randomaccessfileorarray);
                        ai1[i2][1] = readInt(randomaccessfileorarray);
                    }

                    obj = ai1;
                    break;

                case 11: // '\013'
                    float af[] = new float[j3];
                    for(int j2 = 0; j2 < j3; j2++)
                        af[j2] = readFloat(randomaccessfileorarray);

                    obj = af;
                    break;

                case 12: // '\f'
                    double ad[] = new double[j3];
                    for(int k2 = 0; k2 < j3; k2++)
                        ad[k2] = readDouble(randomaccessfileorarray);

                    obj = ad;
                    break;
                }
                fields[i] = new TIFFField(l2, i3, j3, obj);
            }
            randomaccessfileorarray.seek(l);
        }

        try
        {
            nextIFDOffset = readUnsignedInt(randomaccessfileorarray);
        }
        catch(Exception exception)
        {
            nextIFDOffset = 0L;
        }
    }

    public int getNumEntries()
    {
        return numEntries;
    }

    public TIFFField getField(int i)
    {
        Integer integer = (Integer)fieldIndex.get(new Integer(i));
        if(integer == null)
            return null;
        else
            return fields[integer.intValue()];
    }

    public boolean isTagPresent(int i)
    {
        return fieldIndex.containsKey(new Integer(i));
    }

    public int[] getTags()
    {
        int ai[] = new int[fieldIndex.size()];
        Enumeration enumeration = fieldIndex.keys();
        int i = 0;
        while(enumeration.hasMoreElements()) 
            ai[i++] = ((Integer)enumeration.nextElement()).intValue();
        return ai;
    }

    public TIFFField[] getFields()
    {
        return fields;
    }

    public byte getFieldAsByte(int i, int j)
    {
        Integer integer = (Integer)fieldIndex.get(new Integer(i));
        byte abyte0[] = fields[integer.intValue()].getAsBytes();
        return abyte0[j];
    }

    public byte getFieldAsByte(int i)
    {
        return getFieldAsByte(i, 0);
    }

    public long getFieldAsLong(int i, int j)
    {
        Integer integer = (Integer)fieldIndex.get(new Integer(i));
        return fields[integer.intValue()].getAsLong(j);
    }

    public long getFieldAsLong(int i)
    {
        return getFieldAsLong(i, 0);
    }

    public float getFieldAsFloat(int i, int j)
    {
        Integer integer = (Integer)fieldIndex.get(new Integer(i));
        return fields[integer.intValue()].getAsFloat(j);
    }

    public float getFieldAsFloat(int i)
    {
        return getFieldAsFloat(i, 0);
    }

    public double getFieldAsDouble(int i, int j)
    {
        Integer integer = (Integer)fieldIndex.get(new Integer(i));
        return fields[integer.intValue()].getAsDouble(j);
    }

    public double getFieldAsDouble(int i)
    {
        return getFieldAsDouble(i, 0);
    }

    private short readShort(RandomAccessFileOrArray randomaccessfileorarray)
        throws IOException
    {
        if(isBigEndian)
            return randomaccessfileorarray.readShort();
        else
            return randomaccessfileorarray.readShortLE();
    }

    private int readUnsignedShort(RandomAccessFileOrArray randomaccessfileorarray)
        throws IOException
    {
        if(isBigEndian)
            return randomaccessfileorarray.readUnsignedShort();
        else
            return randomaccessfileorarray.readUnsignedShortLE();
    }

    private int readInt(RandomAccessFileOrArray randomaccessfileorarray)
        throws IOException
    {
        if(isBigEndian)
            return randomaccessfileorarray.readInt();
        else
            return randomaccessfileorarray.readIntLE();
    }

    private long readUnsignedInt(RandomAccessFileOrArray randomaccessfileorarray)
        throws IOException
    {
        if(isBigEndian)
            return randomaccessfileorarray.readUnsignedInt();
        else
            return randomaccessfileorarray.readUnsignedIntLE();
    }

    private long readLong(RandomAccessFileOrArray randomaccessfileorarray)
        throws IOException
    {
        if(isBigEndian)
            return randomaccessfileorarray.readLong();
        else
            return randomaccessfileorarray.readLongLE();
    }

    private float readFloat(RandomAccessFileOrArray randomaccessfileorarray)
        throws IOException
    {
        if(isBigEndian)
            return randomaccessfileorarray.readFloat();
        else
            return randomaccessfileorarray.readFloatLE();
    }

    private double readDouble(RandomAccessFileOrArray randomaccessfileorarray)
        throws IOException
    {
        if(isBigEndian)
            return randomaccessfileorarray.readDouble();
        else
            return randomaccessfileorarray.readDoubleLE();
    }

    private static int readUnsignedShort(RandomAccessFileOrArray randomaccessfileorarray, boolean flag)
        throws IOException
    {
        if(flag)
            return randomaccessfileorarray.readUnsignedShort();
        else
            return randomaccessfileorarray.readUnsignedShortLE();
    }

    private static long readUnsignedInt(RandomAccessFileOrArray randomaccessfileorarray, boolean flag)
        throws IOException
    {
        if(flag)
            return randomaccessfileorarray.readUnsignedInt();
        else
            return randomaccessfileorarray.readUnsignedIntLE();
    }

    public static int getNumDirectories(RandomAccessFileOrArray randomaccessfileorarray)
        throws IOException
    {
        long l = randomaccessfileorarray.getFilePointer();
        randomaccessfileorarray.seek(0L);
        int i = randomaccessfileorarray.readUnsignedShort();
        if(!isValidEndianTag(i))
            throw new IllegalArgumentException("Bad endianness tag (not 0x4949 or 0x4d4d).");
        boolean flag = i == 19789;
        int j = readUnsignedShort(randomaccessfileorarray, flag);
        if(j != 42)
            throw new IllegalArgumentException("Bad magic number, should be 42.");
        randomaccessfileorarray.seek(4L);
        long l1 = readUnsignedInt(randomaccessfileorarray, flag);
        int k = 0;
        do
        {
            if(l1 == 0L)
                break;
            k++;
            try
            {
                randomaccessfileorarray.seek(l1);
                int i1 = readUnsignedShort(randomaccessfileorarray, flag);
                randomaccessfileorarray.skip(12 * i1);
                l1 = readUnsignedInt(randomaccessfileorarray, flag);
                continue;
            }
            catch(EOFException eofexception) { }
            break;
        } while(true);
        randomaccessfileorarray.seek(l);
        return k;
    }

    public boolean isBigEndian()
    {
        return isBigEndian;
    }

    public long getIFDOffset()
    {
        return IFDOffset;
    }

    public long getNextIFDOffset()
    {
        return nextIFDOffset;
    }

    private static final long serialVersionUID = 0xfda8e1c12ef4938cL;
    boolean isBigEndian;
    int numEntries;
    TIFFField fields[];
    Hashtable fieldIndex;
    long IFDOffset;
    long nextIFDOffset;
    private static final int sizeOfType[] = {
        0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 
        8, 4, 8
    };

}
