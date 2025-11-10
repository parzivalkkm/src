// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Bridge.java

package com.sun.xml.bind.api;

import com.sun.istack.Pool;
import com.sun.xml.bind.v2.runtime.BridgeContextImpl;
import com.sun.xml.bind.v2.runtime.JAXBContextImpl;
import java.io.InputStream;
import java.io.OutputStream;
import javax.xml.bind.*;
import javax.xml.bind.attachment.AttachmentMarshaller;
import javax.xml.bind.attachment.AttachmentUnmarshaller;
import javax.xml.namespace.NamespaceContext;
import javax.xml.stream.XMLStreamReader;
import javax.xml.stream.XMLStreamWriter;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import org.w3c.dom.Node;
import org.xml.sax.ContentHandler;

// Referenced classes of package com.sun.xml.bind.api:
//            JAXBRIContext, BridgeContext, TypeReference

public abstract class Bridge
{

    protected Bridge(JAXBContextImpl context)
    {
        this.context = context;
    }

    public JAXBRIContext getContext()
    {
        return context;
    }

    public final void marshal(Object object, XMLStreamWriter output)
        throws JAXBException
    {
        marshal(object, output, ((AttachmentMarshaller) (null)));
    }

    public final void marshal(Object object, XMLStreamWriter output, AttachmentMarshaller am)
        throws JAXBException
    {
        Marshaller m = (Marshaller)context.marshallerPool.take();
        m.setAttachmentMarshaller(am);
        marshal(m, object, output);
        m.setAttachmentMarshaller(null);
        context.marshallerPool.recycle(m);
    }

    public final void marshal(BridgeContext context, Object object, XMLStreamWriter output)
        throws JAXBException
    {
        marshal(((Marshaller) (((BridgeContextImpl)context).marshaller)), object, output);
    }

    public abstract void marshal(Marshaller marshaller, Object obj, XMLStreamWriter xmlstreamwriter)
        throws JAXBException;

    public void marshal(Object object, OutputStream output, NamespaceContext nsContext)
        throws JAXBException
    {
        marshal(object, output, nsContext, ((AttachmentMarshaller) (null)));
    }

    public void marshal(Object object, OutputStream output, NamespaceContext nsContext, AttachmentMarshaller am)
        throws JAXBException
    {
        Marshaller m = (Marshaller)context.marshallerPool.take();
        m.setAttachmentMarshaller(am);
        marshal(m, object, output, nsContext);
        m.setAttachmentMarshaller(null);
        context.marshallerPool.recycle(m);
    }

    public final void marshal(BridgeContext context, Object object, OutputStream output, NamespaceContext nsContext)
        throws JAXBException
    {
        marshal(((Marshaller) (((BridgeContextImpl)context).marshaller)), object, output, nsContext);
    }

    public abstract void marshal(Marshaller marshaller, Object obj, OutputStream outputstream, NamespaceContext namespacecontext)
        throws JAXBException;

    public final void marshal(Object object, Node output)
        throws JAXBException
    {
        Marshaller m = (Marshaller)context.marshallerPool.take();
        marshal(m, object, output);
        context.marshallerPool.recycle(m);
    }

    public final void marshal(BridgeContext context, Object object, Node output)
        throws JAXBException
    {
        marshal(((Marshaller) (((BridgeContextImpl)context).marshaller)), object, output);
    }

    public abstract void marshal(Marshaller marshaller, Object obj, Node node)
        throws JAXBException;

    public final void marshal(Object object, ContentHandler contentHandler)
        throws JAXBException
    {
        marshal(object, contentHandler, ((AttachmentMarshaller) (null)));
    }

    public final void marshal(Object object, ContentHandler contentHandler, AttachmentMarshaller am)
        throws JAXBException
    {
        Marshaller m = (Marshaller)context.marshallerPool.take();
        m.setAttachmentMarshaller(am);
        marshal(m, object, contentHandler);
        m.setAttachmentMarshaller(null);
        context.marshallerPool.recycle(m);
    }

    public final void marshal(BridgeContext context, Object object, ContentHandler contentHandler)
        throws JAXBException
    {
        marshal(((Marshaller) (((BridgeContextImpl)context).marshaller)), object, contentHandler);
    }

    public abstract void marshal(Marshaller marshaller, Object obj, ContentHandler contenthandler)
        throws JAXBException;

    public final void marshal(Object object, Result result)
        throws JAXBException
    {
        Marshaller m = (Marshaller)context.marshallerPool.take();
        marshal(m, object, result);
        context.marshallerPool.recycle(m);
    }

    public final void marshal(BridgeContext context, Object object, Result result)
        throws JAXBException
    {
        marshal(((Marshaller) (((BridgeContextImpl)context).marshaller)), object, result);
    }

    public abstract void marshal(Marshaller marshaller, Object obj, Result result)
        throws JAXBException;

    private Object exit(Object r, Unmarshaller u)
    {
        u.setAttachmentUnmarshaller(null);
        context.unmarshallerPool.recycle(u);
        return r;
    }

    public final Object unmarshal(XMLStreamReader in)
        throws JAXBException
    {
        return unmarshal(in, ((AttachmentUnmarshaller) (null)));
    }

    public final Object unmarshal(XMLStreamReader in, AttachmentUnmarshaller au)
        throws JAXBException
    {
        Unmarshaller u = (Unmarshaller)context.unmarshallerPool.take();
        u.setAttachmentUnmarshaller(au);
        return exit(unmarshal(u, in), u);
    }

    public final Object unmarshal(BridgeContext context, XMLStreamReader in)
        throws JAXBException
    {
        return unmarshal(((Unmarshaller) (((BridgeContextImpl)context).unmarshaller)), in);
    }

    public abstract Object unmarshal(Unmarshaller unmarshaller, XMLStreamReader xmlstreamreader)
        throws JAXBException;

    public final Object unmarshal(Source in)
        throws JAXBException
    {
        return unmarshal(in, ((AttachmentUnmarshaller) (null)));
    }

    public final Object unmarshal(Source in, AttachmentUnmarshaller au)
        throws JAXBException
    {
        Unmarshaller u = (Unmarshaller)context.unmarshallerPool.take();
        u.setAttachmentUnmarshaller(au);
        return exit(unmarshal(u, in), u);
    }

    public final Object unmarshal(BridgeContext context, Source in)
        throws JAXBException
    {
        return unmarshal(((Unmarshaller) (((BridgeContextImpl)context).unmarshaller)), in);
    }

    public abstract Object unmarshal(Unmarshaller unmarshaller, Source source)
        throws JAXBException;

    public final Object unmarshal(InputStream in)
        throws JAXBException
    {
        Unmarshaller u = (Unmarshaller)context.unmarshallerPool.take();
        return exit(unmarshal(u, in), u);
    }

    public final Object unmarshal(BridgeContext context, InputStream in)
        throws JAXBException
    {
        return unmarshal(((Unmarshaller) (((BridgeContextImpl)context).unmarshaller)), in);
    }

    public abstract Object unmarshal(Unmarshaller unmarshaller, InputStream inputstream)
        throws JAXBException;

    public final Object unmarshal(Node n)
        throws JAXBException
    {
        return unmarshal(n, ((AttachmentUnmarshaller) (null)));
    }

    public final Object unmarshal(Node n, AttachmentUnmarshaller au)
        throws JAXBException
    {
        Unmarshaller u = (Unmarshaller)context.unmarshallerPool.take();
        u.setAttachmentUnmarshaller(au);
        return exit(unmarshal(u, n), u);
    }

    public final Object unmarshal(BridgeContext context, Node n)
        throws JAXBException
    {
        return unmarshal(((Unmarshaller) (((BridgeContextImpl)context).unmarshaller)), n);
    }

    public abstract Object unmarshal(Unmarshaller unmarshaller, Node node)
        throws JAXBException;

    public abstract TypeReference getTypeReference();

    protected final JAXBContextImpl context;
}
