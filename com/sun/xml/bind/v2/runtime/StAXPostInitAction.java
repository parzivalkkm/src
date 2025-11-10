// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAXPostInitAction.java

package com.sun.xml.bind.v2.runtime;

import javax.xml.namespace.NamespaceContext;
import javax.xml.stream.XMLEventWriter;
import javax.xml.stream.XMLStreamWriter;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            XMLSerializer, JAXBContextImpl, NameList

final class StAXPostInitAction
    implements Runnable
{

    StAXPostInitAction(XMLStreamWriter xsw, XMLSerializer serializer)
    {
        this.xsw = xsw;
        xew = null;
        nsc = null;
        this.serializer = serializer;
    }

    StAXPostInitAction(XMLEventWriter xew, XMLSerializer serializer)
    {
        xsw = null;
        this.xew = xew;
        nsc = null;
        this.serializer = serializer;
    }

    StAXPostInitAction(NamespaceContext nsc, XMLSerializer serializer)
    {
        xsw = null;
        xew = null;
        this.nsc = nsc;
        this.serializer = serializer;
    }

    public void run()
    {
        NamespaceContext ns = nsc;
        if(xsw != null)
            ns = xsw.getNamespaceContext();
        if(xew != null)
            ns = xew.getNamespaceContext();
        if(ns == null)
            return;
        String as[] = serializer.grammar.nameList.namespaceURIs;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String nsUri = as[j];
            String p = ns.getPrefix(nsUri);
            if(p != null)
                serializer.addInscopeBinding(nsUri, p);
        }

    }

    private final XMLStreamWriter xsw;
    private final XMLEventWriter xew;
    private final NamespaceContext nsc;
    private final XMLSerializer serializer;
}
