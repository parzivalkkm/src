// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BooleanAttributeHandler.java

package org.jfree.xml.attributehandlers;


// Referenced classes of package org.jfree.xml.attributehandlers:
//            AttributeHandler

public class BooleanAttributeHandler
    implements AttributeHandler
{

    public BooleanAttributeHandler()
    {
    }

    public String toAttributeValue(Object o)
    {
        if(o instanceof Boolean)
            return o.toString();
        else
            throw new ClassCastException("Give me a real type.");
    }

    public Object toPropertyValue(String s)
    {
        return new Boolean(s);
    }
}
