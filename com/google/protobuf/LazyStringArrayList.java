// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LazyStringArrayList.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            AbstractProtobufList, ByteString, LazyStringList, UnmodifiableLazyStringList, 
//            Internal

public class LazyStringArrayList extends AbstractProtobufList
    implements LazyStringList, RandomAccess
{
    private static class ByteStringListView extends AbstractList
        implements RandomAccess
    {

        public ByteString get(int index)
        {
            return list.getByteString(index);
        }

        public int size()
        {
            return list.size();
        }

        public ByteString set(int index, ByteString s)
        {
            Object o = list.setAndReturn(index, s);
            modCount++;
            return LazyStringArrayList.asByteString(o);
        }

        public void add(int index, ByteString s)
        {
            list.add(index, s);
            modCount++;
        }

        public ByteString remove(int index)
        {
            Object o = list.remove(index);
            modCount++;
            return LazyStringArrayList.asByteString(o);
        }

        public volatile Object remove(int i)
        {
            return remove(i);
        }

        public volatile void add(int i, Object obj)
        {
            add(i, (ByteString)obj);
        }

        public volatile Object set(int i, Object obj)
        {
            return set(i, (ByteString)obj);
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        private final LazyStringArrayList list;

        ByteStringListView(LazyStringArrayList list)
        {
            this.list = list;
        }
    }

    private static class ByteArrayListView extends AbstractList
        implements RandomAccess
    {

        public byte[] get(int index)
        {
            return list.getByteArray(index);
        }

        public int size()
        {
            return list.size();
        }

        public byte[] set(int index, byte s[])
        {
            Object o = list.setAndReturn(index, s);
            modCount++;
            return LazyStringArrayList.asByteArray(o);
        }

        public void add(int index, byte s[])
        {
            list.add(index, s);
            modCount++;
        }

        public byte[] remove(int index)
        {
            Object o = list.remove(index);
            modCount++;
            return LazyStringArrayList.asByteArray(o);
        }

        public volatile Object remove(int i)
        {
            return remove(i);
        }

        public volatile void add(int i, Object obj)
        {
            add(i, (byte[])obj);
        }

        public volatile Object set(int i, Object obj)
        {
            return set(i, (byte[])obj);
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        private final LazyStringArrayList list;

        ByteArrayListView(LazyStringArrayList list)
        {
            this.list = list;
        }
    }


    static LazyStringArrayList emptyList()
    {
        return EMPTY_LIST;
    }

    public LazyStringArrayList()
    {
        this(10);
    }

    public LazyStringArrayList(int initialCapacity)
    {
        this(new ArrayList(initialCapacity));
    }

    public LazyStringArrayList(LazyStringList from)
    {
        list = new ArrayList(from.size());
        addAll(from);
    }

    public LazyStringArrayList(List from)
    {
        this(new ArrayList(from));
    }

    private LazyStringArrayList(ArrayList list)
    {
        this.list = list;
    }

    public LazyStringArrayList mutableCopyWithCapacity(int capacity)
    {
        if(capacity < size())
        {
            throw new IllegalArgumentException();
        } else
        {
            ArrayList newList = new ArrayList(capacity);
            newList.addAll(list);
            return new LazyStringArrayList(newList);
        }
    }

    public String get(int index)
    {
        Object o = list.get(index);
        if(o instanceof String)
            return (String)o;
        String s;
        if(o instanceof ByteString)
        {
            ByteString bs = (ByteString)o;
            s = bs.toStringUtf8();
            if(bs.isValidUtf8())
                list.set(index, s);
            return s;
        }
        byte ba[] = (byte[])(byte[])o;
        s = Internal.toStringUtf8(ba);
        if(Internal.isValidUtf8(ba))
            list.set(index, s);
        return s;
    }

    public int size()
    {
        return list.size();
    }

    public String set(int index, String s)
    {
        ensureIsMutable();
        Object o = list.set(index, s);
        return asString(o);
    }

    public void add(int index, String element)
    {
        ensureIsMutable();
        list.add(index, element);
        modCount++;
    }

    private void add(int index, ByteString element)
    {
        ensureIsMutable();
        list.add(index, element);
        modCount++;
    }

    private void add(int index, byte element[])
    {
        ensureIsMutable();
        list.add(index, element);
        modCount++;
    }

    public boolean addAll(Collection c)
    {
        return addAll(size(), c);
    }

    public boolean addAll(int index, Collection c)
    {
        ensureIsMutable();
        Collection collection = ((Collection) ((c instanceof LazyStringList) ? ((Collection) (((LazyStringList)c).getUnderlyingElements())) : c));
        boolean ret = list.addAll(index, collection);
        modCount++;
        return ret;
    }

    public boolean addAllByteString(Collection values)
    {
        ensureIsMutable();
        boolean ret = list.addAll(values);
        modCount++;
        return ret;
    }

    public boolean addAllByteArray(Collection c)
    {
        ensureIsMutable();
        boolean ret = list.addAll(c);
        modCount++;
        return ret;
    }

    public String remove(int index)
    {
        ensureIsMutable();
        Object o = list.remove(index);
        modCount++;
        return asString(o);
    }

    public void clear()
    {
        ensureIsMutable();
        list.clear();
        modCount++;
    }

    public void add(ByteString element)
    {
        ensureIsMutable();
        list.add(element);
        modCount++;
    }

    public void add(byte element[])
    {
        ensureIsMutable();
        list.add(element);
        modCount++;
    }

    public Object getRaw(int index)
    {
        return list.get(index);
    }

    public ByteString getByteString(int index)
    {
        Object o = list.get(index);
        ByteString b = asByteString(o);
        if(b != o)
            list.set(index, b);
        return b;
    }

    public byte[] getByteArray(int index)
    {
        Object o = list.get(index);
        byte b[] = asByteArray(o);
        if(b != o)
            list.set(index, b);
        return b;
    }

    public void set(int index, ByteString s)
    {
        setAndReturn(index, s);
    }

    private Object setAndReturn(int index, ByteString s)
    {
        ensureIsMutable();
        return list.set(index, s);
    }

    public void set(int index, byte s[])
    {
        setAndReturn(index, s);
    }

    private Object setAndReturn(int index, byte s[])
    {
        ensureIsMutable();
        return list.set(index, s);
    }

    private static String asString(Object o)
    {
        if(o instanceof String)
            return (String)o;
        if(o instanceof ByteString)
            return ((ByteString)o).toStringUtf8();
        else
            return Internal.toStringUtf8((byte[])(byte[])o);
    }

    private static ByteString asByteString(Object o)
    {
        if(o instanceof ByteString)
            return (ByteString)o;
        if(o instanceof String)
            return ByteString.copyFromUtf8((String)o);
        else
            return ByteString.copyFrom((byte[])(byte[])o);
    }

    private static byte[] asByteArray(Object o)
    {
        if(o instanceof byte[])
            return (byte[])(byte[])o;
        if(o instanceof String)
            return Internal.toByteArray((String)o);
        else
            return ((ByteString)o).toByteArray();
    }

    public List getUnderlyingElements()
    {
        return Collections.unmodifiableList(list);
    }

    public void mergeFrom(LazyStringList other)
    {
        ensureIsMutable();
        for(Iterator iterator = other.getUnderlyingElements().iterator(); iterator.hasNext();)
        {
            Object o = iterator.next();
            if(o instanceof byte[])
            {
                byte b[] = (byte[])(byte[])o;
                list.add(Arrays.copyOf(b, b.length));
            } else
            {
                list.add(o);
            }
        }

    }

    public List asByteArrayList()
    {
        return new ByteArrayListView(this);
    }

    public List asByteStringList()
    {
        return new ByteStringListView(this);
    }

    public LazyStringList getUnmodifiableView()
    {
        if(isModifiable())
            return new UnmodifiableLazyStringList(this);
        else
            return this;
    }

    public volatile Object set(int i, Object obj)
    {
        return set(i, (String)obj);
    }

    public volatile boolean retainAll(Collection collection)
    {
        return super.retainAll(collection);
    }

    public volatile boolean removeAll(Collection collection)
    {
        return super.removeAll(collection);
    }

    public volatile boolean remove(Object obj)
    {
        return super.remove(obj);
    }

    public volatile Object remove(int i)
    {
        return remove(i);
    }

    public volatile boolean isModifiable()
    {
        return super.isModifiable();
    }

    public volatile void add(int i, Object obj)
    {
        add(i, (String)obj);
    }

    public volatile int hashCode()
    {
        return super.hashCode();
    }

    public volatile boolean equals(Object obj)
    {
        return super.equals(obj);
    }

    public volatile Internal.ProtobufList mutableCopyWithCapacity(int i)
    {
        return mutableCopyWithCapacity(i);
    }

    public volatile Object get(int i)
    {
        return get(i);
    }

    private static final LazyStringArrayList EMPTY_LIST;
    public static final LazyStringList EMPTY;
    private final List list;

    static 
    {
        EMPTY_LIST = new LazyStringArrayList();
        EMPTY_LIST.makeImmutable();
        EMPTY = EMPTY_LIST;
    }






}
