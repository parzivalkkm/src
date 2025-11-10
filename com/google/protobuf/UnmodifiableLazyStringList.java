// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnmodifiableLazyStringList.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            LazyStringList, ByteString

public class UnmodifiableLazyStringList extends AbstractList
    implements LazyStringList, RandomAccess
{

    public UnmodifiableLazyStringList(LazyStringList list)
    {
        this.list = list;
    }

    public String get(int index)
    {
        return (String)list.get(index);
    }

    public Object getRaw(int index)
    {
        return list.getRaw(index);
    }

    public int size()
    {
        return list.size();
    }

    public ByteString getByteString(int index)
    {
        return list.getByteString(index);
    }

    public void add(ByteString element)
    {
        throw new UnsupportedOperationException();
    }

    public void set(int index, ByteString element)
    {
        throw new UnsupportedOperationException();
    }

    public boolean addAllByteString(Collection element)
    {
        throw new UnsupportedOperationException();
    }

    public byte[] getByteArray(int index)
    {
        return list.getByteArray(index);
    }

    public void add(byte element[])
    {
        throw new UnsupportedOperationException();
    }

    public void set(int index, byte element[])
    {
        throw new UnsupportedOperationException();
    }

    public boolean addAllByteArray(Collection element)
    {
        throw new UnsupportedOperationException();
    }

    public ListIterator listIterator(final int index)
    {
        return new ListIterator() {

            public boolean hasNext()
            {
                return iter.hasNext();
            }

            public String next()
            {
                return (String)iter.next();
            }

            public boolean hasPrevious()
            {
                return iter.hasPrevious();
            }

            public String previous()
            {
                return (String)iter.previous();
            }

            public int nextIndex()
            {
                return iter.nextIndex();
            }

            public int previousIndex()
            {
                return iter.previousIndex();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            public void set(String o)
            {
                throw new UnsupportedOperationException();
            }

            public void add(String o)
            {
                throw new UnsupportedOperationException();
            }

            public volatile void add(Object obj)
            {
                add((String)obj);
            }

            public volatile void set(Object obj)
            {
                set((String)obj);
            }

            public volatile Object previous()
            {
                return previous();
            }

            public volatile Object next()
            {
                return next();
            }

            ListIterator iter;
            final int val$index;
            final UnmodifiableLazyStringList this$0;

            
            {
                this.this$0 = UnmodifiableLazyStringList.this;
                index = i;
                super();
                iter = list.listIterator(index);
            }
        }
;
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                return iter.hasNext();
            }

            public String next()
            {
                return (String)iter.next();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            public volatile Object next()
            {
                return next();
            }

            Iterator iter;
            final UnmodifiableLazyStringList this$0;

            
            {
                this.this$0 = UnmodifiableLazyStringList.this;
                super();
                iter = list.iterator();
            }
        }
;
    }

    public List getUnderlyingElements()
    {
        return list.getUnderlyingElements();
    }

    public void mergeFrom(LazyStringList other)
    {
        throw new UnsupportedOperationException();
    }

    public List asByteArrayList()
    {
        return Collections.unmodifiableList(list.asByteArrayList());
    }

    public List asByteStringList()
    {
        return Collections.unmodifiableList(list.asByteStringList());
    }

    public LazyStringList getUnmodifiableView()
    {
        return this;
    }

    public volatile Object get(int i)
    {
        return get(i);
    }

    private final LazyStringList list;

}
