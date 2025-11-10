// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatObjectHashMap.java

package gnu.trove.map.hash;

import gnu.trove.TFloatCollection;
import gnu.trove.function.TObjectFunction;
import gnu.trove.impl.Constants;
import gnu.trove.impl.HashFunctions;
import gnu.trove.impl.hash.TFloatHash;
import gnu.trove.impl.hash.THashPrimitiveIterator;
import gnu.trove.iterator.TFloatIterator;
import gnu.trove.iterator.TFloatObjectIterator;
import gnu.trove.map.TFloatObjectMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TFloatSet;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class TFloatObjectHashMap extends TFloatHash
    implements TFloatObjectMap, Externalizable
{
    class TFloatObjectHashIterator extends THashPrimitiveIterator
        implements TFloatObjectIterator
    {

        public void advance()
        {
            moveToNextIndex();
        }

        public float key()
        {
            return _map._set[_index];
        }

        public Object value()
        {
            return _map._values[_index];
        }

        public Object setValue(Object val)
        {
            Object old = value();
            _map._values[_index] = val;
            return old;
        }

        private final TFloatObjectHashMap _map;
        final TFloatObjectHashMap this$0;

        public TFloatObjectHashIterator(TFloatObjectHashMap map)
        {
            this$0 = TFloatObjectHashMap.this;
            super(map);
            _map = map;
        }
    }

    private abstract class MapBackedView extends AbstractSet
        implements Set, Iterable
    {

        public abstract Iterator iterator();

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
            TFloatObjectHashMap.this.clear();
        }

        public boolean add(Object obj)
        {
            throw new UnsupportedOperationException();
        }

        public int size()
        {
            return TFloatObjectHashMap.this.size();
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
            return TFloatObjectHashMap.this.isEmpty();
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

        final TFloatObjectHashMap this$0;

        private MapBackedView()
        {
            this$0 = TFloatObjectHashMap.this;
            super();
        }

    }

    protected class ValueView extends MapBackedView
    {
        class TFloatObjectValueHashIterator extends THashPrimitiveIterator
            implements Iterator
        {

            protected Object objectAtIndex(int index)
            {
                byte states[] = _states;
                Object value = _map._values[index];
                if(states[index] != 1)
                    return null;
                else
                    return value;
            }

            public Object next()
            {
                moveToNextIndex();
                return _map._values[_index];
            }

            protected final TFloatObjectHashMap _map;
            final ValueView this$1;

            public TFloatObjectValueHashIterator()
            {
                this$1 = ValueView.this;
                super(TFloatObjectHashMap.this);
                _map = TFloatObjectHashMap.this;
            }
        }


        public Iterator iterator()
        {
            return new TFloatObjectValueHashIterator() {

                protected Object objectAtIndex(int index)
                {
                    return _values[index];
                }

                final ValueView this$1;

                
                {
                    this$1 = ValueView.this;
                    super();
                }
            }
;
        }

        public boolean containsElement(Object value)
        {
            return containsValue(value);
        }

        public boolean removeElement(Object value)
        {
            Object values[] = _values;
            byte states[] = _states;
            for(int i = values.length; i-- > 0;)
                if(states[i] == 1 && (value == values[i] || null != values[i] && values[i].equals(value)))
                {
                    removeAt(i);
                    return true;
                }

            return false;
        }

        final TFloatObjectHashMap this$0;

        protected ValueView()
        {
            this$0 = TFloatObjectHashMap.this;
            super();
        }
    }

    class KeyView
        implements TFloatSet
    {
        class TFloatHashIterator extends THashPrimitiveIterator
            implements TFloatIterator
        {

            public float next()
            {
                moveToNextIndex();
                return _hash._set[_index];
            }

            private final TFloatHash _hash;
            final KeyView this$1;

            public TFloatHashIterator(TFloatHash hash)
            {
                this$1 = KeyView.this;
                super(hash);
                _hash = hash;
            }
        }


        public float getNoEntryValue()
        {
            return no_entry_key;
        }

        public int size()
        {
            return TFloatObjectHashMap.this.this$0;
        }

        public boolean isEmpty()
        {
            return TFloatObjectHashMap.this.this$0 == 0;
        }

        public boolean contains(float entry)
        {
            return containsKey(entry);
        }

        public TFloatIterator iterator()
        {
            return new TFloatHashIterator(TFloatObjectHashMap.this);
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
            return null != TFloatObjectHashMap.this.remove(entry);
        }

        public boolean containsAll(Collection collection)
        {
            for(Iterator i$ = collection.iterator(); i$.hasNext();)
            {
                Object element = i$.next();
                if(!containsKey(((Float)element).floatValue()))
                    return false;
            }

            return true;
        }

        public boolean containsAll(TFloatCollection collection)
        {
            if(collection == this)
                return true;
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
                if(!containsKey(element))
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
            if(collection == this)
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
            TFloatObjectHashMap.this.clear();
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
            StringBuilder buf = new StringBuilder("{");
            boolean first = true;
            int i = _states.length;
            do
            {
                if(i-- <= 0)
                    break;
                if(_states[i] == 1)
                {
                    if(first)
                        first = false;
                    else
                        buf.append(",");
                    buf.append(_set[i]);
                }
            } while(true);
            return buf.toString();
        }

        final TFloatObjectHashMap this$0;

        KeyView()
        {
            this$0 = TFloatObjectHashMap.this;
            super();
        }
    }


    public TFloatObjectHashMap()
    {
        PUT_ALL_PROC = new TFloatObjectProcedure() {

            public boolean execute(float key, Object value)
            {
                put(key, value);
                return true;
            }

            final TFloatObjectHashMap this$0;

            
            {
                this$0 = TFloatObjectHashMap.this;
                super();
            }
        }
;
    }

    public TFloatObjectHashMap(int initialCapacity)
    {
        super(initialCapacity);
        PUT_ALL_PROC = new _cls1();
        no_entry_key = Constants.DEFAULT_FLOAT_NO_ENTRY_VALUE;
    }

    public TFloatObjectHashMap(int initialCapacity, float loadFactor)
    {
        super(initialCapacity, loadFactor);
        PUT_ALL_PROC = new _cls1();
        no_entry_key = Constants.DEFAULT_FLOAT_NO_ENTRY_VALUE;
    }

    public TFloatObjectHashMap(int initialCapacity, float loadFactor, float noEntryKey)
    {
        super(initialCapacity, loadFactor);
        PUT_ALL_PROC = new _cls1();
        no_entry_key = noEntryKey;
    }

    public TFloatObjectHashMap(TFloatObjectMap map)
    {
        this(map.size(), 0.5F, map.getNoEntryKey());
        putAll(map);
    }

    protected int setUp(int initialCapacity)
    {
        int capacity = super.setUp(initialCapacity);
        _values = (Object[])new Object[capacity];
        return capacity;
    }

    protected void rehash(int newCapacity)
    {
        int oldCapacity = _set.length;
        float oldKeys[] = _set;
        Object oldVals[] = _values;
        byte oldStates[] = _states;
        _set = new float[newCapacity];
        _values = (Object[])new Object[newCapacity];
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

    public float getNoEntryKey()
    {
        return no_entry_key;
    }

    public boolean containsKey(float key)
    {
        return contains(key);
    }

    public boolean containsValue(Object val)
    {
label0:
        {
            byte states[] = _states;
            Object vals[] = _values;
            int i;
            if(null == val)
            {
                i = vals.length;
                do
                    if(i-- <= 0)
                        break label0;
                while(states[i] != 1 || null != vals[i]);
                return true;
            }
            i = vals.length;
            do
                if(i-- <= 0)
                    break label0;
            while(states[i] != 1 || val != vals[i] && !val.equals(vals[i]));
            return true;
        }
        return false;
    }

    public Object get(float key)
    {
        int index = index(key);
        return index >= 0 ? _values[index] : null;
    }

    public Object put(float key, Object value)
    {
        int index = insertKey(key);
        return doPut(value, index);
    }

    public Object putIfAbsent(float key, Object value)
    {
        int index = insertKey(key);
        if(index < 0)
            return _values[-index - 1];
        else
            return doPut(value, index);
    }

    private Object doPut(Object value, int index)
    {
        Object previous = null;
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

    public Object remove(float key)
    {
        Object prev = null;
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
        _values[index] = null;
        super.removeAt(index);
    }

    public void putAll(Map map)
    {
        Set set = map.entrySet();
        java.util.Map.Entry entry;
        for(Iterator i$ = set.iterator(); i$.hasNext(); put(((Float)entry.getKey()).floatValue(), entry.getValue()))
            entry = (java.util.Map.Entry)i$.next();

    }

    public void putAll(TFloatObjectMap map)
    {
        map.forEachEntry(PUT_ALL_PROC);
    }

    public void clear()
    {
        super.clear();
        Arrays.fill(_set, 0, _set.length, no_entry_key);
        Arrays.fill(_states, 0, _states.length, (byte)0);
        Arrays.fill(_values, 0, _values.length, null);
    }

    public TFloatSet keySet()
    {
        return new KeyView();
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

    public float[] keys(float dest[])
    {
        if(dest.length < _size)
            dest = new float[_size];
        float k[] = _set;
        byte states[] = _states;
        int i = k.length;
        int j = 0;
        do
        {
            if(i-- <= 0)
                break;
            if(states[i] == 1)
                dest[j++] = k[i];
        } while(true);
        return dest;
    }

    public Collection valueCollection()
    {
        return new ValueView();
    }

    public Object[] values()
    {
        Object vals[] = new Object[size()];
        Object v[] = _values;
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

    public Object[] values(Object dest[])
    {
        if(dest.length < _size)
            dest = (Object[])(Object[])Array.newInstance(((Object) (dest)).getClass().getComponentType(), _size);
        Object v[] = _values;
        byte states[] = _states;
        int i = v.length;
        int j = 0;
        do
        {
            if(i-- <= 0)
                break;
            if(states[i] == 1)
                dest[j++] = v[i];
        } while(true);
        return dest;
    }

    public TFloatObjectIterator iterator()
    {
        return new TFloatObjectHashIterator(this);
    }

    public boolean forEachKey(TFloatProcedure procedure)
    {
        return forEach(procedure);
    }

    public boolean forEachValue(TObjectProcedure procedure)
    {
        byte states[] = _states;
        Object values[] = _values;
        for(int i = values.length; i-- > 0;)
            if(states[i] == 1 && !procedure.execute(values[i]))
                return false;

        return true;
    }

    public boolean forEachEntry(TFloatObjectProcedure procedure)
    {
        byte states[] = _states;
        float keys[] = _set;
        Object values[] = _values;
        for(int i = keys.length; i-- > 0;)
            if(states[i] == 1 && !procedure.execute(keys[i], values[i]))
                return false;

        return true;
    }

    public boolean retainEntries(TFloatObjectProcedure procedure)
    {
        boolean modified;
        byte states[];
        float keys[];
        Object values[];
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

    public void transformValues(TObjectFunction function)
    {
        byte states[] = _states;
        Object values[] = _values;
        int i = values.length;
        do
        {
            if(i-- <= 0)
                break;
            if(states[i] == 1)
                values[i] = function.execute(values[i]);
        } while(true);
    }

    public boolean equals(Object other)
    {
        TFloatObjectMap that;
        if(!(other instanceof TFloatObjectMap))
            return false;
        that = (TFloatObjectMap)other;
        if(that.size() != size())
            return false;
        TFloatObjectIterator iter = iterator();
_L2:
        float key;
        Object value;
        do
        {
            if(!iter.hasNext())
                break MISSING_BLOCK_LABEL_119;
            iter.advance();
            key = iter.key();
            value = iter.value();
            if(value != null)
                continue; /* Loop/switch isn't completed */
        } while(that.get(key) == null && that.containsKey(key));
        return false;
        if(value.equals(that.get(key))) goto _L2; else goto _L1
_L1:
        return false;
        ClassCastException ex;
        ex;
        return true;
    }

    public int hashCode()
    {
        int hashcode = 0;
        Object values[] = _values;
        byte states[] = _states;
        int i = values.length;
        do
        {
            if(i-- <= 0)
                break;
            if(states[i] == 1)
                hashcode += HashFunctions.hash(_set[i]) ^ (values[i] != null ? values[i].hashCode() : 0);
        } while(true);
        return hashcode;
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        super.writeExternal(out);
        out.writeFloat(no_entry_key);
        out.writeInt(_size);
        int i = _states.length;
        do
        {
            if(i-- <= 0)
                break;
            if(_states[i] == 1)
            {
                out.writeFloat(_set[i]);
                out.writeObject(_values[i]);
            }
        } while(true);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        super.readExternal(in);
        no_entry_key = in.readFloat();
        int size = in.readInt();
        setUp(size);
        while(size-- > 0) 
        {
            float key = in.readFloat();
            Object val = in.readObject();
            put(key, val);
        }
    }

    public String toString()
    {
        final StringBuilder buf = new StringBuilder("{");
        forEachEntry(new TFloatObjectProcedure() {

            public boolean execute(float key, Object value)
            {
                if(first)
                    first = false;
                else
                    buf.append(",");
                buf.append(key);
                buf.append("=");
                buf.append(value);
                return true;
            }

            private boolean first;
            final StringBuilder val$buf;
            final TFloatObjectHashMap this$0;

            
            {
                this$0 = TFloatObjectHashMap.this;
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
    private final TFloatObjectProcedure PUT_ALL_PROC;
    protected transient Object _values[];
    protected float no_entry_key;


}
