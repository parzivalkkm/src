// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TPrimitiveHash.java

package gnu.trove.impl.hash;

import gnu.trove.impl.HashFunctions;

// Referenced classes of package gnu.trove.impl.hash:
//            THash

public abstract class TPrimitiveHash extends THash
{

    public TPrimitiveHash()
    {
    }

    public TPrimitiveHash(int initialCapacity)
    {
        this(initialCapacity, 0.5F);
    }

    public TPrimitiveHash(int initialCapacity, float loadFactor)
    {
        initialCapacity = Math.max(1, initialCapacity);
        _loadFactor = loadFactor;
        setUp(HashFunctions.fastCeil((float)initialCapacity / loadFactor));
    }

    public int capacity()
    {
        return _states.length;
    }

    protected void removeAt(int index)
    {
        _states[index] = 2;
        super.removeAt(index);
    }

    protected int setUp(int initialCapacity)
    {
        int capacity = super.setUp(initialCapacity);
        _states = new byte[capacity];
        return capacity;
    }

    static final long serialVersionUID = 1L;
    public transient byte _states[];
    public static final byte FREE = 0;
    public static final byte FULL = 1;
    public static final byte REMOVED = 2;
}
