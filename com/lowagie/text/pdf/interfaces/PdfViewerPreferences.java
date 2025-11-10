// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.interfaces;

import com.lowagie.text.pdf.PdfName;
import com.lowagie.text.pdf.PdfObject;

public interface PdfViewerPreferences
{

    public abstract void setViewerPreferences(int i);

    public abstract void addViewerPreference(PdfName pdfname, PdfObject pdfobject);
}
