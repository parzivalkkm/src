// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DOTParser.java

package org.graphstream.stream.file.dot;

import java.io.*;
import java.util.*;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.stream.SourceBase;
import org.graphstream.stream.file.FileSourceDOT;
import org.graphstream.util.parser.*;

// Referenced classes of package org.graphstream.stream.file.dot:
//            DOTParserTokenManager, DOTParserConstants

public class DOTParser
    implements Parser, DOTParserConstants
{
    static final class JJCalls
    {

        int gen;
        Token first;
        int arg;
        JJCalls next;

        JJCalls()
        {
        }
    }

    private static final class LookaheadSuccess extends Error
    {

        private LookaheadSuccess()
        {
        }

    }


    public DOTParser(FileSourceDOT dot, InputStream stream)
    {
        this(stream);
        init(dot);
    }

    public DOTParser(FileSourceDOT dot, Reader stream)
    {
        this(stream);
        init(dot);
    }

    public void close()
        throws IOException
    {
        jj_input_stream.close();
    }

    private void init(FileSourceDOT dot)
    {
        this.dot = dot;
        sourceId = String.format("<DOT stream %x>", new Object[] {
            Long.valueOf(System.nanoTime())
        });
        globalNodesAttributes = new HashMap();
        globalEdgesAttributes = new HashMap();
        nodeAdded = new HashSet();
    }

    private void addNode(String nodeId, String port[], HashMap attr)
    {
        if(nodeAdded.contains(nodeId))
        {
            if(attr != null)
            {
                String key;
                for(Iterator i$ = attr.keySet().iterator(); i$.hasNext(); dot.sendAttributeChangedEvent(sourceId, nodeId, org.graphstream.stream.SourceBase.ElementType.NODE, key, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, attr.get(key)))
                    key = (String)i$.next();

            }
        } else
        {
            dot.sendNodeAdded(sourceId, nodeId);
            nodeAdded.add(nodeId);
            if(attr == null)
            {
                String key;
                for(Iterator i$ = globalNodesAttributes.keySet().iterator(); i$.hasNext(); dot.sendAttributeChangedEvent(sourceId, nodeId, org.graphstream.stream.SourceBase.ElementType.NODE, key, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, globalNodesAttributes.get(key)))
                    key = (String)i$.next();

            } else
            {
                Iterator i$ = globalNodesAttributes.keySet().iterator();
                do
                {
                    if(!i$.hasNext())
                        break;
                    String key = (String)i$.next();
                    if(!attr.containsKey(key))
                        dot.sendAttributeChangedEvent(sourceId, nodeId, org.graphstream.stream.SourceBase.ElementType.NODE, key, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, globalNodesAttributes.get(key));
                } while(true);
                String key;
                for(i$ = attr.keySet().iterator(); i$.hasNext(); dot.sendAttributeChangedEvent(sourceId, nodeId, org.graphstream.stream.SourceBase.ElementType.NODE, key, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, attr.get(key)))
                    key = (String)i$.next();

            }
        }
    }

    private void addEdges(LinkedList edges, HashMap attr)
    {
        HashMap hash = new HashMap();
        String ids[] = new String[(edges.size() - 1) / 2];
        boolean directed[] = new boolean[(edges.size() - 1) / 2];
        int count = 0;
        for(int i = 0; i < edges.size() - 1; i += 2)
        {
            String from = (String)edges.get(i);
            String to = (String)edges.get(i + 2);
            if(!nodeAdded.contains(from))
                addNode(from, null, null);
            if(!nodeAdded.contains(to))
                addNode(to, null, null);
            String edgeId = String.format("(%s;%s)", new Object[] {
                from, to
            });
            String rev = String.format("(%s;%s)", new Object[] {
                to, from
            });
            if(hash.containsKey(rev))
            {
                directed[((Integer)hash.get(rev)).intValue()] = false;
            } else
            {
                hash.put(edgeId, Integer.valueOf(count));
                ids[count] = edgeId;
                directed[count] = ((String)edges.get(i + 1)).equals("->");
                count++;
            }
        }

        hash.clear();
        if(count == 1 && attr != null && attr.containsKey("id"))
        {
            ids[0] = attr.get("id").toString();
            attr.remove("id");
        }
        for(int i = 0; i < count; i++)
        {
            dot.sendEdgeAdded(sourceId, ids[i], (String)edges.get(i * 2), (String)edges.get((i + 1) * 2), directed[i]);
            Iterator i$;
            if(attr == null)
            {
                String key;
                for(i$ = globalEdgesAttributes.keySet().iterator(); i$.hasNext(); dot.sendAttributeChangedEvent(sourceId, ids[i], org.graphstream.stream.SourceBase.ElementType.EDGE, key, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, globalEdgesAttributes.get(key)))
                    key = (String)i$.next();

                continue;
            }
            i$ = globalEdgesAttributes.keySet().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                String key = (String)i$.next();
                if(!attr.containsKey(key))
                    dot.sendAttributeChangedEvent(sourceId, ids[i], org.graphstream.stream.SourceBase.ElementType.EDGE, key, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, globalEdgesAttributes.get(key));
            } while(true);
            String key;
            for(i$ = attr.keySet().iterator(); i$.hasNext(); dot.sendAttributeChangedEvent(sourceId, ids[i], org.graphstream.stream.SourceBase.ElementType.EDGE, key, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, attr.get(key)))
                key = (String)i$.next();

        }

    }

    private void setGlobalAttributes(String who, HashMap attr)
    {
        if(who.equalsIgnoreCase("graph"))
        {
            String key;
            for(Iterator i$ = attr.keySet().iterator(); i$.hasNext(); dot.sendAttributeChangedEvent(sourceId, sourceId, org.graphstream.stream.SourceBase.ElementType.GRAPH, key, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, attr.get(key)))
                key = (String)i$.next();

        } else
        if(who.equalsIgnoreCase("node"))
            globalNodesAttributes.putAll(attr);
        else
        if(who.equalsIgnoreCase("edge"))
            globalEdgesAttributes.putAll(attr);
    }

    public final void all()
        throws ParseException
    {
        graph();
label0:
        do
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            case 18: // '\022'
            case 22: // '\026'
            case 23: // '\027'
            default:
                jj_la1[0] = jj_gen;
                break label0;

            case 17: // '\021'
            case 19: // '\023'
            case 20: // '\024'
            case 21: // '\025'
            case 24: // '\030'
            case 25: // '\031'
            case 26: // '\032'
                statement();
                break;
            }
        while(true);
        jj_consume_token(13);
    }

    public final boolean next()
        throws ParseException
    {
        boolean hasMore = false;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 17: // '\021'
        case 19: // '\023'
        case 20: // '\024'
        case 21: // '\025'
        case 24: // '\030'
        case 25: // '\031'
        case 26: // '\032'
            statement();
            hasMore = true;
            break;

        case 13: // '\r'
            jj_consume_token(13);
            break;

        case 0: // '\0'
            jj_consume_token(0);
            break;

        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        case 12: // '\f'
        case 14: // '\016'
        case 15: // '\017'
        case 16: // '\020'
        case 18: // '\022'
        case 22: // '\026'
        case 23: // '\027'
        default:
            jj_la1[1] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return hasMore;
    }

    public final void open()
        throws ParseException
    {
        graph();
    }

    private final void graph()
        throws ParseException
    {
        directed = false;
        strict = false;
        globalNodesAttributes.clear();
        globalEdgesAttributes.clear();
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 22: // '\026'
            jj_consume_token(22);
            strict = true;
            break;

        default:
            jj_la1[2] = jj_gen;
            break;
        }
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 17: // '\021'
            jj_consume_token(17);
            break;

        case 18: // '\022'
            jj_consume_token(18);
            directed = true;
            break;

        default:
            jj_la1[3] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 24: // '\030'
        case 25: // '\031'
        case 26: // '\032'
            sourceId = id();
            break;

        default:
            jj_la1[4] = jj_gen;
            break;
        }
        jj_consume_token(12);
    }

    private final void subgraph()
        throws ParseException
    {
        jj_consume_token(19);
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 24: // '\030'
        case 25: // '\031'
        case 26: // '\032'
            id();
            break;

        default:
            jj_la1[5] = jj_gen;
            break;
        }
        jj_consume_token(12);
label0:
        do
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            case 18: // '\022'
            case 22: // '\026'
            case 23: // '\027'
            default:
                jj_la1[6] = jj_gen;
                break label0;

            case 17: // '\021'
            case 19: // '\023'
            case 20: // '\024'
            case 21: // '\025'
            case 24: // '\030'
            case 25: // '\031'
            case 26: // '\032'
                statement();
                break;
            }
        while(true);
        jj_consume_token(13);
    }

    private final String id()
        throws ParseException
    {
        String id;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 25: // '\031'
        {
            Token t = jj_consume_token(25);
            id = t.image.substring(1, t.image.length() - 1);
            break;
        }

        case 24: // '\030'
        {
            Token t = jj_consume_token(24);
            id = t.image;
            break;
        }

        case 26: // '\032'
        {
            Token t = jj_consume_token(26);
            id = t.image;
            break;
        }

        default:
        {
            jj_la1[7] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        }
        return id;
    }

    private final void statement()
        throws ParseException
    {
        if(jj_2_1(3))
            edgeStatement();
        else
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            case 24: // '\030'
            case 25: // '\031'
            case 26: // '\032'
                nodeStatement();
                break;

            case 17: // '\021'
            case 20: // '\024'
            case 21: // '\025'
                attributeStatement();
                break;

            case 19: // '\023'
                subgraph();
                break;

            case 18: // '\022'
            case 22: // '\026'
            case 23: // '\027'
            default:
                jj_la1[8] = jj_gen;
                jj_consume_token(-1);
                throw new ParseException();
            }
        jj_consume_token(27);
    }

    private final void nodeStatement()
        throws ParseException
    {
        HashMap attr = null;
        String port[] = null;
        String nodeId = id();
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 14: // '\016'
            port = port();
            break;

        default:
            jj_la1[9] = jj_gen;
            break;
        }
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 10: // '\n'
            attr = attributesList();
            break;

        default:
            jj_la1[10] = jj_gen;
            break;
        }
        addNode(nodeId, port, attr);
    }

    private final String compassPoint()
        throws ParseException
    {
        Token pt = null;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 28: // '\034'
            pt = jj_consume_token(28);
            break;

        case 29: // '\035'
            pt = jj_consume_token(29);
            break;

        case 30: // '\036'
            pt = jj_consume_token(30);
            break;

        case 31: // '\037'
            pt = jj_consume_token(31);
            break;

        case 32: // ' '
            pt = jj_consume_token(32);
            break;

        case 33: // '!'
            pt = jj_consume_token(33);
            break;

        case 34: // '"'
            pt = jj_consume_token(34);
            break;

        case 35: // '#'
            pt = jj_consume_token(35);
            break;

        case 36: // '$'
            pt = jj_consume_token(36);
            break;

        case 37: // '%'
            pt = jj_consume_token(37);
            break;

        default:
            jj_la1[11] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return pt.image;
    }

    private final String[] port()
        throws ParseException
    {
        String p[] = {
            null, null
        };
        jj_consume_token(14);
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 24: // '\030'
        case 25: // '\031'
        case 26: // '\032'
            p[0] = id();
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            case 14: // '\016'
                jj_consume_token(14);
                p[1] = compassPoint();
                break;

            default:
                jj_la1[12] = jj_gen;
                break;
            }
            break;

        case 28: // '\034'
        case 29: // '\035'
        case 30: // '\036'
        case 31: // '\037'
        case 32: // ' '
        case 33: // '!'
        case 34: // '"'
        case 35: // '#'
        case 36: // '$'
        case 37: // '%'
            p[1] = compassPoint();
            break;

        case 27: // '\033'
        default:
            jj_la1[13] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return p;
    }

    private final void edgeStatement()
        throws ParseException
    {
        LinkedList edges = new LinkedList();
        HashMap attr = null;
        String id = id();
        edges.add(id);
        edgeRHS(edges);
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 10: // '\n'
            attr = attributesList();
            break;

        default:
            jj_la1[14] = jj_gen;
            break;
        }
        addEdges(edges, attr);
    }

    private final void edgeRHS(LinkedList edges)
        throws ParseException
    {
        Token t = jj_consume_token(23);
        edges.add(t.image);
        String i = id();
        edges.add(i);
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 23: // '\027'
            edgeRHS(edges);
            break;

        default:
            jj_la1[15] = jj_gen;
            break;
        }
    }

    private final void attributeStatement()
        throws ParseException
    {
        Token t;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 17: // '\021'
            t = jj_consume_token(17);
            break;

        case 20: // '\024'
            t = jj_consume_token(20);
            break;

        case 21: // '\025'
            t = jj_consume_token(21);
            break;

        case 18: // '\022'
        case 19: // '\023'
        default:
            jj_la1[16] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        HashMap attr = attributesList();
        setGlobalAttributes(t.image, attr);
    }

    private final HashMap attributesList()
        throws ParseException
    {
        HashMap attributes = new HashMap();
label0:
        do
        {
            jj_consume_token(10);
label1:
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            case 24: // '\030'
            case 25: // '\031'
            case 26: // '\032'
                attributeList(attributes);
                do
                    switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
                    {
                    default:
                        jj_la1[17] = jj_gen;
                        break label1;

                    case 15: // '\017'
                        jj_consume_token(15);
                        attributeList(attributes);
                        break;
                    }
                while(true);

            default:
                jj_la1[18] = jj_gen;
                break;
            }
            jj_consume_token(11);
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            case 10: // '\n'
                break;

            default:
                jj_la1[19] = jj_gen;
                break label0;
            }
        } while(true);
        return attributes;
    }

    private final void attributeList(HashMap attributes)
        throws ParseException
    {
        String key = id();
        Object val = Boolean.TRUE;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 16: // '\020'
            jj_consume_token(16);
            if(jj_2_2(2))
            {
                Token t = jj_consume_token(24);
                val = Double.valueOf(Double.parseDouble(t.image));
            } else
            {
                switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
                {
                case 24: // '\030'
                case 25: // '\031'
                case 26: // '\032'
                    val = id();
                    break;

                default:
                    jj_la1[20] = jj_gen;
                    jj_consume_token(-1);
                    throw new ParseException();
                }
            }
            break;

        default:
            jj_la1[21] = jj_gen;
            break;
        }
        attributes.put(key, val);
    }

    private boolean jj_2_1(int xla)
    {
        jj_la = xla;
        jj_lastpos = jj_scanpos = token;
        boolean flag = !jj_3_1();
        jj_save(0, xla);
        return flag;
        LookaheadSuccess ls;
        ls;
        boolean flag1 = true;
        jj_save(0, xla);
        return flag1;
        Exception exception;
        exception;
        jj_save(0, xla);
        throw exception;
    }

    private boolean jj_2_2(int xla)
    {
        jj_la = xla;
        jj_lastpos = jj_scanpos = token;
        boolean flag = !jj_3_2();
        jj_save(1, xla);
        return flag;
        LookaheadSuccess ls;
        ls;
        boolean flag1 = true;
        jj_save(1, xla);
        return flag1;
        Exception exception;
        exception;
        jj_save(1, xla);
        throw exception;
    }

    private boolean jj_3R_6()
    {
        Token xsp = jj_scanpos;
        if(jj_3R_8())
        {
            jj_scanpos = xsp;
            if(jj_3R_9())
            {
                jj_scanpos = xsp;
                if(jj_3R_10())
                    return true;
            }
        }
        return false;
    }

    private boolean jj_3_2()
    {
        return jj_scan_token(24);
    }

    private boolean jj_3R_8()
    {
        return jj_scan_token(25);
    }

    private boolean jj_3R_10()
    {
        return jj_scan_token(26);
    }

    private boolean jj_3R_7()
    {
        if(jj_scan_token(23))
            return true;
        return jj_3R_6();
    }

    private boolean jj_3R_9()
    {
        return jj_scan_token(24);
    }

    private boolean jj_3R_5()
    {
        if(jj_3R_6())
            return true;
        return jj_3R_7();
    }

    private boolean jj_3_1()
    {
        return jj_3R_5();
    }

    private static void jj_la1_init_0()
    {
        jj_la1_0 = (new int[] {
            0x73a0000, 0x73a2001, 0x400000, 0x60000, 0x7000000, 0x7000000, 0x73a0000, 0x7000000, 0x73a0000, 16384, 
            1024, 0xf0000000, 16384, 0xf7000000, 1024, 0x800000, 0x320000, 32768, 0x7000000, 1024, 
            0x7000000, 0x10000
        });
    }

    private static void jj_la1_init_1()
    {
        jj_la1_1 = (new int[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
            0, 63, 0, 63, 0, 0, 0, 0, 0, 0, 
            0, 0
        });
    }

    public DOTParser(InputStream stream)
    {
        this(stream, ((String) (null)));
    }

    public DOTParser(InputStream stream, String encoding)
    {
        jj_la1 = new int[22];
        jj_2_rtns = new JJCalls[2];
        jj_rescan = false;
        jj_gc = 0;
        jj_ls = new LookaheadSuccess();
        jj_expentries = new ArrayList();
        jj_kind = -1;
        jj_lasttokens = new int[100];
        try
        {
            jj_input_stream = new SimpleCharStream(stream, encoding, 1, 1);
        }
        catch(UnsupportedEncodingException e)
        {
            throw new RuntimeException(e);
        }
        token_source = new DOTParserTokenManager(jj_input_stream);
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 22; i++)
            jj_la1[i] = -1;

        for(int i = 0; i < jj_2_rtns.length; i++)
            jj_2_rtns[i] = new JJCalls();

    }

    public void ReInit(InputStream stream)
    {
        ReInit(stream, null);
    }

    public void ReInit(InputStream stream, String encoding)
    {
        try
        {
            jj_input_stream.ReInit(stream, encoding, 1, 1);
        }
        catch(UnsupportedEncodingException e)
        {
            throw new RuntimeException(e);
        }
        token_source.ReInit(jj_input_stream);
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 22; i++)
            jj_la1[i] = -1;

        for(int i = 0; i < jj_2_rtns.length; i++)
            jj_2_rtns[i] = new JJCalls();

    }

    public DOTParser(Reader stream)
    {
        jj_la1 = new int[22];
        jj_2_rtns = new JJCalls[2];
        jj_rescan = false;
        jj_gc = 0;
        jj_ls = new LookaheadSuccess();
        jj_expentries = new ArrayList();
        jj_kind = -1;
        jj_lasttokens = new int[100];
        jj_input_stream = new SimpleCharStream(stream, 1, 1);
        token_source = new DOTParserTokenManager(jj_input_stream);
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 22; i++)
            jj_la1[i] = -1;

        for(int i = 0; i < jj_2_rtns.length; i++)
            jj_2_rtns[i] = new JJCalls();

    }

    public void ReInit(Reader stream)
    {
        jj_input_stream.ReInit(stream, 1, 1);
        token_source.ReInit(jj_input_stream);
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 22; i++)
            jj_la1[i] = -1;

        for(int i = 0; i < jj_2_rtns.length; i++)
            jj_2_rtns[i] = new JJCalls();

    }

    public DOTParser(DOTParserTokenManager tm)
    {
        jj_la1 = new int[22];
        jj_2_rtns = new JJCalls[2];
        jj_rescan = false;
        jj_gc = 0;
        jj_ls = new LookaheadSuccess();
        jj_expentries = new ArrayList();
        jj_kind = -1;
        jj_lasttokens = new int[100];
        token_source = tm;
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 22; i++)
            jj_la1[i] = -1;

        for(int i = 0; i < jj_2_rtns.length; i++)
            jj_2_rtns[i] = new JJCalls();

    }

    public void ReInit(DOTParserTokenManager tm)
    {
        token_source = tm;
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 22; i++)
            jj_la1[i] = -1;

        for(int i = 0; i < jj_2_rtns.length; i++)
            jj_2_rtns[i] = new JJCalls();

    }

    private Token jj_consume_token(int kind)
        throws ParseException
    {
        Token oldToken;
        if((oldToken = token).next != null)
            token = token.next;
        else
            token = token.next = token_source.getNextToken();
        jj_ntk = -1;
        if(token.kind == kind)
        {
            jj_gen++;
            if(++jj_gc > 100)
            {
                jj_gc = 0;
                for(int i = 0; i < jj_2_rtns.length; i++)
                {
                    for(JJCalls c = jj_2_rtns[i]; c != null; c = c.next)
                        if(c.gen < jj_gen)
                            c.first = null;

                }

            }
            return token;
        } else
        {
            token = oldToken;
            jj_kind = kind;
            throw generateParseException();
        }
    }

    private boolean jj_scan_token(int kind)
    {
        if(jj_scanpos == jj_lastpos)
        {
            jj_la--;
            if(jj_scanpos.next == null)
                jj_lastpos = jj_scanpos = jj_scanpos.next = token_source.getNextToken();
            else
                jj_lastpos = jj_scanpos = jj_scanpos.next;
        } else
        {
            jj_scanpos = jj_scanpos.next;
        }
        if(jj_rescan)
        {
            int i = 0;
            Token tok;
            for(tok = token; tok != null && tok != jj_scanpos; tok = tok.next)
                i++;

            if(tok != null)
                jj_add_error_token(kind, i);
        }
        if(jj_scanpos.kind != kind)
            return true;
        if(jj_la == 0 && jj_scanpos == jj_lastpos)
            throw jj_ls;
        else
            return false;
    }

    public final Token getNextToken()
    {
        if(token.next != null)
            token = token.next;
        else
            token = token.next = token_source.getNextToken();
        jj_ntk = -1;
        jj_gen++;
        return token;
    }

    public final Token getToken(int index)
    {
        Token t = token;
        for(int i = 0; i < index; i++)
            if(t.next != null)
                t = t.next;
            else
                t = t.next = token_source.getNextToken();

        return t;
    }

    private int jj_ntk()
    {
        if((jj_nt = token.next) == null)
            return jj_ntk = (token.next = token_source.getNextToken()).kind;
        else
            return jj_ntk = jj_nt.kind;
    }

    private void jj_add_error_token(int kind, int pos)
    {
label0:
        {
label1:
            {
                if(pos >= 100)
                    return;
                if(pos == jj_endpos + 1)
                {
                    jj_lasttokens[jj_endpos++] = kind;
                    break label0;
                }
                if(jj_endpos == 0)
                    break label0;
                jj_expentry = new int[jj_endpos];
                for(int i = 0; i < jj_endpos; i++)
                    jj_expentry[i] = jj_lasttokens[i];

                Iterator it = jj_expentries.iterator();
label2:
                do
                {
                    int oldentry[];
                    do
                    {
                        if(!it.hasNext())
                            break label1;
                        oldentry = (int[])(int[])it.next();
                    } while(oldentry.length != jj_expentry.length);
                    int i = 0;
                    do
                    {
                        if(i >= jj_expentry.length)
                            break label2;
                        if(oldentry[i] != jj_expentry[i])
                            continue label2;
                        i++;
                    } while(true);
                } while(true);
                jj_expentries.add(jj_expentry);
            }
            if(pos != 0)
                jj_lasttokens[(jj_endpos = pos) - 1] = kind;
        }
    }

    public ParseException generateParseException()
    {
        jj_expentries.clear();
        boolean la1tokens[] = new boolean[38];
        if(jj_kind >= 0)
        {
            la1tokens[jj_kind] = true;
            jj_kind = -1;
        }
        for(int i = 0; i < 22; i++)
        {
            if(jj_la1[i] != jj_gen)
                continue;
            for(int j = 0; j < 32; j++)
            {
                if((jj_la1_0[i] & 1 << j) != 0)
                    la1tokens[j] = true;
                if((jj_la1_1[i] & 1 << j) != 0)
                    la1tokens[32 + j] = true;
            }

        }

        for(int i = 0; i < 38; i++)
            if(la1tokens[i])
            {
                jj_expentry = new int[1];
                jj_expentry[0] = i;
                jj_expentries.add(jj_expentry);
            }

        jj_endpos = 0;
        jj_rescan_token();
        jj_add_error_token(0, 0);
        int exptokseq[][] = new int[jj_expentries.size()][];
        for(int i = 0; i < jj_expentries.size(); i++)
            exptokseq[i] = (int[])jj_expentries.get(i);

        return new ParseException(token, exptokseq, tokenImage);
    }

    public final void enable_tracing()
    {
    }

    public final void disable_tracing()
    {
    }

    private void jj_rescan_token()
    {
        jj_rescan = true;
        for(int i = 0; i < 2; i++)
            try
            {
                JJCalls p = jj_2_rtns[i];
                do
                {
                    if(p.gen > jj_gen)
                    {
                        jj_la = p.arg;
                        jj_lastpos = jj_scanpos = p.first;
                        switch(i)
                        {
                        case 0: // '\0'
                            jj_3_1();
                            break;

                        case 1: // '\001'
                            jj_3_2();
                            break;
                        }
                    }
                    p = p.next;
                } while(p != null);
            }
            catch(LookaheadSuccess ls) { }

        jj_rescan = false;
    }

    private void jj_save(int index, int xla)
    {
        JJCalls p = jj_2_rtns[index];
        do
        {
            if(p.gen <= jj_gen)
                break;
            if(p.next == null)
            {
                p = p.next = new JJCalls();
                break;
            }
            p = p.next;
        } while(true);
        p.gen = (jj_gen + xla) - jj_la;
        p.first = token;
        p.arg = xla;
    }

    private FileSourceDOT dot;
    private String sourceId;
    private boolean directed;
    private boolean strict;
    private HashMap globalNodesAttributes;
    private HashMap globalEdgesAttributes;
    private HashSet nodeAdded;
    public DOTParserTokenManager token_source;
    SimpleCharStream jj_input_stream;
    public Token token;
    public Token jj_nt;
    private int jj_ntk;
    private Token jj_scanpos;
    private Token jj_lastpos;
    private int jj_la;
    private int jj_gen;
    private final int jj_la1[];
    private static int jj_la1_0[];
    private static int jj_la1_1[];
    private final JJCalls jj_2_rtns[];
    private boolean jj_rescan;
    private int jj_gc;
    private final LookaheadSuccess jj_ls;
    private List jj_expentries;
    private int jj_expentry[];
    private int jj_kind;
    private int jj_lasttokens[];
    private int jj_endpos;

    static 
    {
        jj_la1_init_0();
        jj_la1_init_1();
    }
}
