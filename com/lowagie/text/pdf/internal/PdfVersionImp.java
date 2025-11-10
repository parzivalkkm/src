// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.internal;

import com.lowagie.text.DocWriter;
import com.lowagie.text.pdf.*;
import com.lowagie.text.pdf.interfaces.PdfVersion;
import java.io.IOException;

public class PdfVersionImp
    implements PdfVersion
{

    public PdfVersionImp()
    {
        headerWasWritten = false;
        appendmode = false;
        header_version = '4';
        catalog_version = null;
    }

    public void setPdfVersion(char c)
    {
        if(headerWasWritten || appendmode)
            setPdfVersion(getVersionAsName(c));
        else
            header_version = c;
    }

    public void setAtLeastPdfVersion(char c)
    {
        if(c > header_version)
            setPdfVersion(c);
    }

    public void setPdfVersion(PdfName pdfname)
    {
        if(catalog_version == null || catalog_version.compareTo(pdfname) < 0)
            catalog_version = pdfname;
    }

    public void setAppendmode(boolean flag)
    {
        appendmode = flag;
    }

    public void writeHeader(OutputStreamCounter outputstreamcounter)
        throws IOException
    {
        if(appendmode)
        {
            outputstreamcounter.write(HEADER[0]);
        } else
        {
            outputstreamcounter.write(HEADER[1]);
            outputstreamcounter.write(getVersionAsByteArray(header_version));
            outputstreamcounter.write(HEADER[2]);
            headerWasWritten = true;
        }
    }

    public PdfName getVersionAsName(char c)
    {
        switch(c)
        {
        case 50: // '2'
            return PdfWriter.PDF_VERSION_1_2;

        case 51: // '3'
            return PdfWriter.PDF_VERSION_1_3;

        case 52: // '4'
            return PdfWriter.PDF_VERSION_1_4;

        case 53: // '5'
            return PdfWriter.PDF_VERSION_1_5;

        case 54: // '6'
            return PdfWriter.PDF_VERSION_1_6;

        case 55: // '7'
            return PdfWriter.PDF_VERSION_1_7;
        }
        return PdfWriter.PDF_VERSION_1_4;
    }

    public byte[] getVersionAsByteArray(char c)
    {
        return DocWriter.getISOBytes(getVersionAsName(c).toString().substring(1));
    }

    public void addToCatalog(PdfDictionary pdfdictionary)
    {
        if(catalog_version != null)
            pdfdictionary.put(PdfName.VERSION, catalog_version);
    }

    public static final byte HEADER[][] = {
        DocWriter.getISOBytes("\n"), DocWriter.getISOBytes("%PDF-"), DocWriter.getISOBytes("\n%\342\343\317\323\n")
    };
    protected boolean headerWasWritten;
    protected boolean appendmode;
    protected char header_version;
    protected PdfName catalog_version;

}
