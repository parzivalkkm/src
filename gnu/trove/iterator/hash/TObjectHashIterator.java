// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TObjectHashIterator.java

package gnu.trove.iterator.hash;

import gnu.trove.impl.hash.THashIterator;
import gnu.trove.impl.hash.TObjectHash;

public class TObjectHashIterator extends THashIterator
{

    public TObjectHashIterator(TObjectHash hash)
    {
        super(hash);
        _objectHash = hash;
    }

    protected Object objectAtIndex(int index)
    {
        Object obj = _objectHash._set[index];
        if(obj == TObjectHash.FREE || obj == TObjectHash.REMOVED)
            return null;
        else
            return obj;
    }

    protected final TObjectHash _objectHash;
}
