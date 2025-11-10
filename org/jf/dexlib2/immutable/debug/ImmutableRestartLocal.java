// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableRestartLocal.java

package org.jf.dexlib2.immutable.debug;

import org.jf.dexlib2.DebugItemType;
import org.jf.dexlib2.iface.debug.RestartLocal;

// Referenced classes of package org.jf.dexlib2.immutable.debug:
//            ImmutableDebugItem

public class ImmutableRestartLocal extends ImmutableDebugItem
    implements RestartLocal
{

    public ImmutableRestartLocal(int codeAddress, int register)
    {
        super(codeAddress);
        this.register = register;
        name = null;
        type = null;
        signature = null;
    }

    public ImmutableRestartLocal(int codeAddress, int register, String name, String type, String signature)
    {
        super(codeAddress);
        this.register = register;
        this.name = name;
        this.type = type;
        this.signature = signature;
    }

    public static ImmutableRestartLocal of(RestartLocal restartLocal)
    {
        if(restartLocal instanceof ImmutableRestartLocal)
            return (ImmutableRestartLocal)restartLocal;
        else
            return new ImmutableRestartLocal(restartLocal.getCodeAddress(), restartLocal.getRegister(), restartLocal.getType(), restartLocal.getName(), restartLocal.getSignature());
    }

    public int getRegister()
    {
        return register;
    }

    public String getName()
    {
        return name;
    }

    public String getType()
    {
        return type;
    }

    public String getSignature()
    {
        return signature;
    }

    public int getDebugItemType()
    {
        return 6;
    }

    protected final int register;
    protected final String name;
    protected final String type;
    protected final String signature;
}
