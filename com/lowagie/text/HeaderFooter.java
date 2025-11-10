// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;


// Referenced classes of package com.lowagie.text:
//            Rectangle, Paragraph, Chunk, Phrase

public class HeaderFooter extends Rectangle
{

    public HeaderFooter(Phrase phrase, Phrase phrase1)
    {
        super(0.0F, 0.0F, 0.0F, 0.0F);
        before = null;
        after = null;
        setBorder(3);
        setBorderWidth(1.0F);
        numbered = true;
        before = phrase;
        after = phrase1;
    }

    public HeaderFooter(Phrase phrase, boolean flag)
    {
        super(0.0F, 0.0F, 0.0F, 0.0F);
        before = null;
        after = null;
        setBorder(3);
        setBorderWidth(1.0F);
        numbered = flag;
        before = phrase;
    }

    public boolean isNumbered()
    {
        return numbered;
    }

    public Phrase getBefore()
    {
        return before;
    }

    public Phrase getAfter()
    {
        return after;
    }

    public void setPageNumber(int i)
    {
        pageN = i;
    }

    public void setAlignment(int i)
    {
        alignment = i;
    }

    public Paragraph paragraph()
    {
        Paragraph paragraph1 = new Paragraph(before.getLeading());
        paragraph1.add(before);
        if(numbered)
            paragraph1.addSpecial(new Chunk(String.valueOf(pageN), before.getFont()));
        if(after != null)
            paragraph1.addSpecial(after);
        paragraph1.setAlignment(alignment);
        return paragraph1;
    }

    public int alignment()
    {
        return alignment;
    }

    private boolean numbered;
    private Phrase before;
    private int pageN;
    private Phrase after;
    private int alignment;
}
