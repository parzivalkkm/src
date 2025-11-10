// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.io.IOException;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfTemplate, PdfWriter, PdfReaderInstance, PdfReader, 
//            PdfContentByte, PdfStream, PdfSpotColor, PdfObject, 
//            BaseFont

public class PdfImportedPage extends PdfTemplate
{

    PdfImportedPage(PdfReaderInstance pdfreaderinstance, PdfWriter pdfwriter, int i)
    {
        readerInstance = pdfreaderinstance;
        pageNumber = i;
        thisReference = pdfwriter.getPdfIndirectReference();
        bBox = pdfreaderinstance.getReader().getPageSize(i);
        setMatrix(1.0F, 0.0F, 0.0F, 1.0F, -bBox.getLeft(), -bBox.getBottom());
        type = 2;
    }

    public PdfImportedPage getFromReader()
    {
        return this;
    }

    public int getPageNumber()
    {
        return pageNumber;
    }

    public void addImage(Image image, float f, float f1, float f2, float f3, float f4, float f5)
        throws DocumentException
    {
        throwError();
    }

    public void addTemplate(PdfTemplate pdftemplate, float f, float f1, float f2, float f3, float f4, float f5)
    {
        throwError();
    }

    public PdfContentByte getDuplicate()
    {
        throwError();
        return null;
    }

    PdfStream getFormXObject(int i)
        throws IOException
    {
        return readerInstance.getFormXObject(pageNumber, i);
    }

    public void setColorFill(PdfSpotColor pdfspotcolor, float f)
    {
        throwError();
    }

    public void setColorStroke(PdfSpotColor pdfspotcolor, float f)
    {
        throwError();
    }

    PdfObject getResources()
    {
        return readerInstance.getResources(pageNumber);
    }

    public void setFontAndSize(BaseFont basefont, float f)
    {
        throwError();
    }

    void throwError()
    {
        throw new RuntimeException("Content can not be added to a PdfImportedPage.");
    }

    PdfReaderInstance getPdfReaderInstance()
    {
        return readerInstance;
    }

    PdfReaderInstance readerInstance;
    int pageNumber;
}
