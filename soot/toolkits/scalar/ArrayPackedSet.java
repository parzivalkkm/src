// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayPackedSet.java

package soot.toolkits.scalar;

import java.util.*;

// Referenced classes of package soot.toolkits.scalar:
//            AbstractBoundedFlowSet, ObjectIntMapper, FlowUniverse, FlowSet, 
//            AbstractFlowSet

public class ArrayPackedSet extends AbstractBoundedFlowSet
{

    public ArrayPackedSet(FlowUniverse universe)
    {
        this(new ObjectIntMapper(universe));
    }

    ArrayPackedSet(ObjectIntMapper map)
    {
        this(map, new BitSet());
    }

    ArrayPackedSet(ObjectIntMapper map, BitSet bits)
    {
        this.map = map;
        this.bits = bits;
    }

    public ArrayPackedSet clone()
    {
        return new ArrayPackedSet(map, (BitSet)bits.clone());
    }

    public FlowSet emptySet()
    {
        return new ArrayPackedSet(map);
    }

    public int size()
    {
        return bits.cardinality();
    }

    public boolean isEmpty()
    {
        return bits.isEmpty();
    }

    public void clear()
    {
        bits.clear();
    }

    private BitSet copyBitSet(ArrayPackedSet dest)
    {
        if(!$assertionsDisabled && dest.map != map)
            throw new AssertionError();
        if(this != dest)
        {
            dest.bits.clear();
            dest.bits.or(bits);
        }
        return dest.bits;
    }

    private boolean sameType(Object flowSet)
    {
        return (flowSet instanceof ArrayPackedSet) && ((ArrayPackedSet)flowSet).map == map;
    }

    private List toList(BitSet bits, int base)
    {
        int len = bits.cardinality();
        switch(len)
        {
        case 0: // '\0'
            return Collections.emptyList();

        case 1: // '\001'
            return Collections.singletonList(map.getObject((base - 1) + bits.length()));
        }
        List elements = new ArrayList(len);
        int i = bits.nextSetBit(0);
        do
        {
            int endOfRun = bits.nextClearBit(i + 1);
            do
                elements.add(map.getObject(base + i++));
            while(i < endOfRun);
            i = bits.nextSetBit(i + 1);
        } while(i >= 0);
        return elements;
    }

    public List toList(int lowInclusive, int highInclusive)
    {
        if(lowInclusive > highInclusive)
            return Collections.emptyList();
        if(lowInclusive < 0)
        {
            throw new IllegalArgumentException();
        } else
        {
            int highExclusive = highInclusive + 1;
            return toList(bits.get(lowInclusive, highExclusive), lowInclusive);
        }
    }

    public List toList()
    {
        return toList(bits, 0);
    }

    public void add(Object obj)
    {
        bits.set(map.getInt(obj));
    }

    public void complement(FlowSet destFlow)
    {
        if(sameType(destFlow))
        {
            ArrayPackedSet dest = (ArrayPackedSet)destFlow;
            copyBitSet(dest).flip(0, dest.map.size());
        } else
        {
            super.complement(destFlow);
        }
    }

    public void remove(Object obj)
    {
        bits.clear(map.getInt(obj));
    }

    public boolean isSubSet(FlowSet other)
    {
        if(other == this)
            return true;
        if(sameType(other))
        {
            ArrayPackedSet o = (ArrayPackedSet)other;
            BitSet tmp = (BitSet)o.bits.clone();
            tmp.andNot(bits);
            return tmp.isEmpty();
        } else
        {
            return super.isSubSet(other);
        }
    }

    public void union(FlowSet otherFlow, FlowSet destFlow)
    {
        if(sameType(otherFlow) && sameType(destFlow))
        {
            ArrayPackedSet other = (ArrayPackedSet)otherFlow;
            ArrayPackedSet dest = (ArrayPackedSet)destFlow;
            copyBitSet(dest).or(other.bits);
        } else
        {
            super.union(otherFlow, destFlow);
        }
    }

    public void difference(FlowSet otherFlow, FlowSet destFlow)
    {
        if(sameType(otherFlow) && sameType(destFlow))
        {
            ArrayPackedSet other = (ArrayPackedSet)otherFlow;
            ArrayPackedSet dest = (ArrayPackedSet)destFlow;
            copyBitSet(dest).andNot(other.bits);
        } else
        {
            super.difference(otherFlow, destFlow);
        }
    }

    public void intersection(FlowSet otherFlow, FlowSet destFlow)
    {
        if(sameType(otherFlow) && sameType(destFlow))
        {
            ArrayPackedSet other = (ArrayPackedSet)otherFlow;
            ArrayPackedSet dest = (ArrayPackedSet)destFlow;
            copyBitSet(dest).and(other.bits);
        } else
        {
            super.intersection(otherFlow, destFlow);
        }
    }

    public boolean contains(Object obj)
    {
        return map.contains(obj) && bits.get(map.getInt(obj));
    }

    public boolean equals(Object otherFlow)
    {
        if(sameType(otherFlow))
            return bits.equals(((ArrayPackedSet)otherFlow).bits);
        else
            return super.equals(otherFlow);
    }

    public void copy(FlowSet destFlow)
    {
        if(this == destFlow)
            return;
        if(sameType(destFlow))
        {
            ArrayPackedSet dest = (ArrayPackedSet)destFlow;
            copyBitSet(dest);
        } else
        {
            super.copy(destFlow);
        }
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                return next >= 0;
            }

            public Object next()
            {
                if(next < 0)
                {
                    throw new NoSuchElementException();
                } else
                {
                    curr = next;
                    next = bits.nextSetBit(curr + 1);
                    return map.getObject(curr);
                }
            }

            public void remove()
            {
                if(curr < 0)
                {
                    throw new IllegalStateException();
                } else
                {
                    bits.clear(curr);
                    curr = -1;
                    return;
                }
            }

            int curr;
            int next;
            final ArrayPackedSet this$0;

            
            {
                this.this$0 = ArrayPackedSet.this;
                super();
                curr = -1;
                next = bits.nextSetBit(0);
            }
        }
;
    }

    public volatile FlowSet clone()
    {
        return clone();
    }

    public volatile AbstractFlowSet clone()
    {
        return clone();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    protected final ObjectIntMapper map;
    protected final BitSet bits;
    static final boolean $assertionsDisabled = !soot/toolkits/scalar/ArrayPackedSet.desiredAssertionStatus();

}
