// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSourceEdge.java

package org.graphstream.stream.file;

import java.io.*;
import java.net.URL;
import java.util.HashSet;

// Referenced classes of package org.graphstream.stream.file:
//            FileSourceBase

public class FileSourceEdge extends FileSourceBase
{

    public FileSourceEdge()
    {
        this(false);
    }

    public FileSourceEdge(boolean edgesAreDirected)
    {
        this(edgesAreDirected, true);
    }

    public FileSourceEdge(boolean edgesAreDirected, boolean declareNodes)
    {
        edgeid = 0;
        directed = false;
        graphName = "EDGE_";
        directed = edgesAreDirected;
        nodes = declareNodes ? new HashSet() : null;
    }

    protected void continueParsingInInclude()
        throws IOException
    {
    }

    public boolean nextEvents()
        throws IOException
    {
        String id1 = getWordOrNumberOrStringOrEolOrEof();
        if(!id1.equals("EOL"))
        {
            if(id1.equals("EOF"))
                return false;
            declareNode(id1);
            for(String id2 = getWordOrNumberOrStringOrEolOrEof(); !id2.equals("EOL"); id2 = getWordOrNumberOrStringOrEolOrEof())
                if(!id1.equals(id2))
                {
                    String edgeId = Integer.toString(edgeid++);
                    declareNode(id2);
                    sendEdgeAdded(graphName, edgeId, id1, id2, directed);
                }

        }
        return true;
    }

    protected void declareNode(String id)
    {
        if(nodes != null && !nodes.contains(id))
        {
            sendNodeAdded(graphName, id);
            nodes.add(id);
        }
    }

    public void begin(String filename)
        throws IOException
    {
        super.begin(filename);
        init();
    }

    public void begin(URL url)
        throws IOException
    {
        super.begin(url);
        init();
    }

    public void begin(InputStream stream)
        throws IOException
    {
        super.begin(stream);
        init();
    }

    public void begin(Reader reader)
        throws IOException
    {
        super.begin(reader);
        init();
    }

    protected void init()
        throws IOException
    {
        st.eolIsSignificant(true);
        st.commentChar(35);
        graphName = String.format("%s_%d", new Object[] {
            graphName, Long.valueOf(System.currentTimeMillis() + (long)Math.random() * 10L)
        });
    }

    public boolean nextStep()
        throws IOException
    {
        return nextEvents();
    }

    public void end()
        throws IOException
    {
        super.end();
    }

    protected int edgeid;
    protected boolean directed;
    protected HashSet nodes;
    protected String graphName;
}
