// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util;

import java.io.ByteArrayOutputStream;
import java.util.Vector;

public final class Strings
{

    public Strings()
    {
    }

    public static String fromUTF8ByteArray(byte abyte0[])
    {
        int i = 0;
        int j = 0;
        while(i < abyte0.length) 
        {
            j++;
            if((abyte0[i] & 0xf0) == 240)
            {
                j++;
                i += 4;
            } else
            if((abyte0[i] & 0xe0) == 224)
                i += 3;
            else
            if((abyte0[i] & 0xc0) == 192)
                i += 2;
            else
                i++;
        }
        char ac[] = new char[j];
        i = 0;
        j = 0;
        char c;
        for(; i < abyte0.length; ac[j++] = c)
        {
            if((abyte0[i] & 0xf0) == 240)
            {
                int k = (abyte0[i] & 3) << 18 | (abyte0[i + 1] & 0x3f) << 12 | (abyte0[i + 2] & 0x3f) << 6 | abyte0[i + 3] & 0x3f;
                int l = k - 0x10000;
                char c1 = (char)(0xd800 | l >> 10);
                char c2 = (char)(0xdc00 | l & 0x3ff);
                ac[j++] = c1;
                c = c2;
                i += 4;
                continue;
            }
            if((abyte0[i] & 0xe0) == 224)
            {
                c = (char)((abyte0[i] & 0xf) << 12 | (abyte0[i + 1] & 0x3f) << 6 | abyte0[i + 2] & 0x3f);
                i += 3;
                continue;
            }
            if((abyte0[i] & 0xd0) == 208)
            {
                c = (char)((abyte0[i] & 0x1f) << 6 | abyte0[i + 1] & 0x3f);
                i += 2;
                continue;
            }
            if((abyte0[i] & 0xc0) == 192)
            {
                c = (char)((abyte0[i] & 0x1f) << 6 | abyte0[i + 1] & 0x3f);
                i += 2;
            } else
            {
                c = (char)(abyte0[i] & 0xff);
                i++;
            }
        }

        return new String(ac);
    }

    public static byte[] toUTF8ByteArray(String s)
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        char ac[] = s.toCharArray();
        for(int i = 0; i < ac.length; i++)
        {
            char c = ac[i];
            if(c < '\200')
            {
                bytearrayoutputstream.write(c);
                continue;
            }
            if(c < '\u0800')
            {
                bytearrayoutputstream.write(0xc0 | c >> 6);
                bytearrayoutputstream.write(0x80 | c & 0x3f);
                continue;
            }
            if(c >= '\uD800' && c <= '\uDFFF')
            {
                if(i + 1 >= ac.length)
                    throw new IllegalStateException("invalid UTF-16 codepoint");
                char c1 = c;
                c = ac[++i];
                char c2 = c;
                if(c1 > '\uDBFF')
                    throw new IllegalStateException("invalid UTF-16 codepoint");
                int j = ((c1 & 0x3ff) << 10 | c2 & 0x3ff) + 0x10000;
                bytearrayoutputstream.write(0xf0 | j >> 18);
                bytearrayoutputstream.write(0x80 | j >> 12 & 0x3f);
                bytearrayoutputstream.write(0x80 | j >> 6 & 0x3f);
                bytearrayoutputstream.write(0x80 | j & 0x3f);
            } else
            {
                bytearrayoutputstream.write(0xe0 | c >> 12);
                bytearrayoutputstream.write(0x80 | c >> 6 & 0x3f);
                bytearrayoutputstream.write(0x80 | c & 0x3f);
            }
        }

        return bytearrayoutputstream.toByteArray();
    }

    public static String toUpperCase(String s)
    {
        boolean flag = false;
        char ac[] = s.toCharArray();
        for(int i = 0; i != ac.length; i++)
        {
            char c = ac[i];
            if('a' <= c && 'z' >= c)
            {
                flag = true;
                ac[i] = (char)((c - 97) + 65);
            }
        }

        if(flag)
            return new String(ac);
        else
            return s;
    }

    public static String toLowerCase(String s)
    {
        boolean flag = false;
        char ac[] = s.toCharArray();
        for(int i = 0; i != ac.length; i++)
        {
            char c = ac[i];
            if('A' <= c && 'Z' >= c)
            {
                flag = true;
                ac[i] = (char)((c - 65) + 97);
            }
        }

        if(flag)
            return new String(ac);
        else
            return s;
    }

    public static byte[] toByteArray(String s)
    {
        byte abyte0[] = new byte[s.length()];
        for(int i = 0; i != abyte0.length; i++)
        {
            char c = s.charAt(i);
            abyte0[i] = (byte)c;
        }

        return abyte0;
    }

    public static String[] split(String s, char c)
    {
        Vector vector = new Vector();
        for(boolean flag = true; flag;)
        {
            int i = s.indexOf(c);
            if(i > 0)
            {
                String s1 = s.substring(0, i);
                vector.addElement(s1);
                s = s.substring(i + 1);
            } else
            {
                flag = false;
                vector.addElement(s);
            }
        }

        String as[] = new String[vector.size()];
        for(int j = 0; j != as.length; j++)
            as[j] = (String)vector.elementAt(j);

        return as;
    }
}
