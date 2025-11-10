// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.HashMap;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfReader, PdfDictionary, PdfName, PdfString, 
//            PRTokeniser, PdfArray, PdfObject

public class FdfReader extends PdfReader
{

    public FdfReader(String s)
        throws IOException
    {
        super(s);
    }

    public FdfReader(byte abyte0[])
        throws IOException
    {
        super(abyte0);
    }

    public FdfReader(URL url)
        throws IOException
    {
        super(url);
    }

    public FdfReader(InputStream inputstream)
        throws IOException
    {
        super(inputstream);
    }

    protected void readPdf()
        throws IOException
    {
        fields = new HashMap();
        tokens.checkFdfHeader();
        rebuildXref();
        readDocObj();
        try
        {
            tokens.close();
        }
        catch(Exception exception) { }
        break MISSING_BLOCK_LABEL_54;
        Exception exception1;
        exception1;
        try
        {
            tokens.close();
        }
        catch(Exception exception2) { }
        throw exception1;
        readFields();
        return;
    }

    protected void kidNode(PdfDictionary pdfdictionary, String s)
    {
        PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.KIDS);
        if(pdfarray == null || pdfarray.isEmpty())
        {
            if(s.length() > 0)
                s = s.substring(1);
            fields.put(s, pdfdictionary);
        } else
        {
            pdfdictionary.remove(PdfName.KIDS);
            for(int i = 0; i < pdfarray.size(); i++)
            {
                PdfDictionary pdfdictionary1 = new PdfDictionary();
                pdfdictionary1.merge(pdfdictionary);
                PdfDictionary pdfdictionary2 = pdfarray.getAsDict(i);
                PdfString pdfstring = pdfdictionary2.getAsString(PdfName.T);
                String s1 = s;
                if(pdfstring != null)
                    s1 = s1 + "." + pdfstring.toUnicodeString();
                pdfdictionary1.merge(pdfdictionary2);
                pdfdictionary1.remove(PdfName.T);
                kidNode(pdfdictionary1, s1);
            }

        }
    }

    protected void readFields()
    {
        catalog = trailer.getAsDict(PdfName.ROOT);
        PdfDictionary pdfdictionary = catalog.getAsDict(PdfName.FDF);
        if(pdfdictionary == null)
            return;
        PdfString pdfstring = pdfdictionary.getAsString(PdfName.F);
        if(pdfstring != null)
            fileSpec = pdfstring.toUnicodeString();
        PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.FIELDS);
        if(pdfarray == null)
        {
            return;
        } else
        {
            encoding = pdfdictionary.getAsName(PdfName.ENCODING);
            PdfDictionary pdfdictionary1 = new PdfDictionary();
            pdfdictionary1.put(PdfName.KIDS, pdfarray);
            kidNode(pdfdictionary1, "");
            return;
        }
    }

    public HashMap getFields()
    {
        return fields;
    }

    public PdfDictionary getField(String s)
    {
        return (PdfDictionary)fields.get(s);
    }

    public String getFieldValue(String s)
    {
        PdfString pdfstring;
        byte abyte0[];
        PdfDictionary pdfdictionary = (PdfDictionary)fields.get(s);
        if(pdfdictionary == null)
            return null;
        PdfObject pdfobject = getPdfObject(pdfdictionary.get(PdfName.V));
        if(pdfobject == null)
            return null;
        if(pdfobject.isName())
            return PdfName.decodeName(((PdfName)pdfobject).toString());
        if(!pdfobject.isString())
            break MISSING_BLOCK_LABEL_235;
        pdfstring = (PdfString)pdfobject;
        if(encoding == null || pdfstring.getEncoding() != null)
            return pdfstring.toUnicodeString();
        abyte0 = pdfstring.getBytes();
        if(abyte0.length >= 2 && abyte0[0] == -2 && abyte0[1] == -1)
            return pdfstring.toUnicodeString();
        if(encoding.equals(PdfName.SHIFT_JIS))
            return new String(abyte0, "SJIS");
        if(encoding.equals(PdfName.UHC))
            return new String(abyte0, "MS949");
        if(encoding.equals(PdfName.GBK))
            return new String(abyte0, "GBK");
        try
        {
            if(encoding.equals(PdfName.BIGFIVE))
                return new String(abyte0, "Big5");
        }
        catch(Exception exception) { }
        return pdfstring.toUnicodeString();
        return null;
    }

    public String getFileSpec()
    {
        return fileSpec;
    }

    HashMap fields;
    String fileSpec;
    PdfName encoding;
}
