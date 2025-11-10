// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TObjectShortCustomHashMap.java

package gnu.trove.map.custom_hash;

import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.impl.Constants;
import gnu.trove.impl.HashFunctions;
import gnu.trove.impl.hash.*;
import gnu.trove.iterator.TObjectShortIterator;
import gnu.trove.iterator.TShortIterator;
import gnu.trove.iterator.hash.TObjectHashIterator;
import gnu.trove.map.TObjectShortMap;
import gnu.trove.procedure.*;
import gnu.trove.strategy.HashingStrategy;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class TObjectShortCustomHashMap extends TCustomObjectHash
    implements TObjectShortMap, Externalizable
{
    class TObjectShortHashIterator extends TObjectHashIterator
        implements TObjectShortIterator
    {

        public void advance()
        {
            moveToNextIndex();
        }

        public Object key()
        {
            return _map._set[_index];
        }

        public short value()
        {
            return _map._values[_index];
        }

        public short setValue(short val)
        {
            short old = value();
            _map._values[_index] = val;
            return old;
        }

        private final TObjectShortCustomHashMap _map;
        final TObjectShortCustomHashMap this$0;

        public TObjectShortHashIterator(TObjectShortCustomHashMap map)
        {
            this$0 = TObjectShortCustomHashMap.this;
            super(map);
            _map = map;
        }
    }

    class TShortValueCollection
        implements TShortCollection
    {
        class TObjectShortValueHashIterator
            implements TShortIterator
        {

            public boolean hasNext()
            {
                return nextIndex() >= 0;
            }

            public short next()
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
            final TShortValueCollection this$1;

            TObjectShortValueHashIterator()
            {
                this$1 = TShortValueCollection.this;
                super();
                _hash = _fld0;
                _expectedSize = _hash.size();
                _index = _hash.capacity();
            }
        }


        public TShortIterator iterator()
        {
            return new TObjectShortValueHashIterator();
        }

        public short getNoEntryValue()
        {
            return no_entry_value;
        }

        public int size()
        {
            return TObjectShortCustomHashMap.this.this$0;
        }

        public boolean isEmpty()
        {
            return 0 == TObjectShortCustomHashMap.this.this$0;
        }

        public boolean contains(short entry)
        {
            return containsValue(entry);
        }

        public short[] toArray()
        {
            return values();
        }

        public short[] toArray(short dest[])
        {
            return values(dest);
        }

        public boolean add(short entry)
        {
            throw new UnsupportedOperationException();
        }

        public boolean remove(short entry)
        {
            short values[] = _values;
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
                if(element instanceof Short)
                {
                    short ele = ((Short)element).shortValue();
                    if(!containsValue(ele))
                        return false;
                } else
                {
                    return false;
                }
            }

            return true;
        }

        public boolean containsAll(TShortCollection collection)
        {
            for(TShortIterator iter = collection.iterator(); iter.hasNext();)
                if(!containsValue(iter.next()))
                    return false;

            return true;
        }

        public boolean containsAll(short array[])
        {
            short arr$[] = array;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                short element = arr$[i$];
                if(!containsValue(element))
                    return false;
            }

            return true;
        }

        public boolean addAll(Collection collection)
        {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(TShortCollection collection)
        {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(short array[])
        {
            throw new UnsupportedOperationException();
        }

        public boolean retainAll(Collection collection)
        {
            boolean modified = false;
            TShortIterator iter = iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                if(!collection.contains(Short.valueOf(iter.next())))
                {
                    iter.remove();
                    modified = true;
                }
            } while(true);
            return modified;
        }

        public boolean retainAll(TShortCollection collection)
        {
            if(this == collection)
                return false;
            boolean modified = false;
            TShortIterator iter = iterator();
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

        public boolean retainAll(short array[])
        {
            boolean changed = false;
            Arrays.sort(array);
            short values[] = _values;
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
                if(element instanceof Short)
                {
                    short c = ((Short)element).shortValue();
                    if(remove(c))
                        changed = true;
                }
            } while(true);
            return changed;
        }

        public boolean removeAll(TShortCollection collection)
        {
            if(this == collection)
            {
                clear();
                return true;
            }
            boolean changed = false;
            TShortIterator iter = collection.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                short element = iter.next();
                if(remove(element))
                    changed = true;
            } while(true);
            return changed;
        }

        public boolean removeAll(short array[])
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
            TObjectShortCustomHashMap.this.clear();
        }

        public boolean forEach(TShortProcedure procedure)
        {
            return forEachValue(procedure);
        }

        public String toString()
        {
            final StringBuilder buf = new StringBuilder("{");
            forEachValue(new TShortProcedure() {

                public boolean execute(short value)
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
                final TShortValueCollection this$1;

                
                {
                    this$1 = TShortValueCollection.this;
                    buf = stringbuilder;
                    super();
                    first = true;
                }
            }
);
            buf.append("}");
            return buf.toString();
        }

        final TObjectShortCustomHashMap this$0;

        TShortValueCollection()
        {
            this$0 = TObjectShortCustomHashMap.this;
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
            TObjectShortCustomHashMap.this.clear();
        }

        public boolean add(Object obj)
        {
            throw new UnsupportedOperationException();
        }

        public int size()
        {
            return TObjectShortCustomHashMap.this.size();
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
            return TObjectShortCustomHashMap.this.isEmpty();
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

        final TObjectShortCustomHashMap this$0;

        private MapBackedView()
        {
            this$0 = TObjectShortCustomHashMap.this;
            super();
        }

    }

    protected class KeyView extends MapBackedView
    {

        public Iterator iterator()
        {
            return new TObjectHashIterator(TObjectShortCustomHashMap.this);
        }

        public boolean removeElement(Object key)
        {
            return no_entry_value != remove(key);
        }

        public boolean containsElement(Object key)
        {
            return contains(key);
        }

        final TObjectShortCustomHashMap this$0;

        protected KeyView()
        {
            this$0 = TObjectShortCustomHashMap.this;
            super();
        }
    }


    public TObjectShortCustomHashMap()
    {
        PUT_ALL_PROC = new TObjectShortProcedure() {

            public boolean execute(Object key, short value)
            {
                put(key, value);
                return true;
            }

            final TObjectShortCustomHashMap this$0;

            
            {
                this$0 = TObjectShortCustomHashMap.this;
                super();
            }
        }
;
    }

    public TObjectShortCustomHashMap(HashingStrategy strategy)
    {
        super(strategy);
        PUT_ALL_PROC = new _cls1();
        no_entry_value = Constants.DEFAULT_SHORT_NO_ENTRY_VALUE;
    }

    public TObjectShortCustomHashMap(HashingStrategy strategy, int initialCapacity)
    {
        super(strategy, initialCapacity);
        PUT_ALL_PROC = new _cls1();
        no_entry_value = Constants.DEFAULT_SHORT_NO_ENTRY_VALUE;
    }

    public TObjectShortCustomHashMap(HashingStrategy strategy, int initialCapacity, float loadFactor)
    {
        super(strategy, initialCapacity, loadFactor);
        PUT_ALL_PROC = new _cls1();
        no_entry_value = Constants.DEFAULT_SHORT_NO_ENTRY_VALUE;
    }

    public TObjectShortCustomHashMap(HashingStrategy strategy, int initialCapacity, float loadFactor, short noEntryValue)
    {
        super(strategy, initialCapacity, loadFactor);
        PUT_ALL_PROC = new _cls1();
        no_entry_value = noEntryValue;
        if(no_entry_value != 0)
            Arrays.fill(_values, no_entry_value);
    }

    public TObjectShortCustomHashMap(HashingStrategy strategy, TObjectShortMap map)
    {
        this(strategy, map.size(), 0.5F, map.getNoEntryValue());
        if(map instanceof TObjectShortCustomHashMap)
        {
            TObjectShortCustomHashMap hashmap = (TObjectShortCustomHashMap)map;
            _loadFactor = hashmap._loadFactor;
            no_entry_value = hashmap.no_entry_value;
            this.strategy = hashmap.strategy;
            if(no_entry_value != 0)
                Arrays.fill(_values, no_entry_value);
            setUp((int)Math.ceil(10F / _loadFactor));
        }
        putAll(map);
    }

    public int setUp(int initialCapacity)
    {
        int capacity = super.setUp(initialCapacity);
        _values = new short[capacity];
        return capacity;
    }

    protected void rehash(int newCapacity)
    {
        int oldCapacity = _set.length;
        Object oldKeys[] = (Object[])_set;
        short oldVals[] = _values;
        _set = new Object[newCapacity];
        Arrays.fill(_set, FREE);
        _values = new short[newCapacity];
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

    public short getNoEntryValue()
    {
        return no_entry_value;
    }

    public boolean containsKey(Object key)
    {
        return contains(key);
    }

    public boolean containsValue(short val)
    {
        Object keys[] = _set;
        short vals[] = _values;
        for(int i = vals.length; i-- > 0;)
            if(keys[i] != FREE && keys[i] != REMOVED && val == vals[i])
                return true;

        return false;
    }

    public short get(Object key)
    {
        int index = index(key);
        return index >= 0 ? _values[index] : no_entry_value;
    }

    public short put(Object key, short value)
    {
        int index = insertKey(key);
        return doPut(value, index);
    }

    public short putIfAbsent(Object key, short value)
    {
        int index = insertKey(key);
        if(index < 0)
            return _values[-index - 1];
        else
            return doPut(value, index);
    }

    private short doPut(short value, int index)
    {
        short previous = no_entry_value;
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

    public short remove(Object key)
    {
        short prev = no_entry_value;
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
        for(Iterator i$ = set.iterator(); i$.hasNext(); put(entry.getKey(), ((Short)entry.getValue()).shortValue()))
            entry = (java.util.Map.Entry)i$.next();

    }

    public void putAll(TObjectShortMap map)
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

    public TShortCollection valueCollection()
    {
        return new TShortValueCollection();
    }

    public short[] values()
    {
        short vals[] = new short[size()];
        short v[] = _values;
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

    public short[] values(short array[])
    {
        int size = size();
        if(array.length < size)
            array = new short[size];
        short v[] = _values;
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

    public TObjectShortIterator iterator()
    {
        return new TObjectShortHashIterator(this);
    }

    public boolean increment(Object key)
    {
        return adjustValue(key, (short)1);
    }

    public boolean adjustValue(Object key, short amount)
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

    public short adjustOrPutValue(Object key, short adjust_amount, short put_amount)
    {
        int index = insertKey(key);
        boolean isNewMapping;
        short newValue;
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

    public boolean forEachValue(TShortProcedure procedure)
    {
        Object keys[] = _set;
        short values[] = _values;
        for(int i = values.length; i-- > 0;)
            if(keys[i] != FREE && keys[i] != REMOVED && !procedure.execute(values[i]))
                return false;

        return true;
    }

    public boolean forEachEntry(TObjectShortProcedure procedure)
    {
        Object keys[] = _set;
        short values[] = _values;
        for(int i = keys.length; i-- > 0;)
            if(keys[i] != FREE && keys[i] != REMOVED && !procedure.execute(keys[i], values[i]))
                return false;

        return true;
    }

    public boolean retainEntries(TObjectShortProcedure procedure)
    {
        boolean modified;
        Object keys[];
        short values[];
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

    public void transformValues(TShortFunction function)
    {
        Object keys[] = _set;
        short values[] = _values;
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
        TObjectShortMap that;
        if(!(other instanceof TObjectShortMap))
            return false;
        that = (TObjectShortMap)other;
        if(that.size() != size())
            return false;
        TObjectShortIterator iter = iterator();
_L2:
        Object key;
        short value;
        do
        {
            if(!iter.hasNext())
                break MISSING_BLOCK_LABEL_126;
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
        short values[] = _values;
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
        out.writeShort(no_entry_value);
        out.writeInt(_size);
        int i = _set.length;
        do
        {
            if(i-- <= 0)
                break;
            if(_set[i] != REMOVED && _set[i] != FREE)
            {
                out.writeObject(_set[i]);
                out.writeShort(_values[i]);
            }
        } while(true);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        super.readExternal(in);
        strategy = (HashingStrategy)in.readObject();
        no_entry_value = in.readShort();
        int size = in.readInt();
        setUp(size);
        while(size-- > 0) 
        {
            Object key = in.readObject();
            short val = in.readShort();
            put(key, val);
        }
    }

    public String toString()
    {
        final StringBuilder buf = new StringBuilder("{");
        forEachEntry(new TObjectShortProcedure() {

            public boolean execute(Object key, short value)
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
            final TObjectShortCustomHashMap this$0;

            
            {
                this$0 = TObjectShortCustomHashMap.this;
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
    private final TObjectShortProcedure PUT_ALL_PROC;
    protected transient short _values[];
    protected short no_entry_value;


}
