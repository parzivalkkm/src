// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractMapBasedMultiset.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractMultiset, ObjectCountHashMap, CollectPreconditions, Multiset, 
//            Multisets, Serialization

abstract class AbstractMapBasedMultiset extends AbstractMultiset
    implements Serializable
{
    abstract class Itr
        implements Iterator
    {

        abstract Object result(int i);

        private void checkForConcurrentModification()
        {
            if(backingMap.modCount != expectedModCount)
                throw new ConcurrentModificationException();
            else
                return;
        }

        public boolean hasNext()
        {
            checkForConcurrentModification();
            return entryIndex >= 0;
        }

        public Object next()
        {
            if(!hasNext())
            {
                throw new NoSuchElementException();
            } else
            {
                Object result = result(entryIndex);
                toRemove = entryIndex;
                entryIndex = backingMap.nextIndex(entryIndex);
                return result;
            }
        }

        public void remove()
        {
            checkForConcurrentModification();
            CollectPreconditions.checkRemove(toRemove != -1);
            size -= backingMap.removeEntry(toRemove);
            entryIndex = backingMap.nextIndexAfterRemove(entryIndex, toRemove);
            toRemove = -1;
            expectedModCount = backingMap.modCount;
        }

        int entryIndex;
        int toRemove;
        int expectedModCount;
        final AbstractMapBasedMultiset this$0;

        Itr()
        {
            this.this$0 = AbstractMapBasedMultiset.this;
            super();
            entryIndex = backingMap.firstIndex();
            toRemove = -1;
            expectedModCount = backingMap.modCount;
        }
    }


    AbstractMapBasedMultiset(int distinctElements)
    {
        init(distinctElements);
    }

    abstract void init(int i);

    public final int count(Object element)
    {
        return backingMap.get(element);
    }

    public final int add(Object element, int occurrences)
    {
        if(occurrences == 0)
            return count(element);
        Preconditions.checkArgument(occurrences > 0, "occurrences cannot be negative: %s", occurrences);
        int entryIndex = backingMap.indexOf(element);
        if(entryIndex == -1)
        {
            backingMap.put(element, occurrences);
            size += occurrences;
            return 0;
        } else
        {
            int oldCount = backingMap.getValue(entryIndex);
            long newCount = (long)oldCount + (long)occurrences;
            Preconditions.checkArgument(newCount <= 0x7fffffffL, "too many occurrences: %s", newCount);
            backingMap.setValue(entryIndex, (int)newCount);
            size += occurrences;
            return oldCount;
        }
    }

    public final int remove(Object element, int occurrences)
    {
        if(occurrences == 0)
            return count(element);
        Preconditions.checkArgument(occurrences > 0, "occurrences cannot be negative: %s", occurrences);
        int entryIndex = backingMap.indexOf(element);
        if(entryIndex == -1)
            return 0;
        int oldCount = backingMap.getValue(entryIndex);
        int numberRemoved;
        if(oldCount > occurrences)
        {
            numberRemoved = occurrences;
            backingMap.setValue(entryIndex, oldCount - occurrences);
        } else
        {
            numberRemoved = oldCount;
            backingMap.removeEntry(entryIndex);
        }
        size -= numberRemoved;
        return oldCount;
    }

    public final int setCount(Object element, int count)
    {
        CollectPreconditions.checkNonnegative(count, "count");
        int oldCount = count != 0 ? backingMap.put(element, count) : backingMap.remove(element);
        size += count - oldCount;
        return oldCount;
    }

    public final boolean setCount(Object element, int oldCount, int newCount)
    {
        CollectPreconditions.checkNonnegative(oldCount, "oldCount");
        CollectPreconditions.checkNonnegative(newCount, "newCount");
        int entryIndex = backingMap.indexOf(element);
        if(entryIndex == -1)
        {
            if(oldCount != 0)
                return false;
            if(newCount > 0)
            {
                backingMap.put(element, newCount);
                size += newCount;
            }
            return true;
        }
        int actualOldCount = backingMap.getValue(entryIndex);
        if(actualOldCount != oldCount)
            return false;
        if(newCount == 0)
        {
            backingMap.removeEntry(entryIndex);
            size -= oldCount;
        } else
        {
            backingMap.setValue(entryIndex, newCount);
            size += newCount - oldCount;
        }
        return true;
    }

    public final void clear()
    {
        backingMap.clear();
        size = 0L;
    }

    final Iterator elementIterator()
    {
        return new Itr() {

            Object result(int entryIndex)
            {
                return backingMap.getKey(entryIndex);
            }

            final AbstractMapBasedMultiset this$0;

            
            {
                this.this$0 = AbstractMapBasedMultiset.this;
                super();
            }
        }
;
    }

    final Iterator entryIterator()
    {
        return new Itr() {

            Multiset.Entry result(int entryIndex)
            {
                return backingMap.getEntry(entryIndex);
            }

            volatile Object result(int i)
            {
                return result(i);
            }

            final AbstractMapBasedMultiset this$0;

            
            {
                this.this$0 = AbstractMapBasedMultiset.this;
                super();
            }
        }
;
    }

    void addTo(Multiset target)
    {
        Preconditions.checkNotNull(target);
        for(int i = backingMap.firstIndex(); i >= 0; i = backingMap.nextIndex(i))
            target.add(backingMap.getKey(i), backingMap.getValue(i));

    }

    final int distinctElements()
    {
        return backingMap.size();
    }

    public final Iterator iterator()
    {
        return Multisets.iteratorImpl(this);
    }

    public final int size()
    {
        return Ints.saturatedCast(size);
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        Serialization.writeMultiset(this, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        int distinctElements = Serialization.readCount(stream);
        init(3);
        Serialization.populateMultiset(this, stream, distinctElements);
    }

    transient ObjectCountHashMap backingMap;
    transient long size;
    private static final long serialVersionUID = 0L;
}
