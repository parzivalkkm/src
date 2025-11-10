// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GEXFEdges.java

package org.graphstream.stream.file.gexf;

import java.io.PrintStream;
import java.util.*;
import javax.xml.stream.XMLStreamException;
import org.graphstream.stream.SinkAdapter;

// Referenced classes of package org.graphstream.stream.file.gexf:
//            GEXFEdge, GEXFElement, GEXF, SmartXMLWriter, 
//            GEXFSpells, GEXFAttValues

public class GEXFEdges extends SinkAdapter
    implements GEXFElement
{

    public GEXFEdges(GEXF root)
    {
        this.root = root;
        edges = new HashMap();
        root.addSink(this);
    }

    public void export(SmartXMLWriter stream)
        throws XMLStreamException
    {
        stream.startElement("edges");
        GEXFEdge edge;
        for(Iterator i$ = edges.values().iterator(); i$.hasNext(); edge.export(stream))
            edge = (GEXFEdge)i$.next();

        stream.endElement();
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        GEXFEdge edge = (GEXFEdge)edges.get(edgeId);
        if(edge == null)
        {
            edge = new GEXFEdge(root, edgeId, fromNodeId, toNodeId, directed);
            edges.put(edgeId, edge);
        }
        edge.spells.start();
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        GEXFEdge edge = (GEXFEdge)edges.get(edgeId);
        if(edge == null)
        {
            System.err.printf("edge removed but not added\n", new Object[0]);
            return;
        } else
        {
            edge.spells.end();
            return;
        }
    }

    public void graphCleared(String sourceId, long timeId)
    {
        GEXFEdge edge;
        for(Iterator i$ = edges.values().iterator(); i$.hasNext(); edge.spells.end())
            edge = (GEXFEdge)i$.next();

    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        GEXFEdge edge = (GEXFEdge)edges.get(edgeId);
        if(("ui.label".equals(attribute) || "label".equals(attribute)) && value != null)
            edge.label = value.toString();
        if("weight".equals("attribute") && value != null && (value instanceof Number))
            edge.weight = ((Number)value).doubleValue();
        edge.attvalues.attributeUpdated(root.getEdgeAttribute(attribute), value);
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        edgeAttributeAdded(sourceId, timeId, edgeId, attribute, newValue);
    }

    public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        GEXFEdge edge = (GEXFEdge)edges.get(edgeId);
        edge.attvalues.attributeUpdated(root.getNodeAttribute(attribute), null);
    }

    GEXF root;
    HashMap edges;
}
