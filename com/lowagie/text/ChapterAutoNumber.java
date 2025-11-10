// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;


// Referenced classes of package com.lowagie.text:
//            Chapter, Paragraph, Section

public class ChapterAutoNumber extends Chapter
{

    public ChapterAutoNumber(Paragraph paragraph)
    {
        super(paragraph, 0);
        numberSet = false;
    }

    public ChapterAutoNumber(String s)
    {
        super(s, 0);
        numberSet = false;
    }

    public Section addSection(String s)
    {
        if(isAddedCompletely())
            throw new IllegalStateException("This LargeElement has already been added to the Document.");
        else
            return addSection(s, 2);
    }

    public Section addSection(Paragraph paragraph)
    {
        if(isAddedCompletely())
            throw new IllegalStateException("This LargeElement has already been added to the Document.");
        else
            return addSection(paragraph, 2);
    }

    public int setAutomaticNumber(int i)
    {
        if(!numberSet)
        {
            i++;
            super.setChapterNumber(i);
            numberSet = true;
        }
        return i;
    }

    private static final long serialVersionUID = 0x8015031d4b85d8a9L;
    protected boolean numberSet;
}
