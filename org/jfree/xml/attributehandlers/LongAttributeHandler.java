// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongAttributeHandler.java

package org.jfree.xml.attributehandlers;


// Referenced classes of package org.jfree.xml.attributehandlers:
//            AttributeHandler

public class LongAttributeHandler
    implements AttributeHandler
{

    public LongAttributeHandler()
    {
    }

    public String toAttributeValue(Object o)
    {
        Long in = (Long)o;
        return in.toString();
    }

    public Object toPropertyValue(String s)
    {
        return new Long(s);
    }
}
