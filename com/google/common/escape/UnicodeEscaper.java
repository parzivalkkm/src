// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnicodeEscaper.java

package com.google.common.escape;

import com.google.common.base.Preconditions;

// Referenced classes of package com.google.common.escape:
//            Escaper, Platform

public abstract class UnicodeEscaper extends Escaper
{

    protected UnicodeEscaper()
    {
    }

    protected abstract char[] escape(int i);

    public String escape(String string)
    {
        Preconditions.checkNotNull(string);
        int end = string.length();
        int index = nextEscapeIndex(string, 0, end);
        return index != end ? escapeSlow(string, index) : string;
    }

    protected int nextEscapeIndex(CharSequence csq, int start, int end)
    {
        int index = start;
        do
        {
            if(index >= end)
                break;
            int cp = codePointAt(csq, index, end);
            if(cp < 0 || escape(cp) != null)
                break;
            index += Character.isSupplementaryCodePoint(cp) ? 2 : 1;
        } while(true);
        return index;
    }

    protected final String escapeSlow(String s, int index)
    {
        int end = s.length();
        char dest[] = Platform.charBufferFromThreadLocal();
        int destIndex = 0;
        int unescapedChunkStart = 0;
        int nextIndex;
        for(; index < end; index = nextEscapeIndex(s, nextIndex, end))
        {
            int cp = codePointAt(s, index, end);
            if(cp < 0)
                throw new IllegalArgumentException("Trailing high surrogate at end of input");
            char escaped[] = escape(cp);
            nextIndex = index + (Character.isSupplementaryCodePoint(cp) ? 2 : 1);
            if(escaped == null)
                continue;
            int charsSkipped = index - unescapedChunkStart;
            int sizeNeeded = destIndex + charsSkipped + escaped.length;
            if(dest.length < sizeNeeded)
            {
                int destLength = sizeNeeded + (end - index) + 32;
                dest = growBuffer(dest, destIndex, destLength);
            }
            if(charsSkipped > 0)
            {
                s.getChars(unescapedChunkStart, index, dest, destIndex);
                destIndex += charsSkipped;
            }
            if(escaped.length > 0)
            {
                System.arraycopy(escaped, 0, dest, destIndex, escaped.length);
                destIndex += escaped.length;
            }
            unescapedChunkStart = nextIndex;
        }

        int charsSkipped = end - unescapedChunkStart;
        if(charsSkipped > 0)
        {
            int endIndex = destIndex + charsSkipped;
            if(dest.length < endIndex)
                dest = growBuffer(dest, destIndex, endIndex);
            s.getChars(unescapedChunkStart, end, dest, destIndex);
            destIndex = endIndex;
        }
        return new String(dest, 0, destIndex);
    }

    protected static int codePointAt(CharSequence seq, int index, int end)
    {
        Preconditions.checkNotNull(seq);
        if(index < end)
        {
            char c1 = seq.charAt(index++);
            if(c1 < '\uD800' || c1 > '\uDFFF')
                return c1;
            if(c1 <= '\uDBFF')
            {
                if(index == end)
                    return -c1;
                char c2 = seq.charAt(index);
                if(Character.isLowSurrogate(c2))
                    return Character.toCodePoint(c1, c2);
                else
                    throw new IllegalArgumentException((new StringBuilder()).append("Expected low surrogate but got char '").append(c2).append("' with value ").append(c2).append(" at index ").append(index).append(" in '").append(seq).append("'").toString());
            } else
            {
                throw new IllegalArgumentException((new StringBuilder()).append("Unexpected low surrogate character '").append(c1).append("' with value ").append(c1).append(" at index ").append(index - 1).append(" in '").append(seq).append("'").toString());
            }
        } else
        {
            throw new IndexOutOfBoundsException("Index exceeds specified range");
        }
    }

    private static char[] growBuffer(char dest[], int index, int size)
    {
        if(size < 0)
            throw new AssertionError("Cannot increase internal buffer any further");
        char copy[] = new char[size];
        if(index > 0)
            System.arraycopy(dest, 0, copy, 0, index);
        return copy;
    }

    private static final int DEST_PAD = 32;
}
