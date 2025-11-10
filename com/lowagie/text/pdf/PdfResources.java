// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfName

class PdfResources extends PdfDictionary
{

    PdfResources()
    {
    }

    void add(PdfName pdfname, PdfDictionary pdfdictionary)
    {
        if(pdfdictionary.size() == 0)
            return;
        PdfDictionary pdfdictionary1 = getAsDict(pdfname);
        if(pdfdictionary1 == null)
            put(pdfname, pdfdictionary);
        else
            pdfdictionary1.putAll(pdfdictionary);
    }
}
