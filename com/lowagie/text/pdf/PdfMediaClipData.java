// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfName, PdfString, PdfFileSpecification

public class PdfMediaClipData extends PdfDictionary
{

    PdfMediaClipData(String s, PdfFileSpecification pdffilespecification, String s1)
        throws IOException
    {
        put(PdfName.TYPE, new PdfName("MediaClip"));
        put(PdfName.S, new PdfName("MCD"));
        put(PdfName.N, new PdfString("Media clip for " + s));
        put(new PdfName("CT"), new PdfString(s1));
        PdfDictionary pdfdictionary = new PdfDictionary();
        pdfdictionary.put(new PdfName("TF"), new PdfString("TEMPACCESS"));
        put(new PdfName("P"), pdfdictionary);
        put(PdfName.D, pdffilespecification.getReference());
    }
}
