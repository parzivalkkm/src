// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfStream, PdfNumber, PdfRectangle, PdfPatternPainter, 
//            PdfName

public class PdfPattern extends PdfStream
{

    PdfPattern(PdfPatternPainter pdfpatternpainter)
    {
        this(pdfpatternpainter, -1);
    }

    PdfPattern(PdfPatternPainter pdfpatternpainter, int i)
    {
        PdfNumber pdfnumber = new PdfNumber(1);
        PdfArray pdfarray = pdfpatternpainter.getMatrix();
        if(pdfarray != null)
            put(PdfName.MATRIX, pdfarray);
        put(PdfName.TYPE, PdfName.PATTERN);
        put(PdfName.BBOX, new PdfRectangle(pdfpatternpainter.getBoundingBox()));
        put(PdfName.RESOURCES, pdfpatternpainter.getResources());
        put(PdfName.TILINGTYPE, pdfnumber);
        put(PdfName.PATTERNTYPE, pdfnumber);
        if(pdfpatternpainter.isStencil())
            put(PdfName.PAINTTYPE, new PdfNumber(2));
        else
            put(PdfName.PAINTTYPE, pdfnumber);
        put(PdfName.XSTEP, new PdfNumber(pdfpatternpainter.getXStep()));
        put(PdfName.YSTEP, new PdfNumber(pdfpatternpainter.getYStep()));
        bytes = pdfpatternpainter.toPdf(null);
        put(PdfName.LENGTH, new PdfNumber(bytes.length));
        try
        {
            flateCompress(i);
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }
}
