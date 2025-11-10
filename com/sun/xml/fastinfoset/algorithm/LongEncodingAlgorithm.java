// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongEncodingAlgorithm.java

package com.sun.xml.fastinfoset.algorithm;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import java.io.*;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.List;
import org.jvnet.fastinfoset.EncodingAlgorithmException;

// Referenced classes of package com.sun.xml.fastinfoset.algorithm:
//            IntegerEncodingAlgorithm, BuiltInEncodingAlgorithm

public class LongEncodingAlgorithm extends IntegerEncodingAlgorithm
{

    public LongEncodingAlgorithm()
    {
    }

    public int getPrimtiveLengthFromOctetLength(int octetLength)
        throws EncodingAlgorithmException
    {
        if(octetLength % 8 != 0)
            throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.lengthNotMultipleOfLong", new Object[] {
                Integer.valueOf(8)
            }));
        else
            return octetLength / 8;
    }

    public int getOctetLengthFromPrimitiveLength(int primitiveLength)
    {
        return primitiveLength * 8;
    }

    public final Object decodeFromBytes(byte b[], int start, int length)
        throws EncodingAlgorithmException
    {
        long data[] = new long[getPrimtiveLengthFromOctetLength(length)];
        decodeFromBytesToLongArray(data, 0, b, start, length);
        return data;
    }

    public final Object decodeFromInputStream(InputStream s)
        throws IOException
    {
        return decodeFromInputStreamToIntArray(s);
    }

    public void encodeToOutputStream(Object data, OutputStream s)
        throws IOException
    {
        if(!(data instanceof long[]))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.dataNotLongArray"));
        } else
        {
            long ldata[] = (long[])data;
            encodeToOutputStreamFromLongArray(ldata, s);
            return;
        }
    }

    public Object convertFromCharacters(char ch[], int start, int length)
    {
        final CharBuffer cb = CharBuffer.wrap(ch, start, length);
        final List longList = new ArrayList();
        matchWhiteSpaceDelimnatedWords(cb, new BuiltInEncodingAlgorithm.WordListener() {

            public void word(int start, int end)
            {
                String lStringValue = cb.subSequence(start, end).toString();
                longList.add(Long.valueOf(lStringValue));
            }

            final CharBuffer val$cb;
            final List val$longList;
            final LongEncodingAlgorithm this$0;

            
            {
                this.this$0 = LongEncodingAlgorithm.this;
                cb = charbuffer;
                longList = list;
                super();
            }
        }
);
        return generateArrayFromList(longList);
    }

    public void convertToCharacters(Object data, StringBuffer s)
    {
        if(!(data instanceof long[]))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.dataNotLongArray"));
        } else
        {
            long ldata[] = (long[])data;
            convertToCharactersFromLongArray(ldata, s);
            return;
        }
    }

    public final void decodeFromBytesToLongArray(long ldata[], int istart, byte b[], int start, int length)
    {
        int size = length / 8;
        for(int i = 0; i < size; i++)
            ldata[istart++] = (long)(b[start++] & 0xff) << 56 | (long)(b[start++] & 0xff) << 48 | (long)(b[start++] & 0xff) << 40 | (long)(b[start++] & 0xff) << 32 | (long)(b[start++] & 0xff) << 24 | (long)(b[start++] & 0xff) << 16 | (long)(b[start++] & 0xff) << 8 | (long)(b[start++] & 0xff);

    }

    public final long[] decodeFromInputStreamToIntArray(InputStream s)
        throws IOException
    {
        List longList = new ArrayList();
        byte b[] = new byte[8];
        do
        {
            int n = s.read(b);
            if(n != 8)
            {
                if(n == -1)
                    break;
                int m;
                for(; n != 8; n += m)
                {
                    m = s.read(b, n, 8 - n);
                    if(m == -1)
                        throw new EOFException();
                }

            }
            long l = ((long)b[0] << 56) + ((long)(b[1] & 0xff) << 48) + ((long)(b[2] & 0xff) << 40) + ((long)(b[3] & 0xff) << 32) + ((long)(b[4] & 0xff) << 24) + (long)((b[5] & 0xff) << 16) + (long)((b[6] & 0xff) << 8) + (long)((b[7] & 0xff) << 0);
            longList.add(Long.valueOf(l));
        } while(true);
        return generateArrayFromList(longList);
    }

    public final void encodeToOutputStreamFromLongArray(long ldata[], OutputStream s)
        throws IOException
    {
        for(int i = 0; i < ldata.length; i++)
        {
            long bits = ldata[i];
            s.write((int)(bits >>> 56 & 255L));
            s.write((int)(bits >>> 48 & 255L));
            s.write((int)(bits >>> 40 & 255L));
            s.write((int)(bits >>> 32 & 255L));
            s.write((int)(bits >>> 24 & 255L));
            s.write((int)(bits >>> 16 & 255L));
            s.write((int)(bits >>> 8 & 255L));
            s.write((int)(bits & 255L));
        }

    }

    public final void encodeToBytes(Object array, int astart, int alength, byte b[], int start)
    {
        encodeToBytesFromLongArray((long[])array, astart, alength, b, start);
    }

    public final void encodeToBytesFromLongArray(long ldata[], int lstart, int llength, byte b[], int start)
    {
        int lend = lstart + llength;
        for(int i = lstart; i < lend; i++)
        {
            long bits = ldata[i];
            b[start++] = (byte)(int)(bits >>> 56 & 255L);
            b[start++] = (byte)(int)(bits >>> 48 & 255L);
            b[start++] = (byte)(int)(bits >>> 40 & 255L);
            b[start++] = (byte)(int)(bits >>> 32 & 255L);
            b[start++] = (byte)(int)(bits >>> 24 & 255L);
            b[start++] = (byte)(int)(bits >>> 16 & 255L);
            b[start++] = (byte)(int)(bits >>> 8 & 255L);
            b[start++] = (byte)(int)(bits & 255L);
        }

    }

    public final void convertToCharactersFromLongArray(long ldata[], StringBuffer s)
    {
        int end = ldata.length - 1;
        for(int i = 0; i <= end; i++)
        {
            s.append(Long.toString(ldata[i]));
            if(i != end)
                s.append(' ');
        }

    }

    public final long[] generateArrayFromList(List array)
    {
        long ldata[] = new long[array.size()];
        for(int i = 0; i < ldata.length; i++)
            ldata[i] = ((Long)array.get(i)).longValue();

        return ldata;
    }
}
