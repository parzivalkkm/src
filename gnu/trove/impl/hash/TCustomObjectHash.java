// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCustomObjectHash.java

package gnu.trove.impl.hash;

import gnu.trove.strategy.HashingStrategy;
import java.io.*;

// Referenced classes of package gnu.trove.impl.hash:
//            TObjectHash

public abstract class TCustomObjectHash extends TObjectHash
{

    public TCustomObjectHash()
    {
    }

    public TCustomObjectHash(HashingStrategy strategy)
    {
        this.strategy = strategy;
    }

    public TCustomObjectHash(HashingStrategy strategy, int initialCapacity)
    {
        super(initialCapacity);
        this.strategy = strategy;
    }

    public TCustomObjectHash(HashingStrategy strategy, int initialCapacity, float loadFactor)
    {
        super(initialCapacity, loadFactor);
        this.strategy = strategy;
    }

    protected int hash(Object obj)
    {
        return strategy.computeHashCode(obj);
    }

    protected boolean equals(Object one, Object two)
    {
        return two != REMOVED && strategy.equals(one, two);
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        super.writeExternal(out);
        out.writeObject(strategy);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        super.readExternal(in);
        strategy = (HashingStrategy)in.readObject();
    }

    static final long serialVersionUID = 0x79a742617053bb70L;
    protected HashingStrategy strategy;
}
