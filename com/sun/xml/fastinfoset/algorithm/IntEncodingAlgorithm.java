// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntEncodingAlgorithm.java

package com.sun.xml.fastinfoset.algorithm;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import java.io.*;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.List;
import org.jvnet.fastinfoset.EncodingAlgorithmException;

// Referenced classes of package com.sun.xml.fastinfoset.algorithm:
//            IntegerEncodingAlgorithm, BuiltInEncodingAlgorithm

public class IntEncodingAlgorithm extends IntegerEncodingAlgorithm
{

    public IntEncodingAlgorithm()
    {
    }

    public final int getPrimtiveLengthFromOctetLength(int octetLength)
        throws EncodingAlgorithmException
    {
        if(octetLength % 4 != 0)
            throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.lengthNotMultipleOfInt", new Object[] {
                Integer.valueOf(4)
            }));
        else
            return octetLength / 4;
    }

    public int getOctetLengthFromPrimitiveLength(int primitiveLength)
    {
        return primitiveLength * 4;
    }

    public final Object decodeFromBytes(byte b[], int start, int length)
        throws EncodingAlgorithmException
    {
        int data[] = new int[getPrimtiveLengthFromOctetLength(length)];
        decodeFromBytesToIntArray(data, 0, b, start, length);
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
        if(!(data instanceof int[]))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.dataNotIntArray"));
        } else
        {
            int idata[] = (int[])data;
            encodeToOutputStreamFromIntArray(idata, s);
            return;
        }
    }

    public final Object convertFromCharacters(char ch[], int start, int length)
    {
        final CharBuffer cb = CharBuffer.wrap(ch, start, length);
        final List integerList = new ArrayList();
        matchWhiteSpaceDelimnatedWords(cb, new BuiltInEncodingAlgorithm.WordListener() {

            public void word(int start, int end)
            {
                String iStringValue = cb.subSequence(start, end).toString();
                integerList.add(Integer.valueOf(iStringValue));
            }

            final CharBuffer val$cb;
            final List val$integerList;
            final IntEncodingAlgorithm this$0;

            
            {
                this.this$0 = IntEncodingAlgorithm.this;
                cb = charbuffer;
                integerList = list;
                super();
            }
        }
);
        return generateArrayFromList(integerList);
    }

    public final void convertToCharacters(Object data, StringBuffer s)
    {
        if(!(data instanceof int[]))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.dataNotIntArray"));
        } else
        {
            int idata[] = (int[])data;
            convertToCharactersFromIntArray(idata, s);
            return;
        }
    }

    public final void decodeFromBytesToIntArray(int idata[], int istart, byte b[], int start, int length)
    {
        int size = length / 4;
        for(int i = 0; i < size; i++)
            idata[istart++] = (b[start++] & 0xff) << 24 | (b[start++] & 0xff) << 16 | (b[start++] & 0xff) << 8 | b[start++] & 0xff;

    }

    public final int[] decodeFromInputStreamToIntArray(InputStream s)
        throws IOException
    {
        List integerList = new ArrayList();
        byte b[] = new byte[4];
        do
        {
            int n = s.read(b);
            if(n != 4)
            {
                if(n == -1)
                    break;
                int m;
                for(; n != 4; n += m)
                {
                    m = s.read(b, n, 4 - n);
                    if(m == -1)
                        throw new EOFException();
                }

            }
            int i = (b[0] & 0xff) << 24 | (b[1] & 0xff) << 16 | (b[2] & 0xff) << 8 | b[3] & 0xff;
            integerList.add(Integer.valueOf(i));
        } while(true);
        return generateArrayFromList(integerList);
    }

    public final void encodeToOutputStreamFromIntArray(int idata[], OutputStream s)
        throws IOException
    {
        for(int i = 0; i < idata.length; i++)
        {
            int bits = idata[i];
            s.write(bits >>> 24 & 0xff);
            s.write(bits >>> 16 & 0xff);
            s.write(bits >>> 8 & 0xff);
            s.write(bits & 0xff);
        }

    }

    public final void encodeToBytes(Object array, int astart, int alength, byte b[], int start)
    {
        encodeToBytesFromIntArray((int[])array, astart, alength, b, start);
    }

    public final void encodeToBytesFromIntArray(int idata[], int istart, int ilength, byte b[], int start)
    {
        int iend = istart + ilength;
        for(int i = istart; i < iend; i++)
        {
            int bits = idata[i];
            b[start++] = (byte)(bits >>> 24 & 0xff);
            b[start++] = (byte)(bits >>> 16 & 0xff);
            b[start++] = (byte)(bits >>> 8 & 0xff);
            b[start++] = (byte)(bits & 0xff);
        }

    }

    public final void convertToCharactersFromIntArray(int idata[], StringBuffer s)
    {
        int end = idata.length - 1;
        for(int i = 0; i <= end; i++)
        {
            s.append(Integer.toString(idata[i]));
            if(i != end)
                s.append(' ');
        }

    }

    public final int[] generateArrayFromList(List array)
    {
        int idata[] = new int[array.size()];
        for(int i = 0; i < idata.length; i++)
            idata[i] = ((Integer)array.get(i)).intValue();

        return idata;
    }
}
