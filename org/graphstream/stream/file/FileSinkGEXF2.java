// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSinkGEXF2.java

package org.graphstream.stream.file;

import java.io.*;
import javax.xml.stream.XMLStreamException;
import org.graphstream.graph.Graph;
import org.graphstream.stream.GraphReplay;
import org.graphstream.stream.PipeBase;
import org.graphstream.stream.file.gexf.GEXF;
import org.graphstream.stream.file.gexf.GEXFElement;
import org.graphstream.stream.file.gexf.SmartXMLWriter;

// Referenced classes of package org.graphstream.stream.file:
//            FileSink

public class FileSinkGEXF2 extends PipeBase
    implements FileSink
{
    class Context
    {

        GEXF gexf;
        Writer output;
        SmartXMLWriter stream;
        boolean closeStreamAtEnd;
        final FileSinkGEXF2 this$0;

        Context()
        {
            this$0 = FileSinkGEXF2.this;
            super();
        }
    }


    public FileSinkGEXF2()
    {
    }

    Context createContext(String fileName)
        throws IOException
    {
        FileWriter w = new FileWriter(fileName);
        Context ctx = createContext(((Writer) (w)));
        ctx.closeStreamAtEnd = true;
        return ctx;
    }

    Context createContext(OutputStream output)
        throws IOException
    {
        OutputStreamWriter w = new OutputStreamWriter(output);
        return createContext(((Writer) (w)));
    }

    Context createContext(Writer w)
        throws IOException
    {
        Context ctx = new Context();
        ctx.output = w;
        ctx.closeStreamAtEnd = false;
        ctx.gexf = new GEXF();
        try
        {
            ctx.stream = new SmartXMLWriter(w, true);
        }
        catch(Exception e)
        {
            throw new IOException(e);
        }
        return ctx;
    }

    protected void export(Context ctx, Graph g)
        throws IOException
    {
        ctx.gexf.disable(org.graphstream.stream.file.gexf.GEXFElement.Extension.DYNAMICS);
        GraphReplay replay = new GraphReplay("replay");
        replay.addSink(ctx.gexf);
        replay.replay(g);
        try
        {
            ctx.gexf.export(ctx.stream);
            ctx.stream.close();
            if(ctx.closeStreamAtEnd)
                ctx.output.close();
        }
        catch(XMLStreamException e)
        {
            throw new IOException(e);
        }
    }

    public void writeAll(Graph graph, String fileName)
        throws IOException
    {
        Context ctx = createContext(fileName);
        export(ctx, graph);
    }

    public void writeAll(Graph graph, OutputStream stream)
        throws IOException
    {
        Context ctx = createContext(stream);
        export(ctx, graph);
    }

    public void writeAll(Graph graph, Writer writer)
        throws IOException
    {
        Context ctx = createContext(writer);
        export(ctx, graph);
    }

    public void begin(String fileName)
        throws IOException
    {
        if(currentContext != null)
        {
            throw new IOException("cannot call begin() twice without calling end() before.");
        } else
        {
            currentContext = createContext(fileName);
            addSink(currentContext.gexf);
            return;
        }
    }

    public void begin(OutputStream stream)
        throws IOException
    {
        if(currentContext != null)
        {
            throw new IOException("cannot call begin() twice without calling end() before.");
        } else
        {
            currentContext = createContext(stream);
            addSink(currentContext.gexf);
            return;
        }
    }

    public void begin(Writer writer)
        throws IOException
    {
        if(currentContext != null)
        {
            throw new IOException("cannot call begin() twice without calling end() before.");
        } else
        {
            currentContext = createContext(writer);
            addSink(currentContext.gexf);
            return;
        }
    }

    public void flush()
        throws IOException
    {
        if(currentContext != null)
            currentContext.stream.flush();
    }

    public void end()
        throws IOException
    {
        removeSink(currentContext.gexf);
        try
        {
            currentContext.gexf.export(currentContext.stream);
            currentContext.stream.close();
            if(currentContext.closeStreamAtEnd)
                currentContext.output.close();
        }
        catch(XMLStreamException e)
        {
            throw new IOException(e);
        }
        currentContext = null;
    }

    Context currentContext;
}
