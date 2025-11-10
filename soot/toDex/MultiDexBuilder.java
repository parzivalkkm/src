// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiDexBuilder.java

package soot.toDex;

import java.io.*;
import java.util.*;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.iface.ClassDef;
import org.jf.dexlib2.writer.io.FileDataStore;
import org.jf.dexlib2.writer.pool.DexPool;

public class MultiDexBuilder
{

    public MultiDexBuilder(Opcodes opcodes)
    {
        this.opcodes = opcodes;
        newDexPool();
    }

    protected void newDexPool()
    {
        curPool = new DexPool(opcodes);
        dexPools.add(curPool);
    }

    public void internClass(ClassDef clz)
    {
        curPool.mark();
        curPool.internClass(clz);
        if(hasOverflowed())
        {
            curPool.reset();
            newDexPool();
            curPool.internClass(clz);
            if(curPool.hasOverflowed())
                throw new RuntimeException("Class is bigger than a single dex file can be");
        }
    }

    protected boolean hasOverflowed()
    {
        if(!curPool.hasOverflowed())
            return false;
        if(!opcodes.isArt())
            throw new RuntimeException("Dex file overflow. Splitting not support for pre Lollipop Android (Api 22).");
        else
            return true;
    }

    public List writeTo(String folder)
        throws IOException
    {
        List result = new ArrayList(dexPools.size());
        FileDataStore fds;
        for(Iterator iterator = dexPools.iterator(); iterator.hasNext(); fds.close())
        {
            DexPool dexPool = (DexPool)iterator.next();
            int count = result.size();
            File file = new File(folder, (new StringBuilder()).append("classes").append(count != 0 ? ((Object) (Integer.valueOf(count + 1))) : "").append(".dex").toString());
            result.add(file);
            fds = new FileDataStore(file);
            dexPool.writeTo(fds);
        }

        return result;
    }

    protected final Opcodes opcodes;
    protected final List dexPools = new LinkedList();
    protected DexPool curPool;
}
