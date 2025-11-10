// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GEXFGraph.java

package org.graphstream.stream.file.gexf;

import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

// Referenced classes of package org.graphstream.stream.file.gexf:
//            GEXFAttributes, GEXFNodes, GEXFEdges, GEXFElement, 
//            GEXF, SmartXMLWriter

public class GEXFGraph
    implements GEXFElement
{

    public GEXFGraph(GEXF root)
    {
        this(root, GEXFElement.Mode.DYNAMIC);
    }

    public GEXFGraph(GEXF root, GEXFElement.Mode mode)
    {
        this.root = root;
        defaultEdgeType = GEXFElement.DefaultEdgeType.UNDIRECTED;
        idType = GEXFElement.IDType.STRING;
        this.mode = mode;
        nodesAttributes = new GEXFAttributes(root, GEXFElement.ClassType.NODE);
        edgesAttributes = new GEXFAttributes(root, GEXFElement.ClassType.EDGE);
        nodes = new GEXFNodes(root);
        edges = new GEXFEdges(root);
    }

    public void export(SmartXMLWriter stream)
        throws XMLStreamException
    {
        GEXFElement.Mode realMode = mode;
        if(!root.isExtensionEnable(GEXFElement.Extension.DYNAMICS))
            realMode = GEXFElement.Mode.STATIC;
        stream.startElement("graph");
        stream.stream.writeAttribute("idtype", idType.qname);
        stream.stream.writeAttribute("mode", realMode.qname);
        stream.stream.writeAttribute("defaultedgetype", defaultEdgeType.qname);
        if(root.isExtensionEnable(GEXFElement.Extension.DYNAMICS))
            stream.stream.writeAttribute("timeformat", root.getTimeFormat().qname);
        nodesAttributes.export(stream);
        edgesAttributes.export(stream);
        nodes.export(stream);
        edges.export(stream);
        stream.endElement();
    }

    GEXF root;
    GEXFElement.DefaultEdgeType defaultEdgeType;
    GEXFElement.IDType idType;
    GEXFElement.Mode mode;
    GEXFAttributes nodesAttributes;
    GEXFAttributes edgesAttributes;
    GEXFElement nodes;
    GEXFElement edges;
}
