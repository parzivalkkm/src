// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderTypeListPool.java

package org.jf.dexlib2.writer.builder;

import com.google.common.base.Function;
import com.google.common.collect.*;
import java.util.*;
import java.util.concurrent.ConcurrentMap;
import org.jf.dexlib2.writer.DexWriter;
import org.jf.dexlib2.writer.TypeListSection;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BaseBuilderPool, BuilderTypeList, DexBuilder, BuilderMapEntryCollection, 
//            BuilderTypePool, BuilderTypeReference

class BuilderTypeListPool extends BaseBuilderPool
    implements TypeListSection
{

    public BuilderTypeListPool(DexBuilder dexBuilder)
    {
        super(dexBuilder);
    }

    public BuilderTypeList internTypeList(List types)
    {
        if(types == null || types.size() == 0)
            return BuilderTypeList.EMPTY;
        BuilderTypeList ret = (BuilderTypeList)internedItems.get(types);
        if(ret != null)
        {
            return ret;
        } else
        {
            BuilderTypeList typeList = new BuilderTypeList(ImmutableList.copyOf(Iterables.transform(types, new Function() {

                public BuilderTypeReference apply(CharSequence input)
                {
                    return ((BuilderTypePool)dexBuilder.typeSection).internType(input.toString());
                }

                public volatile Object apply(Object obj)
                {
                    return apply((CharSequence)obj);
                }

                final BuilderTypeListPool this$0;

            
            {
                this.this$0 = BuilderTypeListPool.this;
                super();
            }
            }
)));
            ret = (BuilderTypeList)internedItems.putIfAbsent(typeList, typeList);
            return ret != null ? ret : typeList;
        }
    }

    public int getNullableItemOffset(BuilderTypeList key)
    {
        return key != null && key.size() != 0 ? key.offset : 0;
    }

    public Collection getTypes(BuilderTypeList key)
    {
        return ((Collection) (key != null ? key.types : BuilderTypeList.EMPTY));
    }

    public int getItemOffset(BuilderTypeList key)
    {
        return key.offset;
    }

    public Collection getItems()
    {
        return new BuilderMapEntryCollection(internedItems.values()) {

            protected int getValue(BuilderTypeList key)
            {
                return key.offset;
            }

            protected int setValue(BuilderTypeList key, int value)
            {
                int prev = key.offset;
                key.offset = value;
                return prev;
            }

            protected volatile int setValue(Object obj, int i)
            {
                return setValue((BuilderTypeList)obj, i);
            }

            protected volatile int getValue(Object obj)
            {
                return getValue((BuilderTypeList)obj);
            }

            final BuilderTypeListPool this$0;

            
            {
                this.this$0 = BuilderTypeListPool.this;
                super(keys);
            }
        }
;
    }

    public volatile Collection getTypes(Object obj)
    {
        return getTypes((BuilderTypeList)obj);
    }

    public volatile int getNullableItemOffset(Object obj)
    {
        return getNullableItemOffset((BuilderTypeList)obj);
    }

    public volatile int getItemOffset(Object obj)
    {
        return getItemOffset((BuilderTypeList)obj);
    }

    private final ConcurrentMap internedItems = Maps.newConcurrentMap();
}
