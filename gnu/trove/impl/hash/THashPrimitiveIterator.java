// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   THashPrimitiveIterator.java

package gnu.trove.impl.hash;

import gnu.trove.iterator.TPrimitiveIterator;
import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

// Referenced classes of package gnu.trove.impl.hash:
//            TPrimitiveHash

public abstract class THashPrimitiveIterator
    implements TPrimitiveIterator
{

    public THashPrimitiveIterator(TPrimitiveHash hash)
    {
        _hash = hash;
        _expectedSize = _hash.size();
        _index = _hash.capacity();
    }

    protected final int nextIndex()
    {
        if(_expectedSize != _hash.size())
            throw new ConcurrentModificationException();
        byte states[] = _hash._states;
        int i;
        for(i = _index; i-- > 0 && states[i] != 1;);
        return i;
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

    protected final TPrimitiveHash _hash;
    protected int _expectedSize;
    protected int _index;
}
