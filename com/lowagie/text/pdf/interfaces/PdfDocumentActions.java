// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.interfaces;

import com.lowagie.text.DocumentException;
import com.lowagie.text.pdf.PdfAction;
import com.lowagie.text.pdf.PdfName;

public interface PdfDocumentActions
{

    public abstract void setOpenAction(String s);

    public abstract void setOpenAction(PdfAction pdfaction);

    public abstract void setAdditionalAction(PdfName pdfname, PdfAction pdfaction)
        throws DocumentException;
}
