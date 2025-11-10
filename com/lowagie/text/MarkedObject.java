// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.util.ArrayList;
import java.util.Properties;

// Referenced classes of package com.lowagie.text:
//            DocumentException, Element, ElementListener

public class MarkedObject
    implements Element
{

    protected MarkedObject()
    {
        markupAttributes = new Properties();
        element = null;
    }

    public MarkedObject(Element element1)
    {
        markupAttributes = new Properties();
        element = element1;
    }

    public ArrayList getChunks()
    {
        return element.getChunks();
    }

    public boolean process(ElementListener elementlistener)
    {
        try
        {
            return elementlistener.add(element);
        }
        catch(DocumentException documentexception)
        {
            return false;
        }
    }

    public int type()
    {
        return 50;
    }

    public boolean isContent()
    {
        return true;
    }

    public boolean isNestable()
    {
        return true;
    }

    public Properties getMarkupAttributes()
    {
        return markupAttributes;
    }

    public void setMarkupAttribute(String s, String s1)
    {
        markupAttributes.setProperty(s, s1);
    }

    protected Element element;
    protected Properties markupAttributes;
}
