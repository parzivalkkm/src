// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GMLParser.java

package org.graphstream.stream.file.gml;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import org.graphstream.stream.file.FileSourceGML;
import org.graphstream.util.parser.*;

// Referenced classes of package org.graphstream.stream.file.gml:
//            GMLContext, KeyValues, GMLParserTokenManager, GMLParserConstants

public class GMLParser
    implements Parser, GMLParserConstants
{

    public GMLParser(FileSourceGML gml, InputStream stream)
    {
        this(stream);
        ctx = new GMLContext(gml);
    }

    public GMLParser(FileSourceGML gml, Reader stream)
    {
        this(stream);
        ctx = new GMLContext(gml);
    }

    public boolean isInGraph()
    {
        return inGraph;
    }

    public void open()
        throws IOException, ParseException
    {
    }

    public boolean next()
        throws IOException, ParseException
    {
        KeyValues kv = null;
        kv = nextEvents();
        ctx.handleKeyValues(kv);
        return kv != null;
    }

    public boolean step()
        throws IOException, ParseException
    {
        KeyValues kv = null;
        for(step = false; (kv = nextEvents()) != null && !step;)
            ctx.handleKeyValues(kv);

        if(kv != null)
            ctx.setNextStep(kv);
        return kv != null;
    }

    public void close()
        throws IOException
    {
        jj_input_stream.close();
    }

    public final void start()
        throws ParseException
    {
        list();
    }

    public final void all()
        throws ParseException, IOException
    {
        KeyValues values = new KeyValues();
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 12: // '\f'
            graphStart();
            ctx.setIsInGraph(true);
            ctx.setDirected(false);
            break;

        case 13: // '\r'
            diGraphStart();
            ctx.setIsInGraph(true);
            ctx.setDirected(true);
            break;

        default:
            jj_la1[0] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
label0:
        do
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            case 12: // '\f'
            case 13: // '\r'
            default:
                jj_la1[1] = jj_gen;
                break label0;

            case 11: // '\013'
            case 14: // '\016'
            case 15: // '\017'
                String key = keyValue(values);
                values.key = key;
                ctx.handleKeyValues(values);
                values.clear();
                break;
            }
        while(true);
        graphEnd();
        values.key = null;
        inGraph = false;
        jj_consume_token(0);
    }

    public final void graphStart()
        throws ParseException
    {
        jj_consume_token(12);
        jj_consume_token(8);
    }

    public final void diGraphStart()
        throws ParseException
    {
        jj_consume_token(13);
        jj_consume_token(8);
    }

    public final void graphEnd()
        throws ParseException
    {
        jj_consume_token(9);
    }

    public final KeyValues nextEvents()
        throws ParseException
    {
        KeyValues values = new KeyValues();
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 12: // '\f'
            graphStart();
            values.key = null;
            ctx.setIsInGraph(true);
            ctx.setDirected(false);
            break;

        case 13: // '\r'
            diGraphStart();
            values.key = null;
            ctx.setIsInGraph(true);
            ctx.setDirected(true);
            break;

        case 9: // '\t'
            graphEnd();
            values.key = null;
            ctx.setIsInGraph(false);
            break;

        case 11: // '\013'
        case 14: // '\016'
        case 15: // '\017'
            String key = keyValue(values);
            values.key = key;
            break;

        case 0: // '\0'
            jj_consume_token(0);
            values = null;
            break;

        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        case 10: // '\n'
        default:
            jj_la1[2] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return values;
    }

    public final KeyValues list()
        throws ParseException
    {
        KeyValues values = new KeyValues();
label0:
        do
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            case 12: // '\f'
            case 13: // '\r'
            default:
                jj_la1[3] = jj_gen;
                break label0;

            case 11: // '\013'
            case 14: // '\016'
            case 15: // '\017'
                keyValue(values);
                break;
            }
        while(true);
        return values;
    }

    public final String keyValue(KeyValues values)
        throws ParseException
    {
        boolean isGraph = false;
label0:
        do
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            default:
                jj_la1[4] = jj_gen;
                break label0;

            case 15: // '\017'
                jj_consume_token(15);
                break;
            }
        while(true);
        Token k;
        String key;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 14: // '\016'
            k = jj_consume_token(14);
            key = k.image;
            if(key.equalsIgnoreCase("step"))
                step = true;
            break;

        case 11: // '\013'
            k = jj_consume_token(11);
            key = k.image.substring(1, k.image.length() - 2);
            break;

        default:
            jj_la1[5] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        Object v = value(key);
        values.put(key, v);
        values.line = k.beginLine;
        values.column = k.beginColumn;
        return key;
    }

    public final Object value(String key)
        throws ParseException
    {
        Object val;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 10: // '\n'
        {
            Token t = jj_consume_token(10);
            if(t.image.indexOf('.') < 0)
                val = Integer.valueOf(t.image);
            else
                val = Double.valueOf(t.image);
            break;
        }

        case 11: // '\013'
        {
            Token t = jj_consume_token(11);
            val = t.image.substring(1, t.image.length() - 1);
            break;
        }

        case 14: // '\016'
        {
            Token t = jj_consume_token(14);
            val = t.image;
            break;
        }

        case 8: // '\b'
        {
            jj_consume_token(8);
            KeyValues kv = list();
            val = kv;
            jj_consume_token(9);
            break;
        }

        case 9: // '\t'
        case 12: // '\f'
        case 13: // '\r'
        default:
        {
            jj_la1[6] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        }
        return val;
    }

    private static void jj_la1_init_0()
    {
        jj_la1_0 = (new int[] {
            12288, 51200, 64001, 51200, 32768, 18432, 19712
        });
    }

    public GMLParser(InputStream stream)
    {
        this(stream, ((String) (null)));
    }

    public GMLParser(InputStream stream, String encoding)
    {
        inGraph = false;
        jj_la1 = new int[7];
        jj_expentries = new ArrayList();
        jj_kind = -1;
        try
        {
            jj_input_stream = new SimpleCharStream(stream, encoding, 1, 1);
        }
        catch(UnsupportedEncodingException e)
        {
            throw new RuntimeException(e);
        }
        token_source = new GMLParserTokenManager(jj_input_stream);
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 7; i++)
            jj_la1[i] = -1;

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
        for(int i = 0; i < 7; i++)
            jj_la1[i] = -1;

    }

    public GMLParser(Reader stream)
    {
        inGraph = false;
        jj_la1 = new int[7];
        jj_expentries = new ArrayList();
        jj_kind = -1;
        jj_input_stream = new SimpleCharStream(stream, 1, 1);
        token_source = new GMLParserTokenManager(jj_input_stream);
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 7; i++)
            jj_la1[i] = -1;

    }

    public void ReInit(Reader stream)
    {
        jj_input_stream.ReInit(stream, 1, 1);
        token_source.ReInit(jj_input_stream);
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 7; i++)
            jj_la1[i] = -1;

    }

    public GMLParser(GMLParserTokenManager tm)
    {
        inGraph = false;
        jj_la1 = new int[7];
        jj_expentries = new ArrayList();
        jj_kind = -1;
        token_source = tm;
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 7; i++)
            jj_la1[i] = -1;

    }

    public void ReInit(GMLParserTokenManager tm)
    {
        token_source = tm;
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 7; i++)
            jj_la1[i] = -1;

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
            return token;
        } else
        {
            token = oldToken;
            jj_kind = kind;
            throw generateParseException();
        }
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

    public ParseException generateParseException()
    {
        jj_expentries.clear();
        boolean la1tokens[] = new boolean[16];
        if(jj_kind >= 0)
        {
            la1tokens[jj_kind] = true;
            jj_kind = -1;
        }
        for(int i = 0; i < 7; i++)
        {
            if(jj_la1[i] != jj_gen)
                continue;
            for(int j = 0; j < 32; j++)
                if((jj_la1_0[i] & 1 << j) != 0)
                    la1tokens[j] = true;

        }

        for(int i = 0; i < 16; i++)
            if(la1tokens[i])
            {
                jj_expentry = new int[1];
                jj_expentry[0] = i;
                jj_expentries.add(jj_expentry);
            }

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

    boolean inGraph;
    GMLContext ctx;
    boolean step;
    public GMLParserTokenManager token_source;
    SimpleCharStream jj_input_stream;
    public Token token;
    public Token jj_nt;
    private int jj_ntk;
    private int jj_gen;
    private final int jj_la1[];
    private static int jj_la1_0[];
    private List jj_expentries;
    private int jj_expentry[];
    private int jj_kind;

    static 
    {
        jj_la1_init_0();
    }
}
