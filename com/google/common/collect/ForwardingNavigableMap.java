// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingNavigableMap.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingSortedMap, Maps, Iterables, Iterators, 
//            CollectPreconditions

public abstract class ForwardingNavigableMap extends ForwardingSortedMap
    implements NavigableMap
{
    protected class StandardNavigableKeySet extends Maps.NavigableKeySet
    {

        final ForwardingNavigableMap this$0;

        public StandardNavigableKeySet()
        {
            this.this$0 = ForwardingNavigableMap.this;
            super(ForwardingNavigableMap.this);
        }
    }

    protected class StandardDescendingMap extends Maps.DescendingMap
    {

        NavigableMap forward()
        {
            return ForwardingNavigableMap.this;
        }

        protected Iterator entryIterator()
        {
            return new Iterator() {

                public boolean hasNext()
                {
                    return nextOrNull != null;
                }

                public java.util.Map.Entry next()
                {
                    if(!hasNext())
                        throw new NoSuchElementException();
                    java.util.Map.Entry entry = nextOrNull;
                    toRemove = nextOrNull;
                    nextOrNull = forward().lowerEntry(nextOrNull.getKey());
                    return entry;
                    Exception exception;
                    exception;
                    toRemove = nextOrNull;
                    nextOrNull = forward().lowerEntry(nextOrNull.getKey());
                    throw exception;
                }

                public void remove()
                {
                    CollectPreconditions.checkRemove(toRemove != null);
                    forward().remove(toRemove.getKey());
                    toRemove = null;
                }

                public volatile Object next()
                {
                    return next();
                }

                private java.util.Map.Entry toRemove;
                private java.util.Map.Entry nextOrNull;
                final StandardDescendingMap this$1;

                
                {
                    this.this$1 = StandardDescendingMap.this;
                    super();
                    toRemove = null;
                    nextOrNull = forward().lastEntry();
                }
            }
;
        }

        final ForwardingNavigableMap this$0;

        public StandardDescendingMap()
        {
            this.this$0 = ForwardingNavigableMap.this;
            super();
        }
    }


    protected ForwardingNavigableMap()
    {
    }

    protected abstract NavigableMap _mthdelegate();

    public java.util.Map.Entry lowerEntry(Object key)
    {
        return _mthdelegate().lowerEntry(key);
    }

    protected java.util.Map.Entry standardLowerEntry(Object key)
    {
        return headMap(key, false).lastEntry();
    }

    public Object lowerKey(Object key)
    {
        return _mthdelegate().lowerKey(key);
    }

    protected Object standardLowerKey(Object key)
    {
        return Maps.keyOrNull(lowerEntry(key));
    }

    public java.util.Map.Entry floorEntry(Object key)
    {
        return _mthdelegate().floorEntry(key);
    }

    protected java.util.Map.Entry standardFloorEntry(Object key)
    {
        return headMap(key, true).lastEntry();
    }

    public Object floorKey(Object key)
    {
        return _mthdelegate().floorKey(key);
    }

    protected Object standardFloorKey(Object key)
    {
        return Maps.keyOrNull(floorEntry(key));
    }

    public java.util.Map.Entry ceilingEntry(Object key)
    {
        return _mthdelegate().ceilingEntry(key);
    }

    protected java.util.Map.Entry standardCeilingEntry(Object key)
    {
        return tailMap(key, true).firstEntry();
    }

    public Object ceilingKey(Object key)
    {
        return _mthdelegate().ceilingKey(key);
    }

    protected Object standardCeilingKey(Object key)
    {
        return Maps.keyOrNull(ceilingEntry(key));
    }

    public java.util.Map.Entry higherEntry(Object key)
    {
        return _mthdelegate().higherEntry(key);
    }

    protected java.util.Map.Entry standardHigherEntry(Object key)
    {
        return tailMap(key, false).firstEntry();
    }

    public Object higherKey(Object key)
    {
        return _mthdelegate().higherKey(key);
    }

    protected Object standardHigherKey(Object key)
    {
        return Maps.keyOrNull(higherEntry(key));
    }

    public java.util.Map.Entry firstEntry()
    {
        return _mthdelegate().firstEntry();
    }

    protected java.util.Map.Entry standardFirstEntry()
    {
        return (java.util.Map.Entry)Iterables.getFirst(entrySet(), null);
    }

    protected Object standardFirstKey()
    {
        java.util.Map.Entry entry = firstEntry();
        if(entry == null)
            throw new NoSuchElementException();
        else
            return entry.getKey();
    }

    public java.util.Map.Entry lastEntry()
    {
        return _mthdelegate().lastEntry();
    }

    protected java.util.Map.Entry standardLastEntry()
    {
        return (java.util.Map.Entry)Iterables.getFirst(descendingMap().entrySet(), null);
    }

    protected Object standardLastKey()
    {
        java.util.Map.Entry entry = lastEntry();
        if(entry == null)
            throw new NoSuchElementException();
        else
            return entry.getKey();
    }

    public java.util.Map.Entry pollFirstEntry()
    {
        return _mthdelegate().pollFirstEntry();
    }

    protected java.util.Map.Entry standardPollFirstEntry()
    {
        return (java.util.Map.Entry)Iterators.pollNext(entrySet().iterator());
    }

    public java.util.Map.Entry pollLastEntry()
    {
        return _mthdelegate().pollLastEntry();
    }

    protected java.util.Map.Entry standardPollLastEntry()
    {
        return (java.util.Map.Entry)Iterators.pollNext(descendingMap().entrySet().iterator());
    }

    public NavigableMap descendingMap()
    {
        return _mthdelegate().descendingMap();
    }

    public NavigableSet navigableKeySet()
    {
        return _mthdelegate().navigableKeySet();
    }

    public NavigableSet descendingKeySet()
    {
        return _mthdelegate().descendingKeySet();
    }

    protected NavigableSet standardDescendingKeySet()
    {
        return descendingMap().navigableKeySet();
    }

    protected SortedMap standardSubMap(Object fromKey, Object toKey)
    {
        return subMap(fromKey, true, toKey, false);
    }

    public NavigableMap subMap(Object fromKey, boolean fromInclusive, Object toKey, boolean toInclusive)
    {
        return _mthdelegate().subMap(fromKey, fromInclusive, toKey, toInclusive);
    }

    public NavigableMap headMap(Object toKey, boolean inclusive)
    {
        return _mthdelegate().headMap(toKey, inclusive);
    }

    public NavigableMap tailMap(Object fromKey, boolean inclusive)
    {
        return _mthdelegate().tailMap(fromKey, inclusive);
    }

    protected SortedMap standardHeadMap(Object toKey)
    {
        return headMap(toKey, false);
    }

    protected SortedMap standardTailMap(Object fromKey)
    {
        return tailMap(fromKey, true);
    }

    protected volatile SortedMap _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Map _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
