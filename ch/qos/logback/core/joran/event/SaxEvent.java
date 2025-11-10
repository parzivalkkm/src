// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SaxEvent.java

package ch.qos.logback.core.joran.event;

import org.xml.sax.Locator;
import org.xml.sax.helpers.LocatorImpl;

public class SaxEvent
{

    SaxEvent(String namespaceURI, String localName, String qName, Locator locator)
    {
        this.namespaceURI = namespaceURI;
        this.localName = localName;
        this.qName = qName;
        this.locator = new LocatorImpl(locator);
    }

    public String getLocalName()
    {
        return localName;
    }

    public Locator getLocator()
    {
        return locator;
    }

    public String getNamespaceURI()
    {
        return namespaceURI;
    }

    public String getQName()
    {
        return qName;
    }

    public final String namespaceURI;
    public final String localName;
    public final String qName;
    public final Locator locator;
}
