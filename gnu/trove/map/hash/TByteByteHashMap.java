// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteByteHashMap.java

package gnu.trove.map.hash;

import gnu.trove.TByteCollection;
import gnu.trove.function.TByteFunction;
import gnu.trove.impl.HashFunctions;
import gnu.trove.impl.hash.*;
import gnu.trove.iterator.TByteByteIterator;
import gnu.trove.iterator.TByteIterator;
import gnu.trove.map.TByteByteMap;
import gnu.trove.procedure.TByteByteProcedure;
import gnu.trove.procedure.TByteProcedure;
import gnu.trove.set.TByteSet;
import java.io.*;
import java.util.*;

public class TByteByteHashMap extends TByteByteHash
    implements TByteByteMap, Externalizable
{
    class TByteByteHashIterator extends THashPrimitiveIterator
        implements TByteByteIterator
    {

        public void advance()
        {
            moveToNextIndex();
        }

        public byte key()
        {
            return _set[_index];
        }

        public byte value()
        {
            return _values[_index];
        }

        public byte setValue(byte val)
        {
            byte old = value();
            _values[_index] = val;
            return old;
        }

        public void remove()
        {
            if(_expectedSize != _hash.size())
                throw new ConcurrentModificationException();
            _hash.tempDisableAutoCompaction();
            removeAt(_index);
            _hash.reenableAutoCompaction(false);
            break MISSING_BLOCK_LABEL_62;
            Exception exception;
            exception;
            _hash.reenableAutoCompaction(false);
            throw exception;
            _expectedSize--;
            return;
        }

        final TByteByteHashMap this$0;

        TByteByteHashIterator(TByteByteHashMap map)
        {
            this$0 = TByteByteHashMap.this;
            super(map);
        }
    }

    class TByteByteValueHashIterator extends THashPrimitiveIterator
        implements TByteIterator
    {

        public byte next()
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
            break MISSING_BLOCK_LABEL_62;
            Exception exception;
            exception;
            _hash.reenableAutoCompaction(false);
            throw exception;
            _expectedSize--;
            return;
        }

        final TByteByteHashMap this$0;

        TByteByteValueHashIterator(TPrimitiveHash hash)
        {
            this$0 = TByteByteHashMap.this;
            super(hash);
        }
    }

    class TByteByteKeyHashIterator extends THashPrimitiveIterator
        implements TByteIterator
    {

        public byte next()
        {
            moveToNextIndex();
            return _set[_index];
        }

        public void remove()
        {
            if(_expectedSize != _hash.size())
                throw new ConcurrentModificationException();
            _hash.tempDisableAutoCompaction();
            removeAt(_index);
            _hash.reenableAutoCompaction(false);
            break MISSING_BLOCK_LABEL_62;
            Exception exception;
            exception;
            _hash.reenableAutoCompaction(false);
            throw exception;
            _expectedSize--;
            return;
        }

        final TByteByteHashMap this$0;

        TByteByteKeyHashIterator(TPrimitiveHash hash)
        {
            this$0 = TByteByteHashMap.this;
            super(hash);
        }
    }

    protected class TValueView
        implements TByteCollection
    {

        public TByteIterator iterator()
        {
            return new TByteByteValueHashIterator(TByteByteHashMap.this);
        }

        public byte getNoEntryValue()
        {
            return TByteByteHashMap.this.Object;
        }

        public int size()
        {
            return TByteByteHashMap.this.this$0;
        }

        public boolean isEmpty()
        {
            return 0 == TByteByteHashMap.this.this$0;
        }

        public boolean contains(byte entry)
        {
            return containsValue(entry);
        }

        public byte[] toArray()
        {
            return values();
        }

        public byte[] toArray(byte dest[])
        {
            return values(dest);
        }

        public boolean add(byte entry)
        {
            throw new UnsupportedOperationException();
        }

        public boolean remove(byte entry)
        {
            byte values[] = _values;
            byte set[] = _set;
            for(int i = values.length; i-- > 0;)
                if(set[i] != 0 && set[i] != 2 && entry == values[i])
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
                if(element instanceof Byte)
                {
                    byte ele = ((Byte)element).byteValue();
                    if(!containsValue(ele))
                        return false;
                } else
                {
                    return false;
                }
            }

            return true;
        }

        public boolean containsAll(TByteCollection collection)
        {
            for(TByteIterator iter = collection.iterator(); iter.hasNext();)
                if(!containsValue(iter.next()))
                    return false;

            return true;
        }

        public boolean containsAll(byte array[])
        {
            byte arr$[] = array;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                byte element = arr$[i$];
                if(!containsValue(element))
                    return false;
            }

            return true;
        }

        public boolean addAll(Collection collection)
        {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(TByteCollection collection)
        {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(byte array[])
        {
            throw new UnsupportedOperationException();
        }

        public boolean retainAll(Collection collection)
        {
            boolean modified = false;
            TByteIterator iter = iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                if(!collection.contains(Byte.valueOf(iter.next())))
                {
                    iter.remove();
                    modified = true;
                }
            } while(true);
            return modified;
        }

        public boolean retainAll(TByteCollection collection)
        {
            if(this == collection)
                return false;
            boolean modified = false;
            TByteIterator iter = iterator();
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

        public boolean retainAll(byte array[])
        {
            boolean changed = false;
            Arrays.sort(array);
            byte values[] = _values;
            byte states[] = _states;
            int i = values.length;
            do
            {
                if(i-- <= 0)
                    break;
                if(states[i] == 1 && Arrays.binarySearch(array, values[i]) < 0)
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
                if(element instanceof Byte)
                {
                    byte c = ((Byte)element).byteValue();
                    if(remove(c))
                        changed = true;
                }
            } while(true);
            return changed;
        }

        public boolean removeAll(TByteCollection collection)
        {
            if(this == collection)
            {
                clear();
                return true;
            }
            boolean changed = false;
            TByteIterator iter = collection.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                byte element = iter.next();
                if(remove(element))
                    changed = true;
            } while(true);
            return changed;
        }

        public boolean removeAll(byte array[])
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
            TByteByteHashMap.this.clear();
        }

        public boolean forEach(TByteProcedure procedure)
        {
            return forEachValue(procedure);
        }

        public String toString()
        {
            final StringBuilder buf = new StringBuilder("{");
            forEachValue(new TByteProcedure() {

                public boolean execute(byte value)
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
                final TValueView this$1;

                
                {
                    this$1 = TValueView.this;
                    buf = stringbuilder;
                    super();
                    first = true;
                }
            }
);
            buf.append("}");
            return buf.toString();
        }

        final TByteByteHashMap this$0;

        protected TValueView()
        {
            this$0 = TByteByteHashMap.this;
            super();
        }
    }

    protected class TKeyView
        implements TByteSet
    {

        public TByteIterator iterator()
        {
            return new TByteByteKeyHashIterator(TByteByteHashMap.this);
        }

        public byte getNoEntryValue()
        {
            return TByteByteHashMap.this.TByteByteHashMap$TByteByteKeyHashIterator;
        }

        public int size()
        {
            return TByteByteHashMap.this.this$0;
        }

        public boolean isEmpty()
        {
            return 0 == TByteByteHashMap.this.this$0;
        }

        public boolean contains(byte entry)
        {
            return TByteByteHashMap.this.contains(entry);
        }

        public byte[] toArray()
        {
            return keys();
        }

        public byte[] toArray(byte dest[])
        {
            return keys(dest);
        }

        public boolean add(byte entry)
        {
            throw new UnsupportedOperationException();
        }

        public boolean remove(byte entry)
        {
            return TByteByteHashMap.this.Object != TByteByteHashMap.this.remove(entry);
        }

        public boolean containsAll(Collection collection)
        {
            for(Iterator i$ = collection.iterator(); i$.hasNext();)
            {
                Object element = i$.next();
                if(element instanceof Byte)
                {
                    byte ele = ((Byte)element).byteValue();
                    if(!containsKey(ele))
                        return false;
                } else
                {
                    return false;
                }
            }

            return true;
        }

        public boolean containsAll(TByteCollection collection)
        {
            for(TByteIterator iter = collection.iterator(); iter.hasNext();)
                if(!containsKey(iter.next()))
                    return false;

            return true;
        }

        public boolean containsAll(byte array[])
        {
            byte arr$[] = array;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                byte element = arr$[i$];
                if(!TByteByteHashMap.this.contains(element))
                    return false;
            }

            return true;
        }

        public boolean addAll(Collection collection)
        {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(TByteCollection collection)
        {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(byte array[])
        {
            throw new UnsupportedOperationException();
        }

        public boolean retainAll(Collection collection)
        {
            boolean modified = false;
            TByteIterator iter = iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                if(!collection.contains(Byte.valueOf(iter.next())))
                {
                    iter.remove();
                    modified = true;
                }
            } while(true);
            return modified;
        }

        public boolean retainAll(TByteCollection collection)
        {
            if(this == collection)
                return false;
            boolean modified = false;
            TByteIterator iter = iterator();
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

        public boolean retainAll(byte array[])
        {
            boolean changed = false;
            Arrays.sort(array);
            byte set[] = _set;
            byte states[] = _states;
            int i = set.length;
            do
            {
                if(i-- <= 0)
                    break;
                if(states[i] == 1 && Arrays.binarySearch(array, set[i]) < 0)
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
                if(element instanceof Byte)
                {
                    byte c = ((Byte)element).byteValue();
                    if(remove(c))
                        changed = true;
                }
            } while(true);
            return changed;
        }

        public boolean removeAll(TByteCollection collection)
        {
            if(this == collection)
            {
                clear();
                return true;
            }
            boolean changed = false;
            TByteIterator iter = collection.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                byte element = iter.next();
                if(remove(element))
                    changed = true;
            } while(true);
            return changed;
        }

        public boolean removeAll(byte array[])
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
            TByteByteHashMap.this.clear();
        }

        public boolean forEach(TByteProcedure procedure)
        {
            return forEachKey(procedure);
        }

        public boolean equals(Object other)
        {
            if(!(other instanceof TByteSet))
                return false;
            TByteSet that = (TByteSet)other;
            if(that.size() != size())
                return false;
            for(int i = _states.length; i-- > 0;)
                if(_states[i] == 1 && !that.contains(_set[i]))
                    return false;

            return true;
        }

        public int hashCode()
        {
            int hashcode = 0;
            int i = _states.length;
            do
            {
                if(i-- <= 0)
                    break;
                if(_states[i] == 1)
                    hashcode += HashFunctions.hash(_set[i]);
            } while(true);
            return hashcode;
        }

        public String toString()
        {
            final StringBuilder buf = new StringBuilder("{");
            forEachKey(new TByteProcedure() {

                public boolean execute(byte key)
                {
                    if(first)
                        first = false;
                    else
                        buf.append(", ");
                    buf.append(key);
                    return true;
                }

                private boolean first;
                final StringBuilder val$buf;
                final TKeyView this$1;

                
                {
                    this$1 = TKeyView.this;
                    buf = stringbuilder;
                    super();
                    first = true;
                }
            }
);
            buf.append("}");
            return buf.toString();
        }

        final TByteByteHashMap this$0;

        protected TKeyView()
        {
            this$0 = TByteByteHashMap.this;
            super();
        }
    }


    public TByteByteHashMap()
    {
    }

    public TByteByteHashMap(int initialCapacity)
    {
        super(initialCapacity);
    }

    public TByteByteHashMap(int initialCapacity, float loadFactor)
    {
        super(initialCapacity, loadFactor);
    }

    public TByteByteHashMap(int initialCapacity, float loadFactor, byte noEntryKey, byte noEntryValue)
    {
        super(initialCapacity, loadFactor, noEntryKey, noEntryValue);
    }

    public TByteByteHashMap(byte keys[], byte values[])
    {
        super(Math.max(keys.length, values.length));
        int size = Math.min(keys.length, values.length);
        for(int i = 0; i < size; i++)
            put(keys[i], values[i]);

    }

    public TByteByteHashMap(TByteByteMap map)
    {
        super(map.size());
        if(map instanceof TByteByteHashMap)
        {
            TByteByteHashMap hashmap = (TByteByteHashMap)map;
            _loadFactor = hashmap._loadFactor;
            no_entry_key = hashmap.no_entry_key;
            no_entry_value = hashmap.no_entry_value;
            if(no_entry_key != 0)
                Arrays.fill(_set, no_entry_key);
            if(no_entry_value != 0)
                Arrays.fill(_values, no_entry_value);
            setUp((int)Math.ceil(10F / _loadFactor));
        }
        putAll(map);
    }

    protected int setUp(int initialCapacity)
    {
        int capacity = super.setUp(initialCapacity);
        _values = new byte[capacity];
        return capacity;
    }

    protected void rehash(int newCapacity)
    {
        int oldCapacity = _set.length;
        byte oldKeys[] = _set;
        byte oldVals[] = _values;
        byte oldStates[] = _states;
        _set = new byte[newCapacity];
        _values = new byte[newCapacity];
        _states = new byte[newCapacity];
        int i = oldCapacity;
        do
        {
            if(i-- <= 0)
                break;
            if(oldStates[i] == 1)
            {
                byte o = oldKeys[i];
                int index = insertKey(o);
                _values[index] = oldVals[i];
            }
        } while(true);
    }

    public byte put(byte key, byte value)
    {
        int index = insertKey(key);
        return doPut(key, value, index);
    }

    public byte putIfAbsent(byte key, byte value)
    {
        int index = insertKey(key);
        if(index < 0)
            return _values[-index - 1];
        else
            return doPut(key, value, index);
    }

    private byte doPut(byte key, byte value, int index)
    {
        byte previous = no_entry_value;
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

    public void putAll(Map map)
    {
        ensureCapacity(map.size());
        java.util.Map.Entry entry;
        for(Iterator i$ = map.entrySet().iterator(); i$.hasNext(); put(((Byte)entry.getKey()).byteValue(), ((Byte)entry.getValue()).byteValue()))
            entry = (java.util.Map.Entry)i$.next();

    }

    public void putAll(TByteByteMap map)
    {
        ensureCapacity(map.size());
        for(TByteByteIterator iter = map.iterator(); iter.hasNext(); put(iter.key(), iter.value()))
            iter.advance();

    }

    public byte get(byte key)
    {
        int index = index(key);
        return index >= 0 ? _values[index] : no_entry_value;
    }

    public void clear()
    {
        super.clear();
        Arrays.fill(_set, 0, _set.length, no_entry_key);
        Arrays.fill(_values, 0, _values.length, no_entry_value);
        Arrays.fill(_states, 0, _states.length, (byte)0);
    }

    public boolean isEmpty()
    {
        return 0 == _size;
    }

    public byte remove(byte key)
    {
        byte prev = no_entry_value;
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

    public TByteSet keySet()
    {
        return new TKeyView();
    }

    public byte[] keys()
    {
        byte keys[] = new byte[size()];
        byte k[] = _set;
        byte states[] = _states;
        int i = k.length;
        int j = 0;
        do
        {
            if(i-- <= 0)
                break;
            if(states[i] == 1)
                keys[j++] = k[i];
        } while(true);
        return keys;
    }

    public byte[] keys(byte array[])
    {
        int size = size();
        if(array.length < size)
            array = new byte[size];
        byte keys[] = _set;
        byte states[] = _states;
        int i = keys.length;
        int j = 0;
        do
        {
            if(i-- <= 0)
                break;
            if(states[i] == 1)
                array[j++] = keys[i];
        } while(true);
        return array;
    }

    public TByteCollection valueCollection()
    {
        return new TValueView();
    }

    public byte[] values()
    {
        byte vals[] = new byte[size()];
        byte v[] = _values;
        byte states[] = _states;
        int i = v.length;
        int j = 0;
        do
        {
            if(i-- <= 0)
                break;
            if(states[i] == 1)
                vals[j++] = v[i];
        } while(true);
        return vals;
    }

    public byte[] values(byte array[])
    {
        int size = size();
        if(array.length < size)
            array = new byte[size];
        byte v[] = _values;
        byte states[] = _states;
        int i = v.length;
        int j = 0;
        do
        {
            if(i-- <= 0)
                break;
            if(states[i] == 1)
                array[j++] = v[i];
        } while(true);
        return array;
    }

    public boolean containsValue(byte val)
    {
        byte states[] = _states;
        byte vals[] = _values;
        for(int i = vals.length; i-- > 0;)
            if(states[i] == 1 && val == vals[i])
                return true;

        return false;
    }

    public boolean containsKey(byte key)
    {
        return contains(key);
    }

    public TByteByteIterator iterator()
    {
        return new TByteByteHashIterator(this);
    }

    public boolean forEachKey(TByteProcedure procedure)
    {
        return forEach(procedure);
    }

    public boolean forEachValue(TByteProcedure procedure)
    {
        byte states[] = _states;
        byte values[] = _values;
        for(int i = values.length; i-- > 0;)
            if(states[i] == 1 && !procedure.execute(values[i]))
                return false;

        return true;
    }

    public boolean forEachEntry(TByteByteProcedure procedure)
    {
        byte states[] = _states;
        byte keys[] = _set;
        byte values[] = _values;
        for(int i = keys.length; i-- > 0;)
            if(states[i] == 1 && !procedure.execute(keys[i], values[i]))
                return false;

        return true;
    }

    public void transformValues(TByteFunction function)
    {
        byte states[] = _states;
        byte values[] = _values;
        int i = values.length;
        do
        {
            if(i-- <= 0)
                break;
            if(states[i] == 1)
                values[i] = function.execute(values[i]);
        } while(true);
    }

    public boolean retainEntries(TByteByteProcedure procedure)
    {
        boolean modified;
        byte states[];
        byte keys[];
        byte values[];
        modified = false;
        states = _states;
        keys = _set;
        values = _values;
        tempDisableAutoCompaction();
        int i = keys.length;
        do
        {
            if(i-- <= 0)
                break;
            if(states[i] == 1 && !procedure.execute(keys[i], values[i]))
            {
                removeAt(i);
                modified = true;
            }
        } while(true);
        reenableAutoCompaction(true);
        break MISSING_BLOCK_LABEL_92;
        Exception exception;
        exception;
        reenableAutoCompaction(true);
        throw exception;
        return modified;
    }

    public boolean increment(byte key)
    {
        return adjustValue(key, (byte)1);
    }

    public boolean adjustValue(byte key, byte amount)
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

    public byte adjustOrPutValue(byte key, byte adjust_amount, byte put_amount)
    {
        int index = insertKey(key);
        boolean isNewMapping;
        byte newValue;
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
        byte previousState = _states[index];
        if(isNewMapping)
            postInsertHook(consumeFreeSlot);
        return newValue;
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof TByteByteMap))
            return false;
        TByteByteMap that = (TByteByteMap)other;
        if(that.size() != size())
            return false;
        byte values[] = _values;
        byte states[] = _states;
        byte this_no_entry_value = getNoEntryValue();
        byte that_no_entry_value = that.getNoEntryValue();
        for(int i = values.length; i-- > 0;)
            if(states[i] == 1)
            {
                byte key = _set[i];
                byte that_value = that.get(key);
                byte this_value = values[i];
                if(this_value != that_value && this_value != this_no_entry_value && that_value != that_no_entry_value)
                    return false;
            }

        return true;
    }

    public int hashCode()
    {
        int hashcode = 0;
        byte states[] = _states;
        int i = _values.length;
        do
        {
            if(i-- <= 0)
                break;
            if(states[i] == 1)
                hashcode += HashFunctions.hash(_set[i]) ^ HashFunctions.hash(_values[i]);
        } while(true);
        return hashcode;
    }

    public String toString()
    {
        final StringBuilder buf = new StringBuilder("{");
        forEachEntry(new TByteByteProcedure() {

            public boolean execute(byte key, byte value)
            {
                if(first)
                    first = false;
                else
                    buf.append(", ");
                buf.append(key);
                buf.append("=");
                buf.append(value);
                return true;
            }

            private boolean first;
            final StringBuilder val$buf;
            final TByteByteHashMap this$0;

            
            {
                this$0 = TByteByteHashMap.this;
                buf = stringbuilder;
                super();
                first = true;
            }
        }
);
        buf.append("}");
        return buf.toString();
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        super.writeExternal(out);
        out.writeInt(_size);
        int i = _states.length;
        do
        {
            if(i-- <= 0)
                break;
            if(_states[i] == 1)
            {
                out.writeByte(_set[i]);
                out.writeByte(_values[i]);
            }
        } while(true);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        super.readExternal(in);
        int size = in.readInt();
        setUp(size);
        while(size-- > 0) 
        {
            byte key = in.readByte();
            byte val = in.readByte();
            put(key, val);
        }
    }

    static final long serialVersionUID = 1L;
    protected transient byte _values[];







}
