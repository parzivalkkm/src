// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CoffiClassProvider.java

package soot;


// Referenced classes of package soot:
//            CoffiClassSource, ClassProvider, IFoundFile, ClassSource, 
//            SourceLocator

public class CoffiClassProvider
    implements ClassProvider
{

    public CoffiClassProvider()
    {
    }

    public ClassSource find(String className)
    {
        String fileName = (new StringBuilder()).append(className.replace('.', '/')).append(".class").toString();
        IFoundFile file = SourceLocator.v().lookupInClassPath(fileName);
        return file != null ? new CoffiClassSource(className, file) : null;
    }
}
