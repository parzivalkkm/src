// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMultiset.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableMultisetGwtSerializationDependencies, Multiset, ImmutableList, ImmutableSet, 
//            RegularImmutableMultiset, Multisets, Sets, UnmodifiableIterator, 
//            ObjectCountHashMap, ObjectCountLinkedHashMap, AbstractMapBasedMultiset, ImmutableCollection, 
//            IndexedImmutableSet

public abstract class ImmutableMultiset extends ImmutableMultisetGwtSerializationDependencies
    implements Multiset
{
    public static class Builder extends ImmutableCollection.Builder
    {

        public Builder add(Object element)
        {
            return addCopies(element, 1);
        }

        public transient Builder add(Object elements[])
        {
            super.add(elements);
            return this;
        }

        public Builder addCopies(Object element, int occurrences)
        {
            if(occurrences == 0)
                return this;
            if(buildInvoked)
            {
                contents = new ObjectCountHashMap(contents);
                isLinkedHash = false;
            }
            buildInvoked = false;
            Preconditions.checkNotNull(element);
            contents.put(element, occurrences + contents.get(element));
            return this;
        }

        public Builder setCount(Object element, int count)
        {
            if(count == 0 && !isLinkedHash)
            {
                contents = new ObjectCountLinkedHashMap(contents);
                isLinkedHash = true;
            } else
            if(buildInvoked)
            {
                contents = new ObjectCountHashMap(contents);
                isLinkedHash = false;
            }
            buildInvoked = false;
            Preconditions.checkNotNull(element);
            if(count == 0)
                contents.remove(element);
            else
                contents.put(Preconditions.checkNotNull(element), count);
            return this;
        }

        public Builder addAll(Iterable elements)
        {
            if(elements instanceof Multiset)
            {
                Multiset multiset = Multisets.cast(elements);
                ObjectCountHashMap backingMap = tryGetMap(multiset);
                if(backingMap != null)
                {
                    contents.ensureCapacity(Math.max(contents.size(), backingMap.size()));
                    for(int i = backingMap.firstIndex(); i >= 0; i = backingMap.nextIndex(i))
                        addCopies(backingMap.getKey(i), backingMap.getValue(i));

                } else
                {
                    Set entries = multiset.entrySet();
                    contents.ensureCapacity(Math.max(contents.size(), entries.size()));
                    Multiset.Entry entry;
                    for(Iterator iterator1 = multiset.entrySet().iterator(); iterator1.hasNext(); addCopies(entry.getElement(), entry.getCount()))
                        entry = (Multiset.Entry)iterator1.next();

                }
            } else
            {
                super.addAll(elements);
            }
            return this;
        }

        public Builder addAll(Iterator elements)
        {
            super.addAll(elements);
            return this;
        }

        static ObjectCountHashMap tryGetMap(Iterable multiset)
        {
            if(multiset instanceof RegularImmutableMultiset)
                return ((RegularImmutableMultiset)multiset).contents;
            if(multiset instanceof AbstractMapBasedMultiset)
                return ((AbstractMapBasedMultiset)multiset).backingMap;
            else
                return null;
        }

        public ImmutableMultiset build()
        {
            if(contents.size() == 0)
                return ImmutableMultiset.of();
            if(isLinkedHash)
            {
                contents = new ObjectCountHashMap(contents);
                isLinkedHash = false;
            }
            buildInvoked = true;
            return new RegularImmutableMultiset(contents);
        }

        public volatile ImmutableCollection build()
        {
            return build();
        }

        public volatile ImmutableCollection.Builder addAll(Iterator iterator1)
        {
            return addAll(iterator1);
        }

        public volatile ImmutableCollection.Builder addAll(Iterable iterable)
        {
            return addAll(iterable);
        }

        public volatile ImmutableCollection.Builder add(Object aobj[])
        {
            return add(aobj);
        }

        public volatile ImmutableCollection.Builder add(Object obj)
        {
            return add(obj);
        }

        ObjectCountHashMap contents;
        boolean buildInvoked;
        boolean isLinkedHash;

        public Builder()
        {
            this(4);
        }

        Builder(int estimatedDistinct)
        {
            buildInvoked = false;
            isLinkedHash = false;
            contents = ObjectCountHashMap.createWithExpectedSize(estimatedDistinct);
        }

        Builder(boolean forSubtype)
        {
            buildInvoked = false;
            isLinkedHash = false;
            contents = null;
        }
    }

    static class EntrySetSerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            return multiset.entrySet();
        }

        final ImmutableMultiset multiset;

        EntrySetSerializedForm(ImmutableMultiset multiset)
        {
            this.multiset = multiset;
        }
    }

    private final class EntrySet extends IndexedImmutableSet
    {

        boolean isPartialView()
        {
            return ImmutableMultiset.this.isPartialView();
        }

        Multiset.Entry get(int index)
        {
            return getEntry(index);
        }

        public int size()
        {
            return elementSet().size();
        }

        public boolean contains(Object o)
        {
            if(o instanceof Multiset.Entry)
            {
                Multiset.Entry entry = (Multiset.Entry)o;
                if(entry.getCount() <= 0)
                {
                    return false;
                } else
                {
                    int count = ImmutableMultiset.this.count(entry.getElement());
                    return count == entry.getCount();
                }
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return ImmutableMultiset.this.hashCode();
        }

        Object writeReplace()
        {
            return new EntrySetSerializedForm(ImmutableMultiset.this);
        }

        volatile Object get(int i)
        {
            return get(i);
        }

        private static final long serialVersionUID = 0L;
        final ImmutableMultiset this$0;

        private EntrySet()
        {
            this$0 = ImmutableMultiset.this;
            super();
        }

    }


    public static ImmutableMultiset of()
    {
        return RegularImmutableMultiset.EMPTY;
    }

    public static ImmutableMultiset of(Object element)
    {
        return copyFromElements(new Object[] {
            element
        });
    }

    public static ImmutableMultiset of(Object e1, Object e2)
    {
        return copyFromElements(new Object[] {
            e1, e2
        });
    }

    public static ImmutableMultiset of(Object e1, Object e2, Object e3)
    {
        return copyFromElements(new Object[] {
            e1, e2, e3
        });
    }

    public static ImmutableMultiset of(Object e1, Object e2, Object e3, Object e4)
    {
        return copyFromElements(new Object[] {
            e1, e2, e3, e4
        });
    }

    public static ImmutableMultiset of(Object e1, Object e2, Object e3, Object e4, Object e5)
    {
        return copyFromElements(new Object[] {
            e1, e2, e3, e4, e5
        });
    }

    public static transient ImmutableMultiset of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6, Object others[])
    {
        return (new Builder()).add(e1).add(e2).add(e3).add(e4).add(e5).add(e6).add(others).build();
    }

    public static ImmutableMultiset copyOf(Object elements[])
    {
        return copyFromElements(elements);
    }

    public static ImmutableMultiset copyOf(Iterable elements)
    {
        if(elements instanceof ImmutableMultiset)
        {
            ImmutableMultiset result = (ImmutableMultiset)elements;
            if(!result.isPartialView())
                return result;
        }
        Builder builder = new Builder(Multisets.inferDistinctElements(elements));
        builder.addAll(elements);
        return builder.build();
    }

    public static ImmutableMultiset copyOf(Iterator elements)
    {
        return (new Builder()).addAll(elements).build();
    }

    private static transient ImmutableMultiset copyFromElements(Object elements[])
    {
        return (new Builder()).add(elements).build();
    }

    static ImmutableMultiset copyFromEntries(Collection entries)
    {
        Builder builder = new Builder(entries.size());
        Multiset.Entry entry;
        for(Iterator iterator1 = entries.iterator(); iterator1.hasNext(); builder.addCopies(entry.getElement(), entry.getCount()))
            entry = (Multiset.Entry)iterator1.next();

        return builder.build();
    }

    ImmutableMultiset()
    {
    }

    public UnmodifiableIterator iterator()
    {
        final Iterator entryIterator = entrySet().iterator();
        return new UnmodifiableIterator() {

            public boolean hasNext()
            {
                return remaining > 0 || entryIterator.hasNext();
            }

            public Object next()
            {
                if(remaining <= 0)
                {
                    Multiset.Entry entry = (Multiset.Entry)entryIterator.next();
                    element = entry.getElement();
                    remaining = entry.getCount();
                }
                remaining--;
                return element;
            }

            int remaining;
            Object element;
            final Iterator val$entryIterator;
            final ImmutableMultiset this$0;

            
            {
                this.this$0 = ImmutableMultiset.this;
                entryIterator = iterator1;
                super();
            }
        }
;
    }

    public ImmutableList asList()
    {
        ImmutableList result = asList;
        return result != null ? result : (asList = super.asList());
    }

    public boolean contains(Object object)
    {
        return count(object) > 0;
    }

    /**
     * @deprecated Method add is deprecated
     */

    public final int add(Object element, int occurrences)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method remove is deprecated
     */

    public final int remove(Object element, int occurrences)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method setCount is deprecated
     */

    public final int setCount(Object element, int count)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method setCount is deprecated
     */

    public final boolean setCount(Object element, int oldCount, int newCount)
    {
        throw new UnsupportedOperationException();
    }

    int copyIntoArray(Object dst[], int offset)
    {
        for(UnmodifiableIterator unmodifiableiterator = entrySet().iterator(); unmodifiableiterator.hasNext();)
        {
            Multiset.Entry entry = (Multiset.Entry)unmodifiableiterator.next();
            Arrays.fill(dst, offset, offset + entry.getCount(), entry.getElement());
            offset += entry.getCount();
        }

        return offset;
    }

    public boolean equals(Object object)
    {
        return Multisets.equalsImpl(this, object);
    }

    public int hashCode()
    {
        return Sets.hashCodeImpl(entrySet());
    }

    public String toString()
    {
        return entrySet().toString();
    }

    public abstract ImmutableSet elementSet();

    public ImmutableSet entrySet()
    {
        ImmutableSet es = entrySet;
        return es != null ? es : (entrySet = createEntrySet());
    }

    private ImmutableSet createEntrySet()
    {
        return ((ImmutableSet) (isEmpty() ? ImmutableSet.of() : new EntrySet()));
    }

    abstract Multiset.Entry getEntry(int i);

    abstract Object writeReplace();

    public static Builder builder()
    {
        return new Builder();
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    public volatile Set entrySet()
    {
        return entrySet();
    }

    public volatile Set elementSet()
    {
        return elementSet();
    }

    private transient ImmutableList asList;
    private transient ImmutableSet entrySet;
}
