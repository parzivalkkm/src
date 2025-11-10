// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArraySparseSet.java

package soot.toolkits.scalar;

import java.util.*;

// Referenced classes of package soot.toolkits.scalar:
//            AbstractFlowSet, FlowSet

public class ArraySparseSet extends AbstractFlowSet
{

    public ArraySparseSet()
    {
        maxElements = 8;
        Object newElements[] = (Object[])new Object[8];
        elements = newElements;
        numElements = 0;
    }

    private ArraySparseSet(ArraySparseSet other)
    {
        numElements = other.numElements;
        maxElements = other.maxElements;
        elements = (Object[])((Object []) (other.elements)).clone();
    }

    private boolean sameType(Object flowSet)
    {
        return flowSet instanceof ArraySparseSet;
    }

    public ArraySparseSet clone()
    {
        return new ArraySparseSet(this);
    }

    public FlowSet emptySet()
    {
        return new ArraySparseSet();
    }

    public void clear()
    {
        numElements = 0;
        Arrays.fill(elements, null);
    }

    public int size()
    {
        return numElements;
    }

    public boolean isEmpty()
    {
        return numElements == 0;
    }

    public List toList()
    {
        return Arrays.asList(Arrays.copyOf(elements, numElements));
    }

    public void add(Object e)
    {
        if(!contains(e))
        {
            if(numElements == maxElements)
                doubleCapacity();
            elements[numElements++] = e;
        }
    }

    private void doubleCapacity()
    {
        int newSize = maxElements * 2;
        Object newElements[] = (Object[])new Object[newSize];
        System.arraycopy(((Object) (elements)), 0, ((Object) (newElements)), 0, numElements);
        elements = newElements;
        maxElements = newSize;
    }

    public void remove(Object obj)
    {
        int i = 0;
        do
        {
            if(i >= numElements)
                break;
            if(elements[i].equals(obj))
            {
                remove(i);
                break;
            }
            i++;
        } while(true);
    }

    public void remove(int idx)
    {
        numElements--;
        elements[idx] = elements[numElements];
        elements[numElements] = null;
    }

    public void union(FlowSet otherFlow, FlowSet destFlow)
    {
        if(sameType(otherFlow) && sameType(destFlow))
        {
            ArraySparseSet other = (ArraySparseSet)otherFlow;
            ArraySparseSet dest = (ArraySparseSet)destFlow;
            if(dest == other)
            {
                for(int i = 0; i < numElements; i++)
                    dest.add(elements[i]);

            } else
            {
                if(this != dest)
                    copy(dest);
                for(int i = 0; i < other.numElements; i++)
                    dest.add(other.elements[i]);

            }
        } else
        {
            super.union(otherFlow, destFlow);
        }
    }

    public void intersection(FlowSet otherFlow, FlowSet destFlow)
    {
        if(sameType(otherFlow) && sameType(destFlow))
        {
            ArraySparseSet other = (ArraySparseSet)otherFlow;
            ArraySparseSet dest = (ArraySparseSet)destFlow;
            ArraySparseSet workingSet;
            if(dest == other || dest == this)
            {
                workingSet = new ArraySparseSet();
            } else
            {
                workingSet = dest;
                workingSet.clear();
            }
            for(int i = 0; i < numElements; i++)
                if(other.contains(elements[i]))
                    workingSet.add(elements[i]);

            if(workingSet != dest)
                workingSet.copy(dest);
        } else
        {
            super.intersection(otherFlow, destFlow);
        }
    }

    public void difference(FlowSet otherFlow, FlowSet destFlow)
    {
        if(sameType(otherFlow) && sameType(destFlow))
        {
            ArraySparseSet other = (ArraySparseSet)otherFlow;
            ArraySparseSet dest = (ArraySparseSet)destFlow;
            ArraySparseSet workingSet;
            if(dest == other || dest == this)
            {
                workingSet = new ArraySparseSet();
            } else
            {
                workingSet = dest;
                workingSet.clear();
            }
            for(int i = 0; i < numElements; i++)
                if(!other.contains(elements[i]))
                    workingSet.add(elements[i]);

            if(workingSet != dest)
                workingSet.copy(dest);
        } else
        {
            super.difference(otherFlow, destFlow);
        }
    }

    /**
     * @deprecated Method contains is deprecated
     */

    public boolean contains(Object obj)
    {
        for(int i = 0; i < numElements; i++)
            if(elements[i].equals(obj))
                return true;

        return false;
    }

    public boolean equals(Object otherFlow)
    {
        if(sameType(otherFlow))
        {
            ArraySparseSet other = (ArraySparseSet)otherFlow;
            int size = numElements;
            if(other.numElements != size)
                return false;
            for(int i = 0; i < size; i++)
                if(!other.contains(elements[i]))
                    return false;

            return true;
        } else
        {
            return super.equals(otherFlow);
        }
    }

    public void copy(FlowSet destFlow)
    {
        if(sameType(destFlow))
        {
            ArraySparseSet dest;
            for(dest = (ArraySparseSet)destFlow; dest.maxElements < maxElements;)
                dest.doubleCapacity();

            dest.numElements = numElements;
            System.arraycopy(((Object) (elements)), 0, ((Object) (dest.elements)), 0, numElements);
        } else
        {
            super.copy(destFlow);
        }
    }

    public void copyFreshToExisting(FlowSet destFlow)
    {
        if(sameType(destFlow))
        {
            ArraySparseSet dest = (ArraySparseSet)destFlow;
            dest.maxElements = maxElements;
            dest.elements = elements;
            dest.numElements = numElements;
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
                return nextIdx < numElements;
            }

            public Object next()
            {
                return elements[nextIdx++];
            }

            public void remove()
            {
                if(nextIdx == 0)
                {
                    throw new IllegalStateException("'next' has not been called yet.");
                } else
                {
                    ArraySparseSet.this.remove(nextIdx - 1);
                    nextIdx--;
                    return;
                }
            }

            int nextIdx;
            final ArraySparseSet this$0;

            
            {
                this.this$0 = ArraySparseSet.this;
                super();
                nextIdx = 0;
            }
        }
;
    }

    public volatile AbstractFlowSet clone()
    {
        return clone();
    }

    public volatile FlowSet clone()
    {
        return clone();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    protected static final int DEFAULT_SIZE = 8;
    protected int numElements;
    protected int maxElements;
    protected Object elements[];
}
