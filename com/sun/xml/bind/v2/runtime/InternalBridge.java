// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InternalBridge.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.api.Bridge;
import com.sun.xml.bind.api.JAXBRIContext;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            JAXBContextImpl, XMLSerializer

abstract class InternalBridge extends Bridge
{

    protected InternalBridge(JAXBContextImpl context)
    {
        super(context);
    }

    public JAXBContextImpl getContext()
    {
        return context;
    }

    abstract void marshal(Object obj, XMLSerializer xmlserializer)
        throws IOException, SAXException, XMLStreamException;

    public volatile JAXBRIContext getContext()
    {
        return getContext();
    }
}
