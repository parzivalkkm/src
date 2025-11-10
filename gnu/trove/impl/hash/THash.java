// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   THash.java

package gnu.trove.impl.hash;

import gnu.trove.impl.HashFunctions;
import gnu.trove.impl.PrimeFinder;
import java.io.*;

public abstract class THash
    implements Externalizable
{

    public THash()
    {
        this(10, 0.5F);
    }

    public THash(int initialCapacity)
    {
        this(initialCapacity, 0.5F);
    }

    public THash(int initialCapacity, float loadFactor)
    {
        _autoCompactTemporaryDisable = false;
        _loadFactor = loadFactor;
        _autoCompactionFactor = loadFactor;
        setUp(HashFunctions.fastCeil((float)initialCapacity / loadFactor));
    }

    public boolean isEmpty()
    {
        return 0 == _size;
    }

    public int size()
    {
        return _size;
    }

    public abstract int capacity();

    public void ensureCapacity(int desiredCapacity)
    {
        if(desiredCapacity > _maxSize - size())
        {
            rehash(PrimeFinder.nextPrime(Math.max(size() + 1, HashFunctions.fastCeil((float)(desiredCapacity + size()) / _loadFactor) + 1)));
            computeMaxSize(capacity());
        }
    }

    public void compact()
    {
        rehash(PrimeFinder.nextPrime(Math.max(_size + 1, HashFunctions.fastCeil((float)size() / _loadFactor) + 1)));
        computeMaxSize(capacity());
        if(_autoCompactionFactor != 0.0F)
            computeNextAutoCompactionAmount(size());
    }

    public void setAutoCompactionFactor(float factor)
    {
        if(factor < 0.0F)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Factor must be >= 0: ").append(factor).toString());
        } else
        {
            _autoCompactionFactor = factor;
            return;
        }
    }

    public float getAutoCompactionFactor()
    {
        return _autoCompactionFactor;
    }

    public final void trimToSize()
    {
        compact();
    }

    protected void removeAt(int index)
    {
        _size--;
        if(_autoCompactionFactor != 0.0F)
        {
            _autoCompactRemovesRemaining--;
            if(!_autoCompactTemporaryDisable && _autoCompactRemovesRemaining <= 0)
                compact();
        }
    }

    public void clear()
    {
        _size = 0;
        _free = capacity();
    }

    protected int setUp(int initialCapacity)
    {
        int capacity = PrimeFinder.nextPrime(initialCapacity);
        computeMaxSize(capacity);
        computeNextAutoCompactionAmount(initialCapacity);
        return capacity;
    }

    protected abstract void rehash(int i);

    public void tempDisableAutoCompaction()
    {
        _autoCompactTemporaryDisable = true;
    }

    public void reenableAutoCompaction(boolean check_for_compaction)
    {
        _autoCompactTemporaryDisable = false;
        if(check_for_compaction && _autoCompactRemovesRemaining <= 0 && _autoCompactionFactor != 0.0F)
            compact();
    }

    protected void computeMaxSize(int capacity)
    {
        _maxSize = Math.min(capacity - 1, (int)((float)capacity * _loadFactor));
        _free = capacity - _size;
    }

    protected void computeNextAutoCompactionAmount(int size)
    {
        if(_autoCompactionFactor != 0.0F)
            _autoCompactRemovesRemaining = (int)((float)size * _autoCompactionFactor + 0.5F);
    }

    protected final void postInsertHook(boolean usedFreeSlot)
    {
        if(usedFreeSlot)
            _free--;
        if(++_size > _maxSize || _free == 0)
        {
            int newCapacity = _size <= _maxSize ? capacity() : PrimeFinder.nextPrime(capacity() << 1);
            rehash(newCapacity);
            computeMaxSize(capacity());
        }
    }

    protected int calculateGrownCapacity()
    {
        return capacity() << 1;
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeFloat(_loadFactor);
        out.writeFloat(_autoCompactionFactor);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        float old_factor = _loadFactor;
        _loadFactor = in.readFloat();
        _autoCompactionFactor = in.readFloat();
        if(old_factor != _loadFactor)
            setUp((int)Math.ceil(10F / _loadFactor));
    }

    static final long serialVersionUID = 0xe71e2add3ee537c9L;
    protected static final float DEFAULT_LOAD_FACTOR = 0.5F;
    protected static final int DEFAULT_CAPACITY = 10;
    protected transient int _size;
    protected transient int _free;
    protected float _loadFactor;
    protected int _maxSize;
    protected int _autoCompactRemovesRemaining;
    protected float _autoCompactionFactor;
    protected transient boolean _autoCompactTemporaryDisable;
}
