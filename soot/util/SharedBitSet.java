// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SharedBitSet.java

package soot.util;


// Referenced classes of package soot.util:
//            BitVector, BitSetIterator, SharedBitSetCache

public final class SharedBitSet
{

    public SharedBitSet(int i)
    {
        own = true;
        value = new BitVector(i);
    }

    public SharedBitSet()
    {
        this(32);
    }

    private void acquire()
    {
        if(own)
        {
            return;
        } else
        {
            own = true;
            value = (BitVector)value.clone();
            return;
        }
    }

    private void canonicalize()
    {
        value = SharedBitSetCache.v().canonicalize(value);
        own = false;
    }

    public boolean set(int bit)
    {
        acquire();
        return value.set(bit);
    }

    public void clear(int bit)
    {
        acquire();
        value.clear(bit);
    }

    public boolean get(int bit)
    {
        return value.get(bit);
    }

    public void and(SharedBitSet other)
    {
        if(own)
        {
            value.and(other.value);
        } else
        {
            value = BitVector.and(value, other.value);
            own = true;
        }
        canonicalize();
    }

    public void or(SharedBitSet other)
    {
        if(own)
        {
            value.or(other.value);
        } else
        {
            value = BitVector.or(value, other.value);
            own = true;
        }
        canonicalize();
    }

    public boolean orAndAndNot(SharedBitSet orset, SharedBitSet andset, SharedBitSet andnotset)
    {
        acquire();
        boolean ret = value.orAndAndNot(orset.value, andset.value, andnotset.value);
        canonicalize();
        return ret;
    }

    public boolean orAndAndNot(SharedBitSet orset, BitVector andset, SharedBitSet andnotset)
    {
        acquire();
        boolean ret = value.orAndAndNot(orset.value, andset, andnotset != null ? andnotset.value : null);
        canonicalize();
        return ret;
    }

    public BitSetIterator iterator()
    {
        return value.iterator();
    }

    public String toString()
    {
        StringBuilder b = new StringBuilder();
        BitSetIterator it = iterator();
        do
        {
            if(!it.hasNext())
                break;
            int next = it.next();
            b.append(next);
            if(it.hasNext())
                b.append(',');
        } while(true);
        return b.toString();
    }

    BitVector value;
    boolean own;
}
