// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParsingTables.java

package beaver;

import java.io.*;
import java.util.zip.InflaterInputStream;

public final class ParsingTables
{

    public ParsingTables(Class impl_class)
    {
        this(getSpecAsResourceStream(impl_class));
    }

    public ParsingTables(String spec)
    {
        this(((InputStream) (new ByteArrayInputStream(decode(spec)))));
    }

    private ParsingTables(InputStream in)
    {
        DataInputStream data = new DataInputStream(new InflaterInputStream(in));
        int len = data.readInt();
        actions = new short[len];
        for(int i = 0; i < len; i++)
            actions[i] = data.readShort();

        lookaheads = new short[len];
        for(int i = 0; i < len; i++)
            lookaheads[i] = data.readShort();

        len = data.readInt();
        actn_offsets = new int[len];
        for(int i = 0; i < len; i++)
            actn_offsets[i] = data.readInt();

        goto_offsets = new int[len];
        for(int i = 0; i < len; i++)
            goto_offsets[i] = data.readInt();

        len = data.readInt();
        compressed = len != 0;
        if(compressed)
        {
            default_actions = new short[len];
            for(int i = 0; i < len; i++)
                default_actions[i] = data.readShort();

        } else
        {
            default_actions = null;
        }
        int min_nt_id = 0x7fffffff;
        len = data.readInt();
        rule_infos = new int[len];
        for(int i = 0; i < len; i++)
        {
            rule_infos[i] = data.readInt();
            min_nt_id = Math.min(min_nt_id, rule_infos[i] >>> 16);
        }

        n_term = min_nt_id;
        error_symbol_id = data.readShort();
        data.close();
        break MISSING_BLOCK_LABEL_351;
        Exception exception;
        exception;
        data.close();
        throw exception;
        IOException e;
        e;
        throw new IllegalStateException((new StringBuilder()).append("cannot initialize parser tables: ").append(e.getMessage()).toString());
    }

    final short findFirstTerminal(int state)
    {
        int offset = actn_offsets[state];
        short term_id = offset >= 0 ? 0 : (short)(-offset);
        do
        {
            if(term_id >= n_term)
                break;
            int index = offset + term_id;
            if(index >= lookaheads.length)
                break;
            if(lookaheads[index] == term_id)
                return term_id;
            term_id++;
        } while(true);
        return -1;
    }

    final short findParserAction(int state, short lookahead)
    {
        int index = actn_offsets[state];
        if(index != 0x80000000)
        {
            index += lookahead;
            if(0 <= index && index < actions.length && lookaheads[index] == lookahead)
                return actions[index];
        }
        return compressed ? default_actions[state] : 0;
    }

    final short findNextState(int state, short lookahead)
    {
        int index = goto_offsets[state];
        if(index != 0x80000000)
        {
            index += lookahead;
            if(0 <= index && index < actions.length && lookaheads[index] == lookahead)
                return actions[index];
        }
        return compressed ? default_actions[state] : 0;
    }

    static byte[] decode(String spec)
    {
        char chars[] = spec.toCharArray();
        if(chars.length % 4 != 0)
            throw new IllegalArgumentException("corrupted encoding");
        int len = (chars.length / 4) * 3;
        byte bytes[] = new byte[chars[chars.length - 1] != '=' ? len : chars[chars.length - 2] != '=' ? len - 1 : len - 2];
        len -= 3;
        int ci = 0;
        int bi;
        int acc;
        for(bi = 0; bi < len;)
        {
            acc = decode(chars[ci++]) << 18 | decode(chars[ci++]) << 12 | decode(chars[ci++]) << 6 | decode(chars[ci++]);
            bytes[bi++] = (byte)(acc >> 16);
            bytes[bi++] = (byte)(acc >> 8 & 0xff);
            bytes[bi++] = (byte)(acc & 0xff);
        }

        acc = decode(chars[ci++]) << 18 | decode(chars[ci++]) << 12 | decode(chars[ci++]) << 6 | decode(chars[ci++]);
        bytes[bi++] = (byte)(acc >> 16);
        if(bi < bytes.length)
        {
            bytes[bi++] = (byte)(acc >> 8 & 0xff);
            if(bi < bytes.length)
                bytes[bi++] = (byte)(acc & 0xff);
        }
        return bytes;
    }

    static int decode(char c)
    {
        if(c <= '9')
        {
            if(c >= '0')
                return c - 48;
            if(c == '#')
                return 62;
            if(c == '$')
                return 63;
        } else
        if(c <= 'Z')
        {
            if(c >= 'A')
                return (c - 65) + 10;
            if(c == '=')
                return 0;
        } else
        if('a' <= c && c <= 'z')
            return (c - 97) + 36;
        throw new IllegalStateException((new StringBuilder()).append("illegal encoding character '").append(c).append("'").toString());
    }

    static InputStream getSpecAsResourceStream(Class impl_class)
    {
        String name = impl_class.getName();
        name = (new StringBuilder()).append(name.substring(name.lastIndexOf('.') + 1)).append(".spec").toString();
        InputStream spec_stream = impl_class.getResourceAsStream(name);
        if(spec_stream == null)
            throw new IllegalStateException("parser specification not found");
        else
            return spec_stream;
    }

    private final short actions[];
    final short lookaheads[];
    final int actn_offsets[];
    private final int goto_offsets[];
    private final short default_actions[];
    final int rule_infos[];
    final short error_symbol_id;
    final boolean compressed;
    final int n_term;
    static final int UNUSED_OFFSET = 0x80000000;
}
