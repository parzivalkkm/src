// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteAttributeHandler.java

package org.jfree.xml.attributehandlers;


// Referenced classes of package org.jfree.xml.attributehandlers:
//            AttributeHandler

public class ByteAttributeHandler
    implements AttributeHandler
{

    public ByteAttributeHandler()
    {
    }

    public String toAttributeValue(Object o)
    {
        Byte in = (Byte)o;
        return in.toString();
    }

    public Object toPropertyValue(String s)
    {
        return new Byte(s);
    }
}
