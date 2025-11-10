// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NamespaceBase.java

package com.sun.xml.fastinfoset.stax.events;

import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.events.Namespace;

// Referenced classes of package com.sun.xml.fastinfoset.stax.events:
//            AttributeBase, Util

public class NamespaceBase extends AttributeBase
    implements Namespace
{

    public NamespaceBase(String namespaceURI)
    {
        super("xmlns", "", namespaceURI);
        defaultDeclaration = false;
        setEventType(13);
    }

    public NamespaceBase(String prefix, String namespaceURI)
    {
        super("xmlns", prefix, namespaceURI);
        defaultDeclaration = false;
        setEventType(13);
        if(Util.isEmptyString(prefix))
            defaultDeclaration = true;
    }

    void setPrefix(String prefix)
    {
        if(prefix == null)
            setName(new QName("http://www.w3.org/2000/xmlns/", "", "xmlns"));
        else
            setName(new QName("http://www.w3.org/2000/xmlns/", prefix, "xmlns"));
    }

    public String getPrefix()
    {
        if(defaultDeclaration)
            return "";
        else
            return super.getLocalName();
    }

    void setNamespaceURI(String uri)
    {
        setValue(uri);
    }

    public String getNamespaceURI()
    {
        return getValue();
    }

    public boolean isNamespace()
    {
        return true;
    }

    public boolean isDefaultNamespaceDeclaration()
    {
        return defaultDeclaration;
    }

    static final String DEFAULT_NS_PREFIX = "";
    static final String XML_NS_URI = "http://www.w3.org/XML/1998/namespace";
    static final String XML_NS_PREFIX = "xml";
    static final String XMLNS_ATTRIBUTE_NS_URI = "http://www.w3.org/2000/xmlns/";
    static final String XMLNS_ATTRIBUTE = "xmlns";
    static final String W3C_XML_SCHEMA_NS_URI = "http://www.w3.org/2001/XMLSchema";
    static final String W3C_XML_SCHEMA_INSTANCE_NS_URI = "http://www.w3.org/2001/XMLSchema-instance";
    private boolean defaultDeclaration;
}
