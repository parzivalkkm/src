// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Binder.java

package javax.xml.bind;

import javax.xml.validation.Schema;

// Referenced classes of package javax.xml.bind:
//            JAXBException, PropertyException, JAXBElement, ValidationEventHandler

public abstract class Binder
{

    public Binder()
    {
    }

    public abstract Object unmarshal(Object obj)
        throws JAXBException;

    public abstract JAXBElement unmarshal(Object obj, Class class1)
        throws JAXBException;

    public abstract void marshal(Object obj, Object obj1)
        throws JAXBException;

    public abstract Object getXMLNode(Object obj);

    public abstract Object getJAXBNode(Object obj);

    public abstract Object updateXML(Object obj)
        throws JAXBException;

    public abstract Object updateXML(Object obj, Object obj1)
        throws JAXBException;

    public abstract Object updateJAXB(Object obj)
        throws JAXBException;

    public abstract void setSchema(Schema schema);

    public abstract Schema getSchema();

    public abstract void setEventHandler(ValidationEventHandler validationeventhandler)
        throws JAXBException;

    public abstract ValidationEventHandler getEventHandler()
        throws JAXBException;

    public abstract void setProperty(String s, Object obj)
        throws PropertyException;

    public abstract Object getProperty(String s)
        throws PropertyException;
}
