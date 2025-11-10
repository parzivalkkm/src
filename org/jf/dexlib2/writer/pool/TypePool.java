// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypePool.java

package org.jf.dexlib2.writer.pool;

import java.util.Map;
import org.jf.dexlib2.iface.reference.TypeReference;
import org.jf.dexlib2.writer.TypeSection;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            StringTypeBasePool, StringPool, DexPool

public class TypePool extends StringTypeBasePool
    implements TypeSection
{

    public TypePool(DexPool dexPool)
    {
        super(dexPool);
    }

    public void intern(CharSequence type)
    {
        String typeString = type.toString();
        Integer prev = (Integer)internedItems.put(typeString, Integer.valueOf(0));
        if(prev == null)
            ((StringPool)dexPool.stringSection).intern(typeString);
    }

    public void internNullable(CharSequence type)
    {
        if(type != null)
            intern(type);
    }

    public int getItemIndex(TypeReference key)
    {
        return getItemIndex(((CharSequence) (key.getType())));
    }

    public CharSequence getString(CharSequence type)
    {
        return type;
    }

    public volatile Object getString(Object obj)
    {
        return getString((CharSequence)obj);
    }
}
