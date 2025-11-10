// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.pdf.collection.PdfCollectionItem;
import java.io.*;
import java.net.URL;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfString, PdfEFStream, PdfName, 
//            PdfNumber, PdfBoolean, PdfWriter, BaseFont, 
//            PdfIndirectObject, PdfIndirectReference

public class PdfFileSpecification extends PdfDictionary
{

    public PdfFileSpecification()
    {
        super(PdfName.FILESPEC);
    }

    public static PdfFileSpecification url(PdfWriter pdfwriter, String s)
    {
        PdfFileSpecification pdffilespecification = new PdfFileSpecification();
        pdffilespecification.writer = pdfwriter;
        pdffilespecification.put(PdfName.FS, com.lowagie.text.pdf.PdfName.URL);
        pdffilespecification.put(PdfName.F, new PdfString(s));
        return pdffilespecification;
    }

    public static PdfFileSpecification fileEmbedded(PdfWriter pdfwriter, String s, String s1, byte abyte0[])
        throws IOException
    {
        return fileEmbedded(pdfwriter, s, s1, abyte0, 9);
    }

    public static PdfFileSpecification fileEmbedded(PdfWriter pdfwriter, String s, String s1, byte abyte0[], int i)
        throws IOException
    {
        return fileEmbedded(pdfwriter, s, s1, abyte0, ((String) (null)), ((PdfDictionary) (null)), i);
    }

    public static PdfFileSpecification fileEmbedded(PdfWriter pdfwriter, String s, String s1, byte abyte0[], boolean flag)
        throws IOException
    {
        return fileEmbedded(pdfwriter, s, s1, abyte0, ((String) (null)), ((PdfDictionary) (null)), flag ? 9 : 0);
    }

    public static PdfFileSpecification fileEmbedded(PdfWriter pdfwriter, String s, String s1, byte abyte0[], boolean flag, String s2, PdfDictionary pdfdictionary)
        throws IOException
    {
        return fileEmbedded(pdfwriter, s, s1, abyte0, ((String) (null)), ((PdfDictionary) (null)), flag ? 9 : 0);
    }

    public static PdfFileSpecification fileEmbedded(PdfWriter pdfwriter, String s, String s1, byte abyte0[], String s2, PdfDictionary pdfdictionary, int i)
        throws IOException
    {
        PdfFileSpecification pdffilespecification = new PdfFileSpecification();
        pdffilespecification.writer = pdfwriter;
        pdffilespecification.put(PdfName.F, new PdfString(s1));
        pdffilespecification.setUnicodeFileName(s1, false);
        Object obj = null;
        PdfIndirectReference pdfindirectreference;
        try
        {
            PdfIndirectReference pdfindirectreference1 = pdfwriter.getPdfIndirectReference();
            PdfEFStream pdfefstream;
            if(abyte0 == null)
            {
                File file = new File(s);
                if(file.canRead())
                    obj = new FileInputStream(s);
                else
                if(s.startsWith("file:/") || s.startsWith("http://") || s.startsWith("https://") || s.startsWith("jar:"))
                {
                    obj = (new URL(s)).openStream();
                } else
                {
                    obj = BaseFont.getResourceStream(s);
                    if(obj == null)
                        throw new IOException(s + " not found as file or resource.");
                }
                pdfefstream = new PdfEFStream(((InputStream) (obj)), pdfwriter);
            } else
            {
                pdfefstream = new PdfEFStream(abyte0);
            }
            pdfefstream.put(PdfName.TYPE, PdfName.EMBEDDEDFILE);
            pdfefstream.flateCompress(i);
            pdfefstream.put(PdfName.PARAMS, pdfindirectreference1);
            if(s2 != null)
                pdfefstream.put(PdfName.SUBTYPE, new PdfName(s2));
            pdfindirectreference = pdfwriter.addToBody(pdfefstream).getIndirectReference();
            if(abyte0 == null)
                pdfefstream.writeLength();
            PdfDictionary pdfdictionary1 = new PdfDictionary();
            if(pdfdictionary != null)
                pdfdictionary1.merge(pdfdictionary);
            pdfdictionary1.put(PdfName.SIZE, new PdfNumber(pdfefstream.getRawLength()));
            pdfwriter.addToBody(pdfdictionary1, pdfindirectreference1);
        }
        finally
        {
            if(obj != null)
                try
                {
                    ((InputStream) (obj)).close();
                }
                catch(Exception exception1) { }
        }
        PdfDictionary pdfdictionary2 = new PdfDictionary();
        pdfdictionary2.put(PdfName.F, pdfindirectreference);
        pdfdictionary2.put(PdfName.UF, pdfindirectreference);
        pdffilespecification.put(PdfName.EF, pdfdictionary2);
        return pdffilespecification;
    }

    public static PdfFileSpecification fileExtern(PdfWriter pdfwriter, String s)
    {
        PdfFileSpecification pdffilespecification = new PdfFileSpecification();
        pdffilespecification.writer = pdfwriter;
        pdffilespecification.put(PdfName.F, new PdfString(s));
        pdffilespecification.setUnicodeFileName(s, false);
        return pdffilespecification;
    }

    public PdfIndirectReference getReference()
        throws IOException
    {
        if(ref != null)
        {
            return ref;
        } else
        {
            ref = writer.addToBody(this).getIndirectReference();
            return ref;
        }
    }

    public void setMultiByteFileName(byte abyte0[])
    {
        put(PdfName.F, (new PdfString(abyte0)).setHexWriting(true));
    }

    public void setUnicodeFileName(String s, boolean flag)
    {
        put(PdfName.UF, new PdfString(s, flag ? "UnicodeBig" : "PDF"));
    }

    public void setVolatile(boolean flag)
    {
        put(PdfName.V, new PdfBoolean(flag));
    }

    public void addDescription(String s, boolean flag)
    {
        put(PdfName.DESC, new PdfString(s, flag ? "UnicodeBig" : "PDF"));
    }

    public void addCollectionItem(PdfCollectionItem pdfcollectionitem)
    {
        put(PdfName.CI, pdfcollectionitem);
    }

    protected PdfWriter writer;
    protected PdfIndirectReference ref;
}
