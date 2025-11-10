// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderStartLocal.java

package org.jf.dexlib2.builder.debug;

import org.jf.dexlib2.DebugItemType;
import org.jf.dexlib2.builder.BuilderDebugItem;
import org.jf.dexlib2.iface.debug.StartLocal;
import org.jf.dexlib2.iface.reference.StringReference;
import org.jf.dexlib2.iface.reference.TypeReference;

public class BuilderStartLocal extends BuilderDebugItem
    implements StartLocal
{

    public BuilderStartLocal(int register, StringReference name, TypeReference type, StringReference signature)
    {
        this.register = register;
        this.name = name;
        this.type = type;
        this.signature = signature;
    }

    public int getRegister()
    {
        return register;
    }

    public StringReference getNameReference()
    {
        return name;
    }

    public TypeReference getTypeReference()
    {
        return type;
    }

    public StringReference getSignatureReference()
    {
        return signature;
    }

    public String getName()
    {
        return name != null ? name.getString() : null;
    }

    public String getType()
    {
        return type != null ? type.getType() : null;
    }

    public String getSignature()
    {
        return signature != null ? signature.getString() : null;
    }

    public int getDebugItemType()
    {
        return 3;
    }

    private final int register;
    private final StringReference name;
    private final TypeReference type;
    private final StringReference signature;
}
