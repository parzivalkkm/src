// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableCollection.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableList, Platform, ObjectArrays, UnmodifiableIterator, 
//            CollectPreconditions

public abstract class ImmutableCollection extends AbstractCollection
    implements Serializable
{
    static abstract class ArrayBasedBuilder extends Builder
    {

        private void getReadyToExpandTo(int minCapacity)
        {
            if(contents.length < minCapacity)
            {
                contents = Arrays.copyOf(contents, expandedCapacity(contents.length, minCapacity));
                forceCopy = false;
            } else
            if(forceCopy)
            {
                contents = (Object[])((Object []) (contents)).clone();
                forceCopy = false;
            }
        }

        public ArrayBasedBuilder add(Object element)
        {
            Preconditions.checkNotNull(element);
            getReadyToExpandTo(size + 1);
            contents[size++] = element;
            return this;
        }

        public transient Builder add(Object elements[])
        {
            ObjectArrays.checkElementsNotNull(elements);
            getReadyToExpandTo(size + elements.length);
            System.arraycopy(((Object) (elements)), 0, ((Object) (contents)), size, elements.length);
            size += elements.length;
            return this;
        }

        public Builder addAll(Iterable elements)
        {
            if(elements instanceof Collection)
            {
                Collection collection = (Collection)elements;
                getReadyToExpandTo(size + collection.size());
                if(collection instanceof ImmutableCollection)
                {
                    ImmutableCollection immutableCollection = (ImmutableCollection)collection;
                    size = immutableCollection.copyIntoArray(contents, size);
                    return this;
                }
            }
            super.addAll(elements);
            return this;
        }

        public volatile Builder add(Object obj)
        {
            return add(obj);
        }

        Object contents[];
        int size;
        boolean forceCopy;

        ArrayBasedBuilder(int initialCapacity)
        {
            CollectPreconditions.checkNonnegative(initialCapacity, "initialCapacity");
            contents = new Object[initialCapacity];
            size = 0;
        }
    }

    public static abstract class Builder
    {

        static int expandedCapacity(int oldCapacity, int minCapacity)
        {
            if(minCapacity < 0)
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            int newCapacity = oldCapacity + (oldCapacity >> 1) + 1;
            if(newCapacity < minCapacity)
                newCapacity = Integer.highestOneBit(minCapacity - 1) << 1;
            if(newCapacity < 0)
                newCapacity = 0x7fffffff;
            return newCapacity;
        }

        public abstract Builder add(Object obj);

        public transient Builder add(Object elements[])
        {
            Object aobj[] = elements;
            int i = aobj.length;
            for(int j = 0; j < i; j++)
            {
                Object element = aobj[j];
                add(element);
            }

            return this;
        }

        public Builder addAll(Iterable elements)
        {
            Object element;
            for(Iterator iterator1 = elements.iterator(); iterator1.hasNext(); add(element))
                element = iterator1.next();

            return this;
        }

        public Builder addAll(Iterator elements)
        {
            for(; elements.hasNext(); add(elements.next()));
            return this;
        }

        public abstract ImmutableCollection build();

        static final int DEFAULT_INITIAL_CAPACITY = 4;

        Builder()
        {
        }
    }


    ImmutableCollection()
    {
    }

    public abstract UnmodifiableIterator iterator();

    public final Object[] toArray()
    {
        return toArray(EMPTY_ARRAY);
    }

    public final Object[] toArray(Object other[])
    {
        Preconditions.checkNotNull(((Object) (other)));
        int size = size();
        if(other.length < size)
        {
            Object internal[] = internalArray();
            if(internal != null)
                return Platform.copy(internal, internalArrayStart(), internalArrayEnd(), other);
            other = ObjectArrays.newArray(other, size);
        } else
        if(other.length > size)
            other[size] = null;
        copyIntoArray(other, 0);
        return other;
    }

    Object[] internalArray()
    {
        return null;
    }

    int internalArrayStart()
    {
        throw new UnsupportedOperationException();
    }

    int internalArrayEnd()
    {
        throw new UnsupportedOperationException();
    }

    public abstract boolean contains(Object obj);

    /**
     * @deprecated Method add is deprecated
     */

    public final boolean add(Object e)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method remove is deprecated
     */

    public final boolean remove(Object object)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method addAll is deprecated
     */

    public final boolean addAll(Collection newElements)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method removeAll is deprecated
     */

    public final boolean removeAll(Collection oldElements)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method retainAll is deprecated
     */

    public final boolean retainAll(Collection elementsToKeep)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method clear is deprecated
     */

    public final void clear()
    {
        throw new UnsupportedOperationException();
    }

    public ImmutableList asList()
    {
        return isEmpty() ? ImmutableList.of() : ImmutableList.asImmutableList(toArray());
    }

    abstract boolean isPartialView();

    int copyIntoArray(Object dst[], int offset)
    {
        for(UnmodifiableIterator unmodifiableiterator = iterator(); unmodifiableiterator.hasNext();)
        {
            Object e = unmodifiableiterator.next();
            dst[offset++] = e;
        }

        return offset;
    }

    Object writeReplace()
    {
        return new ImmutableList.SerializedForm(toArray());
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    private static final Object EMPTY_ARRAY[] = new Object[0];

}
