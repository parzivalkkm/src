// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodPool.java

package org.jf.dexlib2.writer.pool;

import java.util.Map;
import org.jf.dexlib2.iface.reference.MethodProtoReference;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.dexlib2.writer.MethodSection;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            BaseIndexPool, TypePool, ProtoPool, PoolMethodProto, 
//            StringPool, PoolMethod, DexPool

public class MethodPool extends BaseIndexPool
    implements MethodSection
{

    public MethodPool(DexPool dexPool)
    {
        super(dexPool);
    }

    public void intern(MethodReference method)
    {
        Integer prev = (Integer)internedItems.put(method, Integer.valueOf(0));
        if(prev == null)
        {
            ((TypePool)dexPool.typeSection).intern(method.getDefiningClass());
            ((ProtoPool)dexPool.protoSection).intern(new PoolMethodProto(method));
            ((StringPool)dexPool.stringSection).intern(method.getName());
        }
    }

    public MethodReference getMethodReference(PoolMethod poolMethod)
    {
        return poolMethod;
    }

    public CharSequence getDefiningClass(MethodReference methodReference)
    {
        return methodReference.getDefiningClass();
    }

    public MethodProtoReference getPrototype(MethodReference methodReference)
    {
        return new PoolMethodProto(methodReference);
    }

    public MethodProtoReference getPrototype(PoolMethod poolMethod)
    {
        return new PoolMethodProto(poolMethod);
    }

    public CharSequence getName(MethodReference methodReference)
    {
        return methodReference.getName();
    }

    public int getMethodIndex(PoolMethod poolMethod)
    {
        return getItemIndex(poolMethod);
    }

    public volatile int getMethodIndex(Object obj)
    {
        return getMethodIndex((PoolMethod)obj);
    }

    public volatile Object getName(MethodReference methodreference)
    {
        return getName(methodreference);
    }

    public volatile MethodProtoReference getPrototype(Object obj)
    {
        return getPrototype((PoolMethod)obj);
    }

    public volatile Object getDefiningClass(MethodReference methodreference)
    {
        return getDefiningClass(methodreference);
    }

    public volatile MethodReference getMethodReference(Object obj)
    {
        return getMethodReference((PoolMethod)obj);
    }
}
