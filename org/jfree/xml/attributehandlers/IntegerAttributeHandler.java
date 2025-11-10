// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntegerAttributeHandler.java

package org.jfree.xml.attributehandlers;

import org.jfree.util.Log;

// Referenced classes of package org.jfree.xml.attributehandlers:
//            AttributeHandler

public class IntegerAttributeHandler
    implements AttributeHandler
{

    public IntegerAttributeHandler()
    {
    }

    public String toAttributeValue(Object o)
    {
        Integer in = (Integer)o;
        return in.toString();
        ClassCastException cce;
        cce;
        if(o != null)
            Log.debug("ClassCastException: Expected Integer, found " + o.getClass());
        throw cce;
    }

    public Object toPropertyValue(String s)
    {
        return new Integer(s);
    }
}
