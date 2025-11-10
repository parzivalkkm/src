// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            PdfStream, PdfRectangle, PdfNumber, PdfLiteral, 
//            PdfName, PdfTemplate, PdfOCG

public class PdfFormXObject extends PdfStream
{

    PdfFormXObject(PdfTemplate pdftemplate, int i)
    {
        put(PdfName.TYPE, PdfName.XOBJECT);
        put(PdfName.SUBTYPE, PdfName.FORM);
        put(PdfName.RESOURCES, pdftemplate.getResources());
        put(PdfName.BBOX, new PdfRectangle(pdftemplate.getBoundingBox()));
        put(PdfName.FORMTYPE, ONE);
        if(pdftemplate.getLayer() != null)
            put(PdfName.OC, pdftemplate.getLayer().getRef());
        if(pdftemplate.getGroup() != null)
            put(PdfName.GROUP, pdftemplate.getGroup());
        PdfArray pdfarray = pdftemplate.getMatrix();
        if(pdfarray == null)
            put(PdfName.MATRIX, MATRIX);
        else
            put(PdfName.MATRIX, pdfarray);
        bytes = pdftemplate.toPdf(null);
        put(PdfName.LENGTH, new PdfNumber(bytes.length));
        flateCompress(i);
    }

    public static final PdfNumber ZERO = new PdfNumber(0);
    public static final PdfNumber ONE = new PdfNumber(1);
    public static final PdfLiteral MATRIX = new PdfLiteral("[1 0 0 1 0 0]");

}
