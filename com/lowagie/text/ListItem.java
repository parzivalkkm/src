// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;


// Referenced classes of package com.lowagie.text:
//            Paragraph, Chunk, Font, Phrase

public class ListItem extends Paragraph
{

    public ListItem()
    {
    }

    public ListItem(float f)
    {
        super(f);
    }

    public ListItem(Chunk chunk)
    {
        super(chunk);
    }

    public ListItem(String s)
    {
        super(s);
    }

    public ListItem(String s, Font font)
    {
        super(s, font);
    }

    public ListItem(float f, Chunk chunk)
    {
        super(f, chunk);
    }

    public ListItem(float f, String s)
    {
        super(f, s);
    }

    public ListItem(float f, String s, Font font)
    {
        super(f, s, font);
    }

    public ListItem(Phrase phrase)
    {
        super(phrase);
    }

    public int type()
    {
        return 15;
    }

    public void setListSymbol(Chunk chunk)
    {
        if(symbol == null)
        {
            symbol = chunk;
            if(symbol.getFont().isStandardFont())
                symbol.setFont(font);
        }
    }

    public void setIndentationLeft(float f, boolean flag)
    {
        if(flag)
            setIndentationLeft(getListSymbol().getWidthPoint());
        else
            setIndentationLeft(f);
    }

    public Chunk getListSymbol()
    {
        return symbol;
    }

    private static final long serialVersionUID = 0x1b593aa3ce779f6eL;
    private Chunk symbol;
}
