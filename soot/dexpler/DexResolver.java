// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexResolver.java

package soot.dexpler;

import java.io.File;
import java.util.Map;
import java.util.TreeMap;
import soot.*;
import soot.javaToJimple.IInitialResolver;
import soot.tagkit.SourceFileTag;

// Referenced classes of package soot.dexpler:
//            DexlibWrapper

public class DexResolver
{

    public DexResolver(soot.Singletons.Global g)
    {
        cache = new TreeMap();
    }

    public static DexResolver v()
    {
        return G.v().soot_dexpler_DexResolver();
    }

    public soot.javaToJimple.IInitialResolver.Dependencies resolveFromFile(File file, String className, SootClass sc)
    {
        DexlibWrapper wrapper = initializeDexFile(file);
        soot.javaToJimple.IInitialResolver.Dependencies deps = wrapper.makeSootClass(sc, className);
        addSourceFileTag(sc, (new StringBuilder()).append("dalvik_source_").append(file.getName()).toString());
        return deps;
    }

    protected DexlibWrapper initializeDexFile(File file)
    {
        DexlibWrapper wrapper = (DexlibWrapper)cache.get(file);
        if(wrapper == null)
        {
            wrapper = new DexlibWrapper(file);
            cache.put(file, wrapper);
            wrapper.initialize();
        }
        return wrapper;
    }

    protected static void addSourceFileTag(SootClass sc, String fileName)
    {
        SourceFileTag tag = null;
        if(sc.hasTag("SourceFileTag"))
        {
            return;
        } else
        {
            tag = new SourceFileTag();
            sc.addTag(tag);
            tag.setSourceFile(fileName);
            return;
        }
    }

    protected Map cache;
}
