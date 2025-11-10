// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.SplitCharacter;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfChunk

public class DefaultSplitCharacter
    implements SplitCharacter
{

    public DefaultSplitCharacter()
    {
    }

    public boolean isSplitCharacter(int i, int j, int k, char ac[], PdfChunk apdfchunk[])
    {
        char c = getCurrentCharacter(j, ac, apdfchunk);
        if(c <= ' ' || c == '-' || c == '\u2010')
            return true;
        if(c < '\u2002')
            return false;
        else
            return c >= '\u2002' && c <= '\u200B' || c >= '\u2E80' && c < '\uD7A0' || c >= '\uF900' && c < '\uFB00' || c >= '\uFE30' && c < '\uFE50' || c >= '\uFF61' && c < '\uFFA0';
    }

    protected char getCurrentCharacter(int i, char ac[], PdfChunk apdfchunk[])
    {
        if(apdfchunk == null)
            return ac[i];
        else
            return (char)apdfchunk[Math.min(i, apdfchunk.length - 1)].getUnicodeEquivalent(ac[i]);
    }

    public static final SplitCharacter DEFAULT = new DefaultSplitCharacter();

}
