// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Utf8.java

package com.google.common.base;


// Referenced classes of package com.google.common.base:
//            Preconditions

public final class Utf8
{

    public static int encodedLength(CharSequence sequence)
    {
        int utf16Length = sequence.length();
        int utf8Length = utf16Length;
        int i;
        for(i = 0; i < utf16Length && sequence.charAt(i) < '\200'; i++);
        do
        {
            if(i >= utf16Length)
                break;
            char c = sequence.charAt(i);
            if(c < '\u0800')
            {
                utf8Length += 127 - c >>> 31;
            } else
            {
                utf8Length += encodedLengthGeneral(sequence, i);
                break;
            }
            i++;
        } while(true);
        if(utf8Length < utf16Length)
            throw new IllegalArgumentException((new StringBuilder()).append("UTF-8 length does not fit in int: ").append((long)utf8Length + 0x100000000L).toString());
        else
            return utf8Length;
    }

    private static int encodedLengthGeneral(CharSequence sequence, int start)
    {
        int utf16Length = sequence.length();
        int utf8Length = 0;
        for(int i = start; i < utf16Length; i++)
        {
            char c = sequence.charAt(i);
            if(c < '\u0800')
            {
                utf8Length += 127 - c >>> 31;
                continue;
            }
            utf8Length += 2;
            if('\uD800' > c || c > '\uDFFF')
                continue;
            if(Character.codePointAt(sequence, i) == c)
                throw new IllegalArgumentException(unpairedSurrogateMsg(i));
            i++;
        }

        return utf8Length;
    }

    public static boolean isWellFormed(byte bytes[])
    {
        return isWellFormed(bytes, 0, bytes.length);
    }

    public static boolean isWellFormed(byte bytes[], int off, int len)
    {
        int end = off + len;
        Preconditions.checkPositionIndexes(off, end, bytes.length);
        for(int i = off; i < end; i++)
            if(bytes[i] < 0)
                return isWellFormedSlowPath(bytes, i, end);

        return true;
    }

    private static boolean isWellFormedSlowPath(byte bytes[], int off, int end)
    {
        int index = off;
        int byte1;
        int byte2;
        do
        {
            do
            {
                do
                {
                    do
                        if(index >= end)
                            return true;
                    while((byte1 = bytes[index++]) >= 0);
                    if(byte1 >= -32)
                        break;
                    if(index == end)
                        return false;
                    if(byte1 < -62 || bytes[index++] > -65)
                        return false;
                } while(true);
                if(byte1 >= -16)
                    break;
                if(index + 1 >= end)
                    return false;
                byte2 = bytes[index++];
                if(byte2 > -65 || byte1 == -32 && byte2 < -96 || byte1 == -19 && -96 <= byte2 || bytes[index++] > -65)
                    return false;
            } while(true);
            if(index + 2 >= end)
                return false;
            byte2 = bytes[index++];
        } while(byte2 <= -65 && (byte1 << 28) + (byte2 - -112) >> 30 == 0 && bytes[index++] <= -65 && bytes[index++] <= -65);
        return false;
    }

    private static String unpairedSurrogateMsg(int i)
    {
        return (new StringBuilder()).append("Unpaired surrogate at index ").append(i).toString();
    }

    private Utf8()
    {
    }
}
