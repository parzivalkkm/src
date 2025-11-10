// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PercentEscaper.java

package org.yaml.snakeyaml.external.com.google.gdata.util.common.base;


// Referenced classes of package org.yaml.snakeyaml.external.com.google.gdata.util.common.base:
//            UnicodeEscaper

public class PercentEscaper extends UnicodeEscaper
{

    public PercentEscaper(String safeChars, boolean plusForSpace)
    {
        if(safeChars.matches(".*[0-9A-Za-z].*"))
            throw new IllegalArgumentException("Alphanumeric characters are always 'safe' and should not be explicitly specified");
        if(plusForSpace && safeChars.contains(" "))
            throw new IllegalArgumentException("plusForSpace cannot be specified when space is a 'safe' character");
        if(safeChars.contains("%"))
        {
            throw new IllegalArgumentException("The '%' character cannot be specified as 'safe'");
        } else
        {
            this.plusForSpace = plusForSpace;
            safeOctets = createSafeOctets(safeChars);
            return;
        }
    }

    private static boolean[] createSafeOctets(String safeChars)
    {
        int maxChar = 122;
        char safeCharArray[] = safeChars.toCharArray();
        boolean octets[] = safeCharArray;
        int i = octets.length;
        for(int j = 0; j < i; j++)
        {
            char c = octets[j];
            maxChar = Math.max(c, maxChar);
        }

        octets = new boolean[maxChar + 1];
        for(int c = 48; c <= 57; c++)
            octets[c] = true;

        for(int c = 65; c <= 90; c++)
            octets[c] = true;

        for(int c = 97; c <= 122; c++)
            octets[c] = true;

        char ac[] = safeCharArray;
        int k = ac.length;
        for(int l = 0; l < k; l++)
        {
            char c = ac[l];
            octets[c] = true;
        }

        return octets;
    }

    protected int nextEscapeIndex(CharSequence csq, int index, int end)
    {
        do
        {
            if(index >= end)
                break;
            char c = csq.charAt(index);
            if(c >= safeOctets.length || !safeOctets[c])
                break;
            index++;
        } while(true);
        return index;
    }

    public String escape(String s)
    {
        int slen = s.length();
        for(int index = 0; index < slen; index++)
        {
            char c = s.charAt(index);
            if(c >= safeOctets.length || !safeOctets[c])
                return escapeSlow(s, index);
        }

        return s;
    }

    protected char[] escape(int cp)
    {
        if(cp < safeOctets.length && safeOctets[cp])
            return null;
        if(cp == 32 && plusForSpace)
            return URI_ESCAPED_SPACE;
        if(cp <= 127)
        {
            char dest[] = new char[3];
            dest[0] = '%';
            dest[2] = UPPER_HEX_DIGITS[cp & 0xf];
            dest[1] = UPPER_HEX_DIGITS[cp >>> 4];
            return dest;
        }
        if(cp <= 2047)
        {
            char dest[] = new char[6];
            dest[0] = '%';
            dest[3] = '%';
            dest[5] = UPPER_HEX_DIGITS[cp & 0xf];
            cp >>>= 4;
            dest[4] = UPPER_HEX_DIGITS[8 | cp & 3];
            cp >>>= 2;
            dest[2] = UPPER_HEX_DIGITS[cp & 0xf];
            cp >>>= 4;
            dest[1] = UPPER_HEX_DIGITS[0xc | cp];
            return dest;
        }
        if(cp <= 65535)
        {
            char dest[] = new char[9];
            dest[0] = '%';
            dest[1] = 'E';
            dest[3] = '%';
            dest[6] = '%';
            dest[8] = UPPER_HEX_DIGITS[cp & 0xf];
            cp >>>= 4;
            dest[7] = UPPER_HEX_DIGITS[8 | cp & 3];
            cp >>>= 2;
            dest[5] = UPPER_HEX_DIGITS[cp & 0xf];
            cp >>>= 4;
            dest[4] = UPPER_HEX_DIGITS[8 | cp & 3];
            cp >>>= 2;
            dest[2] = UPPER_HEX_DIGITS[cp];
            return dest;
        }
        if(cp <= 0x10ffff)
        {
            char dest[] = new char[12];
            dest[0] = '%';
            dest[1] = 'F';
            dest[3] = '%';
            dest[6] = '%';
            dest[9] = '%';
            dest[11] = UPPER_HEX_DIGITS[cp & 0xf];
            cp >>>= 4;
            dest[10] = UPPER_HEX_DIGITS[8 | cp & 3];
            cp >>>= 2;
            dest[8] = UPPER_HEX_DIGITS[cp & 0xf];
            cp >>>= 4;
            dest[7] = UPPER_HEX_DIGITS[8 | cp & 3];
            cp >>>= 2;
            dest[5] = UPPER_HEX_DIGITS[cp & 0xf];
            cp >>>= 4;
            dest[4] = UPPER_HEX_DIGITS[8 | cp & 3];
            cp >>>= 2;
            dest[2] = UPPER_HEX_DIGITS[cp & 7];
            return dest;
        } else
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid unicode character value ").append(cp).toString());
        }
    }

    public static final String SAFECHARS_URLENCODER = "-_.*";
    public static final String SAFEPATHCHARS_URLENCODER = "-_.!~*'()@:$&,;=";
    public static final String SAFEQUERYSTRINGCHARS_URLENCODER = "-_.!~*'()@:$,;/?:";
    private static final char URI_ESCAPED_SPACE[] = {
        '+'
    };
    private static final char UPPER_HEX_DIGITS[] = "0123456789ABCDEF".toCharArray();
    private final boolean plusForSpace;
    private final boolean safeOctets[];

}
