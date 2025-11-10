// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BridgeAdapter.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.api.TypeReference;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallerImpl;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext;
import java.io.*;
import javax.xml.bind.*;
import javax.xml.bind.annotation.adapters.XmlAdapter;
import javax.xml.namespace.NamespaceContext;
import javax.xml.stream.*;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import org.w3c.dom.Node;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            InternalBridge, MarshallerImpl, XMLSerializer

final class BridgeAdapter extends InternalBridge
{

    public BridgeAdapter(InternalBridge core, Class adapter)
    {
        super(core.getContext());
        this.core = core;
        this.adapter = adapter;
    }

    public void marshal(Marshaller m, Object inMemory, XMLStreamWriter output)
        throws JAXBException
    {
        core.marshal(m, adaptM(m, inMemory), output);
    }

    public void marshal(Marshaller m, Object inMemory, OutputStream output, NamespaceContext nsc)
        throws JAXBException
    {
        core.marshal(m, adaptM(m, inMemory), output, nsc);
    }

    public void marshal(Marshaller m, Object inMemory, Node output)
        throws JAXBException
    {
        core.marshal(m, adaptM(m, inMemory), output);
    }

    public void marshal(Marshaller context, Object inMemory, ContentHandler contentHandler)
        throws JAXBException
    {
        core.marshal(context, adaptM(context, inMemory), contentHandler);
    }

    public void marshal(Marshaller context, Object inMemory, Result result)
        throws JAXBException
    {
        core.marshal(context, adaptM(context, inMemory), result);
    }

    private Object adaptM(Marshaller m, Object v)
        throws JAXBException
    {
        XMLSerializer serializer;
        serializer = ((MarshallerImpl)m).serializer;
        serializer.pushCoordinator();
        Object obj = _adaptM(serializer, v);
        serializer.popCoordinator();
        return obj;
        Exception exception;
        exception;
        serializer.popCoordinator();
        throw exception;
    }

    private Object _adaptM(XMLSerializer serializer, Object v)
        throws MarshalException
    {
        XmlAdapter a = serializer.getAdapter(adapter);
        try
        {
            return a.marshal(v);
        }
        catch(Exception e)
        {
            serializer.handleError(e, v, null);
            throw new MarshalException(e);
        }
    }

    public Object unmarshal(Unmarshaller u, XMLStreamReader in)
        throws JAXBException
    {
        return adaptU(u, core.unmarshal(u, in));
    }

    public Object unmarshal(Unmarshaller u, Source in)
        throws JAXBException
    {
        return adaptU(u, core.unmarshal(u, in));
    }

    public Object unmarshal(Unmarshaller u, InputStream in)
        throws JAXBException
    {
        return adaptU(u, core.unmarshal(u, in));
    }

    public Object unmarshal(Unmarshaller u, Node n)
        throws JAXBException
    {
        return adaptU(u, core.unmarshal(u, n));
    }

    public TypeReference getTypeReference()
    {
        return core.getTypeReference();
    }

    private Object adaptU(Unmarshaller _u, Object v)
        throws JAXBException
    {
        UnmarshallerImpl u;
        XmlAdapter a;
        u = (UnmarshallerImpl)_u;
        a = u.coordinator.getAdapter(adapter);
        u.coordinator.pushCoordinator();
        Object obj;
        try
        {
            obj = a.unmarshal(v);
        }
        catch(Exception e)
        {
            throw new UnmarshalException(e);
        }
        u.coordinator.popCoordinator();
        return obj;
        Exception exception;
        exception;
        u.coordinator.popCoordinator();
        throw exception;
    }

    void marshal(Object o, XMLSerializer out)
        throws IOException, SAXException, XMLStreamException
    {
        try
        {
            core.marshal(_adaptM(XMLSerializer.getInstance(), o), out);
        }
        catch(MarshalException marshalexception) { }
    }

    private final InternalBridge core;
    private final Class adapter;
}
