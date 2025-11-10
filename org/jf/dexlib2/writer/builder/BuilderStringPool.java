// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderStringPool.java

package org.jf.dexlib2.writer.builder;

import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import org.jf.dexlib2.iface.reference.StringReference;
import org.jf.dexlib2.writer.DexWriter;
import org.jf.dexlib2.writer.StringSection;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderStringReference, BuilderMapEntryCollection

class BuilderStringPool
    implements StringSection
{

    BuilderStringPool()
    {
    }

    BuilderStringReference internString(String string)
    {
        BuilderStringReference ret = (BuilderStringReference)internedItems.get(string);
        if(ret != null)
        {
            return ret;
        } else
        {
            BuilderStringReference stringReference = new BuilderStringReference(string);
            ret = (BuilderStringReference)internedItems.putIfAbsent(string, stringReference);
            return ret != null ? ret : stringReference;
        }
    }

    BuilderStringReference internNullableString(String string)
    {
        if(string == null)
            return null;
        else
            return internString(string);
    }

    public int getNullableItemIndex(BuilderStringReference key)
    {
        return key != null ? key.index : -1;
    }

    public int getItemIndex(BuilderStringReference key)
    {
        return key.index;
    }

    public boolean hasJumboIndexes()
    {
        return internedItems.size() > 0x10000;
    }

    public Collection getItems()
    {
        return new BuilderMapEntryCollection(internedItems.values()) {

            protected int getValue(BuilderStringReference key)
            {
                return key.index;
            }

            protected int setValue(BuilderStringReference key, int value)
            {
                int prev = key.index;
                key.index = value;
                return prev;
            }

            protected volatile int setValue(Object obj, int i)
            {
                return setValue((BuilderStringReference)obj, i);
            }

            protected volatile int getValue(Object obj)
            {
                return getValue((BuilderStringReference)obj);
            }

            final BuilderStringPool this$0;

            
            {
                this.this$0 = BuilderStringPool.this;
                super(keys);
            }
        }
;
    }

    public int getItemCount()
    {
        return internedItems.size();
    }

    public volatile int getItemIndex(StringReference stringreference)
    {
        return getItemIndex((BuilderStringReference)stringreference);
    }

    public volatile int getNullableItemIndex(Object obj)
    {
        return getNullableItemIndex((BuilderStringReference)obj);
    }

    public volatile int getItemIndex(Object obj)
    {
        return getItemIndex((BuilderStringReference)obj);
    }

    private final ConcurrentMap internedItems = Maps.newConcurrentMap();
}
