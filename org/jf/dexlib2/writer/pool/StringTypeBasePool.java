// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringTypeBasePool.java

package org.jf.dexlib2.writer.pool;

import java.util.Collection;
import java.util.Map;
import org.jf.dexlib2.writer.DexWriter;
import org.jf.dexlib2.writer.NullableIndexSection;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            BasePool, Markable, DexPool

public abstract class StringTypeBasePool extends BasePool
    implements NullableIndexSection, Markable
{

    public StringTypeBasePool(DexPool dexPool)
    {
        super(dexPool);
    }

    public Collection getItems()
    {
        return internedItems.entrySet();
    }

    public int getItemIndex(CharSequence key)
    {
        Integer index = (Integer)internedItems.get(key.toString());
        if(index == null)
            throw new ExceptionWithContext("Item not found.: %s", new Object[] {
                key.toString()
            });
        else
            return index.intValue();
    }

    public int getNullableItemIndex(CharSequence key)
    {
        if(key == null)
            return -1;
        else
            return getItemIndex(key);
    }

    public volatile int getNullableItemIndex(Object obj)
    {
        return getNullableItemIndex((CharSequence)obj);
    }

    public volatile int getItemIndex(Object obj)
    {
        return getItemIndex((CharSequence)obj);
    }
}
