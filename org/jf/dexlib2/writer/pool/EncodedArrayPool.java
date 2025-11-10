// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncodedArrayPool.java

package org.jf.dexlib2.writer.pool;

import java.util.*;
import org.jf.dexlib2.iface.value.ArrayEncodedValue;
import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.dexlib2.writer.EncodedArraySection;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            BaseOffsetPool, DexPool

public class EncodedArrayPool extends BaseOffsetPool
    implements EncodedArraySection
{

    public EncodedArrayPool(DexPool dexPool)
    {
        super(dexPool);
    }

    public void intern(ArrayEncodedValue arrayEncodedValue)
    {
        Integer prev = (Integer)internedItems.put(arrayEncodedValue, Integer.valueOf(0));
        if(prev == null)
        {
            EncodedValue value;
            for(Iterator iterator = arrayEncodedValue.getValue().iterator(); iterator.hasNext(); dexPool.internEncodedValue(value))
                value = (EncodedValue)iterator.next();

        }
    }

    public List getEncodedValueList(ArrayEncodedValue arrayEncodedValue)
    {
        return arrayEncodedValue.getValue();
    }

    public volatile List getEncodedValueList(Object obj)
    {
        return getEncodedValueList((ArrayEncodedValue)obj);
    }
}
