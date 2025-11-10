// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaClassProvider.java

package soot;

import soot.javaToJimple.InitialResolver;
import soot.options.Options;

// Referenced classes of package soot:
//            JavaClassSource, ClassProvider, IFoundFile, SourceLocator, 
//            ClassSource

public class JavaClassProvider
    implements ClassProvider
{
    public static class JarException extends RuntimeException
    {

        private static final long serialVersionUID = 1L;

        public JarException(String className)
        {
            super((new StringBuilder()).append("Class ").append(className).append(" was found in an archive, but Soot doesn't support reading source files out of an archive").toString());
        }
    }


    public JavaClassProvider()
    {
    }

    public ClassSource find(String className)
    {
        boolean checkAgain;
        IFoundFile file;
        if(Options.v().polyglot() && InitialResolver.v().hasASTForSootName(className))
        {
            InitialResolver.v().setASTForSootName(className);
            return new JavaClassSource(className);
        }
        checkAgain = className.indexOf('$') >= 0;
        file = null;
        Object obj;
        SourceLocator loc = SourceLocator.v();
        String javaClassName = loc.getSourceForClass(className);
        file = loc.lookupInClassPath((new StringBuilder()).append(javaClassName.replace('.', '/')).append(".java").toString());
        if(file == null && checkAgain)
            file = loc.lookupInClassPath((new StringBuilder()).append(className.replace('.', '/')).append(".java").toString());
        if(file != null)
            break MISSING_BLOCK_LABEL_158;
        obj = null;
        if(file != null)
            file.close();
        return ((ClassSource) (obj));
        if(file.isZipFile())
            throw new JarException(className);
        obj = new JavaClassSource(className, file.getFile());
        if(file != null)
            file.close();
        return ((ClassSource) (obj));
        Exception exception;
        exception;
        if(file != null)
            file.close();
        throw exception;
    }
}
