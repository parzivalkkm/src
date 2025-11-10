// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StartElementEvent.java

package com.sun.xml.fastinfoset.stax.events;

import java.util.*;
import javax.xml.namespace.NamespaceContext;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.events.*;

// Referenced classes of package com.sun.xml.fastinfoset.stax.events:
//            EventBase, ReadIterator, EmptyIterator

public class StartElementEvent extends EventBase
    implements StartElement
{

    public void reset()
    {
        if(_attributes != null)
            _attributes.clear();
        if(_namespaces != null)
            _namespaces.clear();
        if(_context != null)
            _context = null;
    }

    public StartElementEvent()
    {
        _context = null;
        init();
    }

    public StartElementEvent(String prefix, String uri, String localpart)
    {
        _context = null;
        init();
        if(uri == null)
            uri = "";
        if(prefix == null)
            prefix = "";
        _qname = new QName(uri, localpart, prefix);
        setEventType(1);
    }

    public StartElementEvent(QName qname)
    {
        _context = null;
        init();
        _qname = qname;
    }

    public StartElementEvent(StartElement startelement)
    {
        this(startelement.getName());
        addAttributes(startelement.getAttributes());
        addNamespaces(startelement.getNamespaces());
    }

    protected void init()
    {
        setEventType(1);
        _attributes = new HashMap();
        _namespaces = new ArrayList();
    }

    public QName getName()
    {
        return _qname;
    }

    public Iterator getAttributes()
    {
        if(_attributes != null)
        {
            Collection coll = _attributes.values();
            return new ReadIterator(coll.iterator());
        } else
        {
            return EmptyIterator.getInstance();
        }
    }

    public Iterator getNamespaces()
    {
        if(_namespaces != null)
            return new ReadIterator(_namespaces.iterator());
        else
            return EmptyIterator.getInstance();
    }

    public Attribute getAttributeByName(QName qname)
    {
        if(qname == null)
            return null;
        else
            return (Attribute)_attributes.get(qname);
    }

    public NamespaceContext getNamespaceContext()
    {
        return _context;
    }

    public void setName(QName qname)
    {
        _qname = qname;
    }

    public String getNamespace()
    {
        return _qname.getNamespaceURI();
    }

    public String getNamespaceURI(String prefix)
    {
        if(getNamespace() != null)
            return getNamespace();
        if(_context != null)
            return _context.getNamespaceURI(prefix);
        else
            return null;
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder(64);
        sb.append('<').append(nameAsString());
        if(_attributes != null)
        {
            Iterator it = getAttributes();
            Attribute attr = null;
            for(; it.hasNext(); sb.append(' ').append(attr.toString()))
                attr = (Attribute)it.next();

        }
        if(_namespaces != null)
        {
            Iterator it = _namespaces.iterator();
            Namespace attr = null;
            for(; it.hasNext(); sb.append(' ').append(attr.toString()))
                attr = (Namespace)it.next();

        }
        sb.append('>');
        return sb.toString();
    }

    public String nameAsString()
    {
        if("".equals(_qname.getNamespaceURI()))
            return _qname.getLocalPart();
        if(_qname.getPrefix() != null)
            return (new StringBuilder()).append("['").append(_qname.getNamespaceURI()).append("']:").append(_qname.getPrefix()).append(":").append(_qname.getLocalPart()).toString();
        else
            return (new StringBuilder()).append("['").append(_qname.getNamespaceURI()).append("']:").append(_qname.getLocalPart()).toString();
    }

    public void setNamespaceContext(NamespaceContext context)
    {
        _context = context;
    }

    public void addAttribute(Attribute attr)
    {
        _attributes.put(attr.getName(), attr);
    }

    public void addAttributes(Iterator attrs)
    {
        if(attrs != null)
        {
            Attribute attr;
            for(; attrs.hasNext(); _attributes.put(attr.getName(), attr))
                attr = (Attribute)attrs.next();

        }
    }

    public void addNamespace(Namespace namespace)
    {
        if(namespace != null)
            _namespaces.add(namespace);
    }

    public void addNamespaces(Iterator namespaces)
    {
        if(namespaces != null)
        {
            Namespace namespace;
            for(; namespaces.hasNext(); _namespaces.add(namespace))
                namespace = (Namespace)namespaces.next();

        }
    }

    private Map _attributes;
    private List _namespaces;
    private NamespaceContext _context;
    private QName _qname;
}
