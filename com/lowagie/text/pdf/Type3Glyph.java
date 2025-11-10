// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import com.lowagie.text.Image;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfContentByte, ByteBuffer, PageResources, PdfWriter

public final class Type3Glyph extends PdfContentByte
{

    private Type3Glyph()
    {
        super(null);
    }

    Type3Glyph(PdfWriter pdfwriter, PageResources pageresources, float f, float f1, float f2, float f3, float f4, 
            boolean flag)
    {
        super(pdfwriter);
        pageResources = pageresources;
        colorized = flag;
        if(flag)
            content.append(f).append(" 0 d0\n");
        else
            content.append(f).append(" 0 ").append(f1).append(' ').append(f2).append(' ').append(f3).append(' ').append(f4).append(" d1\n");
    }

    PageResources getPageResources()
    {
        return pageResources;
    }

    public void addImage(Image image, float f, float f1, float f2, float f3, float f4, float f5, 
            boolean flag)
        throws DocumentException
    {
        if(!colorized && (!image.isMask() || image.getBpc() != 1 && image.getBpc() <= 255))
        {
            throw new DocumentException("Not colorized Typed3 fonts only accept mask images.");
        } else
        {
            super.addImage(image, f, f1, f2, f3, f4, f5, flag);
            return;
        }
    }

    public PdfContentByte getDuplicate()
    {
        Type3Glyph type3glyph = new Type3Glyph();
        type3glyph.writer = writer;
        type3glyph.pdf = pdf;
        type3glyph.pageResources = pageResources;
        type3glyph.colorized = colorized;
        return type3glyph;
    }

    private PageResources pageResources;
    private boolean colorized;
}
