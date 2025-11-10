// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GEXFNode.java

package org.graphstream.stream.file.gexf;

import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

// Referenced classes of package org.graphstream.stream.file.gexf:
//            GEXFSpells, GEXFAttValues, GEXFElement, SmartXMLWriter, 
//            GEXF

public class GEXFNode
    implements GEXFElement
{

    public GEXFNode(GEXF root, String id)
    {
        this.root = root;
        this.id = id;
        label = id;
        spells = new GEXFSpells(root);
        attvalues = new GEXFAttValues(root);
        position = false;
    }

    public void export(SmartXMLWriter stream)
        throws XMLStreamException
    {
        stream.startElement("node");
        stream.stream.writeAttribute("id", id);
        stream.stream.writeAttribute("label", label);
        if(position && root.isExtensionEnable(GEXFElement.Extension.VIZ))
        {
            stream.startElement("viz:position");
            stream.stream.writeAttribute("x", Float.toString(x));
            stream.stream.writeAttribute("y", Float.toString(y));
            stream.stream.writeAttribute("z", Float.toString(z));
            stream.endElement();
        }
        attvalues.export(stream);
        if(root.isExtensionEnable(GEXFElement.Extension.DYNAMICS))
            spells.export(stream);
        stream.endElement();
    }

    GEXF root;
    String id;
    String label;
    GEXFAttValues attvalues;
    GEXFSpells spells;
    float x;
    float y;
    float z;
    boolean position;
}
