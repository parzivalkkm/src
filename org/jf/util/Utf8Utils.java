// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Utf8Utils.java

package org.jf.util;


// Referenced classes of package org.jf.util:
//            Hex

public final class Utf8Utils
{

    public Utf8Utils()
    {
    }

    public static byte[] stringToUtf8Bytes(String string)
    {
        int len = string.length();
        byte bytes[] = new byte[len * 3];
        int outAt = 0;
        for(int i = 0; i < len; i++)
        {
            char c = string.charAt(i);
            if(c != 0 && c < '\200')
            {
                bytes[outAt] = (byte)c;
                outAt++;
                continue;
            }
            if(c < '\u0800')
            {
                bytes[outAt] = (byte)(c >> 6 & 0x1f | 0xc0);
                bytes[outAt + 1] = (byte)(c & 0x3f | 0x80);
                outAt += 2;
            } else
            {
                bytes[outAt] = (byte)(c >> 12 & 0xf | 0xe0);
                bytes[outAt + 1] = (byte)(c >> 6 & 0x3f | 0x80);
                bytes[outAt + 2] = (byte)(c & 0x3f | 0x80);
                outAt += 3;
            }
        }

        byte result[] = new byte[outAt];
        System.arraycopy(bytes, 0, result, 0, outAt);
        return result;
    }

    public static String utf8BytesToString(byte bytes[], int start, int length)
    {
        char chars[] = (char[])localBuffer.get();
        if(chars == null || chars.length < length)
        {
            chars = new char[length];
            localBuffer.set(chars);
        }
        int outAt = 0;
        int at = start;
        while(length > 0) 
        {
            int v0 = bytes[at] & 0xff;
            char out;
            switch(v0 >> 4)
            {
            case 0: // '\0'
            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
            case 5: // '\005'
            case 6: // '\006'
            case 7: // '\007'
            {
                length--;
                if(v0 == 0)
                    return throwBadUtf8(v0, at);
                out = (char)v0;
                at++;
                break;
            }

            case 12: // '\f'
            case 13: // '\r'
            {
                if((length -= 2) < 0)
                    return throwBadUtf8(v0, at);
                int v1 = bytes[at + 1] & 0xff;
                if((v1 & 0xc0) != 128)
                    return throwBadUtf8(v1, at + 1);
                int value = (v0 & 0x1f) << 6 | v1 & 0x3f;
                if(value != 0 && value < 128)
                    return throwBadUtf8(v1, at + 1);
                out = (char)value;
                at += 2;
                break;
            }

            case 14: // '\016'
            {
                if((length -= 3) < 0)
                    return throwBadUtf8(v0, at);
                int v1 = bytes[at + 1] & 0xff;
                if((v1 & 0xc0) != 128)
                    return throwBadUtf8(v1, at + 1);
                int v2 = bytes[at + 2] & 0xff;
                if((v2 & 0xc0) != 128)
                    return throwBadUtf8(v2, at + 2);
                int value = (v0 & 0xf) << 12 | (v1 & 0x3f) << 6 | v2 & 0x3f;
                if(value < 2048)
                    return throwBadUtf8(v2, at + 2);
                out = (char)value;
                at += 3;
                break;
            }

            case 8: // '\b'
            case 9: // '\t'
            case 10: // '\n'
            case 11: // '\013'
            default:
            {
                return throwBadUtf8(v0, at);
            }
            }
            chars[outAt] = out;
            outAt++;
        }
        return new String(chars, 0, outAt);
    }

    public static String utf8BytesWithUtf16LengthToString(byte bytes[], int start, int utf16Length)
    {
        return utf8BytesWithUtf16LengthToString(bytes, start, utf16Length, null);
    }

    public static String utf8BytesWithUtf16LengthToString(byte bytes[], int start, int utf16Length, int readLength[])
    {
        char chars[] = (char[])localBuffer.get();
        if(chars == null || chars.length < utf16Length)
        {
            chars = new char[utf16Length];
            localBuffer.set(chars);
        }
        int outAt = 0;
        int at = 0;
        at = start;
        for(; utf16Length > 0; utf16Length--)
        {
            int v0 = bytes[at] & 0xff;
            char out;
            switch(v0 >> 4)
            {
            case 0: // '\0'
            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
            case 5: // '\005'
            case 6: // '\006'
            case 7: // '\007'
            {
                if(v0 == 0)
                    return throwBadUtf8(v0, at);
                out = (char)v0;
                at++;
                break;
            }

            case 12: // '\f'
            case 13: // '\r'
            {
                int v1 = bytes[at + 1] & 0xff;
                if((v1 & 0xc0) != 128)
                    return throwBadUtf8(v1, at + 1);
                int value = (v0 & 0x1f) << 6 | v1 & 0x3f;
                if(value != 0 && value < 128)
                    return throwBadUtf8(v1, at + 1);
                out = (char)value;
                at += 2;
                break;
            }

            case 14: // '\016'
            {
                int v1 = bytes[at + 1] & 0xff;
                if((v1 & 0xc0) != 128)
                    return throwBadUtf8(v1, at + 1);
                int v2 = bytes[at + 2] & 0xff;
                if((v2 & 0xc0) != 128)
                    return throwBadUtf8(v2, at + 2);
                int value = (v0 & 0xf) << 12 | (v1 & 0x3f) << 6 | v2 & 0x3f;
                if(value < 2048)
                    return throwBadUtf8(v2, at + 2);
                out = (char)value;
                at += 3;
                break;
            }

            case 8: // '\b'
            case 9: // '\t'
            case 10: // '\n'
            case 11: // '\013'
            default:
            {
                return throwBadUtf8(v0, at);
            }
            }
            chars[outAt] = out;
            outAt++;
        }

        if(readLength != null && readLength.length > 0)
        {
            readLength[0] = at - start;
            readLength[0] = at - start;
        }
        return new String(chars, 0, outAt);
    }

    private static String throwBadUtf8(int value, int offset)
    {
        throw new IllegalArgumentException((new StringBuilder()).append("bad utf-8 byte ").append(Hex.u1(value)).append(" at offset ").append(Hex.u4(offset)).toString());
    }

    private static final ThreadLocal localBuffer = new ThreadLocal() {

        protected char[] initialValue()
        {
            return new char[256];
        }

        protected volatile Object initialValue()
        {
            return initialValue();
        }

    }
;

}
