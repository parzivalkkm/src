// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLPParser.java

package org.graphstream.stream.file.tlp;

import java.io.*;
import java.util.*;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.stream.SourceBase;
import org.graphstream.stream.file.FileSourceTLP;
import org.graphstream.util.parser.*;

// Referenced classes of package org.graphstream.stream.file.tlp:
//            TLPParserTokenManager, TLPParserConstants

public class TLPParser
    implements Parser, TLPParserConstants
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

        private static final long serialVersionUID = 0x9128d859e9fdbefbL;

        private LookaheadSuccess()
        {
        }

    }

    protected static class Cluster
    {

        int index;
        String name;
        LinkedList nodes;
        LinkedList edges;

        Cluster(int index, String name)
        {
            this.index = index;
            this.name = name;
            nodes = new LinkedList();
            edges = new LinkedList();
        }
    }

    protected static final class PropertyType extends Enum
    {

        public static PropertyType[] values()
        {
            return (PropertyType[])$VALUES.clone();
        }

        public static PropertyType valueOf(String name)
        {
            return (PropertyType)Enum.valueOf(org/graphstream/stream/file/tlp/TLPParser$PropertyType, name);
        }

        public static final PropertyType BOOL;
        public static final PropertyType COLOR;
        public static final PropertyType DOUBLE;
        public static final PropertyType LAYOUT;
        public static final PropertyType INT;
        public static final PropertyType SIZE;
        public static final PropertyType STRING;
        private static final PropertyType $VALUES[];

        static 
        {
            BOOL = new PropertyType("BOOL", 0);
            COLOR = new PropertyType("COLOR", 1);
            DOUBLE = new PropertyType("DOUBLE", 2);
            LAYOUT = new PropertyType("LAYOUT", 3);
            INT = new PropertyType("INT", 4);
            SIZE = new PropertyType("SIZE", 5);
            STRING = new PropertyType("STRING", 6);
            $VALUES = (new PropertyType[] {
                BOOL, COLOR, DOUBLE, LAYOUT, INT, SIZE, STRING
            });
        }

        private PropertyType(String s, int i)
        {
            super(s, i);
        }
    }


    public TLPParser(FileSourceTLP tlp, InputStream stream)
    {
        this(stream);
        init(tlp);
    }

    public TLPParser(FileSourceTLP tlp, Reader stream)
    {
        this(stream);
        init(tlp);
    }

    public void close()
        throws IOException
    {
        jj_input_stream.close();
        clusters.clear();
    }

    private void init(FileSourceTLP tlp)
    {
        this.tlp = tlp;
        sourceId = String.format("<DOT stream %x>", new Object[] {
            Long.valueOf(System.nanoTime())
        });
        clusters = new HashMap();
        stack = new Stack();
        root = new Cluster(0, "<root>");
        clusters.put(Integer.valueOf(0), root);
        stack.push(root);
    }

    private void addNode(String id)
        throws ParseException
    {
        if(stack.size() > 1 && (!root.nodes.contains(id) || !((Cluster)stack.get(stack.size() - 2)).nodes.contains(id)))
            throw new ParseException("parent cluster do not contain the node");
        if(stack.size() == 1)
            tlp.sendNodeAdded(sourceId, id);
        ((Cluster)stack.peek()).nodes.add(id);
    }

    private void addEdge(String id, String source, String target)
        throws ParseException
    {
        if(stack.size() > 1 && (!root.edges.contains(id) || !((Cluster)stack.get(stack.size() - 2)).edges.contains(id)))
            throw new ParseException((new StringBuilder()).append("parent cluster ").append(((Cluster)stack.get(stack.size() - 2)).name).append(" do not contain the edge").toString());
        if(stack.size() == 1)
            tlp.sendEdgeAdded(sourceId, id, source, target, false);
        ((Cluster)stack.peek()).edges.add(id);
    }

    private void includeEdge(String id)
        throws ParseException
    {
        if(stack.size() > 1 && (!root.edges.contains(id) || !((Cluster)stack.get(stack.size() - 2)).edges.contains(id)))
        {
            throw new ParseException((new StringBuilder()).append("parent cluster ").append(((Cluster)stack.get(stack.size() - 2)).name).append(" do not contain the edge").toString());
        } else
        {
            ((Cluster)stack.peek()).edges.add(id);
            return;
        }
    }

    private void graphAttribute(String key, Object value)
    {
        tlp.sendAttributeChangedEvent(sourceId, sourceId, org.graphstream.stream.SourceBase.ElementType.GRAPH, key, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, value);
    }

    private void pushCluster(int i, String name)
    {
        Cluster c = new Cluster(i, name);
        clusters.put(Integer.valueOf(i), c);
        stack.push(c);
    }

    private void popCluster()
    {
        if(stack.size() > 1)
            stack.pop();
    }

    private void newProperty(Integer cluster, String name, PropertyType type, String nodeDefault, String edgeDefault, HashMap nodes, HashMap edges)
    {
        Object nodeDefaultValue = convert(type, nodeDefault);
        Object edgeDefaultValue = convert(type, edgeDefault);
        Cluster c = (Cluster)clusters.get(cluster);
        String id;
        Object value;
        for(Iterator i$ = c.nodes.iterator(); i$.hasNext(); tlp.sendAttributeChangedEvent(sourceId, id, org.graphstream.stream.SourceBase.ElementType.NODE, name, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, value))
        {
            id = (String)i$.next();
            value = nodeDefaultValue;
            if(nodes.containsKey(id))
                value = convert(type, (String)nodes.get(id));
        }

        String id;
        Object value;
        for(Iterator i$ = c.edges.iterator(); i$.hasNext(); tlp.sendAttributeChangedEvent(sourceId, id, org.graphstream.stream.SourceBase.ElementType.EDGE, name, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, value))
        {
            id = (String)i$.next();
            value = edgeDefaultValue;
            if(edges.containsKey(id))
                value = convert(type, (String)edges.get(id));
        }

    }

    private Object convert(PropertyType type, String value)
    {
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$stream$file$tlp$TLPParser$PropertyType[];

            static 
            {
                $SwitchMap$org$graphstream$stream$file$tlp$TLPParser$PropertyType = new int[PropertyType.values().length];
                try
                {
                    $SwitchMap$org$graphstream$stream$file$tlp$TLPParser$PropertyType[PropertyType.BOOL.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$tlp$TLPParser$PropertyType[PropertyType.INT.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$tlp$TLPParser$PropertyType[PropertyType.DOUBLE.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$tlp$TLPParser$PropertyType[PropertyType.LAYOUT.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$tlp$TLPParser$PropertyType[PropertyType.COLOR.ordinal()] = 5;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$tlp$TLPParser$PropertyType[PropertyType.SIZE.ordinal()] = 6;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$tlp$TLPParser$PropertyType[PropertyType.STRING.ordinal()] = 7;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.stream.file.tlp.TLPParser.PropertyType[type.ordinal()])
        {
        case 1: // '\001'
            return Boolean.valueOf(value);

        case 2: // '\002'
            return Integer.valueOf(value);

        case 3: // '\003'
            return Double.valueOf(value);

        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
            return value;
        }
        return value;
    }

    public final void all()
        throws ParseException
    {
        tlp();
label0:
        do
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            default:
                jj_la1[0] = jj_gen;
                break label0;

            case 10: // '\n'
                statement();
                break;
            }
        while(true);
        jj_consume_token(11);
        jj_consume_token(0);
    }

    public final boolean next()
        throws ParseException
    {
        boolean hasMore = false;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 10: // '\n'
            statement();
            hasMore = true;
            break;

        case 0: // '\0'
            jj_consume_token(0);
            break;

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
        tlp();
    }

    private final void tlp()
        throws ParseException
    {
        jj_consume_token(10);
        jj_consume_token(12);
        jj_consume_token(26);
        for(; jj_2_1(2); headers());
    }

    private final void headers()
        throws ParseException
    {
        jj_consume_token(10);
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 20: // '\024'
        {
            jj_consume_token(20);
            String s = string();
            graphAttribute("date", s);
            break;
        }

        case 19: // '\023'
        {
            jj_consume_token(19);
            String s = string();
            graphAttribute("author", s);
            break;
        }

        case 21: // '\025'
        {
            jj_consume_token(21);
            String s = string();
            graphAttribute("comments", s);
            break;
        }

        default:
        {
            jj_la1[2] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        }
        jj_consume_token(11);
    }

    private final void statement()
        throws ParseException
    {
        if(jj_2_2(2))
            nodes();
        else
        if(jj_2_3(2))
            edge();
        else
        if(jj_2_4(2))
            cluster();
        else
        if(jj_2_5(2))
        {
            property();
        } else
        {
            jj_consume_token(-1);
            throw new ParseException();
        }
    }

    private final void nodes()
        throws ParseException
    {
        jj_consume_token(10);
        jj_consume_token(15);
label0:
        do
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            default:
                jj_la1[3] = jj_gen;
                break label0;

            case 24: // '\030'
                Token i = jj_consume_token(24);
                addNode(i.image);
                break;
            }
        while(true);
        jj_consume_token(11);
    }

    private final void edge()
        throws ParseException
    {
        jj_consume_token(10);
        jj_consume_token(16);
        Token i = jj_consume_token(24);
        Token s = jj_consume_token(24);
        Token t = jj_consume_token(24);
        jj_consume_token(11);
        addEdge(i.image, s.image, t.image);
    }

    private final void edges()
        throws ParseException
    {
        jj_consume_token(10);
        jj_consume_token(17);
label0:
        do
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            default:
                jj_la1[4] = jj_gen;
                break label0;

            case 24: // '\030'
                Token i = jj_consume_token(24);
                includeEdge(i.image);
                break;
            }
        while(true);
        jj_consume_token(11);
    }

    private final void cluster()
        throws ParseException
    {
        jj_consume_token(10);
        jj_consume_token(18);
        Token index = jj_consume_token(24);
        String name = string();
        pushCluster(Integer.valueOf(index.image).intValue(), name);
        nodes();
        edges();
label0:
        do
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            default:
                jj_la1[5] = jj_gen;
                break label0;

            case 10: // '\n'
                cluster();
                break;
            }
        while(true);
        jj_consume_token(11);
        popCluster();
    }

    private final void property()
        throws ParseException
    {
        HashMap nodes = new HashMap();
        HashMap edges = new HashMap();
        jj_consume_token(10);
        jj_consume_token(22);
        Integer cluster = integer();
        PropertyType type = type();
        String name = string();
        jj_consume_token(10);
        jj_consume_token(23);
        String nodeDefault = string();
        String edgeDefault = string();
        jj_consume_token(11);
label0:
        do
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            default:
                jj_la1[6] = jj_gen;
                break label0;

            case 10: // '\n'
                jj_consume_token(10);
                switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
                {
                case 14: // '\016'
                {
                    jj_consume_token(14);
                    Token t = jj_consume_token(24);
                    String value = string();
                    nodes.put(t.image, value);
                    break;
                }

                case 16: // '\020'
                {
                    jj_consume_token(16);
                    Token t = jj_consume_token(24);
                    String value = string();
                    edges.put(t.image, value);
                    break;
                }

                default:
                {
                    jj_la1[7] = jj_gen;
                    jj_consume_token(-1);
                    throw new ParseException();
                }
                }
                jj_consume_token(11);
                break;
            }
        while(true);
        jj_consume_token(11);
        newProperty(cluster, name, type, nodeDefault, edgeDefault, nodes, edges);
    }

    private final PropertyType type()
        throws ParseException
    {
        Token t = jj_consume_token(27);
        return PropertyType.valueOf(t.image.toUpperCase());
    }

    private final String string()
        throws ParseException
    {
        Token t = jj_consume_token(26);
        return t.image.substring(1, t.image.length() - 1);
    }

    private final Integer integer()
        throws ParseException
    {
        Token t = jj_consume_token(24);
        return Integer.valueOf(t.image);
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

    private boolean jj_2_3(int xla)
    {
        jj_la = xla;
        jj_lastpos = jj_scanpos = token;
        boolean flag = !jj_3_3();
        jj_save(2, xla);
        return flag;
        LookaheadSuccess ls;
        ls;
        boolean flag1 = true;
        jj_save(2, xla);
        return flag1;
        Exception exception;
        exception;
        jj_save(2, xla);
        throw exception;
    }

    private boolean jj_2_4(int xla)
    {
        jj_la = xla;
        jj_lastpos = jj_scanpos = token;
        boolean flag = !jj_3_4();
        jj_save(3, xla);
        return flag;
        LookaheadSuccess ls;
        ls;
        boolean flag1 = true;
        jj_save(3, xla);
        return flag1;
        Exception exception;
        exception;
        jj_save(3, xla);
        throw exception;
    }

    private boolean jj_2_5(int xla)
    {
        jj_la = xla;
        jj_lastpos = jj_scanpos = token;
        boolean flag = !jj_3_5();
        jj_save(4, xla);
        return flag;
        LookaheadSuccess ls;
        ls;
        boolean flag1 = true;
        jj_save(4, xla);
        return flag1;
        Exception exception;
        exception;
        jj_save(4, xla);
        throw exception;
    }

    private boolean jj_3_1()
    {
        return jj_3R_7();
    }

    private boolean jj_3_5()
    {
        return jj_3R_11();
    }

    private boolean jj_3R_9()
    {
        if(jj_scan_token(10))
            return true;
        return jj_scan_token(16);
    }

    private boolean jj_3_4()
    {
        return jj_3R_10();
    }

    private boolean jj_3_3()
    {
        return jj_3R_9();
    }

    private boolean jj_3R_14()
    {
        return jj_scan_token(21);
    }

    private boolean jj_3R_13()
    {
        return jj_scan_token(19);
    }

    private boolean jj_3_2()
    {
        return jj_3R_8();
    }

    private boolean jj_3R_12()
    {
        return jj_scan_token(20);
    }

    private boolean jj_3R_11()
    {
        if(jj_scan_token(10))
            return true;
        return jj_scan_token(22);
    }

    private boolean jj_3R_10()
    {
        if(jj_scan_token(10))
            return true;
        return jj_scan_token(18);
    }

    private boolean jj_3R_7()
    {
        if(jj_scan_token(10))
            return true;
        Token xsp = jj_scanpos;
        if(jj_3R_12())
        {
            jj_scanpos = xsp;
            if(jj_3R_13())
            {
                jj_scanpos = xsp;
                if(jj_3R_14())
                    return true;
            }
        }
        return false;
    }

    private boolean jj_3R_8()
    {
        if(jj_scan_token(10))
            return true;
        return jj_scan_token(15);
    }

    private static void jj_la1_init_0()
    {
        jj_la1_0 = (new int[] {
            1024, 1025, 0x380000, 0x1000000, 0x1000000, 1024, 1024, 0x14000
        });
    }

    public TLPParser(InputStream stream)
    {
        this(stream, ((String) (null)));
    }

    public TLPParser(InputStream stream, String encoding)
    {
        jj_la1 = new int[8];
        jj_2_rtns = new JJCalls[5];
        jj_rescan = false;
        jj_gc = 0;
        jj_ls = new LookaheadSuccess(null);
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
        token_source = new TLPParserTokenManager(jj_input_stream);
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 8; i++)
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
        for(int i = 0; i < 8; i++)
            jj_la1[i] = -1;

        for(int i = 0; i < jj_2_rtns.length; i++)
            jj_2_rtns[i] = new JJCalls();

    }

    public TLPParser(Reader stream)
    {
        jj_la1 = new int[8];
        jj_2_rtns = new JJCalls[5];
        jj_rescan = false;
        jj_gc = 0;
        jj_ls = new LookaheadSuccess(null);
        jj_expentries = new ArrayList();
        jj_kind = -1;
        jj_lasttokens = new int[100];
        jj_input_stream = new SimpleCharStream(stream, 1, 1);
        token_source = new TLPParserTokenManager(jj_input_stream);
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 8; i++)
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
        for(int i = 0; i < 8; i++)
            jj_la1[i] = -1;

        for(int i = 0; i < jj_2_rtns.length; i++)
            jj_2_rtns[i] = new JJCalls();

    }

    public TLPParser(TLPParserTokenManager tm)
    {
        jj_la1 = new int[8];
        jj_2_rtns = new JJCalls[5];
        jj_rescan = false;
        jj_gc = 0;
        jj_ls = new LookaheadSuccess(null);
        jj_expentries = new ArrayList();
        jj_kind = -1;
        jj_lasttokens = new int[100];
        token_source = tm;
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 8; i++)
            jj_la1[i] = -1;

        for(int i = 0; i < jj_2_rtns.length; i++)
            jj_2_rtns[i] = new JJCalls();

    }

    public void ReInit(TLPParserTokenManager tm)
    {
        token_source = tm;
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 8; i++)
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
        boolean la1tokens[] = new boolean[28];
        if(jj_kind >= 0)
        {
            la1tokens[jj_kind] = true;
            jj_kind = -1;
        }
        for(int i = 0; i < 8; i++)
        {
            if(jj_la1[i] != jj_gen)
                continue;
            for(int j = 0; j < 32; j++)
                if((jj_la1_0[i] & 1 << j) != 0)
                    la1tokens[j] = true;

        }

        for(int i = 0; i < 28; i++)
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
        for(int i = 0; i < 5; i++)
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

                        case 2: // '\002'
                            jj_3_3();
                            break;

                        case 3: // '\003'
                            jj_3_4();
                            break;

                        case 4: // '\004'
                            jj_3_5();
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

    private FileSourceTLP tlp;
    private String sourceId;
    private Cluster root;
    private HashMap clusters;
    private Stack stack;
    public TLPParserTokenManager token_source;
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
    }
}
