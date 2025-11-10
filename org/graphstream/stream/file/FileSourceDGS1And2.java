// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSourceDGS1And2.java

package org.graphstream.stream.file;

import java.io.*;
import java.net.URL;
import java.util.*;
import java.util.zip.GZIPInputStream;

// Referenced classes of package org.graphstream.stream.file:
//            FileSourceBase

public class FileSourceDGS1And2 extends FileSourceBase
{
    protected static class AttributeFormat
    {

        public String getName()
        {
            return name;
        }

        public AttributeType getType()
        {
            return type;
        }

        public String name;
        public AttributeType type;

        public AttributeFormat(String name, AttributeType type)
        {
            this.name = name;
            this.type = type;
        }
    }

    protected static final class AttributeType extends Enum
    {

        public static AttributeType[] values()
        {
            return (AttributeType[])$VALUES.clone();
        }

        public static AttributeType valueOf(String name)
        {
            return (AttributeType)Enum.valueOf(org/graphstream/stream/file/FileSourceDGS1And2$AttributeType, name);
        }

        public static final AttributeType NUMBER;
        public static final AttributeType VECTOR;
        public static final AttributeType STRING;
        private static final AttributeType $VALUES[];

        static 
        {
            NUMBER = new AttributeType("NUMBER", 0);
            VECTOR = new AttributeType("VECTOR", 1);
            STRING = new AttributeType("STRING", 2);
            $VALUES = (new AttributeType[] {
                NUMBER, VECTOR, STRING
            });
        }

        private AttributeType(String s, int i)
        {
            super(s, i);
        }
    }


    public FileSourceDGS1And2()
    {
        super(true);
        nodesFormat = new ArrayList();
        edgesFormat = new ArrayList();
        attributes = new HashMap();
    }

    public boolean nextEvents()
        throws IOException
    {
        String key = getWordOrSymbolOrStringOrEolOrEof();
        String tag = null;
        if(key.equals("ce"))
        {
            tag = getStringOrWordOrNumber();
            readAttributes(edgesFormat);
            String k;
            Object value;
            for(Iterator i$ = attributes.keySet().iterator(); i$.hasNext(); sendEdgeAttributeChanged(graphName, tag, k, null, value))
            {
                k = (String)i$.next();
                value = attributes.get(k);
            }

            if(eatEolOrEof() == -1)
                return false;
        } else
        if(key.equals("cn"))
        {
            tag = getStringOrWordOrNumber();
            readAttributes(nodesFormat);
            String k;
            Object value;
            for(Iterator i$ = attributes.keySet().iterator(); i$.hasNext(); sendNodeAttributeChanged(graphName, tag, k, null, value))
            {
                k = (String)i$.next();
                value = attributes.get(k);
            }

            if(eatEolOrEof() == -1)
                return false;
        } else
        if(key.equals("ae"))
        {
            tag = getStringOrWordOrNumber();
            String fromTag = getStringOrWordOrNumber();
            String toTag = getStringOrWordOrNumber();
            readAttributes(edgesFormat);
            sendEdgeAdded(graphName, tag, fromTag, toTag, false);
            if(attributes != null)
            {
                String k;
                Object value;
                for(Iterator i$ = attributes.keySet().iterator(); i$.hasNext(); sendEdgeAttributeAdded(graphName, tag, k, value))
                {
                    k = (String)i$.next();
                    value = attributes.get(k);
                }

            }
            if(eatEolOrEof() == -1)
                return false;
        } else
        if(key.equals("an"))
        {
            tag = getStringOrWordOrNumber();
            readAttributes(nodesFormat);
            sendNodeAdded(graphName, tag);
            if(attributes != null)
            {
                String k;
                Object value;
                for(Iterator i$ = attributes.keySet().iterator(); i$.hasNext(); sendNodeAttributeAdded(graphName, tag, k, value))
                {
                    k = (String)i$.next();
                    value = attributes.get(k);
                }

            }
            if(eatEolOrEof() == -1)
                return false;
        } else
        if(key.equals("de"))
        {
            tag = getStringOrWordOrNumber();
            sendEdgeRemoved(graphName, tag);
            if(eatEolOrEof() == -1)
                return false;
        } else
        if(key.equals("dn"))
        {
            tag = getStringOrWordOrNumber();
            sendNodeRemoved(graphName, tag);
            if(eatEolOrEof() == -1)
                return false;
        } else
        if(key.equals("st"))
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
                return false;
        } else
        if(key == "#")
        {
            eatAllUntilEol();
        } else
        {
            if(key == "EOL")
                return true;
            if(key == "EOF")
                return false;
            parseError((new StringBuilder()).append("found an unknown key in file '").append(key).append("' (expecting an,ae,cn,ce,dn,de or st)").toString());
        }
        return true;
    }

    public boolean nextStep()
        throws IOException
    {
        String key = "";
        String tag = null;
        do
        {
            if(key.equals("st") || key.equals("EOF"))
                break;
            key = getWordOrSymbolOrStringOrEolOrEof();
            if(key.equals("ce"))
            {
                tag = getStringOrWordOrNumber();
                readAttributes(edgesFormat);
                String k;
                Object value;
                for(Iterator i$ = attributes.keySet().iterator(); i$.hasNext(); sendEdgeAttributeChanged(graphName, tag, k, null, value))
                {
                    k = (String)i$.next();
                    value = attributes.get(k);
                }

                if(eatEolOrEof() == -1)
                    return false;
            } else
            if(key.equals("cn"))
            {
                tag = getStringOrWordOrNumber();
                readAttributes(nodesFormat);
                String k;
                Object value;
                for(Iterator i$ = attributes.keySet().iterator(); i$.hasNext(); sendNodeAttributeChanged(graphName, tag, k, null, value))
                {
                    k = (String)i$.next();
                    value = attributes.get(k);
                }

                if(eatEolOrEof() == -1)
                    return false;
            } else
            if(key.equals("ae"))
            {
                tag = getStringOrWordOrNumber();
                String fromTag = getStringOrWordOrNumber();
                String toTag = getStringOrWordOrNumber();
                readAttributes(edgesFormat);
                sendEdgeAdded(graphName, tag, fromTag, toTag, false);
                if(attributes != null)
                {
                    String k;
                    Object value;
                    for(Iterator i$ = attributes.keySet().iterator(); i$.hasNext(); sendNodeAttributeAdded(graphName, tag, k, value))
                    {
                        k = (String)i$.next();
                        value = attributes.get(k);
                    }

                }
                if(eatEolOrEof() == -1)
                    return false;
            } else
            if(key.equals("an"))
            {
                tag = getStringOrWordOrNumber();
                readAttributes(nodesFormat);
                sendNodeAdded(graphName, tag);
                if(attributes != null)
                {
                    String k;
                    Object value;
                    for(Iterator i$ = attributes.keySet().iterator(); i$.hasNext(); sendNodeAttributeAdded(graphName, tag, k, value))
                    {
                        k = (String)i$.next();
                        value = attributes.get(k);
                    }

                }
                if(eatEolOrEof() == -1)
                    return false;
            } else
            if(key.equals("de"))
            {
                tag = getStringOrWordOrNumber();
                sendEdgeRemoved(graphName, tag);
                if(eatEolOrEof() == -1)
                    return false;
            } else
            if(key.equals("dn"))
            {
                tag = getStringOrWordOrNumber();
                sendNodeRemoved(graphName, tag);
                if(eatEolOrEof() == -1)
                    return false;
            } else
            if(key.equals("st"))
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
                    return false;
            } else
            if(key == "#")
                eatAllUntilEol();
            else
            if(key != "EOL")
            {
                if(key == "EOF")
                    return false;
                parseError((new StringBuilder()).append("found an unknown key in file '").append(key).append("' (expecting an,ae,cn,ce,dn,de or st)").toString());
            }
        } while(true);
        return true;
    }

    protected void readAttributes(ArrayList formats)
        throws IOException
    {
        attributes.clear();
        if(formats.size() > 0)
        {
            Iterator i$ = formats.iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                AttributeFormat format = (AttributeFormat)i$.next();
                if(format.type == AttributeType.NUMBER)
                    readNumberAttribute(format.name);
                else
                if(format.type == AttributeType.VECTOR)
                    readVectorAttribute(format.name);
                else
                if(format.type == AttributeType.STRING)
                    readStringAttribute(format.name);
            } while(true);
        }
    }

    protected void readNumberAttribute(String name)
        throws IOException
    {
        int tok = st.nextToken();
        if(isNull(tok))
        {
            attributes.put(name, new Double(0.0D));
        } else
        {
            st.pushBack();
            double n = getNumber();
            attributes.put(name, new Double(n));
        }
    }

    protected void readVectorAttribute(String name)
        throws IOException
    {
        int tok = st.nextToken();
        if(isNull(tok))
        {
            attributes.put(name, new ArrayList());
        } else
        {
            boolean loop = true;
            ArrayList vector = new ArrayList();
            while(loop) 
            {
                if(tok != -2)
                    parseError((new StringBuilder()).append("expecting a number, ").append(gotWhat(tok)).toString());
                vector.add(Double.valueOf(st.nval));
                tok = st.nextToken();
                if(tok != 44)
                {
                    loop = false;
                    st.pushBack();
                } else
                {
                    tok = st.nextToken();
                }
            }
            attributes.put(name, vector);
        }
    }

    protected void readStringAttribute(String name)
        throws IOException
    {
        String s = getStringOrWordOrNumber();
        attributes.put(name, s);
    }

    protected boolean isNull(int tok)
    {
        if(tok == -3)
            return st.sval.equals("null");
        else
            return false;
    }

    public void begin(String filename)
        throws IOException
    {
        super.begin(filename);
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

    public void begin(URL url)
        throws IOException
    {
        super.begin(url);
        init();
    }

    protected void init()
        throws IOException
    {
        st.parseNumbers();
        String magic = eatOneOfTwoWords("DGS001", "DGS002");
        if(magic.equals("DGS001"))
            version = 1;
        else
            version = 2;
        eatEol();
        graphName = getWord();
        stepCountAnnounced = (int)getNumber();
        eventCountAnnounced = (int)getNumber();
        eatEol();
        if(graphName != null)
        {
            attributes.clear();
            attributes.put("label", graphName);
            sendGraphAttributeAdded(graphName, "label", graphName);
        } else
        {
            graphName = "DGS_";
        }
        graphName = String.format("%s_%d", new Object[] {
            graphName, Long.valueOf(System.currentTimeMillis() + (long)Math.random() * 10L)
        });
        readAttributeFormat();
    }

    protected void readAttributeFormat()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok == -3 && st.sval.equals("nodes"))
        {
            parseAttributeFormat(nodesFormat);
            tok = st.nextToken();
        }
        if(tok == -3 && st.sval.equals("edges"))
            parseAttributeFormat(edgesFormat);
        else
            st.pushBack();
    }

    protected void parseAttributeFormat(ArrayList format)
        throws IOException
    {
        for(int tok = st.nextToken(); tok != 10; tok = st.nextToken())
            if(tok == -3)
            {
                String name = st.sval;
                eatSymbol(':');
                tok = st.nextToken();
                if(tok == -3)
                {
                    String type = st.sval.toLowerCase();
                    if(type.equals("number") || type.equals("n"))
                    {
                        format.add(new AttributeFormat(name, AttributeType.NUMBER));
                        continue;
                    }
                    if(type.equals("string") || type.equals("s"))
                    {
                        format.add(new AttributeFormat(name, AttributeType.STRING));
                        continue;
                    }
                    if(type.equals("vector") || type.equals("v"))
                        format.add(new AttributeFormat(name, AttributeType.VECTOR));
                    else
                        parseError((new StringBuilder()).append("unknown attribute type `").append(type).append("' (only `number', `vector' and `string' are accepted)").toString());
                } else
                {
                    parseError((new StringBuilder()).append("expecting an attribute type, got `").append(gotWhat(tok)).append("'").toString());
                }
            } else
            {
                parseError((new StringBuilder()).append("expecting an attribute name, got `").append(gotWhat(tok)).append("'").toString());
            }

    }

    protected void continueParsingInInclude()
        throws IOException
    {
    }

    protected Reader createReaderFrom(String file)
        throws FileNotFoundException
    {
        InputStream is = null;
        try
        {
            is = new GZIPInputStream(new FileInputStream(file));
        }
        catch(IOException e)
        {
            is = new FileInputStream(file);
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
        tok.wordChars(95, 95);
        tok.ordinaryChar(49);
        tok.ordinaryChar(50);
        tok.ordinaryChar(51);
        tok.ordinaryChar(52);
        tok.ordinaryChar(53);
        tok.ordinaryChar(54);
        tok.ordinaryChar(55);
        tok.ordinaryChar(56);
        tok.ordinaryChar(57);
        tok.ordinaryChar(48);
        tok.ordinaryChar(46);
        tok.ordinaryChar(45);
        tok.wordChars(49, 49);
        tok.wordChars(50, 50);
        tok.wordChars(51, 51);
        tok.wordChars(52, 52);
        tok.wordChars(53, 53);
        tok.wordChars(54, 54);
        tok.wordChars(55, 55);
        tok.wordChars(56, 56);
        tok.wordChars(57, 57);
        tok.wordChars(48, 48);
        tok.wordChars(46, 46);
        tok.wordChars(45, 45);
    }

    protected int version;
    protected String graphName;
    protected int stepCountAnnounced;
    protected int eventCountAnnounced;
    protected int stepCount;
    protected int eventCount;
    protected ArrayList nodesFormat;
    protected ArrayList edgesFormat;
    protected HashMap attributes;
}
