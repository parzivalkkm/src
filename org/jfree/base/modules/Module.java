// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Module.java

package org.jfree.base.modules;


// Referenced classes of package org.jfree.base.modules:
//            ModuleInfo, ModuleInitializeException, SubSystem

public interface Module
    extends ModuleInfo
{

    public abstract ModuleInfo[] getRequiredModules();

    public abstract ModuleInfo[] getOptionalModules();

    public abstract void initialize(SubSystem subsystem)
        throws ModuleInitializeException;

    public abstract void configure(SubSystem subsystem);

    public abstract String getDescription();

    public abstract String getProducer();

    public abstract String getName();

    public abstract String getSubSystem();
}
