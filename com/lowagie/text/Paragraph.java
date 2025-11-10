// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.util.List;

// Referenced classes of package com.lowagie.text:
//            Phrase, List, Image, Chunk, 
//            Font

public class Paragraph extends Phrase
{

    public Paragraph()
    {
        alignment = -1;
        multipliedLeading = 0.0F;
        firstLineIndent = 0.0F;
        extraParagraphSpace = 0.0F;
        keeptogether = false;
    }

    public Paragraph(float f)
    {
        super(f);
        alignment = -1;
        multipliedLeading = 0.0F;
        firstLineIndent = 0.0F;
        extraParagraphSpace = 0.0F;
        keeptogether = false;
    }

    public Paragraph(Chunk chunk)
    {
        super(chunk);
        alignment = -1;
        multipliedLeading = 0.0F;
        firstLineIndent = 0.0F;
        extraParagraphSpace = 0.0F;
        keeptogether = false;
    }

    public Paragraph(float f, Chunk chunk)
    {
        super(f, chunk);
        alignment = -1;
        multipliedLeading = 0.0F;
        firstLineIndent = 0.0F;
        extraParagraphSpace = 0.0F;
        keeptogether = false;
    }

    public Paragraph(String s)
    {
        super(s);
        alignment = -1;
        multipliedLeading = 0.0F;
        firstLineIndent = 0.0F;
        extraParagraphSpace = 0.0F;
        keeptogether = false;
    }

    public Paragraph(String s, Font font)
    {
        super(s, font);
        alignment = -1;
        multipliedLeading = 0.0F;
        firstLineIndent = 0.0F;
        extraParagraphSpace = 0.0F;
        keeptogether = false;
    }

    public Paragraph(float f, String s)
    {
        super(f, s);
        alignment = -1;
        multipliedLeading = 0.0F;
        firstLineIndent = 0.0F;
        extraParagraphSpace = 0.0F;
        keeptogether = false;
    }

    public Paragraph(float f, String s, Font font)
    {
        super(f, s, font);
        alignment = -1;
        multipliedLeading = 0.0F;
        firstLineIndent = 0.0F;
        extraParagraphSpace = 0.0F;
        keeptogether = false;
    }

    public Paragraph(Phrase phrase)
    {
        super(phrase);
        alignment = -1;
        multipliedLeading = 0.0F;
        firstLineIndent = 0.0F;
        extraParagraphSpace = 0.0F;
        keeptogether = false;
        if(phrase instanceof Paragraph)
        {
            Paragraph paragraph = (Paragraph)phrase;
            setAlignment(paragraph.alignment);
            setLeading(phrase.getLeading(), paragraph.multipliedLeading);
            setIndentationLeft(paragraph.getIndentationLeft());
            setIndentationRight(paragraph.getIndentationRight());
            setFirstLineIndent(paragraph.getFirstLineIndent());
            setSpacingAfter(paragraph.spacingAfter());
            setSpacingBefore(paragraph.spacingBefore());
            setExtraParagraphSpace(paragraph.getExtraParagraphSpace());
        }
    }

    public int type()
    {
        return 12;
    }

    public boolean add(Object obj)
    {
        if(obj instanceof com.lowagie.text.List)
        {
            com.lowagie.text.List list = (com.lowagie.text.List)obj;
            list.setIndentationLeft(list.getIndentationLeft() + indentationLeft);
            list.setIndentationRight(indentationRight);
            return super.add(list);
        }
        if(obj instanceof Image)
        {
            super.addSpecial(obj);
            return true;
        }
        if(obj instanceof Paragraph)
        {
            super.add(obj);
            java.util.ArrayList arraylist = getChunks();
            if(!arraylist.isEmpty())
            {
                Chunk chunk = (Chunk)arraylist.get(arraylist.size() - 1);
                super.add(new Chunk("\n", chunk.getFont()));
            } else
            {
                super.add(Chunk.NEWLINE);
            }
            return true;
        } else
        {
            return super.add(obj);
        }
    }

    public void setAlignment(int i)
    {
        alignment = i;
    }

    public void setAlignment(String s)
    {
        if("Center".equalsIgnoreCase(s))
        {
            alignment = 1;
            return;
        }
        if("Right".equalsIgnoreCase(s))
        {
            alignment = 2;
            return;
        }
        if("Justify".equalsIgnoreCase(s))
        {
            alignment = 3;
            return;
        }
        if("JustifyAll".equalsIgnoreCase(s))
        {
            alignment = 8;
            return;
        } else
        {
            alignment = 0;
            return;
        }
    }

    public void setLeading(float f)
    {
        leading = f;
        multipliedLeading = 0.0F;
    }

    public void setMultipliedLeading(float f)
    {
        leading = 0.0F;
        multipliedLeading = f;
    }

    public void setLeading(float f, float f1)
    {
        leading = f;
        multipliedLeading = f1;
    }

    public void setIndentationLeft(float f)
    {
        indentationLeft = f;
    }

    public void setIndentationRight(float f)
    {
        indentationRight = f;
    }

    public void setFirstLineIndent(float f)
    {
        firstLineIndent = f;
    }

    public void setSpacingBefore(float f)
    {
        spacingBefore = f;
    }

    public void setSpacingAfter(float f)
    {
        spacingAfter = f;
    }

    public void setKeepTogether(boolean flag)
    {
        keeptogether = flag;
    }

    public boolean getKeepTogether()
    {
        return keeptogether;
    }

    public int getAlignment()
    {
        return alignment;
    }

    public float getMultipliedLeading()
    {
        return multipliedLeading;
    }

    public float getTotalLeading()
    {
        float f = font != null ? font.getCalculatedLeading(multipliedLeading) : 12F * multipliedLeading;
        if(f > 0.0F && !hasLeading())
            return f;
        else
            return getLeading() + f;
    }

    public float getIndentationLeft()
    {
        return indentationLeft;
    }

    public float getIndentationRight()
    {
        return indentationRight;
    }

    public float getFirstLineIndent()
    {
        return firstLineIndent;
    }

    public float getSpacingBefore()
    {
        return spacingBefore;
    }

    public float getSpacingAfter()
    {
        return spacingAfter;
    }

    public float getExtraParagraphSpace()
    {
        return extraParagraphSpace;
    }

    public void setExtraParagraphSpace(float f)
    {
        extraParagraphSpace = f;
    }

    /**
     * @deprecated Method spacingBefore is deprecated
     */

    public float spacingBefore()
    {
        return getSpacingBefore();
    }

    /**
     * @deprecated Method spacingAfter is deprecated
     */

    public float spacingAfter()
    {
        return spacingAfter;
    }

    private static final long serialVersionUID = 0x6cf906dc9370a61aL;
    protected int alignment;
    protected float multipliedLeading;
    protected float indentationLeft;
    protected float indentationRight;
    private float firstLineIndent;
    protected float spacingBefore;
    protected float spacingAfter;
    private float extraParagraphSpace;
    protected boolean keeptogether;
}
