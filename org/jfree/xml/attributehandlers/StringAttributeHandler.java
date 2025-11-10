// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringAttributeHandler.java

package org.jfree.xml.attributehandlers;


// Referenced classes of package org.jfree.xml.attributehandlers:
//            AttributeHandler

public class StringAttributeHandler
    implements AttributeHandler
{

    public StringAttributeHandler()
    {
    }

    public String toAttributeValue(Object o)
    {
        String in = (String)o;
        if(in != null)
            return in;
        else
            return null;
    }

    public Object toPropertyValue(String s)
    {
        return s;
    }
}
