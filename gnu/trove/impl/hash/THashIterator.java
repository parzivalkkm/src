// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   THashIterator.java

package gnu.trove.impl.hash;

import gnu.trove.iterator.TIterator;
import java.util.*;

// Referenced classes of package gnu.trove.impl.hash:
//            THash, TObjectHash

public abstract class THashIterator
    implements TIterator, Iterator
{

    protected THashIterator(TObjectHash hash)
    {
        _hash = hash;
        _expectedSize = _hash.size();
        _index = _hash.capacity();
        _object_hash = hash;
    }

    public Object next()
    {
        moveToNextIndex();
        return objectAtIndex(_index);
    }

    public boolean hasNext()
    {
        return nextIndex() >= 0;
    }

    public void remove()
    {
        if(_expectedSize != _hash.size())
            throw new ConcurrentModificationException();
        _hash.tempDisableAutoCompaction();
        _hash.removeAt(_index);
        _hash.reenableAutoCompaction(false);
        break MISSING_BLOCK_LABEL_62;
        Exception exception;
        exception;
        _hash.reenableAutoCompaction(false);
        throw exception;
        _expectedSize--;
        return;
    }

    protected final void moveToNextIndex()
    {
        if((_index = nextIndex()) < 0)
            throw new NoSuchElementException();
        else
            return;
    }

    protected final int nextIndex()
    {
        if(_expectedSize != _hash.size())
            throw new ConcurrentModificationException();
        Object set[] = _object_hash._set;
        int i;
        for(i = _index; i-- > 0 && (set[i] == TObjectHash.FREE || set[i] == TObjectHash.REMOVED););
        return i;
    }

    protected abstract Object objectAtIndex(int i);

    private final TObjectHash _object_hash;
    protected final THash _hash;
    protected int _expectedSize;
    protected int _index;
}
