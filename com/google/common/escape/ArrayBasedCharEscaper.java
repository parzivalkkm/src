// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayBasedCharEscaper.java

package com.google.common.escape;

import com.google.common.base.Preconditions;
import java.util.Map;

// Referenced classes of package com.google.common.escape:
//            CharEscaper, ArrayBasedEscaperMap

public abstract class ArrayBasedCharEscaper extends CharEscaper
{

    protected ArrayBasedCharEscaper(Map replacementMap, char safeMin, char safeMax)
    {
        this(ArrayBasedEscaperMap.create(replacementMap), safeMin, safeMax);
    }

    protected ArrayBasedCharEscaper(ArrayBasedEscaperMap escaperMap, char safeMin, char safeMax)
    {
        Preconditions.checkNotNull(escaperMap);
        replacements = escaperMap.getReplacementArray();
        replacementsLength = replacements.length;
        if(safeMax < safeMin)
        {
            safeMax = '\0';
            safeMin = '\uFFFF';
        }
        this.safeMin = safeMin;
        this.safeMax = safeMax;
    }

    public final String escape(String s)
    {
        Preconditions.checkNotNull(s);
        for(int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
            if(c < replacementsLength && replacements[c] != null || c > safeMax || c < safeMin)
                return escapeSlow(s, i);
        }

        return s;
    }

    protected final char[] escape(char c)
    {
        if(c < replacementsLength)
        {
            char chars[] = replacements[c];
            if(chars != null)
                return chars;
        }
        if(c >= safeMin && c <= safeMax)
            return null;
        else
            return escapeUnsafe(c);
    }

    protected abstract char[] escapeUnsafe(char c);

    private final char replacements[][];
    private final int replacementsLength;
    private final char safeMin;
    private final char safeMax;
}
