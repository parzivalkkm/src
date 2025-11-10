// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml.xmp;

import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package com.lowagie.text.xml.xmp:
//            XmpSchema

public class XmpArray extends ArrayList
{

    public XmpArray(String s)
    {
        type = s;
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer("<");
        stringbuffer.append(type);
        stringbuffer.append('>');
        for(Iterator iterator = iterator(); iterator.hasNext(); stringbuffer.append("</rdf:li>"))
        {
            String s = (String)iterator.next();
            stringbuffer.append("<rdf:li>");
            stringbuffer.append(XmpSchema.escape(s));
        }

        stringbuffer.append("</");
        stringbuffer.append(type);
        stringbuffer.append('>');
        return stringbuffer.toString();
    }

    private static final long serialVersionUID = 0x4f6ba97f7127f846L;
    public static final String UNORDERED = "rdf:Bag";
    public static final String ORDERED = "rdf:Seq";
    public static final String ALTERNATIVE = "rdf:Alt";
    protected String type;
}
