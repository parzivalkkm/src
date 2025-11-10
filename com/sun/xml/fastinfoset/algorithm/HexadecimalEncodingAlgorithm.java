// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HexadecimalEncodingAlgorithm.java

package com.sun.xml.fastinfoset.algorithm;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import java.io.*;
import org.jvnet.fastinfoset.EncodingAlgorithmException;

// Referenced classes of package com.sun.xml.fastinfoset.algorithm:
//            BuiltInEncodingAlgorithm

public class HexadecimalEncodingAlgorithm extends BuiltInEncodingAlgorithm
{

    public HexadecimalEncodingAlgorithm()
    {
    }

    public final Object decodeFromBytes(byte b[], int start, int length)
        throws EncodingAlgorithmException
    {
        byte data[] = new byte[length];
        System.arraycopy(b, start, data, 0, length);
        return data;
    }

    public final Object decodeFromInputStream(InputStream s)
        throws IOException
    {
        throw new UnsupportedOperationException(CommonResourceBundle.getInstance().getString("message.notImplemented"));
    }

    public void encodeToOutputStream(Object data, OutputStream s)
        throws IOException
    {
        if(!(data instanceof byte[]))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.dataNotByteArray"));
        } else
        {
            s.write((byte[])data);
            return;
        }
    }

    public final Object convertFromCharacters(char ch[], int start, int length)
    {
        if(length == 0)
            return new byte[0];
        StringBuilder encodedValue = removeWhitespace(ch, start, length);
        int encodedLength = encodedValue.length();
        if(encodedLength == 0)
            return new byte[0];
        int valueLength = encodedValue.length() / 2;
        byte value[] = new byte[valueLength];
        int encodedIdx = 0;
        for(int i = 0; i < valueLength; i++)
        {
            int nibble1 = HEXADECIMAL_TO_NIBBLE_TABLE[encodedValue.charAt(encodedIdx++) - 48];
            int nibble2 = HEXADECIMAL_TO_NIBBLE_TABLE[encodedValue.charAt(encodedIdx++) - 48];
            value[i] = (byte)(nibble1 << 4 | nibble2);
        }

        return value;
    }

    public final void convertToCharacters(Object data, StringBuffer s)
    {
        if(data == null)
            return;
        byte value[] = (byte[])data;
        if(value.length == 0)
            return;
        s.ensureCapacity(value.length * 2);
        for(int i = 0; i < value.length; i++)
        {
            s.append(NIBBLE_TO_HEXADECIMAL_TABLE[value[i] >>> 4 & 0xf]);
            s.append(NIBBLE_TO_HEXADECIMAL_TABLE[value[i] & 0xf]);
        }

    }

    public final int getPrimtiveLengthFromOctetLength(int octetLength)
        throws EncodingAlgorithmException
    {
        return octetLength * 2;
    }

    public int getOctetLengthFromPrimitiveLength(int primitiveLength)
    {
        return primitiveLength / 2;
    }

    public final void encodeToBytes(Object array, int astart, int alength, byte b[], int start)
    {
        System.arraycopy((byte[])array, astart, b, start, alength);
    }

    private static final char NIBBLE_TO_HEXADECIMAL_TABLE[] = {
        '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
        'A', 'B', 'C', 'D', 'E', 'F'
    };
    private static final int HEXADECIMAL_TO_NIBBLE_TABLE[] = {
        0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 
        -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 
        13, 14, 15, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, 
        11, 12, 13, 14, 15
    };

}
