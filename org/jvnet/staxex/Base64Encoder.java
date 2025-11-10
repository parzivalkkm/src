// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Base64Encoder.java

package org.jvnet.staxex;


class Base64Encoder
{

    Base64Encoder()
    {
    }

    private static char[] initEncodeMap()
    {
        char map[] = new char[64];
        for(int i = 0; i < 26; i++)
            map[i] = (char)(65 + i);

        for(int i = 26; i < 52; i++)
            map[i] = (char)(97 + (i - 26));

        for(int i = 52; i < 62; i++)
            map[i] = (char)(48 + (i - 52));

        map[62] = '+';
        map[63] = '/';
        return map;
    }

    public static char encode(int i)
    {
        return encodeMap[i & 0x3f];
    }

    public static byte encodeByte(int i)
    {
        return (byte)encodeMap[i & 0x3f];
    }

    public static String print(byte input[], int offset, int len)
    {
        char buf[] = new char[((len + 2) / 3) * 4];
        int ptr = print(input, offset, len, buf, 0);
        if(!$assertionsDisabled && ptr != buf.length)
            throw new AssertionError();
        else
            return new String(buf);
    }

    public static int print(byte input[], int offset, int len, char buf[], int ptr)
    {
        for(int i = offset; i < len; i += 3)
            switch(len - i)
            {
            case 1: // '\001'
                buf[ptr++] = encode(input[i] >> 2);
                buf[ptr++] = encode((input[i] & 3) << 4);
                buf[ptr++] = '=';
                buf[ptr++] = '=';
                break;

            case 2: // '\002'
                buf[ptr++] = encode(input[i] >> 2);
                buf[ptr++] = encode((input[i] & 3) << 4 | input[i + 1] >> 4 & 0xf);
                buf[ptr++] = encode((input[i + 1] & 0xf) << 2);
                buf[ptr++] = '=';
                break;

            default:
                buf[ptr++] = encode(input[i] >> 2);
                buf[ptr++] = encode((input[i] & 3) << 4 | input[i + 1] >> 4 & 0xf);
                buf[ptr++] = encode((input[i + 1] & 0xf) << 2 | input[i + 2] >> 6 & 3);
                buf[ptr++] = encode(input[i + 2] & 0x3f);
                break;
            }

        return ptr;
    }

    private static final char encodeMap[] = initEncodeMap();
    static final boolean $assertionsDisabled = !org/jvnet/staxex/Base64Encoder.desiredAssertionStatus();

}
