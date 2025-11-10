// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumMultiset.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractMultiset, Iterables, CollectPreconditions, Multisets, 
//            Serialization, Multiset

public final class EnumMultiset extends AbstractMultiset
    implements Serializable
{
    abstract class Itr
        implements Iterator
    {

        abstract Object output(int i);

        public boolean hasNext()
        {
            for(; index < enumConstants.length; index++)
                if(counts[index] > 0)
                    return true;

            return false;
        }

        public Object next()
        {
            if(!hasNext())
            {
                throw new NoSuchElementException();
            } else
            {
                Object result = output(index);
                toRemove = index;
                index++;
                return result;
            }
        }

        public void remove()
        {
            CollectPreconditions.checkRemove(toRemove >= 0);
            if(counts[toRemove] > 0)
            {
                distinctElements--;
                size = size - (long)counts[toRemove];
                counts[toRemove] = 0;
            }
            toRemove = -1;
        }

        int index;
        int toRemove;
        final EnumMultiset this$0;

        Itr()
        {
            this.this$0 = EnumMultiset.this;
            super();
            index = 0;
            toRemove = -1;
        }
    }


    public static EnumMultiset create(Class type)
    {
        return new EnumMultiset(type);
    }

    public static EnumMultiset create(Iterable elements)
    {
        Iterator iterator = elements.iterator();
        Preconditions.checkArgument(iterator.hasNext(), "EnumMultiset constructor passed empty Iterable");
        EnumMultiset multiset = new EnumMultiset(((Enum)iterator.next()).getDeclaringClass());
        Iterables.addAll(multiset, elements);
        return multiset;
    }

    public static EnumMultiset create(Iterable elements, Class type)
    {
        EnumMultiset result = create(type);
        Iterables.addAll(result, elements);
        return result;
    }

    private EnumMultiset(Class type)
    {
        this.type = type;
        Preconditions.checkArgument(type.isEnum());
        enumConstants = (Enum[])type.getEnumConstants();
        counts = new int[enumConstants.length];
    }

    private boolean isActuallyE(Object o)
    {
        if(o instanceof Enum)
        {
            Enum e = (Enum)o;
            int index = e.ordinal();
            return index < enumConstants.length && enumConstants[index] == e;
        } else
        {
            return false;
        }
    }

    void checkIsE(Object element)
    {
        Preconditions.checkNotNull(element);
        if(!isActuallyE(element))
            throw new ClassCastException((new StringBuilder()).append("Expected an ").append(type).append(" but got ").append(element).toString());
        else
            return;
    }

    int distinctElements()
    {
        return distinctElements;
    }

    public int size()
    {
        return Ints.saturatedCast(size);
    }

    public int count(Object element)
    {
        if(element == null || !isActuallyE(element))
        {
            return 0;
        } else
        {
            Enum e = (Enum)element;
            return counts[e.ordinal()];
        }
    }

    public int add(Enum element, int occurrences)
    {
        checkIsE(element);
        CollectPreconditions.checkNonnegative(occurrences, "occurrences");
        if(occurrences == 0)
            return count(element);
        int index = element.ordinal();
        int oldCount = counts[index];
        long newCount = (long)oldCount + (long)occurrences;
        Preconditions.checkArgument(newCount <= 0x7fffffffL, "too many occurrences: %s", newCount);
        counts[index] = (int)newCount;
        if(oldCount == 0)
            distinctElements++;
        size += occurrences;
        return oldCount;
    }

    public int remove(Object element, int occurrences)
    {
        if(element == null || !isActuallyE(element))
            return 0;
        Enum e = (Enum)element;
        CollectPreconditions.checkNonnegative(occurrences, "occurrences");
        if(occurrences == 0)
            return count(element);
        int index = e.ordinal();
        int oldCount = counts[index];
        if(oldCount == 0)
            return 0;
        if(oldCount <= occurrences)
        {
            counts[index] = 0;
            distinctElements--;
            size -= oldCount;
        } else
        {
            counts[index] = oldCount - occurrences;
            size -= occurrences;
        }
        return oldCount;
    }

    public int setCount(Enum element, int count)
    {
        checkIsE(element);
        CollectPreconditions.checkNonnegative(count, "count");
        int index = element.ordinal();
        int oldCount = counts[index];
        counts[index] = count;
        size += count - oldCount;
        if(oldCount == 0 && count > 0)
            distinctElements++;
        else
        if(oldCount > 0 && count == 0)
            distinctElements--;
        return oldCount;
    }

    public void clear()
    {
        Arrays.fill(counts, 0);
        size = 0L;
        distinctElements = 0;
    }

    Iterator elementIterator()
    {
        return new Itr() {

            Enum output(int index)
            {
                return enumConstants[index];
            }

            volatile Object output(int i)
            {
                return output(i);
            }

            final EnumMultiset this$0;

            
            {
                this.this$0 = EnumMultiset.this;
                super();
            }
        }
;
    }

    Iterator entryIterator()
    {
        return new Itr() {

            Multiset.Entry output(final int index)
            {
                return new Multisets.AbstractEntry() {

                    public Enum getElement()
                    {
                        return enumConstants[index];
                    }

                    public int getCount()
                    {
                        return counts[index];
                    }

                    public volatile Object getElement()
                    {
                        return getElement();
                    }

                    final int val$index;
                    final _cls2 this$1;

                    
                    {
                        this.this$1 = _cls2.this;
                        index = i;
                        super();
                    }
                }
;
            }

            volatile Object output(int i)
            {
                return output(i);
            }

            final EnumMultiset this$0;

            
            {
                this.this$0 = EnumMultiset.this;
                super();
            }
        }
;
    }

    public Iterator iterator()
    {
        return Multisets.iteratorImpl(this);
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        stream.writeObject(type);
        Serialization.writeMultiset(this, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        Class localType = (Class)stream.readObject();
        type = localType;
        enumConstants = (Enum[])type.getEnumConstants();
        counts = new int[enumConstants.length];
        Serialization.populateMultiset(this, stream);
    }

    public volatile Set entrySet()
    {
        return super.entrySet();
    }

    public volatile Set elementSet()
    {
        return super.elementSet();
    }

    public volatile int setCount(Object obj, int i)
    {
        return setCount((Enum)obj, i);
    }

    public volatile int add(Object obj, int i)
    {
        return add((Enum)obj, i);
    }

    public volatile boolean contains(Object obj)
    {
        return super.contains(obj);
    }

    public volatile boolean isEmpty()
    {
        return super.isEmpty();
    }

    private transient Class type;
    private transient Enum enumConstants[];
    private transient int counts[];
    private transient int distinctElements;
    private transient long size;
    private static final long serialVersionUID = 0L;





}
