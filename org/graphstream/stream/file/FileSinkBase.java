// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSinkBase.java

package org.graphstream.stream.file;

import java.io.*;
import java.util.Collection;
import java.util.Iterator;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.stream.file:
//            FileSink

public abstract class FileSinkBase
    implements FileSink
{

    public FileSinkBase()
    {
    }

    public void writeAll(Graph graph, String fileName)
        throws IOException
    {
        begin(fileName);
        exportGraph(graph);
        end();
    }

    public void writeAll(Graph graph, OutputStream stream)
        throws IOException
    {
        begin(stream);
        exportGraph(graph);
        end();
    }

    public void writeAll(Graph graph, Writer writer)
        throws IOException
    {
        begin(writer);
        exportGraph(graph);
        end();
    }

    protected void exportGraph(Graph graph)
    {
        String graphId = graph.getId();
        long timeId = 0L;
        Iterator i$;
        String key;
        for(i$ = graph.getAttributeKeySet().iterator(); i$.hasNext(); graphAttributeAdded(graphId, timeId++, key, graph.getAttribute(key)))
            key = (String)i$.next();

        i$ = graph.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Node node = (Node)i$.next();
            String nodeId = node.getId();
            nodeAdded(graphId, timeId++, nodeId);
            if(node.getAttributeCount() > 0)
            {
                Iterator i$ = node.getAttributeKeySet().iterator();
                while(i$.hasNext()) 
                {
                    String key = (String)i$.next();
                    nodeAttributeAdded(graphId, timeId++, nodeId, key, node.getAttribute(key));
                }
            }
        } while(true);
        i$ = graph.getEachEdge().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Edge edge = (Edge)i$.next();
            String edgeId = edge.getId();
            edgeAdded(graphId, timeId++, edgeId, edge.getNode0().getId(), edge.getNode1().getId(), edge.isDirected());
            if(edge.getAttributeCount() > 0)
            {
                Iterator i$ = edge.getAttributeKeySet().iterator();
                while(i$.hasNext()) 
                {
                    String key = (String)i$.next();
                    edgeAttributeAdded(graphId, timeId++, edgeId, key, edge.getAttribute(key));
                }
            }
        } while(true);
    }

    public void begin(String fileName)
        throws IOException
    {
        if(output != null)
        {
            throw new IOException("cannot call begin() twice without calling end() before.");
        } else
        {
            output = createWriter(fileName);
            outputHeader();
            return;
        }
    }

    public void begin(OutputStream stream)
        throws IOException
    {
        if(output != null)
        {
            throw new IOException("cannot call begin() twice without calling end() before.");
        } else
        {
            output = createWriter(stream);
            outputHeader();
            return;
        }
    }

    public void begin(Writer writer)
        throws IOException
    {
        if(output != null)
        {
            throw new IOException("cannot call begin() twice without calling end() before.");
        } else
        {
            output = createWriter(writer);
            outputHeader();
            return;
        }
    }

    public void flush()
        throws IOException
    {
        if(output != null)
            output.flush();
    }

    public void end()
        throws IOException
    {
        outputEndOfFile();
        output.flush();
        output.close();
        output = null;
    }

    protected abstract void outputHeader()
        throws IOException;

    protected abstract void outputEndOfFile()
        throws IOException;

    protected Writer createWriter(String fileName)
        throws IOException
    {
        return new PrintWriter(fileName);
    }

    protected Writer createWriter(OutputStream stream)
        throws IOException
    {
        return new PrintWriter(stream);
    }

    protected Writer createWriter(Writer writer)
        throws IOException
    {
        if(writer instanceof PrintWriter)
            return writer;
        else
            return new PrintWriter(writer);
    }

    protected Writer output;
}
