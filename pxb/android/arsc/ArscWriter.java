// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArscWriter.java

package pxb.android.arsc;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.*;
import pxb.android.*;
import pxb.android.axml.Util;

// Referenced classes of package pxb.android.arsc:
//            ArscParser, Type, Config, ResEntry, 
//            BagValue, Pkg, Value, ResSpec

public class ArscWriter
    implements ResConst
{
    private static class PkgCtx
    {

        public void addKeyName(String name)
        {
            if(keyNames.containsKey(name))
            {
                return;
            } else
            {
                StringItem stringItem = new StringItem(name);
                keyNames.put(name, stringItem);
                keyNames0.add(stringItem);
                return;
            }
        }

        public void addTypeName(int id, String name)
        {
            for(; typeNames.size() <= id; typeNames.add(null));
            StringItem item = (StringItem)typeNames.get(id);
            if(item == null)
                typeNames.set(id, new StringItem(name));
            else
                throw new RuntimeException();
        }

        Map keyNames;
        StringItems keyNames0;
        public int keyStringOff;
        int offset;
        Pkg pkg;
        int pkgSize;
        List typeNames;
        StringItems typeNames0;
        int typeStringOff;

        private PkgCtx()
        {
            keyNames = new HashMap();
            keyNames0 = new StringItems();
            typeNames = new ArrayList();
            typeNames0 = new StringItems();
        }

    }


    private static transient void D(String s, Object aobj[])
    {
    }

    public ArscWriter(List pkgs)
    {
        ctxs = new ArrayList(5);
        strTable = new TreeMap();
        strTable0 = new StringItems();
        this.pkgs = pkgs;
    }

    public static transient void main(String args[])
        throws IOException
    {
        if(args.length < 2)
        {
            System.err.println("asrc-write-test in.arsc out.arsc");
            return;
        } else
        {
            byte data[] = Util.readFile(new File(args[0]));
            List pkgs = (new ArscParser(data)).parse();
            byte data2[] = (new ArscWriter(pkgs)).toByteArray();
            Util.writeFile(data2, new File(args[1]));
            return;
        }
    }

    private void addString(String str)
    {
        if(strTable.containsKey(str))
        {
            return;
        } else
        {
            StringItem stringItem = new StringItem(str);
            strTable.put(str, stringItem);
            strTable0.add(stringItem);
            return;
        }
    }

    private int count()
    {
        int size = 0;
        size += 12;
        int stringSize = strTable0.getSize();
        if(stringSize % 4 != 0)
            stringSize += 4 - stringSize % 4;
        size += 8 + stringSize;
        for(Iterator iterator = ctxs.iterator(); iterator.hasNext();)
        {
            PkgCtx ctx = (PkgCtx)iterator.next();
            ctx.offset = size;
            int pkgSize = 0;
            pkgSize += 268;
            pkgSize += 16;
            ctx.typeStringOff = pkgSize;
            int stringSize = ctx.typeNames0.getSize();
            if(stringSize % 4 != 0)
                stringSize += 4 - stringSize % 4;
            pkgSize += 8 + stringSize;
            ctx.keyStringOff = pkgSize;
            stringSize = ctx.keyNames0.getSize();
            if(stringSize % 4 != 0)
                stringSize += 4 - stringSize % 4;
            pkgSize += 8 + stringSize;
            for(Iterator iterator1 = ctx.pkg.types.values().iterator(); iterator1.hasNext();)
            {
                Type type = (Type)iterator1.next();
                type.wPosition = size + pkgSize;
                pkgSize += 16 + 4 * type.specs.length;
                Iterator iterator2 = type.configs.iterator();
                while(iterator2.hasNext()) 
                {
                    Config config = (Config)iterator2.next();
                    config.wPosition = pkgSize + size;
                    int configBasePostion = pkgSize;
                    pkgSize += 20;
                    int size0 = config.id.length;
                    if(size0 % 4 != 0)
                        size0 += 4 - size0 % 4;
                    pkgSize += size0;
                    if(pkgSize - configBasePostion > 56)
                        throw new RuntimeException("config id  too big");
                    pkgSize = configBasePostion + 56;
                    pkgSize += 4 * config.entryCount;
                    config.wEntryStart = pkgSize - configBasePostion;
                    int entryBase = pkgSize;
                    for(Iterator iterator3 = config.resources.values().iterator(); iterator3.hasNext();)
                    {
                        ResEntry e = (ResEntry)iterator3.next();
                        e.wOffset = pkgSize - entryBase;
                        pkgSize += 8;
                        if(e.value instanceof BagValue)
                        {
                            BagValue big = (BagValue)e.value;
                            pkgSize += 8 + big.map.size() * 12;
                        } else
                        {
                            pkgSize += 8;
                        }
                    }

                    config.wChunkSize = pkgSize - configBasePostion;
                }
            }

            ctx.pkgSize = pkgSize;
            size += pkgSize;
        }

        return size;
    }

    private List prepare()
        throws IOException
    {
        PkgCtx ctx;
        for(Iterator iterator = pkgs.iterator(); iterator.hasNext(); ctx.typeNames0.prepare())
        {
            Pkg pkg = (Pkg)iterator.next();
            ctx = new PkgCtx();
            ctx.pkg = pkg;
            ctxs.add(ctx);
            for(Iterator iterator1 = pkg.types.values().iterator(); iterator1.hasNext();)
            {
                Type type = (Type)iterator1.next();
                ctx.addTypeName(type.id - 1, type.name);
                ResSpec aresspec[] = type.specs;
                int i = aresspec.length;
                for(int j = 0; j < i; j++)
                {
                    ResSpec spec = aresspec[j];
                    ctx.addKeyName(spec.name);
                }

                Iterator iterator2 = type.configs.iterator();
                while(iterator2.hasNext()) 
                {
                    Config config = (Config)iterator2.next();
                    Iterator iterator3 = config.resources.values().iterator();
                    while(iterator3.hasNext()) 
                    {
                        ResEntry e = (ResEntry)iterator3.next();
                        Object object = e.value;
                        if(object instanceof BagValue)
                            travelBagValue((BagValue)object);
                        else
                            travelValue((Value)object);
                    }
                }
            }

            ctx.keyNames0.prepare();
            ctx.typeNames0.addAll(ctx.typeNames);
        }

        strTable0.prepare();
        return ctxs;
    }

    public byte[] toByteArray()
        throws IOException
    {
        prepare();
        int size = count();
        ByteBuffer out = ByteBuffer.allocate(size).order(ByteOrder.LITTLE_ENDIAN);
        write(out, size);
        return out.array();
    }

    private void travelBagValue(BagValue bag)
    {
        java.util.Map.Entry e;
        for(Iterator iterator = bag.map.iterator(); iterator.hasNext(); travelValue((Value)e.getValue()))
            e = (java.util.Map.Entry)iterator.next();

    }

    private void travelValue(Value v)
    {
        if(v.raw != null)
            addString(v.raw);
    }

    private void write(ByteBuffer out, int size)
        throws IOException
    {
        out.putInt(0xc0002);
        out.putInt(size);
        out.putInt(ctxs.size());
        int stringSize = strTable0.getSize();
        int padding = 0;
        if(stringSize % 4 != 0)
            padding = 4 - stringSize % 4;
        out.putInt(0x1c0001);
        out.putInt(stringSize + padding + 8);
        strTable0.write(out);
        out.put(new byte[padding]);
        for(Iterator iterator = ctxs.iterator(); iterator.hasNext();)
        {
            PkgCtx pctx = (PkgCtx)iterator.next();
            if(out.position() != pctx.offset)
                throw new RuntimeException();
            int basePosition = out.position();
            out.putInt(0x11c0200);
            out.putInt(pctx.pkgSize);
            out.putInt(pctx.pkg.id);
            int p = out.position();
            out.put(pctx.pkg.name.getBytes("UTF-16LE"));
            out.position(p + 256);
            out.putInt(pctx.typeStringOff);
            out.putInt(pctx.typeNames0.size());
            out.putInt(pctx.keyStringOff);
            out.putInt(pctx.keyNames0.size());
            if(out.position() - basePosition != pctx.typeStringOff)
                throw new RuntimeException();
            int stringSize = pctx.typeNames0.getSize();
            int padding = 0;
            if(stringSize % 4 != 0)
                padding = 4 - stringSize % 4;
            out.putInt(0x1c0001);
            out.putInt(stringSize + padding + 8);
            pctx.typeNames0.write(out);
            out.put(new byte[padding]);
            if(out.position() - basePosition != pctx.keyStringOff)
                throw new RuntimeException();
            stringSize = pctx.keyNames0.getSize();
            padding = 0;
            if(stringSize % 4 != 0)
                padding = 4 - stringSize % 4;
            out.putInt(0x1c0001);
            out.putInt(stringSize + padding + 8);
            pctx.keyNames0.write(out);
            out.put(new byte[padding]);
            Iterator iterator1 = pctx.pkg.types.values().iterator();
            while(iterator1.hasNext()) 
            {
                Type t = (Type)iterator1.next();
                D("[%08x]write spec", new Object[] {
                    Integer.valueOf(out.position()), t.name
                });
                if(t.wPosition != out.position())
                    throw new RuntimeException();
                out.putInt(0x100202);
                out.putInt(16 + 4 * t.specs.length);
                out.putInt(t.id);
                out.putInt(t.specs.length);
                ResSpec aresspec[] = t.specs;
                int j = aresspec.length;
                for(int k = 0; k < j; k++)
                {
                    ResSpec spec = aresspec[k];
                    out.putInt(spec.flags);
                }

                Iterator iterator2 = t.configs.iterator();
                while(iterator2.hasNext()) 
                {
                    Config config = (Config)iterator2.next();
                    D("[%08x]write config", new Object[] {
                        Integer.valueOf(out.position())
                    });
                    int typeConfigPosition = out.position();
                    if(config.wPosition != typeConfigPosition)
                        throw new RuntimeException();
                    out.putInt(0x380201);
                    out.putInt(config.wChunkSize);
                    out.putInt(t.id);
                    out.putInt(t.specs.length);
                    out.putInt(config.wEntryStart);
                    D("[%08x]write config ids", new Object[] {
                        Integer.valueOf(out.position())
                    });
                    out.put(config.id);
                    int size0 = config.id.length;
                    int padding = 0;
                    if(size0 % 4 != 0)
                        padding = 4 - size0 % 4;
                    out.put(new byte[padding]);
                    out.position(typeConfigPosition + 56);
                    D("[%08x]write config entry offsets", new Object[] {
                        Integer.valueOf(out.position())
                    });
                    for(int i = 0; i < config.entryCount; i++)
                    {
                        ResEntry entry = (ResEntry)config.resources.get(Integer.valueOf(i));
                        if(entry == null)
                            out.putInt(-1);
                        else
                            out.putInt(entry.wOffset);
                    }

                    if(out.position() - typeConfigPosition != config.wEntryStart)
                        throw new RuntimeException();
                    D("[%08x]write config entrys", new Object[] {
                        Integer.valueOf(out.position())
                    });
                    Iterator iterator3 = config.resources.values().iterator();
                    while(iterator3.hasNext()) 
                    {
                        ResEntry e = (ResEntry)iterator3.next();
                        D("[%08x]ResTable_entry", new Object[] {
                            Integer.valueOf(out.position())
                        });
                        boolean isBag = e.value instanceof BagValue;
                        out.putShort((short)(isBag ? 16 : 8));
                        int flag = e.flag;
                        if(isBag)
                            flag |= 1;
                        else
                            flag &= -2;
                        out.putShort((short)flag);
                        out.putInt(((StringItem)pctx.keyNames.get(e.spec.name)).index);
                        if(isBag)
                        {
                            BagValue bag = (BagValue)e.value;
                            out.putInt(bag.parent);
                            out.putInt(bag.map.size());
                            Iterator iterator4 = bag.map.iterator();
                            while(iterator4.hasNext()) 
                            {
                                java.util.Map.Entry entry = (java.util.Map.Entry)iterator4.next();
                                out.putInt(((Integer)entry.getKey()).intValue());
                                writeValue((Value)entry.getValue(), out);
                            }
                        } else
                        {
                            writeValue((Value)e.value, out);
                        }
                    }
                }
            }
        }

    }

    private void writeValue(Value value, ByteBuffer out)
    {
        out.putShort((short)8);
        out.put((byte)0);
        out.put((byte)value.type);
        if(value.type == 3)
            out.putInt(((StringItem)strTable.get(value.raw)).index);
        else
            out.putInt(value.data);
    }

    private List ctxs;
    private List pkgs;
    private Map strTable;
    private StringItems strTable0;
}
