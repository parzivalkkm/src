// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProtoPool.java

package org.jf.dexlib2.writer.pool;

import java.util.Map;
import org.jf.dexlib2.iface.reference.MethodProtoReference;
import org.jf.dexlib2.util.MethodUtil;
import org.jf.dexlib2.writer.ProtoSection;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            BaseIndexPool, StringPool, TypePool, TypeListPool, 
//            DexPool

public class ProtoPool extends BaseIndexPool
    implements ProtoSection
{

    public ProtoPool(DexPool dexPool)
    {
        super(dexPool);
    }

    public void intern(MethodProtoReference reference)
    {
        Integer prev = (Integer)internedItems.put(reference, Integer.valueOf(0));
        if(prev == null)
        {
            ((StringPool)dexPool.stringSection).intern(getShorty(reference));
            ((TypePool)dexPool.typeSection).intern(reference.getReturnType());
            ((TypeListPool)dexPool.typeListSection).intern(reference.getParameterTypes());
        }
    }

    public CharSequence getShorty(MethodProtoReference reference)
    {
        return MethodUtil.getShorty(reference.getParameterTypes(), reference.getReturnType());
    }

    public CharSequence getReturnType(MethodProtoReference protoReference)
    {
        return protoReference.getReturnType();
    }

    public TypeListPool.Key getParameters(MethodProtoReference methodProto)
    {
        return new TypeListPool.Key(methodProto.getParameterTypes());
    }

    public volatile Object getParameters(Object obj)
    {
        return getParameters((MethodProtoReference)obj);
    }

    public volatile Object getReturnType(Object obj)
    {
        return getReturnType((MethodProtoReference)obj);
    }

    public volatile Object getShorty(Object obj)
    {
        return getShorty((MethodProtoReference)obj);
    }
}
