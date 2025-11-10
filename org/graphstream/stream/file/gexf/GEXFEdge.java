// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GEXFEdge.java

package org.graphstream.stream.file.gexf;

import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

// Referenced classes of package org.graphstream.stream.file.gexf:
//            GEXFSpells, GEXFAttValues, GEXFElement, SmartXMLWriter, 
//            GEXF

public class GEXFEdge
    implements GEXFElement
{

    public GEXFEdge(GEXF root, String id, String source, String target, boolean directed)
    {
        weight = (0.0D / 0.0D);
        this.root = root;
        this.id = id;
        label = id;
        this.source = source;
        this.target = target;
        this.directed = directed;
        spells = new GEXFSpells(root);
        attvalues = new GEXFAttValues(root);
    }

    public void export(SmartXMLWriter stream)
        throws XMLStreamException
    {
        stream.startElement("edge");
        stream.stream.writeAttribute("id", id);
        stream.stream.writeAttribute("label", label);
        stream.stream.writeAttribute("source", source);
        stream.stream.writeAttribute("target", target);
        stream.stream.writeAttribute("type", directed ? "directed" : "undirected");
        if(!Double.isNaN(weight))
            stream.stream.writeAttribute("weight", Double.toString(weight));
        if(root.isExtensionEnable(GEXFElement.Extension.DYNAMICS))
            spells.export(stream);
        attvalues.export(stream);
        stream.endElement();
    }

    GEXF root;
    String id;
    String label;
    String source;
    String target;
    boolean directed;
    double weight;
    GEXFAttValues attvalues;
    GEXFSpells spells;
}
