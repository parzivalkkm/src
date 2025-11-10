// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderProtoPool.java

package org.jf.dexlib2.writer.builder;

import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import org.jf.dexlib2.iface.reference.MethodProtoReference;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.dexlib2.immutable.reference.ImmutableMethodProtoReference;
import org.jf.dexlib2.util.MethodUtil;
import org.jf.dexlib2.writer.ProtoSection;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BaseBuilderPool, BuilderMethodProtoReference, BuilderStringPool, BuilderTypeListPool, 
//            BuilderTypePool, DexBuilder, BuilderStringReference, BuilderTypeReference, 
//            BuilderTypeList, BuilderMapEntryCollection

class BuilderProtoPool extends BaseBuilderPool
    implements ProtoSection
{

    public BuilderProtoPool(DexBuilder dexBuilder)
    {
        super(dexBuilder);
    }

    public BuilderMethodProtoReference internMethodProto(MethodProtoReference methodProto)
    {
        BuilderMethodProtoReference ret = (BuilderMethodProtoReference)internedItems.get(methodProto);
        if(ret != null)
        {
            return ret;
        } else
        {
            BuilderMethodProtoReference protoReference = new BuilderMethodProtoReference(((BuilderStringPool)dexBuilder.stringSection).internString(MethodUtil.getShorty(methodProto.getParameterTypes(), methodProto.getReturnType())), ((BuilderTypeListPool)dexBuilder.typeListSection).internTypeList(methodProto.getParameterTypes()), ((BuilderTypePool)dexBuilder.typeSection).internType(methodProto.getReturnType()));
            ret = (BuilderMethodProtoReference)internedItems.putIfAbsent(protoReference, protoReference);
            return ret != null ? ret : protoReference;
        }
    }

    public BuilderMethodProtoReference internMethodProto(MethodReference methodReference)
    {
        return internMethodProto(((MethodProtoReference) (new ImmutableMethodProtoReference(methodReference.getParameterTypes(), methodReference.getReturnType()))));
    }

    public BuilderStringReference getShorty(BuilderMethodProtoReference proto)
    {
        return proto.shorty;
    }

    public BuilderTypeReference getReturnType(BuilderMethodProtoReference proto)
    {
        return proto.returnType;
    }

    public BuilderTypeList getParameters(BuilderMethodProtoReference proto)
    {
        return proto.parameterTypes;
    }

    public int getItemIndex(BuilderMethodProtoReference proto)
    {
        return proto.getIndex();
    }

    public Collection getItems()
    {
        return new BuilderMapEntryCollection(internedItems.values()) {

            protected int getValue(BuilderMethodProtoReference key)
            {
                return key.index;
            }

            protected int setValue(BuilderMethodProtoReference key, int value)
            {
                int prev = key.index;
                key.index = value;
                return prev;
            }

            protected volatile int setValue(Object obj, int i)
            {
                return setValue((BuilderMethodProtoReference)obj, i);
            }

            protected volatile int getValue(Object obj)
            {
                return getValue((BuilderMethodProtoReference)obj);
            }

            final BuilderProtoPool this$0;

            
            {
                this.this$0 = BuilderProtoPool.this;
                super(keys);
            }
        }
;
    }

    public int getItemCount()
    {
        return internedItems.size();
    }

    public volatile Object getParameters(Object obj)
    {
        return getParameters((BuilderMethodProtoReference)obj);
    }

    public volatile Object getReturnType(Object obj)
    {
        return getReturnType((BuilderMethodProtoReference)obj);
    }

    public volatile Object getShorty(Object obj)
    {
        return getShorty((BuilderMethodProtoReference)obj);
    }

    public volatile int getItemIndex(Object obj)
    {
        return getItemIndex((BuilderMethodProtoReference)obj);
    }

    private final ConcurrentMap internedItems = Maps.newConcurrentMap();
}
