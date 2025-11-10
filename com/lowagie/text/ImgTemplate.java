// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.pdf.PdfTemplate;
import java.net.URL;

// Referenced classes of package com.lowagie.text:
//            Image, BadElementException

public class ImgTemplate extends Image
{

    ImgTemplate(Image image)
    {
        super(image);
    }

    public ImgTemplate(PdfTemplate pdftemplate)
        throws BadElementException
    {
        super((URL)null);
        if(pdftemplate == null)
            throw new BadElementException("The template can not be null.");
        if(pdftemplate.getType() == 3)
        {
            throw new BadElementException("A pattern can not be used as a template to create an image.");
        } else
        {
            type = 35;
            scaledHeight = pdftemplate.getHeight();
            setTop(scaledHeight);
            scaledWidth = pdftemplate.getWidth();
            setRight(scaledWidth);
            setTemplateData(pdftemplate);
            plainWidth = getWidth();
            plainHeight = getHeight();
            return;
        }
    }
}
