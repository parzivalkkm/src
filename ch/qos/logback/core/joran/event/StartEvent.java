// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StartEvent.java

package ch.qos.logback.core.joran.event;

import ch.qos.logback.core.joran.spi.ElementPath;
import org.xml.sax.Attributes;
import org.xml.sax.Locator;
import org.xml.sax.helpers.AttributesImpl;

// Referenced classes of package ch.qos.logback.core.joran.event:
//            SaxEvent

public class StartEvent extends SaxEvent
{

    StartEvent(ElementPath elementPath, String namespaceURI, String localName, String qName, Attributes attributes, Locator locator)
    {
        super(namespaceURI, localName, qName, locator);
        this.attributes = new AttributesImpl(attributes);
        this.elementPath = elementPath;
    }

    public Attributes getAttributes()
    {
        return attributes;
    }

    public String toString()
    {
        StringBuilder b = new StringBuilder("StartEvent(");
        b.append(getQName());
        if(attributes != null)
        {
            for(int i = 0; i < attributes.getLength(); i++)
            {
                b.append(' ');
                b.append(attributes.getLocalName(i)).append("=\"").append(attributes.getValue(i)).append("\"");
            }

        }
        b.append(")  [");
        b.append(locator.getLineNumber());
        b.append(",");
        b.append(locator.getColumnNumber());
        b.append("]");
        return b.toString();
    }

    public final Attributes attributes;
    public final ElementPath elementPath;
}
