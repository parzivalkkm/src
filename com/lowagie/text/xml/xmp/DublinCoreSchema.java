// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml.xmp;


// Referenced classes of package com.lowagie.text.xml.xmp:
//            XmpSchema, XmpArray

public class DublinCoreSchema extends XmpSchema
{

    public DublinCoreSchema()
    {
        super("xmlns:dc=\"http://purl.org/dc/elements/1.1/\"");
        setProperty("dc:format", "application/pdf");
    }

    public void addTitle(String s)
    {
        XmpArray xmparray = new XmpArray("rdf:Alt");
        xmparray.add(s);
        setProperty("dc:title", xmparray);
    }

    public void addDescription(String s)
    {
        XmpArray xmparray = new XmpArray("rdf:Alt");
        xmparray.add(s);
        setProperty("dc:description", xmparray);
    }

    public void addSubject(String s)
    {
        XmpArray xmparray = new XmpArray("rdf:Bag");
        xmparray.add(s);
        setProperty("dc:subject", xmparray);
    }

    public void addSubject(String as[])
    {
        XmpArray xmparray = new XmpArray("rdf:Bag");
        for(int i = 0; i < as.length; i++)
            xmparray.add(as[i]);

        setProperty("dc:subject", xmparray);
    }

    public void addAuthor(String s)
    {
        XmpArray xmparray = new XmpArray("rdf:Seq");
        xmparray.add(s);
        setProperty("dc:creator", xmparray);
    }

    public void addAuthor(String as[])
    {
        XmpArray xmparray = new XmpArray("rdf:Seq");
        for(int i = 0; i < as.length; i++)
            xmparray.add(as[i]);

        setProperty("dc:creator", xmparray);
    }

    public void addPublisher(String s)
    {
        XmpArray xmparray = new XmpArray("rdf:Seq");
        xmparray.add(s);
        setProperty("dc:publisher", xmparray);
    }

    public void addPublisher(String as[])
    {
        XmpArray xmparray = new XmpArray("rdf:Seq");
        for(int i = 0; i < as.length; i++)
            xmparray.add(as[i]);

        setProperty("dc:publisher", xmparray);
    }

    private static final long serialVersionUID = 0xc0d4f75a3fd353eeL;
    public static final String DEFAULT_XPATH_ID = "dc";
    public static final String DEFAULT_XPATH_URI = "http://purl.org/dc/elements/1.1/";
    public static final String CONTRIBUTOR = "dc:contributor";
    public static final String COVERAGE = "dc:coverage";
    public static final String CREATOR = "dc:creator";
    public static final String DATE = "dc:date";
    public static final String DESCRIPTION = "dc:description";
    public static final String FORMAT = "dc:format";
    public static final String IDENTIFIER = "dc:identifier";
    public static final String LANGUAGE = "dc:language";
    public static final String PUBLISHER = "dc:publisher";
    public static final String RELATION = "dc:relation";
    public static final String RIGHTS = "dc:rights";
    public static final String SOURCE = "dc:source";
    public static final String SUBJECT = "dc:subject";
    public static final String TITLE = "dc:title";
    public static final String TYPE = "dc:type";
}
