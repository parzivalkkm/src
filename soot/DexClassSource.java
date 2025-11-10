// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexClassSource.java

package soot;

import java.io.File;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.dexpler.DexResolver;
import soot.javaToJimple.IInitialResolver;
import soot.options.Options;

// Referenced classes of package soot:
//            ClassSource, SootClass

public class DexClassSource extends ClassSource
{

    public DexClassSource(String className, File path)
    {
        super(className);
        this.path = path;
    }

    public soot.javaToJimple.IInitialResolver.Dependencies resolve(SootClass sc)
    {
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("resolving ").append(className).append(" from file ").append(path.getPath()).toString());
        return DexResolver.v().resolveFromFile(path, className, sc);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/DexClassSource);
    protected final File path;

}
