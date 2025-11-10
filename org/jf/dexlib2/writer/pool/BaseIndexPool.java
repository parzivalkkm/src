// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseIndexPool.java

package org.jf.dexlib2.writer.pool;

import java.util.Collection;
import java.util.Map;
import org.jf.dexlib2.writer.IndexSection;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            BasePool, DexPool

public abstract class BaseIndexPool extends BasePool
    implements IndexSection
{

    public BaseIndexPool(DexPool dexPool)
    {
        super(dexPool);
    }

    public Collection getItems()
    {
        return internedItems.entrySet();
    }

    public int getItemIndex(Object key)
    {
        Integer index = (Integer)internedItems.get(key);
        if(index == null)
            throw new ExceptionWithContext("Item not found.: %s", new Object[] {
                getItemString(key)
            });
        else
            return index.intValue();
    }

    protected String getItemString(Object key)
    {
        return key.toString();
    }
}
