// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FloatEncodingAlgorithm.java

package com.sun.xml.fastinfoset.algorithm;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import java.io.*;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.List;
import org.jvnet.fastinfoset.EncodingAlgorithmException;

// Referenced classes of package com.sun.xml.fastinfoset.algorithm:
//            IEEE754FloatingPointEncodingAlgorithm, BuiltInEncodingAlgorithm

public class FloatEncodingAlgorithm extends IEEE754FloatingPointEncodingAlgorithm
{

    public FloatEncodingAlgorithm()
    {
    }

    public final int getPrimtiveLengthFromOctetLength(int octetLength)
        throws EncodingAlgorithmException
    {
        if(octetLength % 4 != 0)
            throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.lengthNotMultipleOfFloat", new Object[] {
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
        float data[] = new float[getPrimtiveLengthFromOctetLength(length)];
        decodeFromBytesToFloatArray(data, 0, b, start, length);
        return data;
    }

    public final Object decodeFromInputStream(InputStream s)
        throws IOException
    {
        return decodeFromInputStreamToFloatArray(s);
    }

    public void encodeToOutputStream(Object data, OutputStream s)
        throws IOException
    {
        if(!(data instanceof float[]))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.dataNotFloat"));
        } else
        {
            float fdata[] = (float[])data;
            encodeToOutputStreamFromFloatArray(fdata, s);
            return;
        }
    }

    public final Object convertFromCharacters(char ch[], int start, int length)
    {
        final CharBuffer cb = CharBuffer.wrap(ch, start, length);
        final List floatList = new ArrayList();
        matchWhiteSpaceDelimnatedWords(cb, new BuiltInEncodingAlgorithm.WordListener() {

            public void word(int start, int end)
            {
                String fStringValue = cb.subSequence(start, end).toString();
                floatList.add(Float.valueOf(fStringValue));
            }

            final CharBuffer val$cb;
            final List val$floatList;
            final FloatEncodingAlgorithm this$0;

            
            {
                this.this$0 = FloatEncodingAlgorithm.this;
                cb = charbuffer;
                floatList = list;
                super();
            }
        }
);
        return generateArrayFromList(floatList);
    }

    public final void convertToCharacters(Object data, StringBuffer s)
    {
        if(!(data instanceof float[]))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.dataNotFloat"));
        } else
        {
            float fdata[] = (float[])data;
            convertToCharactersFromFloatArray(fdata, s);
            return;
        }
    }

    public final void decodeFromBytesToFloatArray(float data[], int fstart, byte b[], int start, int length)
    {
        int size = length / 4;
        for(int i = 0; i < size; i++)
        {
            int bits = (b[start++] & 0xff) << 24 | (b[start++] & 0xff) << 16 | (b[start++] & 0xff) << 8 | b[start++] & 0xff;
            data[fstart++] = Float.intBitsToFloat(bits);
        }

    }

    public final float[] decodeFromInputStreamToFloatArray(InputStream s)
        throws IOException
    {
        List floatList = new ArrayList();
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
            int bits = (b[0] & 0xff) << 24 | (b[1] & 0xff) << 16 | (b[2] & 0xff) << 8 | b[3] & 0xff;
            floatList.add(Float.valueOf(Float.intBitsToFloat(bits)));
        } while(true);
        return generateArrayFromList(floatList);
    }

    public final void encodeToOutputStreamFromFloatArray(float fdata[], OutputStream s)
        throws IOException
    {
        for(int i = 0; i < fdata.length; i++)
        {
            int bits = Float.floatToIntBits(fdata[i]);
            s.write(bits >>> 24 & 0xff);
            s.write(bits >>> 16 & 0xff);
            s.write(bits >>> 8 & 0xff);
            s.write(bits & 0xff);
        }

    }

    public final void encodeToBytes(Object array, int astart, int alength, byte b[], int start)
    {
        encodeToBytesFromFloatArray((float[])array, astart, alength, b, start);
    }

    public final void encodeToBytesFromFloatArray(float fdata[], int fstart, int flength, byte b[], int start)
    {
        int fend = fstart + flength;
        for(int i = fstart; i < fend; i++)
        {
            int bits = Float.floatToIntBits(fdata[i]);
            b[start++] = (byte)(bits >>> 24 & 0xff);
            b[start++] = (byte)(bits >>> 16 & 0xff);
            b[start++] = (byte)(bits >>> 8 & 0xff);
            b[start++] = (byte)(bits & 0xff);
        }

    }

    public final void convertToCharactersFromFloatArray(float fdata[], StringBuffer s)
    {
        int end = fdata.length - 1;
        for(int i = 0; i <= end; i++)
        {
            s.append(Float.toString(fdata[i]));
            if(i != end)
                s.append(' ');
        }

    }

    public final float[] generateArrayFromList(List array)
    {
        float fdata[] = new float[array.size()];
        for(int i = 0; i < fdata.length; i++)
            fdata[i] = ((Float)array.get(i)).floatValue();

        return fdata;
    }
}
