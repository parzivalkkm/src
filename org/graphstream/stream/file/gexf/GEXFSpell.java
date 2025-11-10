// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GEXFSpell.java

package org.graphstream.stream.file.gexf;

import java.text.Format;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

// Referenced classes of package org.graphstream.stream.file.gexf:
//            GEXFElement, SmartXMLWriter, GEXF

public class GEXFSpell
    implements GEXFElement
{

    public GEXFSpell(GEXF root)
    {
        this.root = root;
        closed = false;
    }

    public void export(SmartXMLWriter stream)
        throws XMLStreamException
    {
        stream.startElement("spell");
        stream.stream.writeAttribute("start", root.getTimeFormat().format.format(Double.valueOf(start)));
        stream.stream.writeAttribute("end", root.getTimeFormat().format.format(Double.valueOf(closed ? end : root.step)));
        stream.endElement();
    }

    GEXF root;
    boolean startOpen;
    boolean endOpen;
    double start;
    double end;
    boolean closed;
}
