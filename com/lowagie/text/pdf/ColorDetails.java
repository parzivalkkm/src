// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            PdfSpotColor, PdfIndirectReference, PdfName, PdfWriter, 
//            PdfObject

class ColorDetails
{

    ColorDetails(PdfName pdfname, PdfIndirectReference pdfindirectreference, PdfSpotColor pdfspotcolor)
    {
        colorName = pdfname;
        indirectReference = pdfindirectreference;
        spotcolor = pdfspotcolor;
    }

    PdfIndirectReference getIndirectReference()
    {
        return indirectReference;
    }

    PdfName getColorName()
    {
        return colorName;
    }

    PdfObject getSpotColor(PdfWriter pdfwriter)
    {
        return spotcolor.getSpotObject(pdfwriter);
    }

    PdfIndirectReference indirectReference;
    PdfName colorName;
    PdfSpotColor spotcolor;
}
