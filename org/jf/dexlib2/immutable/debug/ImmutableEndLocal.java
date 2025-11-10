// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableEndLocal.java

package org.jf.dexlib2.immutable.debug;

import org.jf.dexlib2.DebugItemType;
import org.jf.dexlib2.iface.debug.EndLocal;

// Referenced classes of package org.jf.dexlib2.immutable.debug:
//            ImmutableDebugItem

public class ImmutableEndLocal extends ImmutableDebugItem
    implements EndLocal
{

    public ImmutableEndLocal(int codeAddress, int register)
    {
        super(codeAddress);
        this.register = register;
        name = null;
        type = null;
        signature = null;
    }

    public ImmutableEndLocal(int codeAddress, int register, String name, String type, String signature)
    {
        super(codeAddress);
        this.register = register;
        this.name = name;
        this.type = type;
        this.signature = signature;
    }

    public static ImmutableEndLocal of(EndLocal endLocal)
    {
        if(endLocal instanceof ImmutableEndLocal)
            return (ImmutableEndLocal)endLocal;
        else
            return new ImmutableEndLocal(endLocal.getCodeAddress(), endLocal.getRegister(), endLocal.getType(), endLocal.getName(), endLocal.getSignature());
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
        return 5;
    }

    protected final int register;
    protected final String name;
    protected final String type;
    protected final String signature;
}
