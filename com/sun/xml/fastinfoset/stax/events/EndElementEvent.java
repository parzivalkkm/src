// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EndElementEvent.java

package com.sun.xml.fastinfoset.stax.events;

import java.util.*;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.events.EndElement;
import javax.xml.stream.events.Namespace;

// Referenced classes of package com.sun.xml.fastinfoset.stax.events:
//            EventBase, EmptyIterator

public class EndElementEvent extends EventBase
    implements EndElement
{

    public void reset()
    {
        if(_namespaces != null)
            _namespaces.clear();
    }

    public EndElementEvent()
    {
        _namespaces = null;
        setEventType(2);
    }

    public EndElementEvent(String prefix, String namespaceURI, String localpart)
    {
        _namespaces = null;
        _qname = getQName(namespaceURI, localpart, prefix);
        setEventType(2);
    }

    public EndElementEvent(QName qname)
    {
        _namespaces = null;
        _qname = qname;
        setEventType(2);
    }

    public QName getName()
    {
        return _qname;
    }

    public void setName(QName qname)
    {
        _qname = qname;
    }

    public Iterator getNamespaces()
    {
        if(_namespaces != null)
            return _namespaces.iterator();
        else
            return EmptyIterator.getInstance();
    }

    public void addNamespace(Namespace namespace)
    {
        if(_namespaces == null)
            _namespaces = new ArrayList();
        _namespaces.add(namespace);
    }

    public String toString()
    {
        StringBuffer sb = new StringBuffer();
        sb.append("</").append(nameAsString());
        for(Iterator namespaces = getNamespaces(); namespaces.hasNext(); sb.append(" ").append(namespaces.next().toString()));
        sb.append(">");
        return sb.toString();
    }

    private String nameAsString()
    {
        if("".equals(_qname.getNamespaceURI()))
            return _qname.getLocalPart();
        if(_qname.getPrefix() != null)
            return (new StringBuilder()).append("['").append(_qname.getNamespaceURI()).append("']:").append(_qname.getPrefix()).append(":").append(_qname.getLocalPart()).toString();
        else
            return (new StringBuilder()).append("['").append(_qname.getNamespaceURI()).append("']:").append(_qname.getLocalPart()).toString();
    }

    private QName getQName(String uri, String localPart, String prefix)
    {
        QName qn = null;
        if(prefix != null && uri != null)
            qn = new QName(uri, localPart, prefix);
        else
        if(prefix == null && uri != null)
            qn = new QName(uri, localPart);
        else
        if(prefix == null && uri == null)
            qn = new QName(localPart);
        return qn;
    }

    List _namespaces;
    QName _qname;
}
