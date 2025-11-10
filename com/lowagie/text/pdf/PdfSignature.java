// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfArray, PdfNumber, PdfString, 
//            PdfName, PdfDate

public class PdfSignature extends PdfDictionary
{

    public PdfSignature(PdfName pdfname, PdfName pdfname1)
    {
        super(PdfName.SIG);
        put(PdfName.FILTER, pdfname);
        put(PdfName.SUBFILTER, pdfname1);
    }

    public void setByteRange(int ai[])
    {
        PdfArray pdfarray = new PdfArray();
        for(int i = 0; i < ai.length; i++)
            pdfarray.add(new PdfNumber(ai[i]));

        put(PdfName.BYTERANGE, pdfarray);
    }

    public void setContents(byte abyte0[])
    {
        put(PdfName.CONTENTS, (new PdfString(abyte0)).setHexWriting(true));
    }

    public void setCert(byte abyte0[])
    {
        put(PdfName.CERT, new PdfString(abyte0));
    }

    public void setName(String s)
    {
        put(PdfName.NAME, new PdfString(s, "UnicodeBig"));
    }

    public void setDate(PdfDate pdfdate)
    {
        put(PdfName.M, pdfdate);
    }

    public void setLocation(String s)
    {
        put(PdfName.LOCATION, new PdfString(s, "UnicodeBig"));
    }

    public void setReason(String s)
    {
        put(PdfName.REASON, new PdfString(s, "UnicodeBig"));
    }

    public void setContact(String s)
    {
        put(PdfName.CONTACTINFO, new PdfString(s, "UnicodeBig"));
    }
}
