// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfName, PdfBoolean

public class PdfTransparencyGroup extends PdfDictionary
{

    public PdfTransparencyGroup()
    {
        put(PdfName.S, PdfName.TRANSPARENCY);
    }

    public void setIsolated(boolean flag)
    {
        if(flag)
            put(PdfName.I, PdfBoolean.PDFTRUE);
        else
            remove(PdfName.I);
    }

    public void setKnockout(boolean flag)
    {
        if(flag)
            put(PdfName.K, PdfBoolean.PDFTRUE);
        else
            remove(PdfName.K);
    }
}
