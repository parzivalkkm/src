// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasePool.java

package org.jf.dexlib2.writer.pool;

import com.google.common.collect.Maps;
import java.util.*;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            Markable, DexPool

public class BasePool
    implements Markable
{

    public BasePool(DexPool dexPool)
    {
        markedItemCount = -1;
        this.dexPool = dexPool;
    }

    public void mark()
    {
        markedItemCount = internedItems.size();
    }

    public void reset()
    {
        if(markedItemCount < 0)
            throw new IllegalStateException("mark() must be called before calling reset()");
        if(markedItemCount == internedItems.size())
            return;
        Iterator keys = internedItems.keySet().iterator();
        for(int i = 0; i < markedItemCount; i++)
            keys.next();

        for(; keys.hasNext(); keys.remove())
            keys.next();

    }

    public int getItemCount()
    {
        return internedItems.size();
    }

    protected final DexPool dexPool;
    protected final Map internedItems = Maps.newLinkedHashMap();
    private int markedItemCount;
}
