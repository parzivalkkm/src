// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableSet.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableCollection, SingletonImmutableSet, RegularImmutableSet, ImmutableList, 
//            ObjectArrays, Hashing, Sets, CollectPreconditions, 
//            UnmodifiableIterator

public abstract class ImmutableSet extends ImmutableCollection
    implements Set
{
    public static class Builder extends ImmutableCollection.ArrayBasedBuilder
    {

        public Builder add(Object element)
        {
            Preconditions.checkNotNull(element);
            if(hashTable != null && ImmutableSet.chooseTableSize(size) <= hashTable.length)
            {
                addDeduping(element);
                return this;
            } else
            {
                hashTable = null;
                super.add(element);
                return this;
            }
        }

        public transient Builder add(Object elements[])
        {
            if(hashTable != null)
            {
                Object aobj[] = elements;
                int i = aobj.length;
                for(int j = 0; j < i; j++)
                {
                    Object e = aobj[j];
                    add(e);
                }

            } else
            {
                super.add(elements);
            }
            return this;
        }

        private void addDeduping(Object element)
        {
            int mask = hashTable.length - 1;
            int hash = element.hashCode();
            int i = Hashing.smear(hash);
            do
            {
                i &= mask;
                Object previous = hashTable[i];
                if(previous == null)
                {
                    hashTable[i] = element;
                    hashCode += hash;
                    super.add(element);
                    return;
                }
                if(previous.equals(element))
                    return;
                i++;
            } while(true);
        }

        public Builder addAll(Iterable elements)
        {
            Preconditions.checkNotNull(elements);
            if(hashTable != null)
            {
                Object e;
                for(Iterator iterator1 = elements.iterator(); iterator1.hasNext(); add(e))
                    e = iterator1.next();

            } else
            {
                super.addAll(elements);
            }
            return this;
        }

        public Builder addAll(Iterator elements)
        {
            Preconditions.checkNotNull(elements);
            for(; elements.hasNext(); add(elements.next()));
            return this;
        }

        public ImmutableSet build()
        {
            switch(size)
            {
            case 0: // '\0'
                return ImmutableSet.of();

            case 1: // '\001'
                return ImmutableSet.of(contents[0]);
            }
            ImmutableSet result;
            if(hashTable != null && ImmutableSet.chooseTableSize(size) == hashTable.length)
            {
                Object uniqueElements[] = ImmutableSet.shouldTrim(size, contents.length) ? Arrays.copyOf(contents, size) : contents;
                result = new RegularImmutableSet(uniqueElements, hashCode, hashTable, hashTable.length - 1, size);
            } else
            {
                result = ImmutableSet.construct(size, contents);
                size = result.size();
            }
            forceCopy = true;
            hashTable = null;
            return result;
        }

        public volatile ImmutableCollection.Builder addAll(Iterable iterable)
        {
            return addAll(iterable);
        }

        public volatile ImmutableCollection.Builder add(Object aobj[])
        {
            return add(aobj);
        }

        public volatile ImmutableCollection.ArrayBasedBuilder add(Object obj)
        {
            return add(obj);
        }

        public volatile ImmutableCollection build()
        {
            return build();
        }

        public volatile ImmutableCollection.Builder addAll(Iterator iterator1)
        {
            return addAll(iterator1);
        }

        public volatile ImmutableCollection.Builder add(Object obj)
        {
            return add(obj);
        }

        Object hashTable[];
        private int hashCode;

        public Builder()
        {
            super(4);
        }

        Builder(int capacity)
        {
            super(capacity);
            hashTable = new Object[ImmutableSet.chooseTableSize(capacity)];
        }
    }

    private static class SerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            return ImmutableSet.copyOf(elements);
        }

        final Object elements[];
        private static final long serialVersionUID = 0L;

        SerializedForm(Object elements[])
        {
            this.elements = elements;
        }
    }


    public static ImmutableSet of()
    {
        return RegularImmutableSet.EMPTY;
    }

    public static ImmutableSet of(Object element)
    {
        return new SingletonImmutableSet(element);
    }

    public static ImmutableSet of(Object e1, Object e2)
    {
        return construct(2, new Object[] {
            e1, e2
        });
    }

    public static ImmutableSet of(Object e1, Object e2, Object e3)
    {
        return construct(3, new Object[] {
            e1, e2, e3
        });
    }

    public static ImmutableSet of(Object e1, Object e2, Object e3, Object e4)
    {
        return construct(4, new Object[] {
            e1, e2, e3, e4
        });
    }

    public static ImmutableSet of(Object e1, Object e2, Object e3, Object e4, Object e5)
    {
        return construct(5, new Object[] {
            e1, e2, e3, e4, e5
        });
    }

    public static transient ImmutableSet of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6, Object others[])
    {
        Preconditions.checkArgument(others.length <= 0x7ffffff9, "the total number of elements must fit in an int");
        int paramCount = 6;
        Object elements[] = new Object[6 + others.length];
        elements[0] = e1;
        elements[1] = e2;
        elements[2] = e3;
        elements[3] = e4;
        elements[4] = e5;
        elements[5] = e6;
        System.arraycopy(((Object) (others)), 0, ((Object) (elements)), 6, others.length);
        return construct(elements.length, elements);
    }

    private static transient ImmutableSet construct(int n, Object elements[])
    {
        switch(n)
        {
        case 0: // '\0'
            return of();

        case 1: // '\001'
            Object elem = elements[0];
            return of(elem);
        }
        int tableSize = chooseTableSize(n);
        Object table[] = new Object[tableSize];
        int mask = tableSize - 1;
        int hashCode = 0;
        int uniques = 0;
label0:
        for(int i = 0; i < n; i++)
        {
            Object element = ObjectArrays.checkElementNotNull(elements[i], i);
            int hash = element.hashCode();
            int j = Hashing.smear(hash);
            do
            {
                int index = j & mask;
                Object value = table[index];
                if(value == null)
                {
                    elements[uniques++] = element;
                    table[index] = element;
                    hashCode += hash;
                    continue label0;
                }
                if(value.equals(element))
                    continue label0;
                j++;
            } while(true);
        }

        Arrays.fill(elements, uniques, n, null);
        if(uniques == 1)
        {
            Object element = elements[0];
            return new SingletonImmutableSet(element, hashCode);
        }
        if(chooseTableSize(uniques) < tableSize / 2)
        {
            return construct(uniques, elements);
        } else
        {
            Object uniqueElements[] = shouldTrim(uniques, elements.length) ? Arrays.copyOf(elements, uniques) : elements;
            return new RegularImmutableSet(uniqueElements, hashCode, table, mask, uniques);
        }
    }

    private static boolean shouldTrim(int actualUnique, int expectedUnique)
    {
        return actualUnique < (expectedUnique >> 1) + (expectedUnique >> 2);
    }

    static int chooseTableSize(int setSize)
    {
        setSize = Math.max(setSize, 2);
        if(setSize < 0x2ccccccc)
        {
            int tableSize;
            for(tableSize = Integer.highestOneBit(setSize - 1) << 1; (double)tableSize * 0.69999999999999996D < (double)setSize; tableSize <<= 1);
            return tableSize;
        } else
        {
            Preconditions.checkArgument(setSize < 0x40000000, "collection too large");
            return 0x40000000;
        }
    }

    public static ImmutableSet copyOf(Collection elements)
    {
        if((elements instanceof ImmutableSet) && !(elements instanceof SortedSet))
        {
            ImmutableSet set = (ImmutableSet)elements;
            if(!set.isPartialView())
                return set;
        }
        Object array[] = elements.toArray();
        return construct(array.length, array);
    }

    public static ImmutableSet copyOf(Iterable elements)
    {
        return (elements instanceof Collection) ? copyOf((Collection)elements) : copyOf(elements.iterator());
    }

    public static ImmutableSet copyOf(Iterator elements)
    {
        if(!elements.hasNext())
            return of();
        Object first = elements.next();
        if(!elements.hasNext())
            return of(first);
        else
            return (new Builder()).add(first).addAll(elements).build();
    }

    public static ImmutableSet copyOf(Object elements[])
    {
        switch(elements.length)
        {
        case 0: // '\0'
            return of();

        case 1: // '\001'
            return of(elements[0]);
        }
        return construct(elements.length, (Object[])((Object []) (elements)).clone());
    }

    ImmutableSet()
    {
    }

    boolean isHashCodeFast()
    {
        return false;
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if((object instanceof ImmutableSet) && isHashCodeFast() && ((ImmutableSet)object).isHashCodeFast() && hashCode() != object.hashCode())
            return false;
        else
            return Sets.equalsImpl(this, object);
    }

    public int hashCode()
    {
        return Sets.hashCodeImpl(this);
    }

    public abstract UnmodifiableIterator iterator();

    public ImmutableList asList()
    {
        ImmutableList result = asList;
        return result != null ? result : (asList = createAsList());
    }

    ImmutableList createAsList()
    {
        return ImmutableList.asImmutableList(toArray());
    }

    Object writeReplace()
    {
        return new SerializedForm(toArray());
    }

    public static Builder builder()
    {
        return new Builder();
    }

    public static Builder builderWithExpectedSize(int expectedSize)
    {
        CollectPreconditions.checkNonnegative(expectedSize, "expectedSize");
        return new Builder(expectedSize);
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    static final int MAX_TABLE_SIZE = 0x40000000;
    private static final double DESIRED_LOAD_FACTOR = 0.69999999999999996D;
    private static final int CUTOFF = 0x2ccccccc;
    private transient ImmutableList asList;


}
