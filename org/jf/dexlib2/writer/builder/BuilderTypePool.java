// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderTypePool.java

package org.jf.dexlib2.writer.builder;

import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import org.jf.dexlib2.iface.reference.TypeReference;
import org.jf.dexlib2.writer.DexWriter;
import org.jf.dexlib2.writer.TypeSection;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BaseBuilderPool, BuilderTypeReference, BuilderStringPool, BuilderStringReference, 
//            DexBuilder, BuilderMapEntryCollection

class BuilderTypePool extends BaseBuilderPool
    implements TypeSection
{

    public BuilderTypePool(DexBuilder dexBuilder)
    {
        super(dexBuilder);
    }

    public BuilderTypeReference internType(String type)
    {
        BuilderTypeReference ret = (BuilderTypeReference)internedItems.get(type);
        if(ret != null)
        {
            return ret;
        } else
        {
            BuilderStringReference stringRef = ((BuilderStringPool)dexBuilder.stringSection).internString(type);
            BuilderTypeReference typeReference = new BuilderTypeReference(stringRef);
            ret = (BuilderTypeReference)internedItems.putIfAbsent(type, typeReference);
            return ret != null ? ret : typeReference;
        }
    }

    public BuilderTypeReference internNullableType(String type)
    {
        if(type == null)
            return null;
        else
            return internType(type);
    }

    public BuilderStringReference getString(BuilderTypeReference key)
    {
        return key.stringReference;
    }

    public int getNullableItemIndex(BuilderTypeReference key)
    {
        return key != null ? key.index : -1;
    }

    public int getItemIndex(BuilderTypeReference key)
    {
        return key.getIndex();
    }

    public Collection getItems()
    {
        return new BuilderMapEntryCollection(internedItems.values()) {

            protected int getValue(BuilderTypeReference key)
            {
                return key.index;
            }

            protected int setValue(BuilderTypeReference key, int value)
            {
                int prev = key.index;
                key.index = value;
                return prev;
            }

            protected volatile int setValue(Object obj, int i)
            {
                return setValue((BuilderTypeReference)obj, i);
            }

            protected volatile int getValue(Object obj)
            {
                return getValue((BuilderTypeReference)obj);
            }

            final BuilderTypePool this$0;

            
            {
                this.this$0 = BuilderTypePool.this;
                super(keys);
            }
        }
;
    }

    public int getItemCount()
    {
        return internedItems.size();
    }

    public volatile int getItemIndex(TypeReference typereference)
    {
        return getItemIndex((BuilderTypeReference)typereference);
    }

    public volatile Object getString(Object obj)
    {
        return getString((BuilderTypeReference)obj);
    }

    public volatile int getNullableItemIndex(Object obj)
    {
        return getNullableItemIndex((BuilderTypeReference)obj);
    }

    public volatile int getItemIndex(Object obj)
    {
        return getItemIndex((BuilderTypeReference)obj);
    }

    private final ConcurrentMap internedItems = Maps.newConcurrentMap();
}
