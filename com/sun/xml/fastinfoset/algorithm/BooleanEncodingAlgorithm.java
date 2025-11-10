// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BooleanEncodingAlgorithm.java

package com.sun.xml.fastinfoset.algorithm;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import java.io.*;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.List;
import org.jvnet.fastinfoset.EncodingAlgorithmException;

// Referenced classes of package com.sun.xml.fastinfoset.algorithm:
//            BuiltInEncodingAlgorithm

public class BooleanEncodingAlgorithm extends BuiltInEncodingAlgorithm
{

    public BooleanEncodingAlgorithm()
    {
    }

    public int getPrimtiveLengthFromOctetLength(int octetLength)
        throws EncodingAlgorithmException
    {
        throw new UnsupportedOperationException();
    }

    public int getOctetLengthFromPrimitiveLength(int primitiveLength)
    {
        if(primitiveLength < 5)
        {
            return 1;
        } else
        {
            int div = primitiveLength / 8;
            return div != 0 ? 1 + div : 2;
        }
    }

    public final Object decodeFromBytes(byte b[], int start, int length)
        throws EncodingAlgorithmException
    {
        int blength = getPrimtiveLengthFromOctetLength(length, b[start]);
        boolean data[] = new boolean[blength];
        decodeFromBytesToBooleanArray(data, 0, blength, b, start, length);
        return data;
    }

    public final Object decodeFromInputStream(InputStream s)
        throws IOException
    {
        List booleanList = new ArrayList();
        int value = s.read();
        if(value == -1)
            throw new EOFException();
        int unusedBits = value >> 4 & 0xff;
        int bitPosition = 4;
        int bitPositionEnd = 8;
        int valueNext = 0;
        do
        {
            valueNext = s.read();
            if(valueNext == -1)
                bitPositionEnd -= unusedBits;
            while(bitPosition < bitPositionEnd) 
                booleanList.add(Boolean.valueOf((value & BIT_TABLE[bitPosition++]) > 0));
            value = valueNext;
        } while(value != -1);
        return generateArrayFromList(booleanList);
    }

    public void encodeToOutputStream(Object data, OutputStream s)
        throws IOException
    {
        if(!(data instanceof boolean[]))
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.dataNotBoolean"));
        boolean array[] = (boolean[])data;
        int alength = array.length;
        int mod = (alength + 4) % 8;
        int unusedBits = mod != 0 ? 8 - mod : 0;
        int bitPosition = 4;
        int value = unusedBits << 4;
        int astart = 0;
        do
        {
            if(astart >= alength)
                break;
            if(array[astart++])
                value |= BIT_TABLE[bitPosition];
            if(++bitPosition == 8)
            {
                s.write(value);
                bitPosition = value = 0;
            }
        } while(true);
        if(bitPosition != 8)
            s.write(value);
    }

    public final Object convertFromCharacters(char ch[], int start, int length)
    {
        if(length == 0)
        {
            return new boolean[0];
        } else
        {
            final CharBuffer cb = CharBuffer.wrap(ch, start, length);
            final List booleanList = new ArrayList();
            matchWhiteSpaceDelimnatedWords(cb, new BuiltInEncodingAlgorithm.WordListener() {

                public void word(int start, int end)
                {
                    if(cb.charAt(start) == 't')
                        booleanList.add(Boolean.TRUE);
                    else
                        booleanList.add(Boolean.FALSE);
                }

                final CharBuffer val$cb;
                final List val$booleanList;
                final BooleanEncodingAlgorithm this$0;

            
            {
                this.this$0 = BooleanEncodingAlgorithm.this;
                cb = charbuffer;
                booleanList = list;
                super();
            }
            }
);
            return generateArrayFromList(booleanList);
        }
    }

    public final void convertToCharacters(Object data, StringBuffer s)
    {
        if(data == null)
            return;
        boolean value[] = (boolean[])data;
        if(value.length == 0)
            return;
        s.ensureCapacity(value.length * 5);
        int end = value.length - 1;
        for(int i = 0; i <= end; i++)
        {
            if(value[i])
                s.append("true");
            else
                s.append("false");
            if(i != end)
                s.append(' ');
        }

    }

    public int getPrimtiveLengthFromOctetLength(int octetLength, int firstOctet)
        throws EncodingAlgorithmException
    {
        int unusedBits = firstOctet >> 4 & 0xff;
        if(octetLength == 1)
            if(unusedBits > 3)
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.unusedBits4"));
            else
                return 4 - unusedBits;
        if(unusedBits > 7)
            throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.unusedBits8"));
        else
            return octetLength * 8 - 4 - unusedBits;
    }

    public final void decodeFromBytesToBooleanArray(boolean bdata[], int bstart, int blength, byte b[], int start, int length)
    {
        int value = b[start++] & 0xff;
        int bitPosition = 4;
        for(int bend = bstart + blength; bstart < bend;)
        {
            if(bitPosition == 8)
            {
                value = b[start++] & 0xff;
                bitPosition = 0;
            }
            bdata[bstart++] = (value & BIT_TABLE[bitPosition++]) > 0;
        }

    }

    public void encodeToBytes(Object array, int astart, int alength, byte b[], int start)
    {
        if(!(array instanceof boolean[]))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.dataNotBoolean"));
        } else
        {
            encodeToBytesFromBooleanArray((boolean[])array, astart, alength, b, start);
            return;
        }
    }

    public void encodeToBytesFromBooleanArray(boolean array[], int astart, int alength, byte b[], int start)
    {
        int mod = (alength + 4) % 8;
        int unusedBits = mod != 0 ? 8 - mod : 0;
        int bitPosition = 4;
        int value = unusedBits << 4;
        int aend = astart + alength;
        do
        {
            if(astart >= aend)
                break;
            if(array[astart++])
                value |= BIT_TABLE[bitPosition];
            if(++bitPosition == 8)
            {
                b[start++] = (byte)value;
                bitPosition = value = 0;
            }
        } while(true);
        if(bitPosition > 0)
            b[start] = (byte)value;
    }

    private boolean[] generateArrayFromList(List array)
    {
        boolean bdata[] = new boolean[array.size()];
        for(int i = 0; i < bdata.length; i++)
            bdata[i] = ((Boolean)array.get(i)).booleanValue();

        return bdata;
    }

    private static final int BIT_TABLE[] = {
        128, 64, 32, 16, 8, 4, 2, 1
    };

}
