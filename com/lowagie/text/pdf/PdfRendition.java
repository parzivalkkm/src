// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfName, PdfString, PdfMediaClipData, 
//            PdfFileSpecification

public class PdfRendition extends PdfDictionary
{

    PdfRendition(String s, PdfFileSpecification pdffilespecification, String s1)
        throws IOException
    {
        put(PdfName.S, new PdfName("MR"));
        put(PdfName.N, new PdfString("Rendition for " + s));
        put(PdfName.C, new PdfMediaClipData(s, pdffilespecification, s1));
    }
}
