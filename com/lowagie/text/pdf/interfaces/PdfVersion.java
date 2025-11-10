// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.interfaces;

import com.lowagie.text.pdf.PdfName;

public interface PdfVersion
{

    public abstract void setPdfVersion(char c);

    public abstract void setAtLeastPdfVersion(char c);

    public abstract void setPdfVersion(PdfName pdfname);
}
