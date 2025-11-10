// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLinkedHashSet.java

package gnu.trove.set.hash;

import gnu.trove.impl.hash.THash;
import gnu.trove.impl.hash.TObjectHash;
import gnu.trove.iterator.TIntIterator;
import gnu.trove.iterator.hash.TObjectHashIterator;
import gnu.trove.list.TIntList;
import gnu.trove.list.array.TIntArrayList;
import gnu.trove.list.linked.TIntLinkedList;
import gnu.trove.procedure.TIntProcedure;
import gnu.trove.procedure.TObjectProcedure;
import java.io.IOException;
import java.io.ObjectOutput;
import java.util.*;

// Referenced classes of package gnu.trove.set.hash:
//            THashSet

public class TLinkedHashSet extends THashSet
{
    class ForEachProcedure
        implements TIntProcedure
    {

        public boolean execute(int value)
        {
            return procedure.execute(set[value]);
        }

        boolean changed;
        final Object set[];
        final TObjectProcedure procedure;
        final TLinkedHashSet this$0;

        public ForEachProcedure(Object set[], TObjectProcedure procedure)
        {
            this$0 = TLinkedHashSet.this;
            super();
            changed = false;
            this.set = set;
            this.procedure = procedure;
        }
    }

    class WriteProcedure
        implements TIntProcedure
    {

        public IOException getIoException()
        {
            return ioException;
        }

        public boolean execute(int value)
        {
            try
            {
                output.writeObject(_set[value]);
            }
            catch(IOException e)
            {
                ioException = e;
                return false;
            }
            return true;
        }

        final ObjectOutput output;
        IOException ioException;
        final TLinkedHashSet this$0;

        WriteProcedure(ObjectOutput output)
        {
            this$0 = TLinkedHashSet.this;
            super();
            this.output = output;
        }
    }


    public TLinkedHashSet()
    {
    }

    public TLinkedHashSet(int initialCapacity)
    {
        super(initialCapacity);
    }

    public TLinkedHashSet(int initialCapacity, float loadFactor)
    {
        super(initialCapacity, loadFactor);
    }

    public TLinkedHashSet(Collection es)
    {
        super(es);
    }

    public int setUp(int initialCapacity)
    {
        order = new TIntArrayList(initialCapacity) {

            public void ensureCapacity(int capacity)
            {
                if(capacity > _data.length)
                {
                    int newCap = Math.max(_set.length, capacity);
                    int tmp[] = new int[newCap];
                    System.arraycopy(_data, 0, tmp, 0, _data.length);
                    _data = tmp;
                }
            }

            final TLinkedHashSet this$0;

            
            {
                this$0 = TLinkedHashSet.this;
                super(x0);
            }
        }
;
        return super.setUp(initialCapacity);
    }

    public void clear()
    {
        super.clear();
        order.clear();
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder("{");
        boolean first = true;
        for(Iterator it = iterator(); it.hasNext(); buf.append(it.next()))
            if(first)
                first = false;
            else
                buf.append(", ");

        buf.append("}");
        return buf.toString();
    }

    public boolean add(Object obj)
    {
        int index = insertKey(obj);
        if(index < 0)
            return false;
        if(!order.add(index))
        {
            throw new IllegalStateException("Order not changed after insert");
        } else
        {
            postInsertHook(consumeFreeSlot);
            return true;
        }
    }

    protected void removeAt(int index)
    {
        order.remove(index);
        super.removeAt(index);
    }

    protected void rehash(int newCapacity)
    {
        TIntLinkedList oldOrder = new TIntLinkedList(order);
        int oldSize = size();
        Object oldSet[] = _set;
        order.clear();
        _set = new Object[newCapacity];
        Arrays.fill(_set, FREE);
        for(TIntIterator iterator = oldOrder.iterator(); iterator.hasNext();)
        {
            int i = iterator.next();
            Object o = oldSet[i];
            if(o == FREE || o == REMOVED)
                throw new IllegalStateException("Iterating over empty location while rehashing");
            if(o != FREE && o != REMOVED)
            {
                int index = insertKey(o);
                if(index < 0)
                    throwObjectContractViolation(_set[-index - 1], o, size(), oldSize, oldSet);
                if(!order.add(index))
                    throw new IllegalStateException("Order not changed after insert");
            }
        }

    }

    protected void writeEntries(ObjectOutput out)
        throws IOException
    {
        WriteProcedure writeProcedure = new WriteProcedure(out);
        if(!order.forEach(writeProcedure))
            throw writeProcedure.getIoException();
        else
            return;
    }

    public TObjectHashIterator iterator()
    {
        return new TObjectHashIterator(this) {

            public Object next()
            {
                lastIndex = localIterator.next();
                return objectAtIndex(lastIndex);
            }

            public boolean hasNext()
            {
                return localIterator.hasNext();
            }

            public void remove()
            {
                localIterator.remove();
                _hash.tempDisableAutoCompaction();
                removeAt(lastIndex);
                _hash.reenableAutoCompaction(false);
                break MISSING_BLOCK_LABEL_49;
                Exception exception;
                exception;
                _hash.reenableAutoCompaction(false);
                throw exception;
            }

            TIntIterator localIterator;
            int lastIndex;
            final TLinkedHashSet this$0;

            
            {
                this$0 = TLinkedHashSet.this;
                super(x0);
                localIterator = order.iterator();
            }
        }
;
    }

    public boolean forEach(TObjectProcedure procedure)
    {
        ForEachProcedure forEachProcedure = new ForEachProcedure(_set, procedure);
        return order.forEach(forEachProcedure);
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    TIntList order;
}
