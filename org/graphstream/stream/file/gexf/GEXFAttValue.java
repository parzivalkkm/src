// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GEXFAttValue.java

package org.graphstream.stream.file.gexf;

import java.text.Format;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

// Referenced classes of package org.graphstream.stream.file.gexf:
//            GEXFElement, GEXF, SmartXMLWriter

public class GEXFAttValue
    implements GEXFElement
{

    public GEXFAttValue(GEXF root, String forId, String value)
    {
        this.root = root;
        this.forId = forId;
        this.value = value;
        start = root.step;
        end = (0.0D / 0.0D);
    }

    public void export(SmartXMLWriter stream)
        throws XMLStreamException
    {
        stream.startElement("attvalue");
        stream.stream.writeAttribute("for", forId);
        stream.stream.writeAttribute("value", value);
        if(Double.isNaN(end))
            end = root.step;
        if(root.isExtensionEnable(GEXFElement.Extension.DYNAMICS))
        {
            stream.stream.writeAttribute("start", root.getTimeFormat().format.format(Double.valueOf(start)));
            stream.stream.writeAttribute("end", root.getTimeFormat().format.format(Double.valueOf(end)));
        }
        stream.endElement();
    }

    GEXF root;
    String forId;
    String value;
    double start;
    double end;
}
