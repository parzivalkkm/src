// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml.xmp;


// Referenced classes of package com.lowagie.text.xml.xmp:
//            XmpSchema

public class PdfA1Schema extends XmpSchema
{

    public PdfA1Schema()
    {
        super("xmlns:pdfaid=\"http://www.aiim.org/pdfa/ns/id/\"");
        addPart("1");
    }

    public void addPart(String s)
    {
        setProperty("pdfaid:part", s);
    }

    public void addConformance(String s)
    {
        setProperty("pdfaid:conformance", s);
    }

    private static final long serialVersionUID = 0x498fad9316d0dec8L;
    public static final String DEFAULT_XPATH_ID = "pdfaid";
    public static final String DEFAULT_XPATH_URI = "http://www.aiim.org/pdfa/ns/id/";
    public static final String PART = "pdfaid:part";
    public static final String CONFORMANCE = "pdfaid:conformance";
}
