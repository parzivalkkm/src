// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModuleInitializer.java

package org.jfree.base.modules;


// Referenced classes of package org.jfree.base.modules:
//            ModuleInitializeException

public interface ModuleInitializer
{

    public abstract void performInit()
        throws ModuleInitializeException;
}
