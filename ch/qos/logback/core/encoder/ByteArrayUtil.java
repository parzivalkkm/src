// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteArrayUtil.java

package ch.qos.logback.core.encoder;

import java.io.ByteArrayOutputStream;

public class ByteArrayUtil
{

    public ByteArrayUtil()
    {
    }

    static void writeInt(byte byteArray[], int offset, int i)
    {
        for(int j = 0; j < 4; j++)
        {
            int shift = 24 - j * 8;
            byteArray[offset + j] = (byte)(i >>> shift);
        }

    }

    static void writeInt(ByteArrayOutputStream baos, int i)
    {
        for(int j = 0; j < 4; j++)
        {
            int shift = 24 - j * 8;
            baos.write((byte)(i >>> shift));
        }

    }

    static int readInt(byte byteArray[], int offset)
    {
        int i = 0;
        for(int j = 0; j < 4; j++)
        {
            int shift = 24 - j * 8;
            i += (byteArray[offset + j] & 0xff) << shift;
        }

        return i;
    }

    public static String toHexString(byte ba[])
    {
        StringBuilder sbuf = new StringBuilder();
        byte abyte0[] = ba;
        int i = abyte0.length;
        for(int j = 0; j < i; j++)
        {
            byte b = abyte0[j];
            String s = Integer.toHexString(b & 0xff);
            if(s.length() == 1)
                sbuf.append('0');
            sbuf.append(s);
        }

        return sbuf.toString();
    }

    public static byte[] hexStringToByteArray(String s)
    {
        int len = s.length();
        byte ba[] = new byte[len / 2];
        for(int i = 0; i < ba.length; i++)
        {
            int j = i * 2;
            int t = Integer.parseInt(s.substring(j, j + 2), 16);
            byte b = (byte)(t & 0xff);
            ba[i] = b;
        }

        return ba;
    }
}
