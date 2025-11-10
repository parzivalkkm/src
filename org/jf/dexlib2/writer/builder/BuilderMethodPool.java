// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderMethodPool.java

package org.jf.dexlib2.writer.builder;

import com.google.common.collect.Maps;
import java.util.*;
import java.util.concurrent.ConcurrentMap;
import org.jf.dexlib2.base.reference.BaseMethodReference;
import org.jf.dexlib2.iface.reference.MethodProtoReference;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.dexlib2.writer.MethodSection;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BaseBuilderPool, BuilderMethodReference, BuilderTypePool, BuilderStringPool, 
//            BuilderProtoPool, BuilderMethod, DexBuilder, BuilderTypeReference, 
//            BuilderMethodProtoReference, BuilderStringReference, BuilderMapEntryCollection

class BuilderMethodPool extends BaseBuilderPool
    implements MethodSection
{
    private static class MethodKey extends BaseMethodReference
        implements MethodReference
    {

        public String getDefiningClass()
        {
            return definingClass;
        }

        public String getName()
        {
            return name;
        }

        public List getParameterTypes()
        {
            return parameterTypes;
        }

        public String getReturnType()
        {
            return returnType;
        }

        private final String definingClass;
        private final String name;
        private final List parameterTypes;
        private final String returnType;

        public MethodKey(String definingClass, String name, List parameterTypes, String returnType)
        {
            this.definingClass = definingClass;
            this.name = name;
            this.parameterTypes = parameterTypes;
            this.returnType = returnType;
        }
    }


    public BuilderMethodPool(DexBuilder dexBuilder)
    {
        super(dexBuilder);
    }

    public BuilderMethodReference internMethod(MethodReference methodReference)
    {
        BuilderMethodReference ret = (BuilderMethodReference)internedItems.get(methodReference);
        if(ret != null)
        {
            return ret;
        } else
        {
            BuilderMethodReference dexPoolMethodReference = new BuilderMethodReference(((BuilderTypePool)dexBuilder.typeSection).internType(methodReference.getDefiningClass()), ((BuilderStringPool)dexBuilder.stringSection).internString(methodReference.getName()), ((BuilderProtoPool)dexBuilder.protoSection).internMethodProto(methodReference));
            ret = (BuilderMethodReference)internedItems.putIfAbsent(dexPoolMethodReference, dexPoolMethodReference);
            return ret != null ? ret : dexPoolMethodReference;
        }
    }

    public BuilderMethodReference internMethod(String definingClass, String name, List parameters, String returnType)
    {
        return internMethod(((MethodReference) (new MethodKey(definingClass, name, parameters, returnType))));
    }

    public BuilderMethodReference getMethodReference(BuilderMethod builderMethod)
    {
        return builderMethod.methodReference;
    }

    public BuilderTypeReference getDefiningClass(BuilderMethodReference key)
    {
        return key.definingClass;
    }

    public BuilderMethodProtoReference getPrototype(BuilderMethodReference key)
    {
        return key.proto;
    }

    public BuilderMethodProtoReference getPrototype(BuilderMethod builderMethod)
    {
        return builderMethod.methodReference.proto;
    }

    public BuilderStringReference getName(BuilderMethodReference key)
    {
        return key.name;
    }

    public int getMethodIndex(BuilderMethod builderMethod)
    {
        return builderMethod.methodReference.index;
    }

    public int getItemIndex(BuilderMethodReference key)
    {
        return key.index;
    }

    public Collection getItems()
    {
        return new BuilderMapEntryCollection(internedItems.values()) {

            protected int getValue(BuilderMethodReference key)
            {
                return key.index;
            }

            protected int setValue(BuilderMethodReference key, int value)
            {
                int prev = key.index;
                key.index = value;
                return prev;
            }

            protected volatile int setValue(Object obj, int i)
            {
                return setValue((BuilderMethodReference)obj, i);
            }

            protected volatile int getValue(Object obj)
            {
                return getValue((BuilderMethodReference)obj);
            }

            final BuilderMethodPool this$0;

            
            {
                this.this$0 = BuilderMethodPool.this;
                super(keys);
            }
        }
;
    }

    public int getItemCount()
    {
        return internedItems.size();
    }

    public volatile int getMethodIndex(Object obj)
    {
        return getMethodIndex((BuilderMethod)obj);
    }

    public volatile Object getName(MethodReference methodreference)
    {
        return getName((BuilderMethodReference)methodreference);
    }

    public volatile MethodProtoReference getPrototype(Object obj)
    {
        return getPrototype((BuilderMethod)obj);
    }

    public volatile MethodProtoReference getPrototype(MethodReference methodreference)
    {
        return getPrototype((BuilderMethodReference)methodreference);
    }

    public volatile Object getDefiningClass(MethodReference methodreference)
    {
        return getDefiningClass((BuilderMethodReference)methodreference);
    }

    public volatile MethodReference getMethodReference(Object obj)
    {
        return getMethodReference((BuilderMethod)obj);
    }

    public volatile int getItemIndex(Object obj)
    {
        return getItemIndex((BuilderMethodReference)obj);
    }

    private final ConcurrentMap internedItems = Maps.newConcurrentMap();
}
