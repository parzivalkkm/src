// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfTemplate, PdfStream, ByteBuffer, PdfName, 
//            PdfWriter, PdfContentByte

public class PdfPSXObject extends PdfTemplate
{

    protected PdfPSXObject()
    {
    }

    public PdfPSXObject(PdfWriter pdfwriter)
    {
        super(pdfwriter);
    }

    PdfStream getFormXObject(int i)
        throws IOException
    {
        PdfStream pdfstream = new PdfStream(content.toByteArray());
        pdfstream.put(PdfName.TYPE, PdfName.XOBJECT);
        pdfstream.put(PdfName.SUBTYPE, PdfName.PS);
        pdfstream.flateCompress(i);
        return pdfstream;
    }

    public PdfContentByte getDuplicate()
    {
        PdfPSXObject pdfpsxobject = new PdfPSXObject();
        pdfpsxobject.writer = writer;
        pdfpsxobject.pdf = pdf;
        pdfpsxobject.thisReference = thisReference;
        pdfpsxobject.pageResources = pageResources;
        pdfpsxobject.separator = separator;
        return pdfpsxobject;
    }
}
