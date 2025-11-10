// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TObjectLongCustomHashMap.java

package gnu.trove.map.custom_hash;

import gnu.trove.TLongCollection;
import gnu.trove.function.TLongFunction;
import gnu.trove.impl.Constants;
import gnu.trove.impl.HashFunctions;
import gnu.trove.impl.hash.*;
import gnu.trove.iterator.TLongIterator;
import gnu.trove.iterator.TObjectLongIterator;
import gnu.trove.iterator.hash.TObjectHashIterator;
import gnu.trove.map.TObjectLongMap;
import gnu.trove.procedure.*;
import gnu.trove.strategy.HashingStrategy;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class TObjectLongCustomHashMap extends TCustomObjectHash
    implements TObjectLongMap, Externalizable
{
    class TObjectLongHashIterator extends TObjectHashIterator
        implements TObjectLongIterator
    {

        public void advance()
        {
            moveToNextIndex();
        }

        public Object key()
        {
            return _map._set[_index];
        }

        public long value()
        {
            return _map._values[_index];
        }

        public long setValue(long val)
        {
            long old = value();
            _map._values[_index] = val;
            return old;
        }

        private final TObjectLongCustomHashMap _map;
        final TObjectLongCustomHashMap this$0;

        public TObjectLongHashIterator(TObjectLongCustomHashMap map)
        {
            this$0 = TObjectLongCustomHashMap.this;
            super(map);
            _map = map;
        }
    }

    class TLongValueCollection
        implements TLongCollection
    {
        class TObjectLongValueHashIterator
            implements TLongIterator
        {

            public boolean hasNext()
            {
                return nextIndex() >= 0;
            }

            public long next()
            {
                moveToNextIndex();
                return _values[_index];
            }

            public void remove()
            {
                if(_expectedSize != _hash.size())
                    throw new ConcurrentModificationException();
                _hash.tempDisableAutoCompaction();
                removeAt(_index);
                _hash.reenableAutoCompaction(false);
                break MISSING_BLOCK_LABEL_65;
                Exception exception;
                exception;
                _hash.reenableAutoCompaction(false);
                throw exception;
                _expectedSize--;
                return;
            }

            protected final void moveToNextIndex()
            {
                if((_index = nextIndex()) < 0)
                    throw new NoSuchElementException();
                else
                    return;
            }

            protected final int nextIndex()
            {
                if(_expectedSize != _hash.size())
                    throw new ConcurrentModificationException();
                Object set[] = _set;
                int i;
                for(i = _index; i-- > 0 && (set[i] == TCustomObjectHash.FREE || set[i] == TCustomObjectHash.REMOVED););
                return i;
            }

            protected THash _hash;
            protected int _expectedSize;
            protected int _index;
            final TLongValueCollection this$1;

            TObjectLongValueHashIterator()
            {
                this$1 = TLongValueCollection.this;
                super();
                _hash = _fld0;
                _expectedSize = _hash.size();
                _index = _hash.capacity();
            }
        }


        public TLongIterator iterator()
        {
            return new TObjectLongValueHashIterator();
        }

        public long getNoEntryValue()
        {
            return no_entry_value;
        }

        public int size()
        {
            return TObjectLongCustomHashMap.this.this$0;
        }

        public boolean isEmpty()
        {
            return 0 == TObjectLongCustomHashMap.this.this$0;
        }

        public boolean contains(long entry)
        {
            return containsValue(entry);
        }

        public long[] toArray()
        {
            return values();
        }

        public long[] toArray(long dest[])
        {
            return values(dest);
        }

        public boolean add(long entry)
        {
            throw new UnsupportedOperationException();
        }

        public boolean remove(long entry)
        {
            long values[] = _values;
            Object set[] = _set;
            for(int i = values.length; i-- > 0;)
                if(set[i] != TObjectHash.FREE && set[i] != TObjectHash.REMOVED && entry == values[i])
                {
                    removeAt(i);
                    return true;
                }

            return false;
        }

        public boolean containsAll(Collection collection)
        {
            for(Iterator i$ = collection.iterator(); i$.hasNext();)
            {
                Object element = i$.next();
                if(element instanceof Long)
                {
                    long ele = ((Long)element).longValue();
                    if(!containsValue(ele))
                        return false;
                } else
                {
                    return false;
                }
            }

            return true;
        }

        public boolean containsAll(TLongCollection collection)
        {
            for(TLongIterator iter = collection.iterator(); iter.hasNext();)
                if(!containsValue(iter.next()))
                    return false;

            return true;
        }

        public boolean containsAll(long array[])
        {
            long arr$[] = array;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                long element = arr$[i$];
                if(!containsValue(element))
                    return false;
            }

            return true;
        }

        public boolean addAll(Collection collection)
        {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(TLongCollection collection)
        {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(long array[])
        {
            throw new UnsupportedOperationException();
        }

        public boolean retainAll(Collection collection)
        {
            boolean modified = false;
            TLongIterator iter = iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                if(!collection.contains(Long.valueOf(iter.next())))
                {
                    iter.remove();
                    modified = true;
                }
            } while(true);
            return modified;
        }

        public boolean retainAll(TLongCollection collection)
        {
            if(this == collection)
                return false;
            boolean modified = false;
            TLongIterator iter = iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                if(!collection.contains(iter.next()))
                {
                    iter.remove();
                    modified = true;
                }
            } while(true);
            return modified;
        }

        public boolean retainAll(long array[])
        {
            boolean changed = false;
            Arrays.sort(array);
            long values[] = _values;
            Object set[] = _set;
            int i = set.length;
            do
            {
                if(i-- <= 0)
                    break;
                if(set[i] != TObjectHash.FREE && set[i] != TObjectHash.REMOVED && Arrays.binarySearch(array, values[i]) < 0)
                {
                    removeAt(i);
                    changed = true;
                }
            } while(true);
            return changed;
        }

        public boolean removeAll(Collection collection)
        {
            boolean changed = false;
            Iterator i$ = collection.iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Object element = i$.next();
                if(element instanceof Long)
                {
                    long c = ((Long)element).longValue();
                    if(remove(c))
                        changed = true;
                }
            } while(true);
            return changed;
        }

        public boolean removeAll(TLongCollection collection)
        {
            if(this == collection)
            {
                clear();
                return true;
            }
            boolean changed = false;
            TLongIterator iter = collection.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                long element = iter.next();
                if(remove(element))
                    changed = true;
            } while(true);
            return changed;
        }

        public boolean removeAll(long array[])
        {
            boolean changed = false;
            int i = array.length;
            do
            {
                if(i-- <= 0)
                    break;
                if(remove(array[i]))
                    changed = true;
            } while(true);
            return changed;
        }

        public void clear()
        {
            TObjectLongCustomHashMap.this.clear();
        }

        public boolean forEach(TLongProcedure procedure)
        {
            return forEachValue(procedure);
        }

        public String toString()
        {
            final StringBuilder buf = new StringBuilder("{");
            forEachValue(new TLongProcedure() {

                public boolean execute(long value)
                {
                    if(first)
                        first = false;
                    else
                        buf.append(", ");
                    buf.append(value);
                    return true;
                }

                private boolean first;
                final StringBuilder val$buf;
                final TLongValueCollection this$1;

                
                {
                    this$1 = TLongValueCollection.this;
                    buf = stringbuilder;
                    super();
                    first = true;
                }
            }
);
            buf.append("}");
            return buf.toString();
        }

        final TObjectLongCustomHashMap this$0;

        TLongValueCollection()
        {
            this$0 = TObjectLongCustomHashMap.this;
            super();
        }
    }

    private abstract class MapBackedView extends AbstractSet
        implements Set, Iterable
    {

        public abstract boolean removeElement(Object obj);

        public abstract boolean containsElement(Object obj);

        public boolean contains(Object key)
        {
            return containsElement(key);
        }

        public boolean remove(Object o)
        {
            return removeElement(o);
        }

        public void clear()
        {
            TObjectLongCustomHashMap.this.clear();
        }

        public boolean add(Object obj)
        {
            throw new UnsupportedOperationException();
        }

        public int size()
        {
            return TObjectLongCustomHashMap.this.size();
        }

        public Object[] toArray()
        {
            Object result[] = new Object[size()];
            Iterator e = iterator();
            for(int i = 0; e.hasNext(); i++)
                result[i] = e.next();

            return result;
        }

        public Object[] toArray(Object a[])
        {
            int size = size();
            if(a.length < size)
                a = (Object[])(Object[])Array.newInstance(((Object) (a)).getClass().getComponentType(), size);
            Iterator it = iterator();
            Object result[] = a;
            for(int i = 0; i < size; i++)
                result[i] = it.next();

            if(a.length > size)
                a[size] = null;
            return a;
        }

        public boolean isEmpty()
        {
            return TObjectLongCustomHashMap.this.isEmpty();
        }

        public boolean addAll(Collection collection)
        {
            throw new UnsupportedOperationException();
        }

        public boolean retainAll(Collection collection)
        {
            boolean changed = false;
            Iterator i = iterator();
            do
            {
                if(!i.hasNext())
                    break;
                if(!collection.contains(i.next()))
                {
                    i.remove();
                    changed = true;
                }
            } while(true);
            return changed;
        }

        final TObjectLongCustomHashMap this$0;

        private MapBackedView()
        {
            this$0 = TObjectLongCustomHashMap.this;
            super();
        }

    }

    protected class KeyView extends MapBackedView
    {

        public Iterator iterator()
        {
            return new TObjectHashIterator(TObjectLongCustomHashMap.this);
        }

        public boolean removeElement(Object key)
        {
            return no_entry_value != remove(key);
        }

        public boolean containsElement(Object key)
        {
            return contains(key);
        }

        final TObjectLongCustomHashMap this$0;

        protected KeyView()
        {
            this$0 = TObjectLongCustomHashMap.this;
            super();
        }
    }


    public TObjectLongCustomHashMap()
    {
        PUT_ALL_PROC = new TObjectLongProcedure() {

            public boolean execute(Object key, long value)
            {
                put(key, value);
                return true;
            }

            final TObjectLongCustomHashMap this$0;

            
            {
                this$0 = TObjectLongCustomHashMap.this;
                super();
            }
        }
;
    }

    public TObjectLongCustomHashMap(HashingStrategy strategy)
    {
        super(strategy);
        PUT_ALL_PROC = new _cls1();
        no_entry_value = Constants.DEFAULT_LONG_NO_ENTRY_VALUE;
    }

    public TObjectLongCustomHashMap(HashingStrategy strategy, int initialCapacity)
    {
        super(strategy, initialCapacity);
        PUT_ALL_PROC = new _cls1();
        no_entry_value = Constants.DEFAULT_LONG_NO_ENTRY_VALUE;
    }

    public TObjectLongCustomHashMap(HashingStrategy strategy, int initialCapacity, float loadFactor)
    {
        super(strategy, initialCapacity, loadFactor);
        PUT_ALL_PROC = new _cls1();
        no_entry_value = Constants.DEFAULT_LONG_NO_ENTRY_VALUE;
    }

    public TObjectLongCustomHashMap(HashingStrategy strategy, int initialCapacity, float loadFactor, long noEntryValue)
    {
        super(strategy, initialCapacity, loadFactor);
        PUT_ALL_PROC = new _cls1();
        no_entry_value = noEntryValue;
        if(no_entry_value != 0L)
            Arrays.fill(_values, no_entry_value);
    }

    public TObjectLongCustomHashMap(HashingStrategy strategy, TObjectLongMap map)
    {
        this(strategy, map.size(), 0.5F, map.getNoEntryValue());
        if(map instanceof TObjectLongCustomHashMap)
        {
            TObjectLongCustomHashMap hashmap = (TObjectLongCustomHashMap)map;
            _loadFactor = hashmap._loadFactor;
            no_entry_value = hashmap.no_entry_value;
            this.strategy = hashmap.strategy;
            if(no_entry_value != 0L)
                Arrays.fill(_values, no_entry_value);
            setUp((int)Math.ceil(10F / _loadFactor));
        }
        putAll(map);
    }

    public int setUp(int initialCapacity)
    {
        int capacity = super.setUp(initialCapacity);
        _values = new long[capacity];
        return capacity;
    }

    protected void rehash(int newCapacity)
    {
        int oldCapacity = _set.length;
        Object oldKeys[] = (Object[])_set;
        long oldVals[] = _values;
        _set = new Object[newCapacity];
        Arrays.fill(_set, FREE);
        _values = new long[newCapacity];
        Arrays.fill(_values, no_entry_value);
        int i = oldCapacity;
        do
        {
            if(i-- <= 0)
                break;
            Object o = oldKeys[i];
            if(o != FREE && o != REMOVED)
            {
                int index = insertKey(o);
                if(index < 0)
                    throwObjectContractViolation(_set[-index - 1], o);
                _values[index] = oldVals[i];
            }
        } while(true);
    }

    public long getNoEntryValue()
    {
        return no_entry_value;
    }

    public boolean containsKey(Object key)
    {
        return contains(key);
    }

    public boolean containsValue(long val)
    {
        Object keys[] = _set;
        long vals[] = _values;
        for(int i = vals.length; i-- > 0;)
            if(keys[i] != FREE && keys[i] != REMOVED && val == vals[i])
                return true;

        return false;
    }

    public long get(Object key)
    {
        int index = index(key);
        return index >= 0 ? _values[index] : no_entry_value;
    }

    public long put(Object key, long value)
    {
        int index = insertKey(key);
        return doPut(value, index);
    }

    public long putIfAbsent(Object key, long value)
    {
        int index = insertKey(key);
        if(index < 0)
            return _values[-index - 1];
        else
            return doPut(value, index);
    }

    private long doPut(long value, int index)
    {
        long previous = no_entry_value;
        boolean isNewMapping = true;
        if(index < 0)
        {
            index = -index - 1;
            previous = _values[index];
            isNewMapping = false;
        }
        _values[index] = value;
        if(isNewMapping)
            postInsertHook(consumeFreeSlot);
        return previous;
    }

    public long remove(Object key)
    {
        long prev = no_entry_value;
        int index = index(key);
        if(index >= 0)
        {
            prev = _values[index];
            removeAt(index);
        }
        return prev;
    }

    protected void removeAt(int index)
    {
        _values[index] = no_entry_value;
        super.removeAt(index);
    }

    public void putAll(Map map)
    {
        Set set = map.entrySet();
        java.util.Map.Entry entry;
        for(Iterator i$ = set.iterator(); i$.hasNext(); put(entry.getKey(), ((Long)entry.getValue()).longValue()))
            entry = (java.util.Map.Entry)i$.next();

    }

    public void putAll(TObjectLongMap map)
    {
        map.forEachEntry(PUT_ALL_PROC);
    }

    public void clear()
    {
        super.clear();
        Arrays.fill(_set, 0, _set.length, FREE);
        Arrays.fill(_values, 0, _values.length, no_entry_value);
    }

    public Set keySet()
    {
        return new KeyView();
    }

    public Object[] keys()
    {
        Object keys[] = (Object[])new Object[size()];
        Object k[] = _set;
        int i = k.length;
        int j = 0;
        do
        {
            if(i-- <= 0)
                break;
            if(k[i] != FREE && k[i] != REMOVED)
                keys[j++] = k[i];
        } while(true);
        return keys;
    }

    public Object[] keys(Object a[])
    {
        int size = size();
        if(a.length < size)
            a = (Object[])(Object[])Array.newInstance(((Object) (a)).getClass().getComponentType(), size);
        Object k[] = _set;
        int i = k.length;
        int j = 0;
        do
        {
            if(i-- <= 0)
                break;
            if(k[i] != FREE && k[i] != REMOVED)
                a[j++] = k[i];
        } while(true);
        return a;
    }

    public TLongCollection valueCollection()
    {
        return new TLongValueCollection();
    }

    public long[] values()
    {
        long vals[] = new long[size()];
        long v[] = _values;
        Object keys[] = _set;
        int i = v.length;
        int j = 0;
        do
        {
            if(i-- <= 0)
                break;
            if(keys[i] != FREE && keys[i] != REMOVED)
                vals[j++] = v[i];
        } while(true);
        return vals;
    }

    public long[] values(long array[])
    {
        int size = size();
        if(array.length < size)
            array = new long[size];
        long v[] = _values;
        Object keys[] = _set;
        int i = v.length;
        int j = 0;
        do
        {
            if(i-- <= 0)
                break;
            if(keys[i] != FREE && keys[i] != REMOVED)
                array[j++] = v[i];
        } while(true);
        if(array.length > size)
            array[size] = no_entry_value;
        return array;
    }

    public TObjectLongIterator iterator()
    {
        return new TObjectLongHashIterator(this);
    }

    public boolean increment(Object key)
    {
        return adjustValue(key, 1L);
    }

    public boolean adjustValue(Object key, long amount)
    {
        int index = index(key);
        if(index < 0)
        {
            return false;
        } else
        {
            _values[index] += amount;
            return true;
        }
    }

    public long adjustOrPutValue(Object key, long adjust_amount, long put_amount)
    {
        int index = insertKey(key);
        boolean isNewMapping;
        long newValue;
        if(index < 0)
        {
            index = -index - 1;
            newValue = _values[index] += adjust_amount;
            isNewMapping = false;
        } else
        {
            newValue = _values[index] = put_amount;
            isNewMapping = true;
        }
        if(isNewMapping)
            postInsertHook(consumeFreeSlot);
        return newValue;
    }

    public boolean forEachKey(TObjectProcedure procedure)
    {
        return forEach(procedure);
    }

    public boolean forEachValue(TLongProcedure procedure)
    {
        Object keys[] = _set;
        long values[] = _values;
        for(int i = values.length; i-- > 0;)
            if(keys[i] != FREE && keys[i] != REMOVED && !procedure.execute(values[i]))
                return false;

        return true;
    }

    public boolean forEachEntry(TObjectLongProcedure procedure)
    {
        Object keys[] = _set;
        long values[] = _values;
        for(int i = keys.length; i-- > 0;)
            if(keys[i] != FREE && keys[i] != REMOVED && !procedure.execute(keys[i], values[i]))
                return false;

        return true;
    }

    public boolean retainEntries(TObjectLongProcedure procedure)
    {
        boolean modified;
        Object keys[];
        long values[];
        modified = false;
        keys = (Object[])_set;
        values = _values;
        tempDisableAutoCompaction();
        int i = keys.length;
        do
        {
            if(i-- <= 0)
                break;
            if(keys[i] != FREE && keys[i] != REMOVED && !procedure.execute(keys[i], values[i]))
            {
                removeAt(i);
                modified = true;
            }
        } while(true);
        reenableAutoCompaction(true);
        break MISSING_BLOCK_LABEL_99;
        Exception exception;
        exception;
        reenableAutoCompaction(true);
        throw exception;
        return modified;
    }

    public void transformValues(TLongFunction function)
    {
        Object keys[] = _set;
        long values[] = _values;
        int i = values.length;
        do
        {
            if(i-- <= 0)
                break;
            if(keys[i] != null && keys[i] != REMOVED)
                values[i] = function.execute(values[i]);
        } while(true);
    }

    public boolean equals(Object other)
    {
        TObjectLongMap that;
        if(!(other instanceof TObjectLongMap))
            return false;
        that = (TObjectLongMap)other;
        if(that.size() != size())
            return false;
        TObjectLongIterator iter = iterator();
_L2:
        Object key;
        long value;
        do
        {
            if(!iter.hasNext())
                break MISSING_BLOCK_LABEL_129;
            iter.advance();
            key = iter.key();
            value = iter.value();
            if(value != no_entry_value)
                continue; /* Loop/switch isn't completed */
        } while(that.get(key) == that.getNoEntryValue() && that.containsKey(key));
        return false;
        if(value == that.get(key)) goto _L2; else goto _L1
_L1:
        return false;
        ClassCastException ex;
        ex;
        return true;
    }

    public int hashCode()
    {
        int hashcode = 0;
        Object keys[] = _set;
        long values[] = _values;
        int i = values.length;
        do
        {
            if(i-- <= 0)
                break;
            if(keys[i] != FREE && keys[i] != REMOVED)
                hashcode += HashFunctions.hash(values[i]) ^ (keys[i] != null ? keys[i].hashCode() : 0);
        } while(true);
        return hashcode;
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        super.writeExternal(out);
        out.writeObject(strategy);
        out.writeLong(no_entry_value);
        out.writeInt(_size);
        int i = _set.length;
        do
        {
            if(i-- <= 0)
                break;
            if(_set[i] != REMOVED && _set[i] != FREE)
            {
                out.writeObject(_set[i]);
                out.writeLong(_values[i]);
            }
        } while(true);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        super.readExternal(in);
        strategy = (HashingStrategy)in.readObject();
        no_entry_value = in.readLong();
        int size = in.readInt();
        setUp(size);
        while(size-- > 0) 
        {
            Object key = in.readObject();
            long val = in.readLong();
            put(key, val);
        }
    }

    public String toString()
    {
        final StringBuilder buf = new StringBuilder("{");
        forEachEntry(new TObjectLongProcedure() {

            public boolean execute(Object key, long value)
            {
                if(first)
                    first = false;
                else
                    buf.append(",");
                buf.append(key).append("=").append(value);
                return true;
            }

            private boolean first;
            final StringBuilder val$buf;
            final TObjectLongCustomHashMap this$0;

            
            {
                this$0 = TObjectLongCustomHashMap.this;
                buf = stringbuilder;
                super();
                first = true;
            }
        }
);
        buf.append("}");
        return buf.toString();
    }

    static final long serialVersionUID = 1L;
    private final TObjectLongProcedure PUT_ALL_PROC;
    protected transient long _values[];
    protected long no_entry_value;


}
