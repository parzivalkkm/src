// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderFieldPool.java

package org.jf.dexlib2.writer.builder;

import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.immutable.reference.ImmutableFieldReference;
import org.jf.dexlib2.writer.FieldSection;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BaseBuilderPool, BuilderFieldReference, BuilderTypePool, BuilderStringPool, 
//            BuilderField, DexBuilder, BuilderTypeReference, BuilderStringReference, 
//            BuilderMapEntryCollection

public class BuilderFieldPool extends BaseBuilderPool
    implements FieldSection
{

    public BuilderFieldPool(DexBuilder dexBuilder)
    {
        super(dexBuilder);
    }

    BuilderFieldReference internField(String definingClass, String name, String type)
    {
        ImmutableFieldReference fieldReference = new ImmutableFieldReference(definingClass, name, type);
        return internField(((FieldReference) (fieldReference)));
    }

    public BuilderFieldReference internField(FieldReference fieldReference)
    {
        BuilderFieldReference ret = (BuilderFieldReference)internedItems.get(fieldReference);
        if(ret != null)
        {
            return ret;
        } else
        {
            BuilderFieldReference dexPoolFieldReference = new BuilderFieldReference(((BuilderTypePool)dexBuilder.typeSection).internType(fieldReference.getDefiningClass()), ((BuilderStringPool)dexBuilder.stringSection).internString(fieldReference.getName()), ((BuilderTypePool)dexBuilder.typeSection).internType(fieldReference.getType()));
            ret = (BuilderFieldReference)internedItems.putIfAbsent(dexPoolFieldReference, dexPoolFieldReference);
            return ret != null ? ret : dexPoolFieldReference;
        }
    }

    public BuilderTypeReference getDefiningClass(BuilderFieldReference key)
    {
        return key.definingClass;
    }

    public BuilderTypeReference getFieldType(BuilderFieldReference key)
    {
        return key.fieldType;
    }

    public BuilderStringReference getName(BuilderFieldReference key)
    {
        return key.name;
    }

    public int getFieldIndex(BuilderField builderField)
    {
        return builderField.fieldReference.getIndex();
    }

    public int getItemIndex(BuilderFieldReference key)
    {
        return key.index;
    }

    public Collection getItems()
    {
        return new BuilderMapEntryCollection(internedItems.values()) {

            protected int getValue(BuilderFieldReference key)
            {
                return key.index;
            }

            protected int setValue(BuilderFieldReference key, int value)
            {
                int prev = key.index;
                key.index = value;
                return prev;
            }

            protected volatile int setValue(Object obj, int i)
            {
                return setValue((BuilderFieldReference)obj, i);
            }

            protected volatile int getValue(Object obj)
            {
                return getValue((BuilderFieldReference)obj);
            }

            final BuilderFieldPool this$0;

            
            {
                this.this$0 = BuilderFieldPool.this;
                super(keys);
            }
        }
;
    }

    public int getItemCount()
    {
        return internedItems.size();
    }

    public volatile int getFieldIndex(Object obj)
    {
        return getFieldIndex((BuilderField)obj);
    }

    public volatile Object getName(FieldReference fieldreference)
    {
        return getName((BuilderFieldReference)fieldreference);
    }

    public volatile Object getFieldType(FieldReference fieldreference)
    {
        return getFieldType((BuilderFieldReference)fieldreference);
    }

    public volatile Object getDefiningClass(FieldReference fieldreference)
    {
        return getDefiningClass((BuilderFieldReference)fieldreference);
    }

    public volatile int getItemIndex(Object obj)
    {
        return getItemIndex((BuilderFieldReference)obj);
    }

    private final ConcurrentMap internedItems = Maps.newConcurrentMap();
}
