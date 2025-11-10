// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderRestartLocal.java

package org.jf.dexlib2.builder.debug;

import org.jf.dexlib2.DebugItemType;
import org.jf.dexlib2.builder.BuilderDebugItem;
import org.jf.dexlib2.iface.debug.RestartLocal;

public class BuilderRestartLocal extends BuilderDebugItem
    implements RestartLocal
{

    public BuilderRestartLocal(int register)
    {
        this.register = register;
    }

    public int getRegister()
    {
        return register;
    }

    public String getName()
    {
        return null;
    }

    public String getType()
    {
        return null;
    }

    public String getSignature()
    {
        return null;
    }

    public int getDebugItemType()
    {
        return 6;
    }

    private final int register;
}
