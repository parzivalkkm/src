// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AsmClassProvider.java

package soot.asm;

import soot.*;

// Referenced classes of package soot.asm:
//            AsmClassSource

public class AsmClassProvider
    implements ClassProvider
{

    public AsmClassProvider()
    {
    }

    public ClassSource find(String cls)
    {
        String clsFile = (new StringBuilder()).append(cls.replace('.', '/')).append(".class").toString();
        IFoundFile file = SourceLocator.v().lookupInClassPath(clsFile);
        return file != null ? new AsmClassSource(cls, file) : null;
    }
}
