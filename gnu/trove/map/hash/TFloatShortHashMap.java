// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatShortHashMap.java

package gnu.trove.map.hash;

import gnu.trove.TFloatCollection;
import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.impl.HashFunctions;
import gnu.trove.impl.hash.*;
import gnu.trove.iterator.*;
import gnu.trove.map.TFloatShortMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TFloatSet;
import java.io.*;
import java.util.*;

public class TFloatShortHashMap extends TFloatShortHash
    implements TFloatShortMap, Externalizable
{
    class TFloatShortHashIterator extends THashPrimitiveIterator
        implements TFloatShortIterator
    {

        public void advance()
        {
            moveToNextIndex();
        }

        public float key()
        {
            return _set[_index];
        }

        public short value()
        {
            return _values[_index];
        }

        public short setValue(short val)
        {
            short old = value();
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

        final TFloatShortHashMap this$0;

        TFloatShortHashIterator(TFloatShortHashMap map)
        {
            this$0 = TFloatShortHashMap.this;
            super(map);
        }
    }

    class TFloatShortValueHashIterator extends THashPrimitiveIterator
        implements TShortIterator
    {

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
            break MISSING_BLOCK_LABEL_62;
            Exception exception;
            exception;
            _hash.reenableAutoCompaction(false);
            throw exception;
            _expectedSize--;
            return;
        }

        final TFloatShortHashMap this$0;

        TFloatShortValueHashIterator(TPrimitiveHash hash)
        {
            this$0 = TFloatShortHashMap.this;
            super(hash);
        }
    }

    class TFloatShortKeyHashIterator extends THashPrimitiveIterator
        implements TFloatIterator
    {

        public float next()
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

        final TFloatShortHashMap this$0;

        TFloatShortKeyHashIterator(TPrimitiveHash hash)
        {
            this$0 = TFloatShortHashMap.this;
            super(hash);
        }
    }

    protected class TValueView
        implements TShortCollection
    {

        public TShortIterator iterator()
        {
            return new TFloatShortValueHashIterator(TFloatShortHashMap.this);
        }

        public short getNoEntryValue()
        {
            return TFloatShortHashMap.this.Object;
        }

        public int size()
        {
            return TFloatShortHashMap.this.this$0;
        }

        public boolean isEmpty()
        {
            return 0 == TFloatShortHashMap.this.this$0;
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
            float set[] = _set;
            for(int i = values.length; i-- > 0;)
                if(set[i] != 0.0F && set[i] != 2.0F && entry == values[i])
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
            TFloatShortHashMap.this.clear();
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

        final TFloatShortHashMap this$0;

        protected TValueView()
        {
            this$0 = TFloatShortHashMap.this;
            super();
        }
    }

    protected class TKeyView
        implements TFloatSet
    {

        public TFloatIterator iterator()
        {
            return new TFloatShortKeyHashIterator(TFloatShortHashMap.this);
        }

        public float getNoEntryValue()
        {
            return TFloatShortHashMap.this.TFloatShortHashMap$TFloatShortKeyHashIterator;
        }

        public int size()
        {
            return TFloatShortHashMap.this.this$0;
        }

        public boolean isEmpty()
        {
            return 0 == TFloatShortHashMap.this.this$0;
        }

        public boolean contains(float entry)
        {
            return TFloatShortHashMap.this.contains(entry);
        }

        public float[] toArray()
        {
            return keys();
        }

        public float[] toArray(float dest[])
        {
            return keys(dest);
        }

        public boolean add(float entry)
        {
            throw new UnsupportedOperationException();
        }

        public boolean remove(float entry)
        {
            return TFloatShortHashMap.this.Object != TFloatShortHashMap.this.remove(entry);
        }

        public boolean containsAll(Collection collection)
        {
            for(Iterator i$ = collection.iterator(); i$.hasNext();)
            {
                Object element = i$.next();
                if(element instanceof Float)
                {
                    float ele = ((Float)element).floatValue();
                    if(!containsKey(ele))
                        return false;
                } else
                {
                    return false;
                }
            }

            return true;
        }

        public boolean containsAll(TFloatCollection collection)
        {
            for(TFloatIterator iter = collection.iterator(); iter.hasNext();)
                if(!containsKey(iter.next()))
                    return false;

            return true;
        }

        public boolean containsAll(float array[])
        {
            float arr$[] = array;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                float element = arr$[i$];
                if(!TFloatShortHashMap.this.contains(element))
                    return false;
            }

            return true;
        }

        public boolean addAll(Collection collection)
        {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(TFloatCollection collection)
        {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(float array[])
        {
            throw new UnsupportedOperationException();
        }

        public boolean retainAll(Collection collection)
        {
            boolean modified = false;
            TFloatIterator iter = iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                if(!collection.contains(Float.valueOf(iter.next())))
                {
                    iter.remove();
                    modified = true;
                }
            } while(true);
            return modified;
        }

        public boolean retainAll(TFloatCollection collection)
        {
            if(this == collection)
                return false;
            boolean modified = false;
            TFloatIterator iter = iterator();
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

        public boolean retainAll(float array[])
        {
            boolean changed = false;
            Arrays.sort(array);
            float set[] = _set;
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
                if(element instanceof Float)
                {
                    float c = ((Float)element).floatValue();
                    if(remove(c))
                        changed = true;
                }
            } while(true);
            return changed;
        }

        public boolean removeAll(TFloatCollection collection)
        {
            if(this == collection)
            {
                clear();
                return true;
            }
            boolean changed = false;
            TFloatIterator iter = collection.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                float element = iter.next();
                if(remove(element))
                    changed = true;
            } while(true);
            return changed;
        }

        public boolean removeAll(float array[])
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
            TFloatShortHashMap.this.clear();
        }

        public boolean forEach(TFloatProcedure procedure)
        {
            return forEachKey(procedure);
        }

        public boolean equals(Object other)
        {
            if(!(other instanceof TFloatSet))
                return false;
            TFloatSet that = (TFloatSet)other;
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
            forEachKey(new TFloatProcedure() {

                public boolean execute(float key)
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

        final TFloatShortHashMap this$0;

        protected TKeyView()
        {
            this$0 = TFloatShortHashMap.this;
            super();
        }
    }


    public TFloatShortHashMap()
    {
    }

    public TFloatShortHashMap(int initialCapacity)
    {
        super(initialCapacity);
    }

    public TFloatShortHashMap(int initialCapacity, float loadFactor)
    {
        super(initialCapacity, loadFactor);
    }

    public TFloatShortHashMap(int initialCapacity, float loadFactor, float noEntryKey, short noEntryValue)
    {
        super(initialCapacity, loadFactor, noEntryKey, noEntryValue);
    }

    public TFloatShortHashMap(float keys[], short values[])
    {
        super(Math.max(keys.length, values.length));
        int size = Math.min(keys.length, values.length);
        for(int i = 0; i < size; i++)
            put(keys[i], values[i]);

    }

    public TFloatShortHashMap(TFloatShortMap map)
    {
        super(map.size());
        if(map instanceof TFloatShortHashMap)
        {
            TFloatShortHashMap hashmap = (TFloatShortHashMap)map;
            _loadFactor = hashmap._loadFactor;
            no_entry_key = hashmap.no_entry_key;
            no_entry_value = hashmap.no_entry_value;
            if(no_entry_key != 0.0F)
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
        _values = new short[capacity];
        return capacity;
    }

    protected void rehash(int newCapacity)
    {
        int oldCapacity = _set.length;
        float oldKeys[] = _set;
        short oldVals[] = _values;
        byte oldStates[] = _states;
        _set = new float[newCapacity];
        _values = new short[newCapacity];
        _states = new byte[newCapacity];
        int i = oldCapacity;
        do
        {
            if(i-- <= 0)
                break;
            if(oldStates[i] == 1)
            {
                float o = oldKeys[i];
                int index = insertKey(o);
                _values[index] = oldVals[i];
            }
        } while(true);
    }

    public short put(float key, short value)
    {
        int index = insertKey(key);
        return doPut(key, value, index);
    }

    public short putIfAbsent(float key, short value)
    {
        int index = insertKey(key);
        if(index < 0)
            return _values[-index - 1];
        else
            return doPut(key, value, index);
    }

    private short doPut(float key, short value, int index)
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

    public void putAll(Map map)
    {
        ensureCapacity(map.size());
        java.util.Map.Entry entry;
        for(Iterator i$ = map.entrySet().iterator(); i$.hasNext(); put(((Float)entry.getKey()).floatValue(), ((Short)entry.getValue()).shortValue()))
            entry = (java.util.Map.Entry)i$.next();

    }

    public void putAll(TFloatShortMap map)
    {
        ensureCapacity(map.size());
        for(TFloatShortIterator iter = map.iterator(); iter.hasNext(); put(iter.key(), iter.value()))
            iter.advance();

    }

    public short get(float key)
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

    public short remove(float key)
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

    public TFloatSet keySet()
    {
        return new TKeyView();
    }

    public float[] keys()
    {
        float keys[] = new float[size()];
        float k[] = _set;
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

    public float[] keys(float array[])
    {
        int size = size();
        if(array.length < size)
            array = new float[size];
        float keys[] = _set;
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

    public TShortCollection valueCollection()
    {
        return new TValueView();
    }

    public short[] values()
    {
        short vals[] = new short[size()];
        short v[] = _values;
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

    public short[] values(short array[])
    {
        int size = size();
        if(array.length < size)
            array = new short[size];
        short v[] = _values;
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

    public boolean containsValue(short val)
    {
        byte states[] = _states;
        short vals[] = _values;
        for(int i = vals.length; i-- > 0;)
            if(states[i] == 1 && val == vals[i])
                return true;

        return false;
    }

    public boolean containsKey(float key)
    {
        return contains(key);
    }

    public TFloatShortIterator iterator()
    {
        return new TFloatShortHashIterator(this);
    }

    public boolean forEachKey(TFloatProcedure procedure)
    {
        return forEach(procedure);
    }

    public boolean forEachValue(TShortProcedure procedure)
    {
        byte states[] = _states;
        short values[] = _values;
        for(int i = values.length; i-- > 0;)
            if(states[i] == 1 && !procedure.execute(values[i]))
                return false;

        return true;
    }

    public boolean forEachEntry(TFloatShortProcedure procedure)
    {
        byte states[] = _states;
        float keys[] = _set;
        short values[] = _values;
        for(int i = keys.length; i-- > 0;)
            if(states[i] == 1 && !procedure.execute(keys[i], values[i]))
                return false;

        return true;
    }

    public void transformValues(TShortFunction function)
    {
        byte states[] = _states;
        short values[] = _values;
        int i = values.length;
        do
        {
            if(i-- <= 0)
                break;
            if(states[i] == 1)
                values[i] = function.execute(values[i]);
        } while(true);
    }

    public boolean retainEntries(TFloatShortProcedure procedure)
    {
        boolean modified;
        byte states[];
        float keys[];
        short values[];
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

    public boolean increment(float key)
    {
        return adjustValue(key, (short)1);
    }

    public boolean adjustValue(float key, short amount)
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

    public short adjustOrPutValue(float key, short adjust_amount, short put_amount)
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
        byte previousState = _states[index];
        if(isNewMapping)
            postInsertHook(consumeFreeSlot);
        return newValue;
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof TFloatShortMap))
            return false;
        TFloatShortMap that = (TFloatShortMap)other;
        if(that.size() != size())
            return false;
        short values[] = _values;
        byte states[] = _states;
        short this_no_entry_value = getNoEntryValue();
        short that_no_entry_value = that.getNoEntryValue();
        for(int i = values.length; i-- > 0;)
            if(states[i] == 1)
            {
                float key = _set[i];
                short that_value = that.get(key);
                short this_value = values[i];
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
        forEachEntry(new TFloatShortProcedure() {

            public boolean execute(float key, short value)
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
            final TFloatShortHashMap this$0;

            
            {
                this$0 = TFloatShortHashMap.this;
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
                out.writeFloat(_set[i]);
                out.writeShort(_values[i]);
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
            float key = in.readFloat();
            short val = in.readShort();
            put(key, val);
        }
    }

    static final long serialVersionUID = 1L;
    protected transient short _values[];







}
