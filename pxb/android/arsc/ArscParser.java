// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArscParser.java

package pxb.android.arsc;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pxb.android.ResConst;
import pxb.android.StringItems;

// Referenced classes of package pxb.android.arsc:
//            ResEntry, BagValue, Pkg, Config, 
//            Value, ResSpec, Type

public class ArscParser
    implements ResConst
{
    class Chunk
    {

        public final int headSize;
        public final int location;
        public final int size;
        public final int type;
        final ArscParser this$0;

        public Chunk()
        {
            this.this$0 = ArscParser.this;
            super();
            location = in.position();
            type = in.getShort() & 0xffff;
            headSize = in.getShort() & 0xffff;
            size = in.getInt();
            ArscParser.D("[%08x]type: %04x, headsize: %04x, size:%08x", new Object[] {
                Integer.valueOf(location), Integer.valueOf(type), Integer.valueOf(headSize), Integer.valueOf(size)
            });
        }
    }


    private static transient void D(String fmt, Object args[])
    {
        if(logger.isTraceEnabled())
            logger.trace(String.format(fmt, args));
    }

    public ArscParser(byte b[])
    {
        fileSize = -1;
        pkgs = new ArrayList();
        in = ByteBuffer.wrap(b).order(ByteOrder.LITTLE_ENDIAN);
    }

    public List parse()
        throws IOException
    {
        if(fileSize < 0)
        {
            Chunk head = new Chunk();
            if(head.type != 2)
                throw new RuntimeException();
            fileSize = head.size;
            in.getInt();
        }
        Chunk chunk;
        for(; in.hasRemaining(); in.position(chunk.location + chunk.size))
        {
            chunk = new Chunk();
            switch(chunk.type)
            {
            case 1: // '\001'
                strings = StringItems.read(in);
                if(logger.isTraceEnabled())
                {
                    for(int i = 0; i < strings.length; i++)
                        D("STR [%08x] %s", new Object[] {
                            Integer.valueOf(i), strings[i]
                        });

                }
                break;

            case 512: 
                readPackage(in);
                break;
            }
        }

        return pkgs;
    }

    private void readEntry(Config config, ResSpec spec)
    {
        D("[%08x]read ResTable_entry", new Object[] {
            Integer.valueOf(in.position())
        });
        int size = in.getShort();
        D("ResTable_entry %d", new Object[] {
            Integer.valueOf(size)
        });
        int flags = in.getShort();
        int keyStr = in.getInt();
        spec.updateName(keyNamesX[keyStr]);
        ResEntry resEntry = new ResEntry(flags, spec);
        if(0 != (flags & 1))
        {
            int parent = in.getInt();
            int count = in.getInt();
            BagValue bag = new BagValue(parent);
            for(int i = 0; i < count; i++)
            {
                java.util.Map.Entry entry = new java.util.AbstractMap.SimpleEntry(Integer.valueOf(in.getInt()), readValue());
                bag.map.add(entry);
            }

            resEntry.value = bag;
        } else
        {
            resEntry.value = readValue();
        }
        config.resources.put(Integer.valueOf(spec.id), resEntry);
    }

    private void readPackage(ByteBuffer in)
        throws IOException
    {
        int pid = in.getInt() % 255;
        int nextPisition = in.position() + 256;
        StringBuilder sb = new StringBuilder(32);
        int i = 0;
        do
        {
            if(i >= 128)
                break;
            int s = in.getShort();
            if(s == 0)
                break;
            sb.append((char)s);
            i++;
        } while(true);
        String name = sb.toString();
        in.position(nextPisition);
        pkg = new Pkg(pid, name);
        pkgs.add(pkg);
        int typeStringOff = in.getInt();
        int typeNameCount = in.getInt();
        int keyStringOff = in.getInt();
        int specNameCount = in.getInt();
        Chunk chunk = new Chunk();
        if(chunk.type != 1)
            throw new RuntimeException();
        typeNamesX = StringItems.read(in);
        in.position(chunk.location + chunk.size);
        chunk = new Chunk();
        if(chunk.type != 1)
            throw new RuntimeException();
        keyNamesX = StringItems.read(in);
        if(logger.isTraceEnabled())
        {
            for(int i = 0; i < keyNamesX.length; i++)
                D("STR [%08x] %s", new Object[] {
                    Integer.valueOf(i), keyNamesX[i]
                });

        }
        in.position(chunk.location + chunk.size);
label0:
        for(; in.hasRemaining(); in.position(chunk.location + chunk.size))
        {
            chunk = new Chunk();
            switch(chunk.type)
            {
            default:
            {
                break label0;
            }

            case 514: 
            {
                D("[%08x]read spec", new Object[] {
                    Integer.valueOf(in.position() - 8)
                });
                int tid = in.get() & 0xff;
                in.get();
                in.getShort();
                int entryCount = in.getInt();
                Type t = pkg.getType(tid, typeNamesX[tid - 1], entryCount);
                for(int i = 0; i < entryCount; i++)
                    t.getSpec(i).flags = in.getInt();

                break;
            }

            case 513: 
            {
                D("[%08x]read config", new Object[] {
                    Integer.valueOf(in.position() - 8)
                });
                int tid = in.get() & 0xff;
                in.get();
                in.getShort();
                int entryCount = in.getInt();
                Type t = pkg.getType(tid, typeNamesX[tid - 1], entryCount);
                int entriesStart = in.getInt();
                D("[%08x]read config id", new Object[] {
                    Integer.valueOf(in.position())
                });
                int p = in.position();
                int size = in.getInt();
                byte data[] = new byte[size];
                in.position(p);
                in.get(data);
                Config config = new Config(data, entryCount);
                in.position(chunk.location + chunk.headSize);
                D("[%08x]read config entry offset", new Object[] {
                    Integer.valueOf(in.position())
                });
                int entrys[] = new int[entryCount];
                for(int i = 0; i < entryCount; i++)
                    entrys[i] = in.getInt();

                D("[%08x]read config entrys", new Object[] {
                    Integer.valueOf(in.position())
                });
                for(int i = 0; i < entrys.length; i++)
                    if(entrys[i] != -1)
                    {
                        in.position(chunk.location + entriesStart + entrys[i]);
                        ResSpec spec = t.getSpec(i);
                        readEntry(config, spec);
                    }

                t.addConfig(config);
                break;
            }
            }
        }

    }

    private Object readValue()
    {
        int size1 = in.getShort();
        int zero = in.get();
        int type = in.get() & 0xff;
        int data = in.getInt();
        String raw = null;
        if(type == 3)
            raw = strings[data];
        return new Value(type, data, raw);
    }

    private static final Logger logger = LoggerFactory.getLogger(pxb/android/arsc/ArscParser);
    static final int ENGRY_FLAG_PUBLIC = 2;
    static final short ENTRY_FLAG_COMPLEX = 1;
    public static final int TYPE_STRING = 3;
    private int fileSize;
    private ByteBuffer in;
    private String keyNamesX[];
    private Pkg pkg;
    private List pkgs;
    private String strings[];
    private String typeNamesX[];



}
