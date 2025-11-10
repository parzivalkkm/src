// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SharedHybridSet.java

package soot.jimple.spark.sets;

import java.util.Iterator;
import java.util.List;
import soot.Type;
import soot.jimple.spark.pag.Node;
import soot.jimple.spark.pag.PAG;
import soot.util.*;

// Referenced classes of package soot.jimple.spark.sets:
//            PointsToSetInternal, PointsToBitVector, AllSharedHybridNodes, P2SetVisitor, 
//            P2SetFactory

public class SharedHybridSet extends PointsToSetInternal
{
    private class OverflowList
    {

        public void add(Node n)
        {
            if(full())
            {
                throw new RuntimeException("Can't add an element to a full overflow list.");
            } else
            {
                overflow = new ListNode(n, overflow);
                overflowElements++;
                return;
            }
        }

        public int size()
        {
            return overflowElements;
        }

        public boolean full()
        {
            return overflowElements == 16;
        }

        public boolean contains(Node n)
        {
            for(ListNode l = overflow; l != null; l = l.next)
                if(n == l.elem)
                    return true;

            return false;
        }

        public void removeAll()
        {
            overflow = null;
            overflowElements = 0;
        }

        public ListNode overflow;
        private int overflowElements;
        final SharedHybridSet this$0;

        public OverflowList()
        {
            this$0 = SharedHybridSet.this;
            super();
            overflow = null;
            overflowElements = 0;
        }

        public OverflowList(PointsToBitVector bv)
        {
            this$0 = SharedHybridSet.this;
            super();
            overflow = null;
            overflowElements = 0;
            Node n;
            for(BitSetIterator it = bv.iterator(); it.hasNext(); add(n))
                n = (Node)pag.getAllocNodeNumberer().get(it.next());

        }
    }


    public SharedHybridSet(Type type, PAG pag)
    {
        super(type);
        bitVector = null;
        overflow = new OverflowList();
        numElements = 0;
        this.pag = pag;
    }

    public boolean contains(Node n)
    {
        return bitVector != null && bitVector.contains(n) || overflow.contains(n);
    }

    public boolean isEmpty()
    {
        return numElements == 0;
    }

    private OverflowList remainder(PointsToBitVector a, PointsToBitVector b)
    {
        PointsToBitVector xorResult = new PointsToBitVector(a);
        xorResult.xor(b);
        return new OverflowList(xorResult);
    }

    private void findAppropriateBitVector(PointsToBitVector newBitVector, PointsToBitVector otherBitVector, int otherSize, int szBitvector)
    {
        if(otherBitVector != null && otherSize <= numElements && otherSize + 5 >= numElements && otherBitVector.isSubsetOf(newBitVector))
        {
            setNewBitVector(szBitvector, otherBitVector);
            overflow = remainder(newBitVector, otherBitVector);
        } else
        if(bitVector != null && szBitvector <= numElements && szBitvector + 5 >= numElements && bitVector.isSubsetOf(newBitVector))
        {
            overflow = remainder(newBitVector, bitVector);
        } else
        {
label0:
            for(int overFlowSize = 0; overFlowSize < 5; overFlowSize++)
            {
                int bitVectorCardinality = numElements - overFlowSize;
                if(bitVectorCardinality < 0)
                    break;
                if(bitVectorCardinality >= AllSharedHybridNodes.v().lookupMap.map.length || AllSharedHybridNodes.v().lookupMap.map[bitVectorCardinality] == null)
                    continue;
                List lst = AllSharedHybridNodes.v().lookupMap.map[bitVectorCardinality];
                Iterator iterator = lst.iterator();
                PointsToBitVector candidate;
                do
                {
                    if(!iterator.hasNext())
                        continue label0;
                    candidate = (PointsToBitVector)iterator.next();
                } while(!candidate.isSubsetOf(newBitVector));
                setNewBitVector(szBitvector, candidate);
                overflow = remainder(newBitVector, candidate);
                return;
            }

            setNewBitVector(szBitvector, newBitVector);
            overflow.removeAll();
            AllSharedHybridNodes.v().lookupMap.add(numElements, newBitVector);
        }
    }

    private void setNewBitVector(int size, PointsToBitVector newBitVector)
    {
        newBitVector.incRefCount();
        if(bitVector != null)
        {
            bitVector.decRefCount();
            if(bitVector.unused())
                AllSharedHybridNodes.v().lookupMap.remove(size, bitVector);
        }
        bitVector = newBitVector;
    }

    public boolean add(Node n)
    {
        if(contains(n))
            return false;
        numElements++;
        if(!overflow.full())
        {
            overflow.add(n);
        } else
        {
            PointsToBitVector newBitVector;
            if(bitVector == null)
                newBitVector = new PointsToBitVector(pag.getAllocNodeNumberer().size());
            else
                newBitVector = new PointsToBitVector(bitVector);
            newBitVector.add(n);
            add(newBitVector, overflow);
            findAppropriateBitVector(newBitVector, null, 0, numElements - overflow.size() - 1);
        }
        return true;
    }

    private boolean nativeAddAll(SharedHybridSet other, SharedHybridSet exclude)
    {
        BitVector mask = getBitMask(other, pag);
        if(exclude != null)
            if(exclude.overflow.size() > 0)
            {
                PointsToBitVector newBitVector;
                if(exclude.bitVector == null)
                    newBitVector = new PointsToBitVector(pag.getAllocNodeNumberer().size());
                else
                    newBitVector = new PointsToBitVector(exclude.bitVector);
                add(newBitVector, exclude.overflow);
                exclude = new SharedHybridSet(type, pag);
                exclude.bitVector = newBitVector;
            } else
            if(exclude.bitVector == null)
                exclude = null;
        int originalSize = size();
        int originalOnes = originalSize - this.overflow.size();
        int otherBitVectorSize = other.size() - other.overflow.size();
        if(bitVector == null)
        {
            bitVector = other.bitVector;
            if(bitVector != null)
            {
                bitVector.incRefCount();
                OverflowList toReAdd = this.overflow;
                this.overflow = new OverflowList();
                boolean newBitVectorCreated = false;
                numElements = otherBitVectorSize;
                if(exclude != null || mask != null)
                {
                    PointsToBitVector result = new PointsToBitVector(bitVector);
                    if(exclude != null)
                        result.andNot(exclude.bitVector);
                    if(mask != null)
                        result.and(mask);
                    if(!result.equals(bitVector))
                    {
                        add(result, toReAdd);
                        int newBitVectorSize = result.cardinality();
                        numElements = newBitVectorSize;
                        findAppropriateBitVector(result, other.bitVector, otherBitVectorSize, otherBitVectorSize);
                        newBitVectorCreated = true;
                    }
                }
                if(!newBitVectorCreated)
                {
                    for(OverflowList.ListNode i = toReAdd.overflow; i != null; i = i.next)
                        add(i.elem);

                }
            }
        } else
        if(other.bitVector != null)
        {
            PointsToBitVector newBitVector = new PointsToBitVector(other.bitVector);
            if(exclude != null)
                newBitVector.andNot(exclude.bitVector);
            if(mask != null)
                newBitVector.and(mask);
            newBitVector.or(bitVector);
            if(!newBitVector.equals(bitVector))
            {
                if(other.overflow.size() != 0)
                {
                    PointsToBitVector toAdd = new PointsToBitVector(newBitVector.size());
                    add(toAdd, other.overflow);
                    if(mask != null)
                        toAdd.and(mask);
                    if(exclude != null)
                        toAdd.andNot(exclude.bitVector);
                    newBitVector.or(toAdd);
                }
                int numOnes = newBitVector.cardinality();
                int numAdded = add(newBitVector, this.overflow);
                numElements += ((numOnes - originalOnes) + numAdded) - this.overflow.size();
                if(size() > originalSize)
                {
                    findAppropriateBitVector(newBitVector, other.bitVector, otherBitVectorSize, originalOnes);
                    return true;
                } else
                {
                    return false;
                }
            }
        }
        OverflowList overflow = other.overflow;
        for(OverflowList.ListNode i = overflow.overflow; i != null; i = i.next)
        {
            Node nodeToMaybeAdd = i.elem;
            if((exclude == null || !exclude.contains(nodeToMaybeAdd)) && (mask == null || mask.get(nodeToMaybeAdd.getNumber())))
                add(nodeToMaybeAdd);
        }

        return size() > originalSize;
    }

    private int add(PointsToBitVector p, OverflowList arr)
    {
        int retVal = 0;
        for(OverflowList.ListNode i = arr.overflow; i != null; i = i.next)
            if(p.add(i.elem))
                retVal++;

        return retVal;
    }

    public boolean addAll(PointsToSetInternal other, PointsToSetInternal exclude)
    {
        if(other == null)
            return false;
        if(!(other instanceof SharedHybridSet) || exclude != null && !(exclude instanceof SharedHybridSet))
            return super.addAll(other, exclude);
        else
            return nativeAddAll((SharedHybridSet)other, (SharedHybridSet)exclude);
    }

    public boolean forall(P2SetVisitor v)
    {
        if(bitVector != null)
        {
            for(BitSetIterator it = bitVector.iterator(); it.hasNext(); v.visit((Node)pag.getAllocNodeNumberer().get(it.next())));
        }
        for(OverflowList.ListNode i = overflow.overflow; i != null; i = i.next)
            v.visit(i.elem);

        return v.getReturnValue();
    }

    public static final P2SetFactory getFactory()
    {
        return new P2SetFactory() {

            public final PointsToSetInternal newSet(Type type, PAG pag)
            {
                return new SharedHybridSet(type, pag);
            }

        }
;
    }

    public int size()
    {
        return numElements;
    }

    public static final int OVERFLOW_SIZE = 16;
    public static final int OVERFLOW_THRESHOLD = 5;
    private PointsToBitVector bitVector;
    private OverflowList overflow;
    private PAG pag;
    private int numElements;

}
