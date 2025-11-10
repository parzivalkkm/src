// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldPool.java

package org.jf.dexlib2.writer.pool;

import java.util.Map;
import org.jf.dexlib2.iface.Field;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.writer.FieldSection;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            BaseIndexPool, TypePool, StringPool, DexPool

public class FieldPool extends BaseIndexPool
    implements FieldSection
{

    public FieldPool(DexPool dexPool)
    {
        super(dexPool);
    }

    public void intern(FieldReference field)
    {
        Integer prev = (Integer)internedItems.put(field, Integer.valueOf(0));
        if(prev == null)
        {
            ((TypePool)dexPool.typeSection).intern(field.getDefiningClass());
            ((StringPool)dexPool.stringSection).intern(field.getName());
            ((TypePool)dexPool.typeSection).intern(field.getType());
        }
    }

    public CharSequence getDefiningClass(FieldReference fieldReference)
    {
        return fieldReference.getDefiningClass();
    }

    public CharSequence getFieldType(FieldReference fieldReference)
    {
        return fieldReference.getType();
    }

    public CharSequence getName(FieldReference fieldReference)
    {
        return fieldReference.getName();
    }

    public int getFieldIndex(Field field)
    {
        return getItemIndex(field);
    }

    public volatile int getFieldIndex(Object obj)
    {
        return getFieldIndex((Field)obj);
    }

    public volatile Object getName(FieldReference fieldreference)
    {
        return getName(fieldreference);
    }

    public volatile Object getFieldType(FieldReference fieldreference)
    {
        return getFieldType(fieldreference);
    }

    public volatile Object getDefiningClass(FieldReference fieldreference)
    {
        return getDefiningClass(fieldreference);
    }
}
