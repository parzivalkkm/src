// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GEXFNodes.java

package org.graphstream.stream.file.gexf;

import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.*;
import javax.xml.stream.XMLStreamException;
import org.graphstream.stream.SinkAdapter;

// Referenced classes of package org.graphstream.stream.file.gexf:
//            GEXFNode, GEXFElement, GEXF, SmartXMLWriter, 
//            GEXFSpells, GEXFAttValues

public class GEXFNodes extends SinkAdapter
    implements GEXFElement
{

    public GEXFNodes(GEXF root)
    {
        this.root = root;
        nodes = new HashMap();
        root.addSink(this);
    }

    private float[] convertToXYZ(Object value)
    {
        if(value == null || !value.getClass().isArray())
            return null;
        float xyz[] = new float[Array.getLength(value)];
        for(int i = 0; i < xyz.length; i++)
        {
            Object o = Array.get(value, i);
            if(o instanceof Number)
                xyz[i] = ((Number)o).floatValue();
            else
                return null;
        }

        return xyz;
    }

    public void export(SmartXMLWriter stream)
        throws XMLStreamException
    {
        stream.startElement("nodes");
        GEXFNode node;
        for(Iterator i$ = nodes.values().iterator(); i$.hasNext(); node.export(stream))
            node = (GEXFNode)i$.next();

        stream.endElement();
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        GEXFNode node = (GEXFNode)nodes.get(nodeId);
        if(node == null)
        {
            node = new GEXFNode(root, nodeId);
            nodes.put(nodeId, node);
        }
        node.spells.start();
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        GEXFNode node = (GEXFNode)nodes.get(nodeId);
        if(node == null)
        {
            System.err.printf("node removed but not added\n", new Object[0]);
            return;
        } else
        {
            node.spells.end();
            return;
        }
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        GEXFNode node = (GEXFNode)nodes.get(nodeId);
        if(("ui.label".equals(attribute) || "label".equals(attribute)) && value != null)
            node.label = value.toString();
        if("xyz".equals(attribute))
        {
            float xyz[] = convertToXYZ(value);
            switch(xyz.length)
            {
            default:
                node.z = xyz[2];
                // fall through

            case 2: // '\002'
                node.y = xyz[1];
                // fall through

            case 1: // '\001'
                node.x = xyz[0];
                // fall through

            case 0: // '\0'
                node.position = true;
                break;
            }
        }
        node.attvalues.attributeUpdated(root.getNodeAttribute(attribute), value);
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        nodeAttributeAdded(sourceId, timeId, nodeId, attribute, newValue);
    }

    public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        GEXFNode node = (GEXFNode)nodes.get(nodeId);
        node.attvalues.attributeUpdated(root.getNodeAttribute(attribute), null);
    }

    public void graphCleared(String sourceId, long timeId)
    {
        GEXFNode node;
        for(Iterator i$ = nodes.values().iterator(); i$.hasNext(); node.spells.end())
            node = (GEXFNode)i$.next();

    }

    GEXF root;
    HashMap nodes;
}
