// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayBasedUnicodeEscaper.java

package com.google.common.escape;

import com.google.common.base.Preconditions;
import java.util.Map;

// Referenced classes of package com.google.common.escape:
//            UnicodeEscaper, ArrayBasedEscaperMap

public abstract class ArrayBasedUnicodeEscaper extends UnicodeEscaper
{

    protected ArrayBasedUnicodeEscaper(Map replacementMap, int safeMin, int safeMax, String unsafeReplacement)
    {
        this(ArrayBasedEscaperMap.create(replacementMap), safeMin, safeMax, unsafeReplacement);
    }

    protected ArrayBasedUnicodeEscaper(ArrayBasedEscaperMap escaperMap, int safeMin, int safeMax, String unsafeReplacement)
    {
        Preconditions.checkNotNull(escaperMap);
        replacements = escaperMap.getReplacementArray();
        replacementsLength = replacements.length;
        if(safeMax < safeMin)
        {
            safeMax = -1;
            safeMin = 0x7fffffff;
        }
        this.safeMin = safeMin;
        this.safeMax = safeMax;
        if(safeMin >= 55296)
        {
            safeMinChar = '\uFFFF';
            safeMaxChar = '\0';
        } else
        {
            safeMinChar = (char)safeMin;
            safeMaxChar = (char)Math.min(safeMax, 55295);
        }
    }

    public final String escape(String s)
    {
        Preconditions.checkNotNull(s);
        for(int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
            if(c < replacementsLength && replacements[c] != null || c > safeMaxChar || c < safeMinChar)
                return escapeSlow(s, i);
        }

        return s;
    }

    protected final char[] escape(int cp)
    {
        if(cp < replacementsLength)
        {
            char chars[] = replacements[cp];
            if(chars != null)
                return chars;
        }
        if(cp >= safeMin && cp <= safeMax)
            return null;
        else
            return escapeUnsafe(cp);
    }

    protected final int nextEscapeIndex(CharSequence csq, int index, int end)
    {
        do
        {
            if(index >= end)
                break;
            char c = csq.charAt(index);
            if(c < replacementsLength && replacements[c] != null || c > safeMaxChar || c < safeMinChar)
                break;
            index++;
        } while(true);
        return index;
    }

    protected abstract char[] escapeUnsafe(int i);

    private final char replacements[][];
    private final int replacementsLength;
    private final int safeMin;
    private final int safeMax;
    private final char safeMinChar;
    private final char safeMaxChar;
}
