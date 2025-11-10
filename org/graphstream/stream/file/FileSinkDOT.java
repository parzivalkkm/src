// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSinkDOT.java

package org.graphstream.stream.file;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Iterator;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.stream.file:
//            FileSinkBase

public class FileSinkDOT extends FileSinkBase
{
    protected static final class What extends Enum
    {

        public static What[] values()
        {
            return (What[])$VALUES.clone();
        }

        public static What valueOf(String name)
        {
            return (What)Enum.valueOf(org/graphstream/stream/file/FileSinkDOT$What, name);
        }

        public static final What NODE;
        public static final What EDGE;
        public static final What OTHER;
        private static final What $VALUES[];

        static 
        {
            NODE = new What("NODE", 0);
            EDGE = new What("EDGE", 1);
            OTHER = new What("OTHER", 2);
            $VALUES = (new What[] {
                NODE, EDGE, OTHER
            });
        }

        private What(String s, int i)
        {
            super(s, i);
        }
    }


    public FileSinkDOT()
    {
        this(false);
    }

    public FileSinkDOT(boolean digraph)
    {
        graphName = "";
        this.digraph = digraph;
    }

    public void setDirected(boolean digraph)
    {
        this.digraph = digraph;
    }

    public boolean isDirected()
    {
        return digraph;
    }

    protected void exportGraph(Graph graph)
    {
        String graphId = graph.getId();
        long timeId = 0L;
        String key;
        for(Iterator i$ = graph.getAttributeKeySet().iterator(); i$.hasNext(); graphAttributeAdded(graphId, timeId++, key, graph.getAttribute(key)))
            key = (String)i$.next();

        Node node;
        String nodeId;
        for(Iterator i$ = graph.iterator(); i$.hasNext(); out.printf("\t\"%s\" %s;%n", new Object[] {
    nodeId, outputAttributes(node)
}))
        {
            node = (Node)i$.next();
            nodeId = node.getId();
        }

        String attr;
        for(Iterator i$ = graph.getEachEdge().iterator(); i$.hasNext(); out.printf(" %s;%n", new Object[] {
    attr
}))
        {
            Edge edge = (Edge)i$.next();
            String fromNodeId = edge.getNode0().getId();
            String toNodeId = edge.getNode1().getId();
            attr = outputAttributes(edge);
            if(digraph)
            {
                out.printf("\t\"%s\" -> \"%s\"", new Object[] {
                    fromNodeId, toNodeId
                });
                if(!edge.isDirected())
                    out.printf(" -> \"%s\"", new Object[] {
                        fromNodeId
                    });
            } else
            {
                out.printf("\t\"%s\" -- \"%s\"", new Object[] {
                    fromNodeId, toNodeId
                });
            }
        }

    }

    protected void outputHeader()
        throws IOException
    {
        out = (PrintWriter)output;
        out.printf("%s {%n", new Object[] {
            digraph ? "digraph" : "graph"
        });
        if(graphName.length() > 0)
            out.printf("\tgraph [label=%s];%n", new Object[] {
                graphName
            });
    }

    protected void outputEndOfFile()
        throws IOException
    {
        out.printf("}%n", new Object[0]);
    }

    public void edgeAttributeAdded(String s, long l, String s1, String s2, Object obj)
    {
    }

    public void edgeAttributeChanged(String s, long l, String s1, String s2, Object obj, Object obj1)
    {
    }

    public void edgeAttributeRemoved(String s, long l, String s1, String s2)
    {
    }

    public void graphAttributeAdded(String graphId, long timeId, String attribute, Object value)
    {
        out.printf("\tgraph [ %s ];%n", new Object[] {
            outputAttribute(attribute, value, true)
        });
    }

    public void graphAttributeChanged(String graphId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        out.printf("\tgraph [ %s ];%n", new Object[] {
            outputAttribute(attribute, newValue, true)
        });
    }

    public void graphAttributeRemoved(String s, long l, String s1)
    {
    }

    public void nodeAttributeAdded(String graphId, long timeId, String nodeId, String attribute, Object value)
    {
        out.printf("\t\"%s\" [ %s ];%n", new Object[] {
            nodeId, outputAttribute(attribute, value, true)
        });
    }

    public void nodeAttributeChanged(String graphId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        out.printf("\t\"%s\" [ %s ];%n", new Object[] {
            nodeId, outputAttribute(attribute, newValue, true)
        });
    }

    public void nodeAttributeRemoved(String s, long l, String s1, String s2)
    {
    }

    public void edgeAdded(String graphId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        if(digraph)
        {
            out.printf("\t\"%s\" -> \"%s\"", new Object[] {
                fromNodeId, toNodeId
            });
            if(!directed)
                out.printf(" -> \"%s\"", new Object[] {
                    fromNodeId
                });
            out.printf(";%n", new Object[0]);
        } else
        {
            out.printf("\t\"%s\" -- \"%s\";%n", new Object[] {
                fromNodeId, toNodeId
            });
        }
    }

    public void edgeRemoved(String s, long l, String s1)
    {
    }

    public void graphCleared(String s, long l)
    {
    }

    public void nodeAdded(String graphId, long timeId, String nodeId)
    {
        out.printf("\t\"%s\";%n", new Object[] {
            nodeId
        });
    }

    public void nodeRemoved(String s, long l, String s1)
    {
    }

    public void stepBegins(String s, long l, double d)
    {
    }

    protected String outputAttribute(String key, Object value, boolean first)
    {
        boolean quote = true;
        if(value instanceof Number)
            quote = false;
        return String.format("%s\"%s\"=%s%s%s", new Object[] {
            first ? "" : ",", key, quote ? "\"" : "", value, quote ? "\"" : ""
        });
    }

    protected String outputAttributes(Element e)
    {
        if(e.getAttributeCount() == 0)
            return "";
        StringBuilder buffer = new StringBuilder("[");
        boolean first = true;
        for(Iterator i$ = e.getEachAttributeKey().iterator(); i$.hasNext();)
        {
            String key = (String)i$.next();
            boolean quote = true;
            Object value = e.getAttribute(key);
            if(value instanceof Number)
                quote = false;
            buffer.append(String.format("%s\"%s\"=%s%s%s", new Object[] {
                first ? "" : ",", key, quote ? "\"" : "", value, quote ? "\"" : ""
            }));
            first = false;
        }

        return buffer.append(']').toString();
    }

    protected PrintWriter out;
    protected String graphName;
    protected boolean digraph;
}
