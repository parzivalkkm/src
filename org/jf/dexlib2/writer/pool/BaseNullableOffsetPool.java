// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseNullableOffsetPool.java

package org.jf.dexlib2.writer.pool;

import org.jf.dexlib2.writer.DexWriter;
import org.jf.dexlib2.writer.NullableOffsetSection;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            BaseOffsetPool, DexPool

public abstract class BaseNullableOffsetPool extends BaseOffsetPool
    implements NullableOffsetSection
{

    public BaseNullableOffsetPool(DexPool dexPool)
    {
        super(dexPool);
    }

    public int getNullableItemOffset(Object key)
    {
        if(key == null)
            return 0;
        else
            return getItemOffset(key);
    }
}
