// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            PdfContentByte, PdfStamperImp, PdfAnnotation, PageResources, 
//            PdfAction

public class StampContent extends PdfContentByte
{

    StampContent(PdfStamperImp pdfstamperimp, PdfStamperImp.PageStamp pagestamp)
    {
        super(pdfstamperimp);
        ps = pagestamp;
        pageResources = pagestamp.pageResources;
    }

    public void setAction(PdfAction pdfaction, float f, float f1, float f2, float f3)
    {
        ((PdfStamperImp)writer).addAnnotation(new PdfAnnotation(writer, f, f1, f2, f3, pdfaction), ps.pageN);
    }

    public PdfContentByte getDuplicate()
    {
        return new StampContent((PdfStamperImp)writer, ps);
    }

    PageResources getPageResources()
    {
        return pageResources;
    }

    void addAnnotation(PdfAnnotation pdfannotation)
    {
        ((PdfStamperImp)writer).addAnnotation(pdfannotation, ps.pageN);
    }

    PdfStamperImp.PageStamp ps;
    PageResources pageResources;
}
