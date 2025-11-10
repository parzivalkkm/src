// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PackageState.java

package org.jfree.base.modules;

import org.jfree.util.Log;

// Referenced classes of package org.jfree.base.modules:
//            ModuleInitializeException, Module, SubSystem

public class PackageState
{

    public PackageState(Module module)
    {
        this(module, 0);
    }

    public PackageState(Module module, int state)
    {
        if(module == null)
            throw new NullPointerException("Module must not be null.");
        if(state != 1 && state != -2 && state != 2 && state != 0)
        {
            throw new IllegalArgumentException("State is not valid");
        } else
        {
            this.module = module;
            this.state = state;
            return;
        }
    }

    public boolean configure(SubSystem subSystem)
    {
        if(state != 0)
            break MISSING_BLOCK_LABEL_144;
        module.configure(subSystem);
        state = 1;
        return true;
        NoClassDefFoundError noClassDef;
        noClassDef;
        Log.warn(new org.jfree.util.Log.SimpleMessage("Unable to load module classes for ", module.getName(), ":", noClassDef.getMessage()));
        state = -2;
        break MISSING_BLOCK_LABEL_144;
        Exception e;
        e;
        if(Log.isDebugEnabled())
            Log.warn("Unable to configure the module " + module.getName(), e);
        else
        if(Log.isWarningEnabled())
            Log.warn("Unable to configure the module " + module.getName());
        state = -2;
        return false;
    }

    public Module getModule()
    {
        return module;
    }

    public int getState()
    {
        return state;
    }

    public boolean initialize(SubSystem subSystem)
    {
        if(state != 1)
            break MISSING_BLOCK_LABEL_231;
        module.initialize(subSystem);
        state = 2;
        return true;
        NoClassDefFoundError noClassDef;
        noClassDef;
        Log.warn(new org.jfree.util.Log.SimpleMessage("Unable to load module classes for ", module.getName(), ":", noClassDef.getMessage()));
        state = -2;
        break MISSING_BLOCK_LABEL_231;
        ModuleInitializeException me;
        me;
        if(Log.isDebugEnabled())
            Log.warn("Unable to initialize the module " + module.getName(), me);
        else
        if(Log.isWarningEnabled())
            Log.warn("Unable to initialize the module " + module.getName());
        state = -2;
        break MISSING_BLOCK_LABEL_231;
        Exception e;
        e;
        if(Log.isDebugEnabled())
            Log.warn("Unable to initialize the module " + module.getName(), e);
        else
        if(Log.isWarningEnabled())
            Log.warn("Unable to initialize the module " + module.getName());
        state = -2;
        return false;
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof PackageState))
            return false;
        PackageState packageState = (PackageState)o;
        return module.getModuleClass().equals(packageState.module.getModuleClass());
    }

    public int hashCode()
    {
        return module.hashCode();
    }

    public static final int STATE_NEW = 0;
    public static final int STATE_CONFIGURED = 1;
    public static final int STATE_INITIALIZED = 2;
    public static final int STATE_ERROR = -2;
    private final Module module;
    private int state;
}
