// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotGraph.java

package soot.util.dot;

import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.util.dot:
//            AbstractDotGraphElement, DotGraphEdge, DotGraphNode, DotGraphCommand, 
//            DotGraphAttribute, Renderable, DotGraphUtility

public class DotGraph extends AbstractDotGraphElement
    implements Renderable
{

    private DotGraph(String graphname, boolean isSubGraph)
    {
        this.graphname = graphname;
        this.isSubGraph = isSubGraph;
        nodes = new HashMap(100);
        drawElements = new LinkedList();
        dontQuoteNodeNames = false;
    }

    public DotGraph(String graphname)
    {
        this(graphname, false);
    }

    public void plot(String filename)
    {
        BufferedOutputStream out;
        Throwable throwable;
        out = new BufferedOutputStream(new FileOutputStream(filename));
        throwable = null;
        try
        {
            render(out, 0);
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(out != null)
            if(throwable != null)
                try
                {
                    out.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                out.close();
        break MISSING_BLOCK_LABEL_116;
        Exception exception;
        exception;
        if(out != null)
            if(throwable != null)
                try
                {
                    out.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                out.close();
        throw exception;
        IOException ioe;
        ioe;
        logger.debug(ioe.getMessage());
    }

    public DotGraphEdge drawEdge(String from, String to)
    {
        return drawEdge(from, to, true);
    }

    public DotGraphEdge drawUndirectedEdge(String node1, String node2)
    {
        return drawEdge(node1, node2, false);
    }

    private DotGraphEdge drawEdge(String from, String to, boolean directed)
    {
        DotGraphNode src = drawNode(from);
        DotGraphNode dst = drawNode(to);
        DotGraphEdge edge = new DotGraphEdge(src, dst, directed);
        drawElements.add(edge);
        return edge;
    }

    public DotGraphNode drawNode(String name)
    {
        DotGraphNode node = getNode(name);
        if(node == null)
            throw new RuntimeException("Assertion failed.");
        if(!drawElements.contains(node))
            drawElements.add(node);
        return node;
    }

    public DotGraphNode getNode(String name)
    {
        if(name == null)
            return null;
        DotGraphNode node = (DotGraphNode)nodes.get(name);
        if(node == null)
        {
            node = new DotGraphNode(name, dontQuoteNodeNames);
            nodes.put(name, node);
        }
        return node;
    }

    public boolean containsNode(String name)
    {
        return name != null && nodes.containsKey(name);
    }

    public boolean containsNode(DotGraphNode node)
    {
        return drawElements.contains(node);
    }

    public void quoteNodeNames(boolean value)
    {
        dontQuoteNodeNames = !value;
    }

    public void setNodeShape(String shape)
    {
        String command = (new StringBuilder()).append("node [shape=").append(shape).append("];").toString();
        drawElements.add(new DotGraphCommand(command));
    }

    public void setNodeStyle(String style)
    {
        String command = (new StringBuilder()).append("node [style=").append(style).append("];").toString();
        drawElements.add(new DotGraphCommand(command));
    }

    public void setGraphSize(double width, double height)
    {
        String size = (new StringBuilder()).append("\"").append(width).append(",").append(height).append("\"").toString();
        setAttribute("size", size);
    }

    public void setPageSize(double width, double height)
    {
        String size = (new StringBuilder()).append("\"").append(width).append(", ").append(height).append("\"").toString();
        setAttribute("page", size);
    }

    public void setOrientation(String orientation)
    {
        setAttribute("orientation", orientation);
    }

    public void setGraphName(String name)
    {
        graphname = name;
    }

    public void setGraphLabel(String label)
    {
        setLabel(label);
    }

    public void setGraphAttribute(String id, String value)
    {
        setAttribute(id, value);
    }

    public void setGraphAttribute(DotGraphAttribute attr)
    {
        setAttribute(attr);
    }

    public DotGraph createSubGraph(String label)
    {
        DotGraph subgraph = new DotGraph(label, true);
        drawElements.add(subgraph);
        return subgraph;
    }

    public void render(OutputStream out, int indent)
        throws IOException
    {
        if(!isSubGraph)
            DotGraphUtility.renderLine(out, (new StringBuilder()).append("digraph \"").append(graphname).append("\" {").toString(), indent);
        else
            DotGraphUtility.renderLine(out, (new StringBuilder()).append("subgraph \"").append(graphname).append("\" {").toString(), indent);
        DotGraphAttribute attr;
        for(Iterator iterator = getAttributes().iterator(); iterator.hasNext(); DotGraphUtility.renderLine(out, (new StringBuilder()).append(attr.toString()).append(';').toString(), indent + 4))
            attr = (DotGraphAttribute)iterator.next();

        Renderable element;
        for(Iterator iterator1 = drawElements.iterator(); iterator1.hasNext(); element.render(out, indent + 4))
            element = (Renderable)iterator1.next();

        DotGraphUtility.renderLine(out, "}", indent);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/util/dot/DotGraph);
    public static final String DOT_EXTENSION = ".dot";
    private final HashMap nodes;
    private final List drawElements;
    private final boolean isSubGraph;
    private boolean dontQuoteNodeNames;
    private String graphname;

}
