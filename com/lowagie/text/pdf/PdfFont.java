// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.Image;

// Referenced classes of package com.lowagie.text.pdf:
//            BaseFont

class PdfFont
    implements Comparable
{

    PdfFont(BaseFont basefont, float f)
    {
        hScale = 1.0F;
        size = f;
        font = basefont;
    }

    public int compareTo(Object obj)
    {
        if(image != null)
            return 0;
        if(obj == null)
            return -1;
        PdfFont pdffont;
        try
        {
            pdffont = (PdfFont)obj;
            if(font != pdffont.font)
                return 1;
        }
        catch(ClassCastException classcastexception)
        {
            return -2;
        }
        if(size() != pdffont.size())
            return 2;
        return 0;
    }

    float size()
    {
        if(image == null)
            return size;
        else
            return image.getScaledHeight();
    }

    float width()
    {
        return width(32);
    }

    float width(int i)
    {
        if(image == null)
            return font.getWidthPoint(i, size) * hScale;
        else
            return image.getScaledWidth();
    }

    float width(String s)
    {
        if(image == null)
            return font.getWidthPoint(s, size) * hScale;
        else
            return image.getScaledWidth();
    }

    BaseFont getFont()
    {
        return font;
    }

    void setImage(Image image1)
    {
        image = image1;
    }

    static PdfFont getDefaultFont()
    {
        try
        {
            BaseFont basefont = BaseFont.createFont("Helvetica", "Cp1252", false);
            return new PdfFont(basefont, 12F);
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    void setHorizontalScaling(float f)
    {
        hScale = f;
    }

    private BaseFont font;
    private float size;
    protected Image image;
    protected float hScale;
}
