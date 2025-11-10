// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.collection;

import com.lowagie.text.pdf.*;

public class PdfTargetDictionary extends PdfDictionary
{

    public PdfTargetDictionary(PdfTargetDictionary pdftargetdictionary)
    {
        put(PdfName.R, PdfName.P);
        if(pdftargetdictionary != null)
            setAdditionalPath(pdftargetdictionary);
    }

    public PdfTargetDictionary(boolean flag)
    {
        if(flag)
            put(PdfName.R, PdfName.C);
        else
            put(PdfName.R, PdfName.P);
    }

    public void setEmbeddedFileName(String s)
    {
        put(PdfName.N, new PdfString(s, null));
    }

    public void setFileAttachmentPagename(String s)
    {
        put(PdfName.P, new PdfString(s, null));
    }

    public void setFileAttachmentPage(int i)
    {
        put(PdfName.P, new PdfNumber(i));
    }

    public void setFileAttachmentName(String s)
    {
        put(PdfName.A, new PdfString(s, "UnicodeBig"));
    }

    public void setFileAttachmentIndex(int i)
    {
        put(PdfName.A, new PdfNumber(i));
    }

    public void setAdditionalPath(PdfTargetDictionary pdftargetdictionary)
    {
        put(PdfName.T, pdftargetdictionary);
    }
}
