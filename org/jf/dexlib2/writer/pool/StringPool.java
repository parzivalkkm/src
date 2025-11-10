// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringPool.java

package org.jf.dexlib2.writer.pool;

import java.util.Map;
import org.jf.dexlib2.iface.reference.StringReference;
import org.jf.dexlib2.writer.StringSection;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            StringTypeBasePool, DexPool

public class StringPool extends StringTypeBasePool
    implements StringSection
{

    public StringPool(DexPool dexPool)
    {
        super(dexPool);
    }

    public void intern(CharSequence string)
    {
        internedItems.put(string.toString(), Integer.valueOf(0));
    }

    public void internNullable(CharSequence string)
    {
        if(string != null)
            intern(string);
    }

    public int getItemIndex(StringReference key)
    {
        Integer index = (Integer)internedItems.get(key.toString());
        if(index == null)
            throw new ExceptionWithContext("Item not found.: %s", new Object[] {
                key.toString()
            });
        else
            return index.intValue();
    }

    public boolean hasJumboIndexes()
    {
        return internedItems.size() > 0x10000;
    }
}
