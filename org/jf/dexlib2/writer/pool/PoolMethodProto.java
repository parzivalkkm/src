// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PoolMethodProto.java

package org.jf.dexlib2.writer.pool;

import java.util.List;
import org.jf.dexlib2.base.reference.BaseMethodProtoReference;
import org.jf.dexlib2.iface.reference.MethodProtoReference;
import org.jf.dexlib2.iface.reference.MethodReference;

public class PoolMethodProto extends BaseMethodProtoReference
    implements MethodProtoReference
{

    public PoolMethodProto(MethodReference methodReference)
    {
        this.methodReference = methodReference;
    }

    public List getParameterTypes()
    {
        return methodReference.getParameterTypes();
    }

    public String getReturnType()
    {
        return methodReference.getReturnType();
    }

    private final MethodReference methodReference;
}
