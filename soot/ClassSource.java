// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassSource.java

package soot;

import soot.javaToJimple.IInitialResolver;

// Referenced classes of package soot:
//            SootClass

public abstract class ClassSource
{

    public ClassSource(String className)
    {
        if(className == null)
        {
            throw new IllegalStateException("Error: The class name must not be null.");
        } else
        {
            this.className = className;
            return;
        }
    }

    public abstract soot.javaToJimple.IInitialResolver.Dependencies resolve(SootClass sootclass);

    public void close()
    {
    }

    protected final String className;
}
