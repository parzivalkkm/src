// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocWriter;
import java.io.*;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfEncodings

public class ByteBuffer extends OutputStream
{

    public ByteBuffer()
    {
        this(128);
    }

    public ByteBuffer(int i)
    {
        if(i < 1)
            i = 128;
        buf = new byte[i];
    }

    public static void setCacheSize(int i)
    {
        if(i > 0x31ff9c)
            i = 0x31ff9c;
        if(i <= byteCacheSize)
        {
            return;
        } else
        {
            byte abyte0[][] = new byte[i][];
            System.arraycopy(byteCache, 0, abyte0, 0, byteCacheSize);
            byteCache = abyte0;
            byteCacheSize = i;
            return;
        }
    }

    public static void fillCache(int i)
    {
        byte byte0 = 1;
        switch(i)
        {
        case 0: // '\0'
            byte0 = 100;
            break;

        case 1: // '\001'
            byte0 = 10;
            break;
        }
        for(int j = 1; j < byteCacheSize; j += byte0)
            if(byteCache[j] == null)
                byteCache[j] = convertToBytes(j);

    }

    private static byte[] convertToBytes(int i)
    {
        int j = (int)Math.floor(Math.log(i) / Math.log(10D));
        if(i % 100 != 0)
            j += 2;
        if(i % 10 != 0)
            j++;
        if(i < 100)
        {
            j++;
            if(i < 10)
                j++;
        }
        byte abyte0[] = new byte[--j];
        j--;
        if(i < 100)
            abyte0[0] = 48;
        if(i % 10 != 0)
            abyte0[j--] = bytes[i % 10];
        if(i % 100 != 0)
        {
            abyte0[j--] = bytes[(i / 10) % 10];
            abyte0[j--] = 46;
        }
        j = (int)Math.floor(Math.log(i) / Math.log(10D)) - 1;
        for(int k = 0; k < j; k++)
            abyte0[k] = bytes[(i / (int)Math.pow(10D, (j - k) + 1)) % 10];

        return abyte0;
    }

    public ByteBuffer append_i(int i)
    {
        int j = count + 1;
        if(j > buf.length)
        {
            byte abyte0[] = new byte[Math.max(buf.length << 1, j)];
            System.arraycopy(buf, 0, abyte0, 0, count);
            buf = abyte0;
        }
        buf[count] = (byte)i;
        count = j;
        return this;
    }

    public ByteBuffer append(byte abyte0[], int i, int j)
    {
        if(i < 0 || i > abyte0.length || j < 0 || i + j > abyte0.length || i + j < 0 || j == 0)
            return this;
        int k = count + j;
        if(k > buf.length)
        {
            byte abyte1[] = new byte[Math.max(buf.length << 1, k)];
            System.arraycopy(buf, 0, abyte1, 0, count);
            buf = abyte1;
        }
        System.arraycopy(abyte0, i, buf, count, j);
        count = k;
        return this;
    }

    public ByteBuffer append(byte abyte0[])
    {
        return append(abyte0, 0, abyte0.length);
    }

    public ByteBuffer append(String s)
    {
        if(s != null)
            return append(DocWriter.getISOBytes(s));
        else
            return this;
    }

    public ByteBuffer append(char c)
    {
        return append_i(c);
    }

    public ByteBuffer append(ByteBuffer bytebuffer)
    {
        return append(bytebuffer.buf, 0, bytebuffer.count);
    }

    public ByteBuffer append(int i)
    {
        return append(i);
    }

    public ByteBuffer append(byte byte0)
    {
        return append_i(byte0);
    }

    public ByteBuffer appendHex(byte byte0)
    {
        append(bytes[byte0 >> 4 & 0xf]);
        return append(bytes[byte0 & 0xf]);
    }

    public ByteBuffer append(float f)
    {
        return append(f);
    }

    public ByteBuffer append(double d)
    {
        append(formatDouble(d, this));
        return this;
    }

    public static String formatDouble(double d)
    {
        return formatDouble(d, null);
    }

    public static String formatDouble(double d, ByteBuffer bytebuffer)
    {
        if(HIGH_PRECISION)
        {
            DecimalFormat decimalformat = new DecimalFormat("0.######", dfs);
            String s = decimalformat.format(d);
            if(bytebuffer == null)
            {
                return s;
            } else
            {
                bytebuffer.append(s);
                return null;
            }
        }
        boolean flag = false;
        if(Math.abs(d) < 1.5E-005D)
            if(bytebuffer != null)
            {
                bytebuffer.append((byte)48);
                return null;
            } else
            {
                return "0";
            }
        if(d < 0.0D)
        {
            flag = true;
            d = -d;
        }
        if(d < 1.0D)
        {
            d += 5.0000000000000004E-006D;
            if(d >= 1.0D)
            {
                if(flag)
                    if(bytebuffer != null)
                    {
                        bytebuffer.append((byte)45);
                        bytebuffer.append((byte)49);
                        return null;
                    } else
                    {
                        return "-1";
                    }
                if(bytebuffer != null)
                {
                    bytebuffer.append((byte)49);
                    return null;
                } else
                {
                    return "1";
                }
            }
            if(bytebuffer != null)
            {
                int i = (int)(d * 100000D);
                if(flag)
                    bytebuffer.append((byte)45);
                bytebuffer.append((byte)48);
                bytebuffer.append((byte)46);
                bytebuffer.append((byte)(i / 10000 + 48));
                if(i % 10000 != 0)
                {
                    bytebuffer.append((byte)((i / 1000) % 10 + 48));
                    if(i % 1000 != 0)
                    {
                        bytebuffer.append((byte)((i / 100) % 10 + 48));
                        if(i % 100 != 0)
                        {
                            bytebuffer.append((byte)((i / 10) % 10 + 48));
                            if(i % 10 != 0)
                                bytebuffer.append((byte)(i % 10 + 48));
                        }
                    }
                }
                return null;
            }
            int j = 0x186a0;
            int l = (int)(d * (double)j);
            StringBuffer stringbuffer2 = new StringBuffer();
            if(flag)
                stringbuffer2.append('-');
            stringbuffer2.append("0.");
            for(; l < j / 10; j /= 10)
                stringbuffer2.append('0');

            stringbuffer2.append(l);
            int j1;
            for(j1 = stringbuffer2.length() - 1; stringbuffer2.charAt(j1) == '0'; j1--);
            stringbuffer2.setLength(j1 + 1);
            return stringbuffer2.toString();
        }
        if(d <= 32767D)
        {
            d += 0.0050000000000000001D;
            int k = (int)(d * 100D);
            if(k < byteCacheSize && byteCache[k] != null)
            {
                if(bytebuffer != null)
                {
                    if(flag)
                        bytebuffer.append((byte)45);
                    bytebuffer.append(byteCache[k]);
                    return null;
                }
                String s1 = PdfEncodings.convertToString(byteCache[k], null);
                if(flag)
                    s1 = "-" + s1;
                return s1;
            }
            if(bytebuffer != null)
            {
                if(k < byteCacheSize)
                {
                    int i1 = 0;
                    if(k >= 0xf4240)
                        i1 += 5;
                    else
                    if(k >= 0x186a0)
                        i1 += 4;
                    else
                    if(k >= 10000)
                        i1 += 3;
                    else
                    if(k >= 1000)
                        i1 += 2;
                    else
                    if(k >= 100)
                        i1++;
                    if(k % 100 != 0)
                        i1 += 2;
                    if(k % 10 != 0)
                        i1++;
                    byte abyte0[] = new byte[i1];
                    int k1 = 0;
                    if(k >= 0xf4240)
                        abyte0[k1++] = bytes[k / 0xf4240];
                    if(k >= 0x186a0)
                        abyte0[k1++] = bytes[(k / 0x186a0) % 10];
                    if(k >= 10000)
                        abyte0[k1++] = bytes[(k / 10000) % 10];
                    if(k >= 1000)
                        abyte0[k1++] = bytes[(k / 1000) % 10];
                    if(k >= 100)
                        abyte0[k1++] = bytes[(k / 100) % 10];
                    if(k % 100 != 0)
                    {
                        abyte0[k1++] = 46;
                        abyte0[k1++] = bytes[(k / 10) % 10];
                        if(k % 10 != 0)
                            abyte0[k1++] = bytes[k % 10];
                    }
                    byteCache[k] = abyte0;
                }
                if(flag)
                    bytebuffer.append((byte)45);
                if(k >= 0xf4240)
                    bytebuffer.append(bytes[k / 0xf4240]);
                if(k >= 0x186a0)
                    bytebuffer.append(bytes[(k / 0x186a0) % 10]);
                if(k >= 10000)
                    bytebuffer.append(bytes[(k / 10000) % 10]);
                if(k >= 1000)
                    bytebuffer.append(bytes[(k / 1000) % 10]);
                if(k >= 100)
                    bytebuffer.append(bytes[(k / 100) % 10]);
                if(k % 100 != 0)
                {
                    bytebuffer.append((byte)46);
                    bytebuffer.append(bytes[(k / 10) % 10]);
                    if(k % 10 != 0)
                        bytebuffer.append(bytes[k % 10]);
                }
                return null;
            }
            StringBuffer stringbuffer1 = new StringBuffer();
            if(flag)
                stringbuffer1.append('-');
            if(k >= 0xf4240)
                stringbuffer1.append(chars[k / 0xf4240]);
            if(k >= 0x186a0)
                stringbuffer1.append(chars[(k / 0x186a0) % 10]);
            if(k >= 10000)
                stringbuffer1.append(chars[(k / 10000) % 10]);
            if(k >= 1000)
                stringbuffer1.append(chars[(k / 1000) % 10]);
            if(k >= 100)
                stringbuffer1.append(chars[(k / 100) % 10]);
            if(k % 100 != 0)
            {
                stringbuffer1.append('.');
                stringbuffer1.append(chars[(k / 10) % 10]);
                if(k % 10 != 0)
                    stringbuffer1.append(chars[k % 10]);
            }
            return stringbuffer1.toString();
        }
        StringBuffer stringbuffer = new StringBuffer();
        if(flag)
            stringbuffer.append('-');
        d += 0.5D;
        long l1 = (long)d;
        return stringbuffer.append(l1).toString();
    }

    public void reset()
    {
        count = 0;
    }

    public byte[] toByteArray()
    {
        byte abyte0[] = new byte[count];
        System.arraycopy(buf, 0, abyte0, 0, count);
        return abyte0;
    }

    public int size()
    {
        return count;
    }

    public void setSize(int i)
    {
        if(i > count || i < 0)
        {
            throw new IndexOutOfBoundsException("The new size must be positive and <= of the current size");
        } else
        {
            count = i;
            return;
        }
    }

    public String toString()
    {
        return new String(buf, 0, count);
    }

    public String toString(String s)
        throws UnsupportedEncodingException
    {
        return new String(buf, 0, count, s);
    }

    public void writeTo(OutputStream outputstream)
        throws IOException
    {
        outputstream.write(buf, 0, count);
    }

    public void write(int i)
        throws IOException
    {
        append((byte)i);
    }

    public void write(byte abyte0[], int i, int j)
    {
        append(abyte0, i, j);
    }

    public byte[] getBuffer()
    {
        return buf;
    }

    protected int count;
    protected byte buf[];
    private static int byteCacheSize;
    private static byte byteCache[][];
    public static final byte ZERO = 48;
    private static final char chars[] = {
        '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'
    };
    private static final byte bytes[] = {
        48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 
        97, 98, 99, 100, 101, 102
    };
    public static boolean HIGH_PRECISION = false;
    private static final DecimalFormatSymbols dfs;

    static 
    {
        byteCacheSize = 0;
        byteCache = new byte[byteCacheSize][];
        dfs = new DecimalFormatSymbols(Locale.US);
    }
}
