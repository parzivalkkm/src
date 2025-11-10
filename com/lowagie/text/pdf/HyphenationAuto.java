// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.pdf.hyphenation.Hyphenation;
import com.lowagie.text.pdf.hyphenation.Hyphenator;

// Referenced classes of package com.lowagie.text.pdf:
//            HyphenationEvent, BaseFont

public class HyphenationAuto
    implements HyphenationEvent
{

    public HyphenationAuto(String s, String s1, int i, int j)
    {
        hyphenator = new Hyphenator(s, s1, i, j);
    }

    public String getHyphenSymbol()
    {
        return "-";
    }

    public String getHyphenatedWordPre(String s, BaseFont basefont, float f, float f1)
    {
        post = s;
        String s1 = getHyphenSymbol();
        float f2 = basefont.getWidthPoint(s1, f);
        if(f2 > f1)
            return "";
        Hyphenation hyphenation = hyphenator.hyphenate(s);
        if(hyphenation == null)
            return "";
        int i = hyphenation.length();
        int j;
        for(j = 0; j < i && basefont.getWidthPoint(hyphenation.getPreHyphenText(j), f) + f2 <= f1; j++);
        if(--j < 0)
        {
            return "";
        } else
        {
            post = hyphenation.getPostHyphenText(j);
            return hyphenation.getPreHyphenText(j) + s1;
        }
    }

    public String getHyphenatedWordPost()
    {
        return post;
    }

    protected Hyphenator hyphenator;
    protected String post;
}
