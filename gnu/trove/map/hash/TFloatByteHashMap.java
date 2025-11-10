// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatByteHashMap.java

package gnu.trove.map.hash;

import gnu.trove.TByteCollection;
import gnu.trove.TFloatCollection;
import gnu.trove.function.TByteFunction;
import gnu.trove.impl.HashFunctions;
import gnu.trove.impl.hash.*;
import gnu.trove.iterator.*;
import gnu.trove.map.TFloatByteMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TFloatSet;
import java.io.*;
import java.util.*;

public class TFloatByteHashMap extends TFloatByteHash
    implements TFloatByteMap, Externalizable
{
    class TFloatByteHashIterator extends THashPrimitiveIterator
        implements TFloatByteIterator
    {

        public void advance()
        {
            moveToNextIndex();
        }

        public float key()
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

        final TFloatByteHashMap this$0;

        TFloatByteHashIterator(TFloatByteHashMap map)
        {
            this$0 = TFloatByteHashMap.this;
            super(map);
        }
    }

    class TFloatByteValueHashIterator extends THashPrimitiveIterator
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

        final TFloatByteHashMap this$0;

        TFloatByteValueHashIterator(TPrimitiveHash hash)
        {
            this$0 = TFloatByteHashMap.this;
            super(hash);
        }
    }

    class TFloatByteKeyHashIterator extends THashPrimitiveIterator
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

        final TFloatByteHashMap this$0;

        TFloatByteKeyHashIterator(TPrimitiveHash hash)
        {
            this$0 = TFloatByteHashMap.this;
            super(hash);
        }
    }

    protected class TValueView
        implements TByteCollection
    {

        public TByteIterator iterator()
        {
            return new TFloatByteValueHashIterator(TFloatByteHashMap.this);
        }

        public byte getNoEntryValue()
        {
            return TFloatByteHashMap.this.Object;
        }

        public int size()
        {
            return TFloatByteHashMap.this.this$0;
        }

        public boolean isEmpty()
        {
            return 0 == TFloatByteHashMap.this.this$0;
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
            TFloatByteHashMap.this.clear();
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

        final TFloatByteHashMap this$0;

        protected TValueView()
        {
            this$0 = TFloatByteHashMap.this;
            super();
        }
    }

    protected class TKeyView
        implements TFloatSet
    {

        public TFloatIterator iterator()
        {
            return new TFloatByteKeyHashIterator(TFloatByteHashMap.this);
        }

        public float getNoEntryValue()
        {
            return TFloatByteHashMap.this.TFloatByteHashMap$TFloatByteKeyHashIterator;
        }

        public int size()
        {
            return TFloatByteHashMap.this.this$0;
        }

        public boolean isEmpty()
        {
            return 0 == TFloatByteHashMap.this.this$0;
        }

        public boolean contains(float entry)
        {
            return TFloatByteHashMap.this.contains(entry);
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
            return TFloatByteHashMap.this.Object != TFloatByteHashMap.this.remove(entry);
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
                if(!TFloatByteHashMap.this.contains(element))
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
            TFloatByteHashMap.this.clear();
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

        final TFloatByteHashMap this$0;

        protected TKeyView()
        {
            this$0 = TFloatByteHashMap.this;
            super();
        }
    }


    public TFloatByteHashMap()
    {
    }

    public TFloatByteHashMap(int initialCapacity)
    {
        super(initialCapacity);
    }

    public TFloatByteHashMap(int initialCapacity, float loadFactor)
    {
        super(initialCapacity, loadFactor);
    }

    public TFloatByteHashMap(int initialCapacity, float loadFactor, float noEntryKey, byte noEntryValue)
    {
        super(initialCapacity, loadFactor, noEntryKey, noEntryValue);
    }

    public TFloatByteHashMap(float keys[], byte values[])
    {
        super(Math.max(keys.length, values.length));
        int size = Math.min(keys.length, values.length);
        for(int i = 0; i < size; i++)
            put(keys[i], values[i]);

    }

    public TFloatByteHashMap(TFloatByteMap map)
    {
        super(map.size());
        if(map instanceof TFloatByteHashMap)
        {
            TFloatByteHashMap hashmap = (TFloatByteHashMap)map;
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
        _values = new byte[capacity];
        return capacity;
    }

    protected void rehash(int newCapacity)
    {
        int oldCapacity = _set.length;
        float oldKeys[] = _set;
        byte oldVals[] = _values;
        byte oldStates[] = _states;
        _set = new float[newCapacity];
        _values = new byte[newCapacity];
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

    public byte put(float key, byte value)
    {
        int index = insertKey(key);
        return doPut(key, value, index);
    }

    public byte putIfAbsent(float key, byte value)
    {
        int index = insertKey(key);
        if(index < 0)
            return _values[-index - 1];
        else
            return doPut(key, value, index);
    }

    private byte doPut(float key, byte value, int index)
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
        for(Iterator i$ = map.entrySet().iterator(); i$.hasNext(); put(((Float)entry.getKey()).floatValue(), ((Byte)entry.getValue()).byteValue()))
            entry = (java.util.Map.Entry)i$.next();

    }

    public void putAll(TFloatByteMap map)
    {
        ensureCapacity(map.size());
        for(TFloatByteIterator iter = map.iterator(); iter.hasNext(); put(iter.key(), iter.value()))
            iter.advance();

    }

    public byte get(float key)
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

    public byte remove(float key)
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

    public boolean containsKey(float key)
    {
        return contains(key);
    }

    public TFloatByteIterator iterator()
    {
        return new TFloatByteHashIterator(this);
    }

    public boolean forEachKey(TFloatProcedure procedure)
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

    public boolean forEachEntry(TFloatByteProcedure procedure)
    {
        byte states[] = _states;
        float keys[] = _set;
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

    public boolean retainEntries(TFloatByteProcedure procedure)
    {
        boolean modified;
        byte states[];
        float keys[];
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

    public boolean increment(float key)
    {
        return adjustValue(key, (byte)1);
    }

    public boolean adjustValue(float key, byte amount)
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

    public byte adjustOrPutValue(float key, byte adjust_amount, byte put_amount)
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
        if(!(other instanceof TFloatByteMap))
            return false;
        TFloatByteMap that = (TFloatByteMap)other;
        if(that.size() != size())
            return false;
        byte values[] = _values;
        byte states[] = _states;
        byte this_no_entry_value = getNoEntryValue();
        byte that_no_entry_value = that.getNoEntryValue();
        for(int i = values.length; i-- > 0;)
            if(states[i] == 1)
            {
                float key = _set[i];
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
        forEachEntry(new TFloatByteProcedure() {

            public boolean execute(float key, byte value)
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
            final TFloatByteHashMap this$0;

            
            {
                this$0 = TFloatByteHashMap.this;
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
            float key = in.readFloat();
            byte val = in.readByte();
            put(key, val);
        }
    }

    static final long serialVersionUID = 1L;
    protected transient byte _values[];







}
