// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AttributeBase.java

package com.sun.xml.fastinfoset.stax.events;

import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.events.Attribute;

// Referenced classes of package com.sun.xml.fastinfoset.stax.events:
//            EventBase, Util

public class AttributeBase extends EventBase
    implements Attribute
{

    public AttributeBase()
    {
        super(10);
        _attributeType = null;
        _specified = false;
    }

    public AttributeBase(String name, String value)
    {
        super(10);
        _attributeType = null;
        _specified = false;
        _QName = new QName(name);
        _value = value;
    }

    public AttributeBase(QName qname, String value)
    {
        _attributeType = null;
        _specified = false;
        _QName = qname;
        _value = value;
    }

    public AttributeBase(String prefix, String localName, String value)
    {
        this(prefix, null, localName, value, null);
    }

    public AttributeBase(String prefix, String namespaceURI, String localName, String value, String attributeType)
    {
        _attributeType = null;
        _specified = false;
        if(prefix == null)
            prefix = "";
        _QName = new QName(namespaceURI, localName, prefix);
        _value = value;
        _attributeType = attributeType != null ? attributeType : "CDATA";
    }

    public void setName(QName name)
    {
        _QName = name;
    }

    public QName getName()
    {
        return _QName;
    }

    public void setValue(String value)
    {
        _value = value;
    }

    public String getLocalName()
    {
        return _QName.getLocalPart();
    }

    public String getValue()
    {
        return _value;
    }

    public void setAttributeType(String attributeType)
    {
        _attributeType = attributeType;
    }

    public String getDTDType()
    {
        return _attributeType;
    }

    public boolean isSpecified()
    {
        return _specified;
    }

    public void setSpecified(boolean isSpecified)
    {
        _specified = isSpecified;
    }

    public String toString()
    {
        String prefix = _QName.getPrefix();
        if(!Util.isEmptyString(prefix))
            return (new StringBuilder()).append(prefix).append(":").append(_QName.getLocalPart()).append("='").append(_value).append("'").toString();
        else
            return (new StringBuilder()).append(_QName.getLocalPart()).append("='").append(_value).append("'").toString();
    }

    private QName _QName;
    private String _value;
    private String _attributeType;
    private boolean _specified;
}
