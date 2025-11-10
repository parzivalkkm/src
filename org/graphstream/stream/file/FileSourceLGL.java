// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSourceLGL.java

package org.graphstream.stream.file;

import java.io.*;
import java.net.URL;
import java.util.HashSet;

// Referenced classes of package org.graphstream.stream.file:
//            FileSourceBase

public class FileSourceLGL extends FileSourceBase
{

    public FileSourceLGL()
    {
        this(false);
    }

    public FileSourceLGL(boolean declareNodes)
    {
        edgeid = 0;
        graphName = "LGL_";
        nodes = declareNodes ? new HashSet() : null;
    }

    protected void continueParsingInInclude()
        throws IOException
    {
    }

    public boolean nextEvents()
        throws IOException
    {
        String id1 = getWordOrSymbolOrNumberOrStringOrEolOrEof();
        if(!id1.equals("EOL"))
        {
            if(id1.equals("EOF"))
                return false;
            if(id1.equals("#"))
            {
                String src = getWordOrNumberOrStringOrEolOrEof();
                if(!src.equals("EOL") && !src.equals("EOF"))
                    source = src;
                else
                    source = null;
            } else
            if(source != null)
            {
                String weight = getWordOrNumberOrStringOrEolOrEof();
                double w = 0.0D;
                if(weight.equals("EOL") || weight.equals("EOF"))
                {
                    weight = null;
                    pushBack();
                } else
                {
                    try
                    {
                        w = Double.parseDouble(weight);
                    }
                    catch(Exception e)
                    {
                        throw new IOException(String.format("cannot transform weight %s into a number", new Object[] {
                            weight
                        }));
                    }
                }
                String edgeId = Integer.toString(edgeid++);
                sendEdgeAdded(graphName, edgeId, source, id1, false);
                if(weight != null)
                    sendEdgeAttributeAdded(graphName, edgeId, "weight", Double.valueOf(w));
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
        st.commentChar(37);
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
    protected HashSet nodes;
    protected String source;
    protected String graphName;
}
