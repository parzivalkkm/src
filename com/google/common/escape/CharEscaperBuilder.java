// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharEscaperBuilder.java

package com.google.common.escape;

import com.google.common.base.Preconditions;
import java.util.*;

// Referenced classes of package com.google.common.escape:
//            Escaper, CharEscaper

public final class CharEscaperBuilder
{
    private static class CharArrayDecorator extends CharEscaper
    {

        public String escape(String s)
        {
            int slen = s.length();
            for(int index = 0; index < slen; index++)
            {
                char c = s.charAt(index);
                if(c < replacements.length && replacements[c] != null)
                    return escapeSlow(s, index);
            }

            return s;
        }

        protected char[] escape(char c)
        {
            return c >= replaceLength ? null : replacements[c];
        }

        private final char replacements[][];
        private final int replaceLength;

        CharArrayDecorator(char replacements[][])
        {
            this.replacements = replacements;
            replaceLength = replacements.length;
        }
    }


    public CharEscaperBuilder()
    {
        max = -1;
    }

    public CharEscaperBuilder addEscape(char c, String r)
    {
        map.put(Character.valueOf(c), Preconditions.checkNotNull(r));
        if(c > max)
            max = c;
        return this;
    }

    public CharEscaperBuilder addEscapes(char cs[], String r)
    {
        Preconditions.checkNotNull(r);
        char ac[] = cs;
        int i = ac.length;
        for(int j = 0; j < i; j++)
        {
            char c = ac[j];
            addEscape(c, r);
        }

        return this;
    }

    public char[][] toArray()
    {
        char result[][] = new char[max + 1][];
        for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            result[((Character)entry.getKey()).charValue()] = ((String)entry.getValue()).toCharArray();
        }

        return result;
    }

    public Escaper toEscaper()
    {
        return new CharArrayDecorator(toArray());
    }

    private final Map map = new HashMap();
    private int max;
}
