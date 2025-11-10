// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JAXBIntrospector.java

package javax.xml.bind;

import javax.xml.namespace.QName;

// Referenced classes of package javax.xml.bind:
//            JAXBElement

public abstract class JAXBIntrospector
{

    public JAXBIntrospector()
    {
    }

    public abstract boolean isElement(Object obj);

    public abstract QName getElementName(Object obj);

    public static Object getValue(Object jaxbElement)
    {
        if(jaxbElement instanceof JAXBElement)
            return ((JAXBElement)jaxbElement).getValue();
        else
            return jaxbElement;
    }
}
