// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JimpleClassProvider.java

package soot;

import soot.options.Options;

// Referenced classes of package soot:
//            JimpleClassSource, ClassProvider, IFoundFile, SourceLocator, 
//            ClassSource

public class JimpleClassProvider
    implements ClassProvider
{

    public JimpleClassProvider()
    {
    }

    public ClassSource find(String className)
    {
        IFoundFile file = SourceLocator.v().lookupInClassPath((new StringBuilder()).append(className).append(".jimple").toString());
        if(file == null)
        {
            if(Options.v().permissive_resolving())
                file = SourceLocator.v().lookupInClassPath((new StringBuilder()).append(className.replace('.', '/')).append(".jimple").toString());
            if(file == null)
                return null;
        }
        return new JimpleClassSource(className, file);
    }
}
