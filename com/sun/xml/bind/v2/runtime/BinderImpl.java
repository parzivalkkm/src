// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinderImpl.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.unmarshaller.InfosetScanner;
import com.sun.xml.bind.v2.runtime.output.DOMOutput;
import com.sun.xml.bind.v2.runtime.unmarshaller.InterningXmlVisitor;
import com.sun.xml.bind.v2.runtime.unmarshaller.SAXConnector;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallerImpl;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext;
import javax.xml.bind.*;
import javax.xml.namespace.QName;
import javax.xml.validation.Schema;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            AssociationMap, MarshallerImpl, JaxBeanInfo, JAXBContextImpl, 
//            Messages

public class BinderImpl extends Binder
{

    BinderImpl(JAXBContextImpl _context, InfosetScanner scanner)
    {
        context = _context;
        this.scanner = scanner;
    }

    private UnmarshallerImpl getUnmarshaller()
    {
        if(unmarshaller == null)
            unmarshaller = new UnmarshallerImpl(context, assoc);
        return unmarshaller;
    }

    private MarshallerImpl getMarshaller()
    {
        if(marshaller == null)
            marshaller = new MarshallerImpl(context, assoc);
        return marshaller;
    }

    public void marshal(Object jaxbObject, Object xmlNode)
        throws JAXBException
    {
        if(xmlNode == null || jaxbObject == null)
        {
            throw new IllegalArgumentException();
        } else
        {
            getMarshaller().marshal(jaxbObject, createOutput(xmlNode));
            return;
        }
    }

    private DOMOutput createOutput(Object xmlNode)
    {
        return new DOMOutput((Node)xmlNode, assoc);
    }

    public Object updateJAXB(Object xmlNode)
        throws JAXBException
    {
        return associativeUnmarshal(xmlNode, true, null);
    }

    public Object unmarshal(Object xmlNode)
        throws JAXBException
    {
        return associativeUnmarshal(xmlNode, false, null);
    }

    public JAXBElement unmarshal(Object xmlNode, Class expectedType)
        throws JAXBException
    {
        if(expectedType == null)
            throw new IllegalArgumentException();
        else
            return (JAXBElement)associativeUnmarshal(xmlNode, true, expectedType);
    }

    public void setSchema(Schema schema)
    {
        getMarshaller().setSchema(schema);
        getUnmarshaller().setSchema(schema);
    }

    public Schema getSchema()
    {
        return getUnmarshaller().getSchema();
    }

    private Object associativeUnmarshal(Object xmlNode, boolean inplace, Class expectedType)
        throws JAXBException
    {
        if(xmlNode == null)
            throw new IllegalArgumentException();
        JaxBeanInfo bi = null;
        if(expectedType != null)
            bi = context.getBeanInfo(expectedType, true);
        InterningXmlVisitor handler = new InterningXmlVisitor(getUnmarshaller().createUnmarshallerHandler(scanner, inplace, bi));
        scanner.setContentHandler(new SAXConnector(handler, scanner.getLocator()));
        try
        {
            scanner.scan(xmlNode);
        }
        catch(SAXException e)
        {
            throw unmarshaller.createUnmarshalException(e);
        }
        return handler.getContext().getResult();
    }

    public Object getXMLNode(Object jaxbObject)
    {
        if(jaxbObject == null)
            throw new IllegalArgumentException();
        AssociationMap.Entry e = assoc.byPeer(jaxbObject);
        if(e == null)
            return null;
        else
            return e.element();
    }

    public Object getJAXBNode(Object xmlNode)
    {
        if(xmlNode == null)
            throw new IllegalArgumentException();
        AssociationMap.Entry e = assoc.byElement(xmlNode);
        if(e == null)
            return null;
        if(e.outer() != null)
            return e.outer();
        else
            return e.inner();
    }

    public Object updateXML(Object jaxbObject)
        throws JAXBException
    {
        return updateXML(jaxbObject, getXMLNode(jaxbObject));
    }

    public Object updateXML(Object jaxbObject, Object xmlNode)
        throws JAXBException
    {
        if(jaxbObject == null || xmlNode == null)
            throw new IllegalArgumentException();
        Element e = (Element)xmlNode;
        Node ns = e.getNextSibling();
        Node p = e.getParentNode();
        p.removeChild(e);
        JaxBeanInfo bi = context.getBeanInfo(jaxbObject, true);
        if(!bi.isElement())
            jaxbObject = new JAXBElement(new QName(e.getNamespaceURI(), e.getLocalName()), bi.jaxbType, jaxbObject);
        getMarshaller().marshal(jaxbObject, p);
        Node newNode = p.getLastChild();
        p.removeChild(newNode);
        p.insertBefore(newNode, ns);
        return newNode;
    }

    public void setEventHandler(ValidationEventHandler handler)
        throws JAXBException
    {
        getUnmarshaller().setEventHandler(handler);
        getMarshaller().setEventHandler(handler);
    }

    public ValidationEventHandler getEventHandler()
    {
        return getUnmarshaller().getEventHandler();
    }

    public Object getProperty(String name)
        throws PropertyException
    {
        if(name == null)
            throw new IllegalArgumentException(Messages.NULL_PROPERTY_NAME.format(new Object[0]));
        if(excludeProperty(name))
            throw new PropertyException(name);
        Object prop = null;
        PropertyException pe = null;
        try
        {
            prop = getMarshaller().getProperty(name);
            return prop;
        }
        catch(PropertyException p)
        {
            pe = p;
        }
        try
        {
            prop = getUnmarshaller().getProperty(name);
            return prop;
        }
        catch(PropertyException p)
        {
            pe = p;
        }
        pe.setStackTrace(Thread.currentThread().getStackTrace());
        throw pe;
    }

    public void setProperty(String name, Object value)
        throws PropertyException
    {
        if(name == null)
            throw new IllegalArgumentException(Messages.NULL_PROPERTY_NAME.format(new Object[0]));
        if(excludeProperty(name))
            throw new PropertyException(name, value);
        PropertyException pe = null;
        try
        {
            getMarshaller().setProperty(name, value);
            return;
        }
        catch(PropertyException p)
        {
            pe = p;
        }
        try
        {
            getUnmarshaller().setProperty(name, value);
            return;
        }
        catch(PropertyException p)
        {
            pe = p;
        }
        pe.setStackTrace(Thread.currentThread().getStackTrace());
        throw pe;
    }

    private boolean excludeProperty(String name)
    {
        return name.equals("com.sun.xml.bind.characterEscapeHandler") || name.equals("com.sun.xml.bind.xmlDeclaration") || name.equals("com.sun.xml.bind.xmlHeaders");
    }

    private final JAXBContextImpl context;
    private UnmarshallerImpl unmarshaller;
    private MarshallerImpl marshaller;
    private final InfosetScanner scanner;
    private final AssociationMap assoc = new AssociationMap();
}
