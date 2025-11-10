// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShortAttributeHandler.java

package org.jfree.xml.attributehandlers;


// Referenced classes of package org.jfree.xml.attributehandlers:
//            AttributeHandler

public class ShortAttributeHandler
    implements AttributeHandler
{

    public ShortAttributeHandler()
    {
    }

    public String toAttributeValue(Object o)
    {
        Short in = (Short)o;
        return in.toString();
    }

    public Object toPropertyValue(String s)
    {
        return new Short(s);
    }
}
