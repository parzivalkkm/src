// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableList.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableCollection, RegularImmutableList, Iterables, ObjectArrays, 
//            Lists, CollectPreconditions, UnmodifiableListIterator, UnmodifiableIterator, 
//            AbstractIndexedListIterator

public abstract class ImmutableList extends ImmutableCollection
    implements List, RandomAccess
{
    public static final class Builder extends ImmutableCollection.ArrayBasedBuilder
    {

        public Builder add(Object element)
        {
            super.add(element);
            return this;
        }

        public transient Builder add(Object elements[])
        {
            super.add(elements);
            return this;
        }

        public Builder addAll(Iterable elements)
        {
            super.addAll(elements);
            return this;
        }

        public Builder addAll(Iterator elements)
        {
            super.addAll(elements);
            return this;
        }

        public ImmutableList build()
        {
            forceCopy = true;
            return ImmutableList.asImmutableList(contents, size);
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

        public Builder()
        {
            this(4);
        }

        Builder(int capacity)
        {
            super(capacity);
        }
    }

    static class SerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            return ImmutableList.copyOf(elements);
        }

        final Object elements[];
        private static final long serialVersionUID = 0L;

        SerializedForm(Object elements[])
        {
            this.elements = elements;
        }
    }

    private static class ReverseImmutableList extends ImmutableList
    {

        private int reverseIndex(int index)
        {
            return size() - 1 - index;
        }

        private int reversePosition(int index)
        {
            return size() - index;
        }

        public ImmutableList reverse()
        {
            return forwardList;
        }

        public boolean contains(Object object)
        {
            return forwardList.contains(object);
        }

        public int indexOf(Object object)
        {
            int index = forwardList.lastIndexOf(object);
            return index < 0 ? -1 : reverseIndex(index);
        }

        public int lastIndexOf(Object object)
        {
            int index = forwardList.indexOf(object);
            return index < 0 ? -1 : reverseIndex(index);
        }

        public ImmutableList subList(int fromIndex, int toIndex)
        {
            Preconditions.checkPositionIndexes(fromIndex, toIndex, size());
            return forwardList.subList(reversePosition(toIndex), reversePosition(fromIndex)).reverse();
        }

        public Object get(int index)
        {
            Preconditions.checkElementIndex(index, size());
            return forwardList.get(reverseIndex(index));
        }

        public int size()
        {
            return forwardList.size();
        }

        boolean isPartialView()
        {
            return forwardList.isPartialView();
        }

        public volatile List subList(int i, int j)
        {
            return subList(i, j);
        }

        public volatile ListIterator listIterator(int i)
        {
            return listIterator(i);
        }

        public volatile ListIterator listIterator()
        {
            return listIterator();
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        private final transient ImmutableList forwardList;

        ReverseImmutableList(ImmutableList backingList)
        {
            forwardList = backingList;
        }
    }

    class SubList extends ImmutableList
    {

        public int size()
        {
            return length;
        }

        Object[] internalArray()
        {
            return ImmutableList.this.internalArray();
        }

        int internalArrayStart()
        {
            return ImmutableList.this.internalArrayStart() + offset;
        }

        int internalArrayEnd()
        {
            return ImmutableList.this.internalArrayStart() + offset + length;
        }

        public Object get(int index)
        {
            Preconditions.checkElementIndex(index, length);
            return ImmutableList.this.get(index + offset);
        }

        public ImmutableList subList(int fromIndex, int toIndex)
        {
            Preconditions.checkPositionIndexes(fromIndex, toIndex, length);
            return ImmutableList.this.subList(fromIndex + offset, toIndex + offset);
        }

        boolean isPartialView()
        {
            return true;
        }

        public volatile List subList(int i, int j)
        {
            return subList(i, j);
        }

        public volatile ListIterator listIterator(int i)
        {
            return listIterator(i);
        }

        public volatile ListIterator listIterator()
        {
            return listIterator();
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        final transient int offset;
        final transient int length;
        final ImmutableList this$0;

        SubList(int offset, int length)
        {
            this.this$0 = ImmutableList.this;
            super();
            this.offset = offset;
            this.length = length;
        }
    }

    static class Itr extends AbstractIndexedListIterator
    {

        protected Object get(int index)
        {
            return list.get(index);
        }

        private final ImmutableList list;

        Itr(ImmutableList list, int index)
        {
            super(list.size(), index);
            this.list = list;
        }
    }


    public static ImmutableList of()
    {
        return RegularImmutableList.EMPTY;
    }

    public static ImmutableList of(Object element)
    {
        return construct(new Object[] {
            element
        });
    }

    public static ImmutableList of(Object e1, Object e2)
    {
        return construct(new Object[] {
            e1, e2
        });
    }

    public static ImmutableList of(Object e1, Object e2, Object e3)
    {
        return construct(new Object[] {
            e1, e2, e3
        });
    }

    public static ImmutableList of(Object e1, Object e2, Object e3, Object e4)
    {
        return construct(new Object[] {
            e1, e2, e3, e4
        });
    }

    public static ImmutableList of(Object e1, Object e2, Object e3, Object e4, Object e5)
    {
        return construct(new Object[] {
            e1, e2, e3, e4, e5
        });
    }

    public static ImmutableList of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6)
    {
        return construct(new Object[] {
            e1, e2, e3, e4, e5, e6
        });
    }

    public static ImmutableList of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6, Object e7)
    {
        return construct(new Object[] {
            e1, e2, e3, e4, e5, e6, e7
        });
    }

    public static ImmutableList of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6, Object e7, Object e8)
    {
        return construct(new Object[] {
            e1, e2, e3, e4, e5, e6, e7, e8
        });
    }

    public static ImmutableList of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6, Object e7, Object e8, 
            Object e9)
    {
        return construct(new Object[] {
            e1, e2, e3, e4, e5, e6, e7, e8, e9
        });
    }

    public static ImmutableList of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6, Object e7, Object e8, 
            Object e9, Object e10)
    {
        return construct(new Object[] {
            e1, e2, e3, e4, e5, e6, e7, e8, e9, e10
        });
    }

    public static ImmutableList of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6, Object e7, Object e8, 
            Object e9, Object e10, Object e11)
    {
        return construct(new Object[] {
            e1, e2, e3, e4, e5, e6, e7, e8, e9, e10, 
            e11
        });
    }

    public static transient ImmutableList of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6, Object e7, Object e8, 
            Object e9, Object e10, Object e11, Object e12, Object others[])
    {
        Preconditions.checkArgument(others.length <= 0x7ffffff3, "the total number of elements must fit in an int");
        Object array[] = new Object[12 + others.length];
        array[0] = e1;
        array[1] = e2;
        array[2] = e3;
        array[3] = e4;
        array[4] = e5;
        array[5] = e6;
        array[6] = e7;
        array[7] = e8;
        array[8] = e9;
        array[9] = e10;
        array[10] = e11;
        array[11] = e12;
        System.arraycopy(((Object) (others)), 0, ((Object) (array)), 12, others.length);
        return construct(array);
    }

    public static ImmutableList copyOf(Iterable elements)
    {
        Preconditions.checkNotNull(elements);
        return (elements instanceof Collection) ? copyOf((Collection)elements) : copyOf(elements.iterator());
    }

    public static ImmutableList copyOf(Collection elements)
    {
        if(elements instanceof ImmutableCollection)
        {
            ImmutableList list = ((ImmutableCollection)elements).asList();
            return list.isPartialView() ? asImmutableList(list.toArray()) : list;
        } else
        {
            return construct(elements.toArray());
        }
    }

    public static ImmutableList copyOf(Iterator elements)
    {
        if(!elements.hasNext())
            return of();
        Object first = elements.next();
        if(!elements.hasNext())
            return of(first);
        else
            return (new Builder()).add(first).addAll(elements).build();
    }

    public static ImmutableList copyOf(Object elements[])
    {
        return elements.length != 0 ? construct((Object[])((Object []) (elements)).clone()) : of();
    }

    public static ImmutableList sortedCopyOf(Iterable elements)
    {
        Comparable array[] = (Comparable[])Iterables.toArray(elements, new Comparable[0]);
        ObjectArrays.checkElementsNotNull((Object[])array);
        Arrays.sort(array);
        return asImmutableList(array);
    }

    public static ImmutableList sortedCopyOf(Comparator comparator, Iterable elements)
    {
        Preconditions.checkNotNull(comparator);
        Object array[] = (Object[])Iterables.toArray(elements);
        ObjectArrays.checkElementsNotNull(array);
        Arrays.sort(array, comparator);
        return asImmutableList(array);
    }

    private static transient ImmutableList construct(Object elements[])
    {
        return asImmutableList(ObjectArrays.checkElementsNotNull(elements));
    }

    static ImmutableList asImmutableList(Object elements[])
    {
        return asImmutableList(elements, elements.length);
    }

    static ImmutableList asImmutableList(Object elements[], int length)
    {
        if(length == 0)
            return of();
        else
            return new RegularImmutableList(elements, length);
    }

    ImmutableList()
    {
    }

    public UnmodifiableIterator iterator()
    {
        return listIterator();
    }

    public UnmodifiableListIterator listIterator()
    {
        return listIterator(0);
    }

    public UnmodifiableListIterator listIterator(int index)
    {
        Preconditions.checkPositionIndex(index, size());
        if(isEmpty())
            return EMPTY_ITR;
        else
            return new Itr(this, index);
    }

    public int indexOf(Object object)
    {
        return object != null ? Lists.indexOfImpl(this, object) : -1;
    }

    public int lastIndexOf(Object object)
    {
        return object != null ? Lists.lastIndexOfImpl(this, object) : -1;
    }

    public boolean contains(Object object)
    {
        return indexOf(object) >= 0;
    }

    public ImmutableList subList(int fromIndex, int toIndex)
    {
        Preconditions.checkPositionIndexes(fromIndex, toIndex, size());
        int length = toIndex - fromIndex;
        if(length == size())
            return this;
        if(length == 0)
            return of();
        else
            return subListUnchecked(fromIndex, toIndex);
    }

    ImmutableList subListUnchecked(int fromIndex, int toIndex)
    {
        return new SubList(fromIndex, toIndex - fromIndex);
    }

    /**
     * @deprecated Method addAll is deprecated
     */

    public final boolean addAll(int index, Collection newElements)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method set is deprecated
     */

    public final Object set(int index, Object element)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method add is deprecated
     */

    public final void add(int index, Object element)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method remove is deprecated
     */

    public final Object remove(int index)
    {
        throw new UnsupportedOperationException();
    }

    public final ImmutableList asList()
    {
        return this;
    }

    int copyIntoArray(Object dst[], int offset)
    {
        int size = size();
        for(int i = 0; i < size; i++)
            dst[offset + i] = get(i);

        return offset + size;
    }

    public ImmutableList reverse()
    {
        return ((ImmutableList) (size() > 1 ? new ReverseImmutableList(this) : this));
    }

    public boolean equals(Object obj)
    {
        return Lists.equalsImpl(this, obj);
    }

    public int hashCode()
    {
        int hashCode = 1;
        int n = size();
        for(int i = 0; i < n; i++)
        {
            hashCode = 31 * hashCode + get(i).hashCode();
            hashCode = ~~hashCode;
        }

        return hashCode;
    }

    private void readObject(ObjectInputStream stream)
        throws InvalidObjectException
    {
        throw new InvalidObjectException("Use SerializedForm");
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

    public volatile List subList(int i, int j)
    {
        return subList(i, j);
    }

    public volatile ListIterator listIterator(int i)
    {
        return listIterator(i);
    }

    public volatile ListIterator listIterator()
    {
        return listIterator();
    }

    private static final UnmodifiableListIterator EMPTY_ITR;

    static 
    {
        EMPTY_ITR = new Itr(RegularImmutableList.EMPTY, 0);
    }
}
