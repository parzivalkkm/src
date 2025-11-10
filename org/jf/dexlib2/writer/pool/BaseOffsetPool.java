// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseOffsetPool.java

package org.jf.dexlib2.writer.pool;

import java.util.Collection;
import java.util.Map;
import org.jf.dexlib2.writer.OffsetSection;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            BasePool, DexPool

public abstract class BaseOffsetPool extends BasePool
    implements OffsetSection
{

    public BaseOffsetPool(DexPool dexPool)
    {
        super(dexPool);
    }

    public Collection getItems()
    {
        return internedItems.entrySet();
    }

    public int getItemOffset(Object key)
    {
        Integer offset = (Integer)internedItems.get(key);
        if(offset == null)
            throw new ExceptionWithContext("Item not found.: %s", new Object[] {
                getItemString(key)
            });
        else
            return offset.intValue();
    }

    protected String getItemString(Object key)
    {
        return key.toString();
    }
}
