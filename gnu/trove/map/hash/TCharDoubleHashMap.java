// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharDoubleHashMap.java

package gnu.trove.map.hash;

import gnu.trove.TCharCollection;
import gnu.trove.TDoubleCollection;
import gnu.trove.function.TDoubleFunction;
import gnu.trove.impl.HashFunctions;
import gnu.trove.impl.hash.*;
import gnu.trove.iterator.*;
import gnu.trove.map.TCharDoubleMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TCharSet;
import java.io.*;
import java.util.*;

public class TCharDoubleHashMap extends TCharDoubleHash
    implements TCharDoubleMap, Externalizable
{
    class TCharDoubleHashIterator extends THashPrimitiveIterator
        implements TCharDoubleIterator
    {

        public void advance()
        {
            moveToNextIndex();
        }

        public char key()
        {
            return _set[_index];
        }

        public double value()
        {
            return _values[_index];
        }

        public double setValue(double val)
        {
            double old = value();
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

        final TCharDoubleHashMap this$0;

        TCharDoubleHashIterator(TCharDoubleHashMap map)
        {
            this$0 = TCharDoubleHashMap.this;
            super(map);
        }
    }

    class TCharDoubleValueHashIterator extends THashPrimitiveIterator
        implements TDoubleIterator
    {

        public double next()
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

        final TCharDoubleHashMap this$0;

        TCharDoubleValueHashIterator(TPrimitiveHash hash)
        {
            this$0 = TCharDoubleHashMap.this;
            super(hash);
        }
    }

    class TCharDoubleKeyHashIterator extends THashPrimitiveIterator
        implements TCharIterator
    {

        public char next()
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

        final TCharDoubleHashMap this$0;

        TCharDoubleKeyHashIterator(TPrimitiveHash hash)
        {
            this$0 = TCharDoubleHashMap.this;
            super(hash);
        }
    }

    protected class TValueView
        implements TDoubleCollection
    {

        public TDoubleIterator iterator()
        {
            return new TCharDoubleValueHashIterator(TCharDoubleHashMap.this);
        }

        public double getNoEntryValue()
        {
            return TCharDoubleHashMap.this.Object;
        }

        public int size()
        {
            return TCharDoubleHashMap.this.this$0;
        }

        public boolean isEmpty()
        {
            return 0 == TCharDoubleHashMap.this.this$0;
        }

        public boolean contains(double entry)
        {
            return containsValue(entry);
        }

        public double[] toArray()
        {
            return values();
        }

        public double[] toArray(double dest[])
        {
            return values(dest);
        }

        public boolean add(double entry)
        {
            throw new UnsupportedOperationException();
        }

        public boolean remove(double entry)
        {
            double values[] = _values;
            char set[] = _set;
            for(int i = values.length; i-- > 0;)
                if(set[i] != 0 && set[i] != '\002' && entry == values[i])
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
                if(element instanceof Double)
                {
                    double ele = ((Double)element).doubleValue();
                    if(!containsValue(ele))
                        return false;
                } else
                {
                    return false;
                }
            }

            return true;
        }

        public boolean containsAll(TDoubleCollection collection)
        {
            for(TDoubleIterator iter = collection.iterator(); iter.hasNext();)
                if(!containsValue(iter.next()))
                    return false;

            return true;
        }

        public boolean containsAll(double array[])
        {
            double arr$[] = array;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                double element = arr$[i$];
                if(!containsValue(element))
                    return false;
            }

            return true;
        }

        public boolean addAll(Collection collection)
        {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(TDoubleCollection collection)
        {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(double array[])
        {
            throw new UnsupportedOperationException();
        }

        public boolean retainAll(Collection collection)
        {
            boolean modified = false;
            TDoubleIterator iter = iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                if(!collection.contains(Double.valueOf(iter.next())))
                {
                    iter.remove();
                    modified = true;
                }
            } while(true);
            return modified;
        }

        public boolean retainAll(TDoubleCollection collection)
        {
            if(this == collection)
                return false;
            boolean modified = false;
            TDoubleIterator iter = iterator();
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

        public boolean retainAll(double array[])
        {
            boolean changed = false;
            Arrays.sort(array);
            double values[] = _values;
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
                if(element instanceof Double)
                {
                    double c = ((Double)element).doubleValue();
                    if(remove(c))
                        changed = true;
                }
            } while(true);
            return changed;
        }

        public boolean removeAll(TDoubleCollection collection)
        {
            if(this == collection)
            {
                clear();
                return true;
            }
            boolean changed = false;
            TDoubleIterator iter = collection.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                double element = iter.next();
                if(remove(element))
                    changed = true;
            } while(true);
            return changed;
        }

        public boolean removeAll(double array[])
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
            TCharDoubleHashMap.this.clear();
        }

        public boolean forEach(TDoubleProcedure procedure)
        {
            return forEachValue(procedure);
        }

        public String toString()
        {
            final StringBuilder buf = new StringBuilder("{");
            forEachValue(new TDoubleProcedure() {

                public boolean execute(double value)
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

        final TCharDoubleHashMap this$0;

        protected TValueView()
        {
            this$0 = TCharDoubleHashMap.this;
            super();
        }
    }

    protected class TKeyView
        implements TCharSet
    {

        public TCharIterator iterator()
        {
            return new TCharDoubleKeyHashIterator(TCharDoubleHashMap.this);
        }

        public char getNoEntryValue()
        {
            return TCharDoubleHashMap.this.TCharDoubleHashMap$TCharDoubleKeyHashIterator;
        }

        public int size()
        {
            return TCharDoubleHashMap.this.this$0;
        }

        public boolean isEmpty()
        {
            return 0 == TCharDoubleHashMap.this.this$0;
        }

        public boolean contains(char entry)
        {
            return TCharDoubleHashMap.this.contains(entry);
        }

        public char[] toArray()
        {
            return keys();
        }

        public char[] toArray(char dest[])
        {
            return keys(dest);
        }

        public boolean add(char entry)
        {
            throw new UnsupportedOperationException();
        }

        public boolean remove(char entry)
        {
            return TCharDoubleHashMap.this.Object != TCharDoubleHashMap.this.remove(entry);
        }

        public boolean containsAll(Collection collection)
        {
            for(Iterator i$ = collection.iterator(); i$.hasNext();)
            {
                Object element = i$.next();
                if(element instanceof Character)
                {
                    char ele = ((Character)element).charValue();
                    if(!containsKey(ele))
                        return false;
                } else
                {
                    return false;
                }
            }

            return true;
        }

        public boolean containsAll(TCharCollection collection)
        {
            for(TCharIterator iter = collection.iterator(); iter.hasNext();)
                if(!containsKey(iter.next()))
                    return false;

            return true;
        }

        public boolean containsAll(char array[])
        {
            char arr$[] = array;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                char element = arr$[i$];
                if(!TCharDoubleHashMap.this.contains(element))
                    return false;
            }

            return true;
        }

        public boolean addAll(Collection collection)
        {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(TCharCollection collection)
        {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(char array[])
        {
            throw new UnsupportedOperationException();
        }

        public boolean retainAll(Collection collection)
        {
            boolean modified = false;
            TCharIterator iter = iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                if(!collection.contains(Character.valueOf(iter.next())))
                {
                    iter.remove();
                    modified = true;
                }
            } while(true);
            return modified;
        }

        public boolean retainAll(TCharCollection collection)
        {
            if(this == collection)
                return false;
            boolean modified = false;
            TCharIterator iter = iterator();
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

        public boolean retainAll(char array[])
        {
            boolean changed = false;
            Arrays.sort(array);
            char set[] = _set;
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
                if(element instanceof Character)
                {
                    char c = ((Character)element).charValue();
                    if(remove(c))
                        changed = true;
                }
            } while(true);
            return changed;
        }

        public boolean removeAll(TCharCollection collection)
        {
            if(this == collection)
            {
                clear();
                return true;
            }
            boolean changed = false;
            TCharIterator iter = collection.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                char element = iter.next();
                if(remove(element))
                    changed = true;
            } while(true);
            return changed;
        }

        public boolean removeAll(char array[])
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
            TCharDoubleHashMap.this.clear();
        }

        public boolean forEach(TCharProcedure procedure)
        {
            return forEachKey(procedure);
        }

        public boolean equals(Object other)
        {
            if(!(other instanceof TCharSet))
                return false;
            TCharSet that = (TCharSet)other;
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
            forEachKey(new TCharProcedure() {

                public boolean execute(char key)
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

        final TCharDoubleHashMap this$0;

        protected TKeyView()
        {
            this$0 = TCharDoubleHashMap.this;
            super();
        }
    }


    public TCharDoubleHashMap()
    {
    }

    public TCharDoubleHashMap(int initialCapacity)
    {
        super(initialCapacity);
    }

    public TCharDoubleHashMap(int initialCapacity, float loadFactor)
    {
        super(initialCapacity, loadFactor);
    }

    public TCharDoubleHashMap(int initialCapacity, float loadFactor, char noEntryKey, double noEntryValue)
    {
        super(initialCapacity, loadFactor, noEntryKey, noEntryValue);
    }

    public TCharDoubleHashMap(char keys[], double values[])
    {
        super(Math.max(keys.length, values.length));
        int size = Math.min(keys.length, values.length);
        for(int i = 0; i < size; i++)
            put(keys[i], values[i]);

    }

    public TCharDoubleHashMap(TCharDoubleMap map)
    {
        super(map.size());
        if(map instanceof TCharDoubleHashMap)
        {
            TCharDoubleHashMap hashmap = (TCharDoubleHashMap)map;
            _loadFactor = hashmap._loadFactor;
            no_entry_key = hashmap.no_entry_key;
            no_entry_value = hashmap.no_entry_value;
            if(no_entry_key != 0)
                Arrays.fill(_set, no_entry_key);
            if(no_entry_value != 0.0D)
                Arrays.fill(_values, no_entry_value);
            setUp((int)Math.ceil(10F / _loadFactor));
        }
        putAll(map);
    }

    protected int setUp(int initialCapacity)
    {
        int capacity = super.setUp(initialCapacity);
        _values = new double[capacity];
        return capacity;
    }

    protected void rehash(int newCapacity)
    {
        int oldCapacity = _set.length;
        char oldKeys[] = _set;
        double oldVals[] = _values;
        byte oldStates[] = _states;
        _set = new char[newCapacity];
        _values = new double[newCapacity];
        _states = new byte[newCapacity];
        int i = oldCapacity;
        do
        {
            if(i-- <= 0)
                break;
            if(oldStates[i] == 1)
            {
                char o = oldKeys[i];
                int index = insertKey(o);
                _values[index] = oldVals[i];
            }
        } while(true);
    }

    public double put(char key, double value)
    {
        int index = insertKey(key);
        return doPut(key, value, index);
    }

    public double putIfAbsent(char key, double value)
    {
        int index = insertKey(key);
        if(index < 0)
            return _values[-index - 1];
        else
            return doPut(key, value, index);
    }

    private double doPut(char key, double value, int index)
    {
        double previous = no_entry_value;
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
        for(Iterator i$ = map.entrySet().iterator(); i$.hasNext(); put(((Character)entry.getKey()).charValue(), ((Double)entry.getValue()).doubleValue()))
            entry = (java.util.Map.Entry)i$.next();

    }

    public void putAll(TCharDoubleMap map)
    {
        ensureCapacity(map.size());
        for(TCharDoubleIterator iter = map.iterator(); iter.hasNext(); put(iter.key(), iter.value()))
            iter.advance();

    }

    public double get(char key)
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

    public double remove(char key)
    {
        double prev = no_entry_value;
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

    public TCharSet keySet()
    {
        return new TKeyView();
    }

    public char[] keys()
    {
        char keys[] = new char[size()];
        char k[] = _set;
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

    public char[] keys(char array[])
    {
        int size = size();
        if(array.length < size)
            array = new char[size];
        char keys[] = _set;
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

    public TDoubleCollection valueCollection()
    {
        return new TValueView();
    }

    public double[] values()
    {
        double vals[] = new double[size()];
        double v[] = _values;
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

    public double[] values(double array[])
    {
        int size = size();
        if(array.length < size)
            array = new double[size];
        double v[] = _values;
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

    public boolean containsValue(double val)
    {
        byte states[] = _states;
        double vals[] = _values;
        for(int i = vals.length; i-- > 0;)
            if(states[i] == 1 && val == vals[i])
                return true;

        return false;
    }

    public boolean containsKey(char key)
    {
        return contains(key);
    }

    public TCharDoubleIterator iterator()
    {
        return new TCharDoubleHashIterator(this);
    }

    public boolean forEachKey(TCharProcedure procedure)
    {
        return forEach(procedure);
    }

    public boolean forEachValue(TDoubleProcedure procedure)
    {
        byte states[] = _states;
        double values[] = _values;
        for(int i = values.length; i-- > 0;)
            if(states[i] == 1 && !procedure.execute(values[i]))
                return false;

        return true;
    }

    public boolean forEachEntry(TCharDoubleProcedure procedure)
    {
        byte states[] = _states;
        char keys[] = _set;
        double values[] = _values;
        for(int i = keys.length; i-- > 0;)
            if(states[i] == 1 && !procedure.execute(keys[i], values[i]))
                return false;

        return true;
    }

    public void transformValues(TDoubleFunction function)
    {
        byte states[] = _states;
        double values[] = _values;
        int i = values.length;
        do
        {
            if(i-- <= 0)
                break;
            if(states[i] == 1)
                values[i] = function.execute(values[i]);
        } while(true);
    }

    public boolean retainEntries(TCharDoubleProcedure procedure)
    {
        boolean modified;
        byte states[];
        char keys[];
        double values[];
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

    public boolean increment(char key)
    {
        return adjustValue(key, 1.0D);
    }

    public boolean adjustValue(char key, double amount)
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

    public double adjustOrPutValue(char key, double adjust_amount, double put_amount)
    {
        int index = insertKey(key);
        boolean isNewMapping;
        double newValue;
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
        if(!(other instanceof TCharDoubleMap))
            return false;
        TCharDoubleMap that = (TCharDoubleMap)other;
        if(that.size() != size())
            return false;
        double values[] = _values;
        byte states[] = _states;
        double this_no_entry_value = getNoEntryValue();
        double that_no_entry_value = that.getNoEntryValue();
        for(int i = values.length; i-- > 0;)
            if(states[i] == 1)
            {
                char key = _set[i];
                double that_value = that.get(key);
                double this_value = values[i];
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
        forEachEntry(new TCharDoubleProcedure() {

            public boolean execute(char key, double value)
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
            final TCharDoubleHashMap this$0;

            
            {
                this$0 = TCharDoubleHashMap.this;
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
                out.writeChar(_set[i]);
                out.writeDouble(_values[i]);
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
            char key = in.readChar();
            double val = in.readDouble();
            put(key, val);
        }
    }

    static final long serialVersionUID = 1L;
    protected transient double _values[];







}
