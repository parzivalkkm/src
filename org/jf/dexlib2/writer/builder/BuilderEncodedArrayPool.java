// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderEncodedArrayPool.java

package org.jf.dexlib2.writer.builder;

import com.google.common.collect.Maps;
import java.util.*;
import java.util.concurrent.ConcurrentMap;
import org.jf.dexlib2.iface.value.ArrayEncodedValue;
import org.jf.dexlib2.writer.EncodedArraySection;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BaseBuilderPool, BuilderEncodedValues, DexBuilder, BuilderMapEntryCollection

public class BuilderEncodedArrayPool extends BaseBuilderPool
    implements EncodedArraySection
{

    public BuilderEncodedArrayPool(DexBuilder dexBuilder)
    {
        super(dexBuilder);
    }

    public BuilderEncodedValues.BuilderArrayEncodedValue internArrayEncodedValue(ArrayEncodedValue arrayEncodedValue)
    {
        BuilderEncodedValues.BuilderArrayEncodedValue builderArrayEncodedValue = (BuilderEncodedValues.BuilderArrayEncodedValue)internedItems.get(arrayEncodedValue);
        if(builderArrayEncodedValue != null)
        {
            return builderArrayEncodedValue;
        } else
        {
            builderArrayEncodedValue = (BuilderEncodedValues.BuilderArrayEncodedValue)dexBuilder.internEncodedValue(arrayEncodedValue);
            BuilderEncodedValues.BuilderArrayEncodedValue previous = (BuilderEncodedValues.BuilderArrayEncodedValue)internedItems.putIfAbsent(builderArrayEncodedValue, builderArrayEncodedValue);
            return previous != null ? previous : builderArrayEncodedValue;
        }
    }

    public int getItemOffset(BuilderEncodedValues.BuilderArrayEncodedValue builderArrayEncodedValue)
    {
        return builderArrayEncodedValue.offset;
    }

    public Collection getItems()
    {
        return new BuilderMapEntryCollection(internedItems.values()) {

            protected int getValue(BuilderEncodedValues.BuilderArrayEncodedValue builderArrayEncodedValue)
            {
                return builderArrayEncodedValue.offset;
            }

            protected int setValue(BuilderEncodedValues.BuilderArrayEncodedValue key, int value)
            {
                int prev = key.offset;
                key.offset = value;
                return prev;
            }

            protected volatile int setValue(Object obj, int i)
            {
                return setValue((BuilderEncodedValues.BuilderArrayEncodedValue)obj, i);
            }

            protected volatile int getValue(Object obj)
            {
                return getValue((BuilderEncodedValues.BuilderArrayEncodedValue)obj);
            }

            final BuilderEncodedArrayPool this$0;

            
            {
                this.this$0 = BuilderEncodedArrayPool.this;
                super(keys);
            }
        }
;
    }

    public List getEncodedValueList(BuilderEncodedValues.BuilderArrayEncodedValue builderArrayEncodedValue)
    {
        return builderArrayEncodedValue.elements;
    }

    public volatile List getEncodedValueList(Object obj)
    {
        return getEncodedValueList((BuilderEncodedValues.BuilderArrayEncodedValue)obj);
    }

    public volatile int getItemOffset(Object obj)
    {
        return getItemOffset((BuilderEncodedValues.BuilderArrayEncodedValue)obj);
    }

    private final ConcurrentMap internedItems = Maps.newConcurrentMap();
}
