// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GEXFAttribute.java

package org.graphstream.stream.file.gexf;

import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

// Referenced classes of package org.graphstream.stream.file.gexf:
//            GEXFElement, GEXF, SmartXMLWriter

public class GEXFAttribute
    implements GEXFElement
{

    public GEXFAttribute(GEXF root, String key, GEXFElement.AttrType type)
    {
        this.root = root;
        id = root.getNewAttributeIndex();
        title = key;
        this.type = type;
        defaultValue = null;
        options = null;
    }

    public void export(SmartXMLWriter stream)
        throws XMLStreamException
    {
        stream.startElement("attribute");
        stream.stream.writeAttribute("id", Integer.toString(id));
        stream.stream.writeAttribute("type", type.qname);
        if(title != null)
            stream.stream.writeAttribute("title", title);
        if(defaultValue != null)
            stream.leafWithText("default", defaultValue);
        if(options != null)
            stream.leafWithText("options", options);
        stream.endElement();
    }

    GEXF root;
    int id;
    String title;
    GEXFElement.AttrType type;
    String defaultValue;
    String options;
}
