// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml.xmp;

import java.util.Enumeration;
import java.util.Properties;

// Referenced classes of package com.lowagie.text.xml.xmp:
//            XmpSchema

public class LangAlt extends Properties
{

    public LangAlt(String s)
    {
        addLanguage("x-default", s);
    }

    public LangAlt()
    {
    }

    public void addLanguage(String s, String s1)
    {
        setProperty(s, XmpSchema.escape(s1));
    }

    protected void process(StringBuffer stringbuffer, Object obj)
    {
        stringbuffer.append("<rdf:li xml:lang=\"");
        stringbuffer.append(obj);
        stringbuffer.append("\" >");
        stringbuffer.append(get(obj));
        stringbuffer.append("</rdf:li>");
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        stringbuffer.append("<rdf:Alt>");
        for(Enumeration enumeration = propertyNames(); enumeration.hasMoreElements(); process(stringbuffer, enumeration.nextElement()));
        stringbuffer.append("</rdf:Alt>");
        return stringbuffer.toString();
    }

    private static final long serialVersionUID = 0x3d052e457e20955bL;
    public static final String DEFAULT = "x-default";
}
