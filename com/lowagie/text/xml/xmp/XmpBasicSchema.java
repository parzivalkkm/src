// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml.xmp;


// Referenced classes of package com.lowagie.text.xml.xmp:
//            XmpSchema, XmpArray

public class XmpBasicSchema extends XmpSchema
{

    public XmpBasicSchema()
    {
        super("xmlns:xmp=\"http://ns.adobe.com/xap/1.0/\"");
    }

    public void addCreatorTool(String s)
    {
        setProperty("xmp:CreatorTool", s);
    }

    public void addCreateDate(String s)
    {
        setProperty("xmp:CreateDate", s);
    }

    public void addModDate(String s)
    {
        setProperty("xmp:ModifyDate", s);
    }

    public void addMetaDataDate(String s)
    {
        setProperty("xmp:MetadataDate", s);
    }

    public void addIdentifiers(String as[])
    {
        XmpArray xmparray = new XmpArray("rdf:Bag");
        for(int i = 0; i < as.length; i++)
            xmparray.add(as[i]);

        setProperty("xmp:Identifier", xmparray);
    }

    public void addNickname(String s)
    {
        setProperty("xmp:Nickname", s);
    }

    private static final long serialVersionUID = 0xde76766c8255e63eL;
    public static final String DEFAULT_XPATH_ID = "xmp";
    public static final String DEFAULT_XPATH_URI = "http://ns.adobe.com/xap/1.0/";
    public static final String ADVISORY = "xmp:Advisory";
    public static final String BASEURL = "xmp:BaseURL";
    public static final String CREATEDATE = "xmp:CreateDate";
    public static final String CREATORTOOL = "xmp:CreatorTool";
    public static final String IDENTIFIER = "xmp:Identifier";
    public static final String METADATADATE = "xmp:MetadataDate";
    public static final String MODIFYDATE = "xmp:ModifyDate";
    public static final String NICKNAME = "xmp:Nickname";
    public static final String THUMBNAILS = "xmp:Thumbnails";
}
