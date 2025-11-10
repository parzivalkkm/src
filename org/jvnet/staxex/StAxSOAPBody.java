// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAxSOAPBody.java

package org.jvnet.staxex;

import javax.xml.namespace.QName;
import javax.xml.stream.*;

public interface StAxSOAPBody
{
    public static interface Payload
    {

        public abstract QName getPayloadQName();

        public abstract XMLStreamReader readPayload()
            throws XMLStreamException;

        public abstract void writePayloadTo(XMLStreamWriter xmlstreamwriter)
            throws XMLStreamException;

        public abstract String getPayloadAttributeValue(String s)
            throws XMLStreamException;

        public abstract String getPayloadAttributeValue(QName qname)
            throws XMLStreamException;

        public abstract void materialize()
            throws XMLStreamException;
    }


    public abstract void setPayload(Payload payload)
        throws XMLStreamException;

    public abstract Payload getPayload()
        throws XMLStreamException;

    public abstract boolean hasStaxPayload();
}
