// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocWriter;
import com.lowagie.text.DocumentException;
import com.lowagie.text.pdf.interfaces.PdfEncryptionSettings;
import com.lowagie.text.pdf.interfaces.PdfViewerPreferences;
import java.io.IOException;
import java.io.OutputStream;
import java.security.cert.Certificate;
import java.util.List;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfCopyFieldsImp, PdfReader, SequenceList, PdfEncodings, 
//            PdfWriter, PdfName, PdfObject

public class PdfCopyFields
    implements PdfViewerPreferences, PdfEncryptionSettings
{

    public PdfCopyFields(OutputStream outputstream)
        throws DocumentException
    {
        fc = new PdfCopyFieldsImp(outputstream);
    }

    public PdfCopyFields(OutputStream outputstream, char c)
        throws DocumentException
    {
        fc = new PdfCopyFieldsImp(outputstream, c);
    }

    public void addDocument(PdfReader pdfreader)
        throws DocumentException, IOException
    {
        fc.addDocument(pdfreader);
    }

    public void addDocument(PdfReader pdfreader, List list)
        throws DocumentException, IOException
    {
        fc.addDocument(pdfreader, list);
    }

    public void addDocument(PdfReader pdfreader, String s)
        throws DocumentException, IOException
    {
        fc.addDocument(pdfreader, SequenceList.expand(s, pdfreader.getNumberOfPages()));
    }

    public void setEncryption(byte abyte0[], byte abyte1[], int i, boolean flag)
        throws DocumentException
    {
        fc.setEncryption(abyte0, abyte1, i, flag ? 1 : 0);
    }

    public void setEncryption(boolean flag, String s, String s1, int i)
        throws DocumentException
    {
        setEncryption(DocWriter.getISOBytes(s), DocWriter.getISOBytes(s1), i, flag);
    }

    public void close()
    {
        fc.close();
    }

    public void open()
    {
        fc.openDoc();
    }

    public void addJavaScript(String s)
    {
        fc.addJavaScript(s, !PdfEncodings.isPdfDocEncoding(s));
    }

    public void setOutlines(List list)
    {
        fc.setOutlines(list);
    }

    public PdfWriter getWriter()
    {
        return fc;
    }

    public boolean isFullCompression()
    {
        return fc.isFullCompression();
    }

    public void setFullCompression()
    {
        fc.setFullCompression();
    }

    public void setEncryption(byte abyte0[], byte abyte1[], int i, int j)
        throws DocumentException
    {
        fc.setEncryption(abyte0, abyte1, i, j);
    }

    public void addViewerPreference(PdfName pdfname, PdfObject pdfobject)
    {
        fc.addViewerPreference(pdfname, pdfobject);
    }

    public void setViewerPreferences(int i)
    {
        fc.setViewerPreferences(i);
    }

    public void setEncryption(Certificate acertificate[], int ai[], int i)
        throws DocumentException
    {
        fc.setEncryption(acertificate, ai, i);
    }

    private PdfCopyFieldsImp fc;
}
