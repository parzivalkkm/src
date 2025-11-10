// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSinkGraphML.java

package org.graphstream.stream.file;

import java.io.IOException;
import java.io.Writer;
import java.util.*;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.stream.file:
//            FileSinkBase

public class FileSinkGraphML extends FileSinkBase
{

    public FileSinkGraphML()
    {
    }

    protected void outputEndOfFile()
        throws IOException
    {
        print("</graphml>\n", new Object[0]);
    }

    protected void outputHeader()
        throws IOException
    {
        print("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n", new Object[0]);
        print("<graphml xmlns=\"http://graphml.graphdrawing.org/xmlns\"\n", new Object[0]);
        print("\t xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\n", new Object[0]);
        print("\t xsi:schemaLocation=\"http://graphml.graphdrawing.org/xmlns\n", new Object[0]);
        print("\t   http://graphml.graphdrawing.org/xmlns/1.0/graphml.xsd\">\n", new Object[0]);
    }

    private transient void print(String format, Object args[])
        throws IOException
    {
        output.write(String.format(format, args));
    }

    protected void exportGraph(Graph g)
    {
        try
        {
            int attribute = 0;
            HashMap nodeAttributes = new HashMap();
            HashMap edgeAttributes = new HashMap();
            for(Iterator i$ = g.getEachNode().iterator(); i$.hasNext();)
            {
                Node n = (Node)i$.next();
                Iterator i$ = n.getAttributeKeySet().iterator();
                while(i$.hasNext()) 
                {
                    String k = (String)i$.next();
                    if(!nodeAttributes.containsKey(k))
                    {
                        Object value = n.getAttribute(k);
                        if(value != null)
                        {
                            String id = String.format("attr%04X", new Object[] {
                                Integer.valueOf(attribute++)
                            });
                            String type;
                            if(value instanceof Boolean)
                                type = "boolean";
                            else
                            if(value instanceof Long)
                                type = "long";
                            else
                            if(value instanceof Integer)
                                type = "int";
                            else
                            if(value instanceof Double)
                                type = "double";
                            else
                            if(value instanceof Float)
                                type = "float";
                            else
                                type = "string";
                            nodeAttributes.put(k, id);
                            print("\t<key id=\"%s\" for=\"node\" attr.name=\"%s\" attr.type=\"%s\"/>\n", new Object[] {
                                id, k, type
                            });
                        }
                    }
                }
            }

            for(Iterator i$ = g.getEachEdge().iterator(); i$.hasNext();)
            {
                Edge n = (Edge)i$.next();
                Iterator i$ = n.getAttributeKeySet().iterator();
                while(i$.hasNext()) 
                {
                    String k = (String)i$.next();
                    if(!edgeAttributes.containsKey(k))
                    {
                        Object value = n.getAttribute(k);
                        if(value != null)
                        {
                            String id = String.format("attr%04X", new Object[] {
                                Integer.valueOf(attribute++)
                            });
                            String type;
                            if(value instanceof Boolean)
                                type = "boolean";
                            else
                            if(value instanceof Long)
                                type = "long";
                            else
                            if(value instanceof Integer)
                                type = "int";
                            else
                            if(value instanceof Double)
                                type = "double";
                            else
                            if(value instanceof Float)
                                type = "float";
                            else
                                type = "string";
                            edgeAttributes.put(k, id);
                            print("\t<key id=\"%s\" for=\"edge\" attr.name=\"%s\" attr.type=\"%s\"/>\n", new Object[] {
                                id, k, type
                            });
                        }
                    }
                }
            }

            print("\t<graph id=\"%s\" edgedefault=\"undirected\">\n", new Object[] {
                g.getId()
            });
            for(Iterator i$ = g.getEachNode().iterator(); i$.hasNext(); print("\t\t</node>\n", new Object[0]))
            {
                Node n = (Node)i$.next();
                print("\t\t<node id=\"%s\">\n", new Object[] {
                    n.getId()
                });
                String k;
                for(Iterator i$ = n.getAttributeKeySet().iterator(); i$.hasNext(); print("\t\t\t<data key=\"%s\">%s</data>\n", new Object[] {
    nodeAttributes.get(k), n.getAttribute(k).toString()
}))
                    k = (String)i$.next();

            }

            for(Iterator i$ = g.getEachEdge().iterator(); i$.hasNext(); print("\t\t</edge>\n", new Object[0]))
            {
                Edge e = (Edge)i$.next();
                print("\t\t<edge id=\"%s\" source=\"%s\" target=\"%s\" directed=\"%s\">\n", new Object[] {
                    e.getId(), e.getSourceNode().getId(), e.getTargetNode().getId(), Boolean.valueOf(e.isDirected())
                });
                String k;
                for(Iterator i$ = e.getAttributeKeySet().iterator(); i$.hasNext(); print("\t\t\t<data key=\"%s\">%s</data>\n", new Object[] {
    edgeAttributes.get(k), e.getAttribute(k).toString()
}))
                    k = (String)i$.next();

            }

            print("\t</graph>\n", new Object[0]);
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        throw new UnsupportedOperationException();
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        throw new UnsupportedOperationException();
    }

    public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        throw new UnsupportedOperationException();
    }

    public void graphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
    {
        throw new UnsupportedOperationException();
    }

    public void graphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        throw new UnsupportedOperationException();
    }

    public void graphAttributeRemoved(String sourceId, long timeId, String attribute)
    {
        throw new UnsupportedOperationException();
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        throw new UnsupportedOperationException();
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        throw new UnsupportedOperationException();
    }

    public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        throw new UnsupportedOperationException();
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        throw new UnsupportedOperationException();
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        throw new UnsupportedOperationException();
    }

    public void graphCleared(String sourceId, long timeId)
    {
        throw new UnsupportedOperationException();
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        throw new UnsupportedOperationException();
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        throw new UnsupportedOperationException();
    }

    public void stepBegins(String sourceId, long timeId, double step)
    {
        throw new UnsupportedOperationException();
    }
}
