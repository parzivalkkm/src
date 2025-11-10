// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml.xmp;

import java.util.Enumeration;
import java.util.Properties;

// Referenced classes of package com.lowagie.text.xml.xmp:
//            XmpArray, LangAlt

public abstract class XmpSchema extends Properties
{

    public XmpSchema(String s)
    {
        xmlns = s;
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        for(Enumeration enumeration = propertyNames(); enumeration.hasMoreElements(); process(stringbuffer, enumeration.nextElement()));
        return stringbuffer.toString();
    }

    protected void process(StringBuffer stringbuffer, Object obj)
    {
        stringbuffer.append('<');
        stringbuffer.append(obj);
        stringbuffer.append('>');
        stringbuffer.append(get(obj));
        stringbuffer.append("</");
        stringbuffer.append(obj);
        stringbuffer.append('>');
    }

    public String getXmlns()
    {
        return xmlns;
    }

    public Object addProperty(String s, String s1)
    {
        return setProperty(s, s1);
    }

    public Object setProperty(String s, String s1)
    {
        return super.setProperty(s, escape(s1));
    }

    public Object setProperty(String s, XmpArray xmparray)
    {
        return super.setProperty(s, xmparray.toString());
    }

    public Object setProperty(String s, LangAlt langalt)
    {
        return super.setProperty(s, langalt.toString());
    }

    public static String escape(String s)
    {
        StringBuffer stringbuffer = new StringBuffer();
        for(int i = 0; i < s.length(); i++)
            switch(s.charAt(i))
            {
            case 60: // '<'
                stringbuffer.append("&lt;");
                break;

            case 62: // '>'
                stringbuffer.append("&gt;");
                break;

            case 39: // '\''
                stringbuffer.append("&apos;");
                break;

            case 34: // '"'
                stringbuffer.append("&quot;");
                break;

            case 38: // '&'
                stringbuffer.append("&amp;");
                break;

            default:
                stringbuffer.append(s.charAt(i));
                break;
            }

        return stringbuffer.toString();
    }

    private static final long serialVersionUID = 0xfd8d648326741888L;
    protected String xmlns;
}
