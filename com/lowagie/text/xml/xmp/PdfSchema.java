// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml.xmp;

import com.lowagie.text.Document;

// Referenced classes of package com.lowagie.text.xml.xmp:
//            XmpSchema

public class PdfSchema extends XmpSchema
{

    public PdfSchema()
    {
        super("xmlns:pdf=\"http://ns.adobe.com/pdf/1.3/\"");
        addProducer(Document.getVersion());
    }

    public void addKeywords(String s)
    {
        setProperty("pdf:keywords", s);
    }

    public void addProducer(String s)
    {
        setProperty("pdf:Producer", s);
    }

    public void addVersion(String s)
    {
        setProperty("pdf:PDFVersion", s);
    }

    private static final long serialVersionUID = 0xea9cbd7366cc6587L;
    public static final String DEFAULT_XPATH_ID = "pdf";
    public static final String DEFAULT_XPATH_URI = "http://ns.adobe.com/pdf/1.3/";
    public static final String KEYWORDS = "pdf:keywords";
    public static final String VERSION = "pdf:PDFVersion";
    public static final String PRODUCER = "pdf:Producer";
}
