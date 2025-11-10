// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OldFileSourceDGS.java

package org.graphstream.stream.file.dgs;

import java.io.*;
import java.net.URL;
import java.util.*;
import java.util.zip.GZIPInputStream;
import org.graphstream.stream.file.FileSourceBase;

public class OldFileSourceDGS extends FileSourceBase
{

    public OldFileSourceDGS()
    {
        super(true);
        attributes = new HashMap();
    }

    public boolean nextEvents()
        throws IOException
    {
        if(finished)
            return false;
        else
            return next(false, false);
    }

    public boolean nextStep()
        throws IOException
    {
        if(finished)
            return false;
        else
            return next(true, false);
    }

    protected boolean next(boolean readSteps, boolean stop)
        throws IOException
    {
        String key = null;
        boolean loop = readSteps;
        do
        {
            key = getWordOrSymbolOrStringOrEolOrEof();
            if(key.equals("ce"))
                readCE();
            else
            if(key.equals("cn"))
                readCN();
            else
            if(key.equals("ae"))
                readAE();
            else
            if(key.equals("an"))
                readAN();
            else
            if(key.equals("de"))
                readDE();
            else
            if(key.equals("dn"))
                readDN();
            else
            if(key.equals("cg"))
                readCG();
            else
            if(key.equals("st"))
            {
                if(readSteps)
                {
                    if(stop)
                    {
                        loop = false;
                        pushBack();
                    } else
                    {
                        stop = true;
                        readST();
                    }
                } else
                {
                    readST();
                }
            } else
            {
                if(key.equals("#"))
                {
                    eatAllUntilEol();
                    return next(readSteps, stop);
                }
                if(key.equals("EOL"))
                    return next(readSteps, stop);
                if(key.equals("EOF"))
                {
                    finished = true;
                    return false;
                }
                parseError((new StringBuilder()).append("unknown token '").append(key).append("'").toString());
            }
        } while(loop);
        return true;
    }

    protected void readCE()
        throws IOException
    {
        String tag = getStringOrWordOrNumber();
        readAttributes(attributes);
        for(Iterator i$ = attributes.keySet().iterator(); i$.hasNext();)
        {
            String key = (String)i$.next();
            Object value = attributes.get(key);
            if(value == null)
                sendEdgeAttributeRemoved(graphName, tag, key);
            else
                sendEdgeAttributeChanged(graphName, tag, key, null, value);
        }

        if(eatEolOrEof() == -1)
            pushBack();
    }

    protected void readCN()
        throws IOException
    {
        String tag = getStringOrWordOrNumber();
        readAttributes(attributes);
        for(Iterator i$ = attributes.keySet().iterator(); i$.hasNext();)
        {
            String key = (String)i$.next();
            Object value = attributes.get(key);
            if(value == null)
                sendNodeAttributeRemoved(graphName, tag, key);
            else
                sendNodeAttributeChanged(graphName, tag, key, null, value);
        }

        if(eatEolOrEof() == -1)
            pushBack();
    }

    protected void readCG()
        throws IOException
    {
        readAttributes(attributes);
        for(Iterator i$ = attributes.keySet().iterator(); i$.hasNext();)
        {
            String key = (String)i$.next();
            Object value = attributes.get(key);
            if(value == null)
                sendGraphAttributeRemoved(graphName, key);
            else
                sendGraphAttributeChanged(graphName, key, null, value);
        }

        if(eatEolOrEof() == -1)
            pushBack();
    }

    protected void readAE()
        throws IOException
    {
        int dir = 0;
        boolean directed = false;
        String dirc = null;
        String tag = null;
        String fromTag = null;
        String toTag = null;
        tag = getStringOrWordOrNumber();
        fromTag = getStringOrWordOrNumber();
        dirc = getWordOrSymbolOrNumberOrStringOrEolOrEof();
        if(dirc.equals(">"))
        {
            directed = true;
            dir = 1;
        } else
        if(dirc.equals("<"))
        {
            directed = true;
            dir = 2;
        } else
        {
            pushBack();
        }
        toTag = getStringOrWordOrNumber();
        if(dir == 2)
        {
            String tmp = toTag;
            toTag = fromTag;
            fromTag = tmp;
        }
        readAttributes(attributes);
        sendEdgeAdded(graphName, tag, fromTag, toTag, directed);
        String key;
        Object value;
        for(Iterator i$ = attributes.keySet().iterator(); i$.hasNext(); sendEdgeAttributeAdded(graphName, tag, key, value))
        {
            key = (String)i$.next();
            value = attributes.get(key);
        }

        if(eatEolOrEof() == -1)
            pushBack();
    }

    protected void readAN()
        throws IOException
    {
        String tag = getStringOrWordOrNumber();
        readAttributes(attributes);
        sendNodeAdded(graphName, tag);
        String key;
        Object value;
        for(Iterator i$ = attributes.keySet().iterator(); i$.hasNext(); sendNodeAttributeAdded(graphName, tag, key, value))
        {
            key = (String)i$.next();
            value = attributes.get(key);
        }

        if(eatEolOrEof() == -1)
            pushBack();
    }

    protected void readDE()
        throws IOException
    {
        String tag = getStringOrWordOrNumber();
        sendEdgeRemoved(graphName, tag);
        if(eatEolOrEof() == -1)
            pushBack();
    }

    protected void readDN()
        throws IOException
    {
        String tag = getStringOrWordOrNumber();
        sendNodeRemoved(graphName, tag);
        if(eatEolOrEof() == -1)
            pushBack();
    }

    protected void readST()
        throws IOException
    {
        String w = getWordOrNumber();
        try
        {
            double time = Double.parseDouble(w);
            sendStepBegins(graphName, time);
        }
        catch(NumberFormatException e)
        {
            parseError((new StringBuilder()).append("expecting a number after `st', got `").append(w).append("'").toString());
        }
        if(eatEolOrEof() == -1)
            pushBack();
    }

    protected void readAttributes(HashMap attributes)
        throws IOException
    {
        boolean del = false;
        String key = getWordOrSymbolOrStringOrEolOrEof();
        attributes.clear();
        if(key.equals("-"))
        {
            key = getWordOrSymbolOrStringOrEolOrEof();
            del = true;
        }
        if(key.equals("+"))
            key = getWordOrSymbolOrStringOrEolOrEof();
        do
        {
            if(key.equals("EOF") || key.equals("EOL") || key.equals("]"))
                break;
            if(del)
                attributes.put(key, null);
            else
                attributes.put(key, readAttributeValue(key));
            key = getWordOrSymbolOrStringOrEolOrEof();
            if(key.equals("-"))
            {
                key = getWordOrStringOrEolOrEof();
                del = true;
            }
            if(key.equals("+"))
            {
                key = getWordOrStringOrEolOrEof();
                del = false;
            }
        } while(true);
        pushBack();
    }

    protected Object readAttributeValue(String key)
        throws IOException
    {
        ArrayList vector = null;
        Object value = null;
        Object value2 = null;
        String next = null;
        if(key != null)
            eatSymbols(":=");
        value = getStringOrWordOrSymbolOrNumberO();
        if(value.equals("["))
        {
            HashMap map = new HashMap();
            readAttributes(map);
            eatSymbol(']');
            value = map;
        } else
        if(value.equals("{"))
        {
            vector = readAttributeArray(key);
            eatSymbol('}');
        } else
        {
            pushBack();
            value = getStringOrWordOrNumberO();
            if(key != null)
            {
                for(next = getWordOrSymbolOrNumberOrStringOrEolOrEof(); next.equals(","); vector.add(value2))
                {
                    if(vector == null)
                    {
                        vector = new ArrayList();
                        vector.add(value);
                    }
                    value2 = getStringOrWordOrNumberO();
                    next = getWordOrSymbolOrNumberOrStringOrEolOrEof();
                }

                pushBack();
            }
        }
        if(vector != null)
            return ((Object) (vector.toArray()));
        else
            return value;
    }

    protected ArrayList readAttributeArray(String key)
        throws IOException
    {
        ArrayList list = new ArrayList();
        String next;
        do
        {
            Object value = readAttributeValue(null);
            next = getWordOrSymbolOrNumberOrStringOrEolOrEof();
            list.add(value);
        } while(next.equals(","));
        pushBack();
        return list;
    }

    public void begin(String filename)
        throws IOException
    {
        super.begin(filename);
        begin();
    }

    public void begin(URL url)
        throws IOException
    {
        super.begin(url);
        begin();
    }

    public void begin(InputStream stream)
        throws IOException
    {
        super.begin(stream);
        begin();
    }

    public void begin(Reader reader)
        throws IOException
    {
        super.begin(reader);
        begin();
    }

    protected void begin()
        throws IOException
    {
        st.parseNumbers();
        eatWords(new String[] {
            "DGS003", "DGS004"
        });
        version = 3;
        eatEol();
        graphName = getWordOrString();
        stepCountAnnounced = (int)getNumber();
        eventCountAnnounced = (int)getNumber();
        eatEol();
        if(graphName != null)
            sendGraphAttributeAdded(graphName, "label", graphName);
        else
            graphName = "DGS_";
        graphName = String.format("%s_%d", new Object[] {
            graphName, Long.valueOf(System.currentTimeMillis() + (long)Math.random() * 10L)
        });
    }

    protected void continueParsingInInclude()
        throws IOException
    {
    }

    protected Reader createReaderFrom(String file)
        throws FileNotFoundException
    {
        InputStream is = null;
        is = new FileInputStream(file);
        if(is.markSupported())
            is.mark(128);
        try
        {
            is = new GZIPInputStream(is);
        }
        catch(IOException e1)
        {
            if(is.markSupported())
            {
                try
                {
                    is.reset();
                }
                catch(IOException e2)
                {
                    e2.printStackTrace();
                }
            } else
            {
                try
                {
                    is.close();
                }
                catch(IOException e2)
                {
                    e2.printStackTrace();
                }
                is = new FileInputStream(file);
            }
        }
        return new BufferedReader(new InputStreamReader(is));
    }

    protected Reader createReaderFrom(InputStream stream)
    {
        return new BufferedReader(new InputStreamReader(stream));
    }

    protected void configureTokenizer(StreamTokenizer tok)
        throws IOException
    {
        if(COMMENT_CHAR > 0)
            tok.commentChar(COMMENT_CHAR);
        tok.eolIsSignificant(eol_is_significant);
        tok.parseNumbers();
        tok.wordChars(95, 95);
    }

    protected int version;
    protected String graphName;
    protected int stepCountAnnounced;
    protected int eventCountAnnounced;
    protected int stepCount;
    protected int eventCount;
    protected HashMap attributes;
    protected boolean finished;
}
