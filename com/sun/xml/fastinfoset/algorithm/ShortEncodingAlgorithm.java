// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShortEncodingAlgorithm.java

package com.sun.xml.fastinfoset.algorithm;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import java.io.*;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.List;
import org.jvnet.fastinfoset.EncodingAlgorithmException;

// Referenced classes of package com.sun.xml.fastinfoset.algorithm:
//            IntegerEncodingAlgorithm, BuiltInEncodingAlgorithm

public class ShortEncodingAlgorithm extends IntegerEncodingAlgorithm
{

    public ShortEncodingAlgorithm()
    {
    }

    public final int getPrimtiveLengthFromOctetLength(int octetLength)
        throws EncodingAlgorithmException
    {
        if(octetLength % 2 != 0)
            throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.lengthNotMultipleOfShort", new Object[] {
                Integer.valueOf(2)
            }));
        else
            return octetLength / 2;
    }

    public int getOctetLengthFromPrimitiveLength(int primitiveLength)
    {
        return primitiveLength * 2;
    }

    public final Object decodeFromBytes(byte b[], int start, int length)
        throws EncodingAlgorithmException
    {
        short data[] = new short[getPrimtiveLengthFromOctetLength(length)];
        decodeFromBytesToShortArray(data, 0, b, start, length);
        return data;
    }

    public final Object decodeFromInputStream(InputStream s)
        throws IOException
    {
        return decodeFromInputStreamToShortArray(s);
    }

    public void encodeToOutputStream(Object data, OutputStream s)
        throws IOException
    {
        if(!(data instanceof short[]))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.dataNotShortArray"));
        } else
        {
            short idata[] = (short[])data;
            encodeToOutputStreamFromShortArray(idata, s);
            return;
        }
    }

    public final Object convertFromCharacters(char ch[], int start, int length)
    {
        final CharBuffer cb = CharBuffer.wrap(ch, start, length);
        final List shortList = new ArrayList();
        matchWhiteSpaceDelimnatedWords(cb, new BuiltInEncodingAlgorithm.WordListener() {

            public void word(int start, int end)
            {
                String iStringValue = cb.subSequence(start, end).toString();
                shortList.add(Short.valueOf(iStringValue));
            }

            final CharBuffer val$cb;
            final List val$shortList;
            final ShortEncodingAlgorithm this$0;

            
            {
                this.this$0 = ShortEncodingAlgorithm.this;
                cb = charbuffer;
                shortList = list;
                super();
            }
        }
);
        return generateArrayFromList(shortList);
    }

    public final void convertToCharacters(Object data, StringBuffer s)
    {
        if(!(data instanceof short[]))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.dataNotShortArray"));
        } else
        {
            short idata[] = (short[])data;
            convertToCharactersFromShortArray(idata, s);
            return;
        }
    }

    public final void decodeFromBytesToShortArray(short sdata[], int istart, byte b[], int start, int length)
    {
        int size = length / 2;
        for(int i = 0; i < size; i++)
            sdata[istart++] = (short)((b[start++] & 0xff) << 8 | b[start++] & 0xff);

    }

    public final short[] decodeFromInputStreamToShortArray(InputStream s)
        throws IOException
    {
        List shortList = new ArrayList();
        byte b[] = new byte[2];
        do
        {
            int n = s.read(b);
            if(n != 2)
            {
                if(n == -1)
                    break;
                int m;
                for(; n != 2; n += m)
                {
                    m = s.read(b, n, 2 - n);
                    if(m == -1)
                        throw new EOFException();
                }

            }
            int i = (b[0] & 0xff) << 8 | b[1] & 0xff;
            shortList.add(Short.valueOf((short)i));
        } while(true);
        return generateArrayFromList(shortList);
    }

    public final void encodeToOutputStreamFromShortArray(short idata[], OutputStream s)
        throws IOException
    {
        for(int i = 0; i < idata.length; i++)
        {
            int bits = idata[i];
            s.write(bits >>> 8 & 0xff);
            s.write(bits & 0xff);
        }

    }

    public final void encodeToBytes(Object array, int astart, int alength, byte b[], int start)
    {
        encodeToBytesFromShortArray((short[])array, astart, alength, b, start);
    }

    public final void encodeToBytesFromShortArray(short sdata[], int istart, int ilength, byte b[], int start)
    {
        int iend = istart + ilength;
        for(int i = istart; i < iend; i++)
        {
            short bits = sdata[i];
            b[start++] = (byte)(bits >>> 8 & 0xff);
            b[start++] = (byte)(bits & 0xff);
        }

    }

    public final void convertToCharactersFromShortArray(short sdata[], StringBuffer s)
    {
        int end = sdata.length - 1;
        for(int i = 0; i <= end; i++)
        {
            s.append(Short.toString(sdata[i]));
            if(i != end)
                s.append(' ');
        }

    }

    public final short[] generateArrayFromList(List array)
    {
        short sdata[] = new short[array.size()];
        for(int i = 0; i < sdata.length; i++)
            sdata[i] = ((Short)array.get(i)).shortValue();

        return sdata;
    }
}
