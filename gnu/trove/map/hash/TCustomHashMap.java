// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCustomHashMap.java

package gnu.trove.map.hash;

import gnu.trove.function.TObjectFunction;
import gnu.trove.impl.HashFunctions;
import gnu.trove.impl.hash.TCustomObjectHash;
import gnu.trove.impl.hash.TObjectHash;
import gnu.trove.iterator.hash.TObjectHashIterator;
import gnu.trove.map.TMap;
import gnu.trove.procedure.TObjectObjectProcedure;
import gnu.trove.procedure.TObjectProcedure;
import gnu.trove.strategy.HashingStrategy;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class TCustomHashMap extends TCustomObjectHash
    implements TMap, Externalizable
{
    final class Entry
        implements java.util.Map.Entry
    {

        public Object getKey()
        {
            return key;
        }

        public Object getValue()
        {
            return val;
        }

        public Object setValue(Object o)
        {
            if(_values[index] != val)
            {
                throw new ConcurrentModificationException();
            } else
            {
                Object retval = val;
                _values[index] = o;
                val = o;
                return retval;
            }
        }

        public boolean equals(Object o)
        {
            if(o instanceof java.util.Map.Entry)
            {
                java.util.Map.Entry e1 = this;
                java.util.Map.Entry e2 = (java.util.Map.Entry)o;
                return (e1.getKey() != null ? TCustomHashMap.this.this$0.equals(e1.getKey(), e2.getKey()) : e2.getKey() == null) && (e1.getValue() != null ? e1.getValue().equals(e2.getValue()) : e2.getValue() == null);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return (getKey() != null ? getKey().hashCode() : 0) ^ (getValue() != null ? getValue().hashCode() : 0);
        }

        public String toString()
        {
            return (new StringBuilder()).append(key).append("=").append(val).toString();
        }

        private Object key;
        private Object val;
        private final int index;
        final TCustomHashMap this$0;

        Entry(Object key, Object value, int index)
        {
            this$0 = TCustomHashMap.this;
            super();
            this.key = key;
            val = value;
            this.index = index;
        }
    }

    protected class KeyView extends MapBackedView
    {

        public Iterator iterator()
        {
            return new TObjectHashIterator(TCustomHashMap.this);
        }

        public boolean removeElement(Object key)
        {
            return null != remove(key);
        }

        public boolean containsElement(Object key)
        {
            return contains(key);
        }

        final TCustomHashMap this$0;

        protected KeyView()
        {
            this$0 = TCustomHashMap.this;
            super();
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
            TCustomHashMap.this.clear();
        }

        public boolean add(Object obj)
        {
            throw new UnsupportedOperationException();
        }

        public int size()
        {
            return TCustomHashMap.this.size();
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
            return TCustomHashMap.this.isEmpty();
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

        public String toString()
        {
            Iterator i = iterator();
            if(!i.hasNext())
                return "{}";
            StringBuilder sb = new StringBuilder();
            sb.append('{');
            do
            {
                Object e = i.next();
                sb.append(e != this ? e : "(this Collection)");
                if(!i.hasNext())
                    return sb.append('}').toString();
                sb.append(", ");
            } while(true);
        }

        final TCustomHashMap this$0;

        private MapBackedView()
        {
            this$0 = TCustomHashMap.this;
            super();
        }

    }

    protected class EntryView extends MapBackedView
    {
        private final class EntryIterator extends TObjectHashIterator
        {

            public TCustomHashMap.Entry objectAtIndex(int index)
            {
                return new TCustomHashMap.Entry(_set[index], _values[index], index);
            }

            public volatile Object objectAtIndex(int x0)
            {
                return objectAtIndex(x0);
            }

            final EntryView this$1;

            EntryIterator()
            {
                this$1 = EntryView.this;
                super(TCustomHashMap.this);
            }
        }


        public Iterator iterator()
        {
            return new EntryIterator();
        }

        public boolean removeElement(java.util.Map.Entry entry)
        {
            Object key = keyForEntry(entry);
            int index = TCustomHashMap.this.index(key);
            if(index >= 0)
            {
                Object val = valueForEntry(entry);
                if(val == _values[index] || null != val && TCustomHashMap.this.this$0.equals(val, _values[index]))
                {
                    removeAt(index);
                    return true;
                }
            }
            return false;
        }

        public boolean containsElement(java.util.Map.Entry entry)
        {
            Object val = get(keyForEntry(entry));
            Object entryValue = entry.getValue();
            return entryValue == val || null != val && TCustomHashMap.this.this$0.equals(val, entryValue);
        }

        protected Object valueForEntry(java.util.Map.Entry entry)
        {
            return entry.getValue();
        }

        protected Object keyForEntry(java.util.Map.Entry entry)
        {
            return entry.getKey();
        }

        public volatile boolean containsElement(Object x0)
        {
            return containsElement((java.util.Map.Entry)x0);
        }

        public volatile boolean removeElement(Object x0)
        {
            return removeElement((java.util.Map.Entry)x0);
        }

        final TCustomHashMap this$0;

        protected EntryView()
        {
            this$0 = TCustomHashMap.this;
            super();
        }
    }

    protected class ValueView extends MapBackedView
    {

        public Iterator iterator()
        {
            return new TObjectHashIterator(TCustomHashMap.this) {

                protected Object objectAtIndex(int index)
                {
                    return _values[index];
                }

                final ValueView this$1;

                
                {
                    this$1 = ValueView.this;
                    super(x0);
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
            Object set[] = _set;
            for(int i = values.length; i-- > 0;)
                if(set[i] != TObjectHash.FREE && set[i] != TObjectHash.REMOVED && value == values[i] || null != values[i] && TCustomHashMap.this.this$0.equals(values[i], value))
                {
                    removeAt(i);
                    return true;
                }

            return false;
        }

        final TCustomHashMap this$0;

        protected ValueView()
        {
            this$0 = TCustomHashMap.this;
            super();
        }
    }

    private static final class EqProcedure
        implements TObjectObjectProcedure
    {

        public final boolean execute(Object key, Object value)
        {
            if(value == null && !_otherMap.containsKey(key))
            {
                return false;
            } else
            {
                Object oValue = _otherMap.get(key);
                return oValue == value || oValue != null && oValue.equals(value);
            }
        }

        private final Map _otherMap;

        EqProcedure(Map otherMap)
        {
            _otherMap = otherMap;
        }
    }

    private final class HashProcedure
        implements TObjectObjectProcedure
    {

        public int getHashCode()
        {
            return h;
        }

        public final boolean execute(Object key, Object value)
        {
            h += HashFunctions.hash(key) ^ (value != null ? value.hashCode() : 0);
            return true;
        }

        private int h;
        final TCustomHashMap this$0;

        private HashProcedure()
        {
            this$0 = TCustomHashMap.this;
            super();
            h = 0;
        }

    }


    public TCustomHashMap()
    {
    }

    public TCustomHashMap(HashingStrategy strategy)
    {
        super(strategy);
    }

    public TCustomHashMap(HashingStrategy strategy, int initialCapacity)
    {
        super(strategy, initialCapacity);
    }

    public TCustomHashMap(HashingStrategy strategy, int initialCapacity, float loadFactor)
    {
        super(strategy, initialCapacity, loadFactor);
    }

    public TCustomHashMap(HashingStrategy strategy, Map map)
    {
        this(strategy, map.size());
        putAll(map);
    }

    public TCustomHashMap(HashingStrategy strategy, TCustomHashMap map)
    {
        this(strategy, map.size());
        putAll(map);
    }

    public int setUp(int initialCapacity)
    {
        int capacity = super.setUp(initialCapacity);
        _values = (Object[])new Object[capacity];
        return capacity;
    }

    public Object put(Object key, Object value)
    {
        int index = insertKey(key);
        return doPut(value, index);
    }

    public Object putIfAbsent(Object key, Object value)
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

    public boolean equals(Object other)
    {
        if(!(other instanceof Map))
            return false;
        Map that = (Map)other;
        if(that.size() != size())
            return false;
        else
            return forEachEntry(new EqProcedure(that));
    }

    public int hashCode()
    {
        HashProcedure p = new HashProcedure();
        forEachEntry(p);
        return p.getHashCode();
    }

    public String toString()
    {
        final StringBuilder buf = new StringBuilder("{");
        forEachEntry(new TObjectObjectProcedure() {

            public boolean execute(Object key, Object value)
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
            final TCustomHashMap this$0;

            
            {
                this$0 = TCustomHashMap.this;
                buf = stringbuilder;
                super();
                first = true;
            }
        }
);
        buf.append("}");
        return buf.toString();
    }

    public boolean forEachKey(TObjectProcedure procedure)
    {
        return forEach(procedure);
    }

    public boolean forEachValue(TObjectProcedure procedure)
    {
        Object values[] = _values;
        Object set[] = _set;
        for(int i = values.length; i-- > 0;)
            if(set[i] != FREE && set[i] != REMOVED && !procedure.execute(values[i]))
                return false;

        return true;
    }

    public boolean forEachEntry(TObjectObjectProcedure procedure)
    {
        Object keys[] = _set;
        Object values[] = _values;
        for(int i = keys.length; i-- > 0;)
            if(keys[i] != FREE && keys[i] != REMOVED && !procedure.execute(keys[i], values[i]))
                return false;

        return true;
    }

    public boolean retainEntries(TObjectObjectProcedure procedure)
    {
        boolean modified;
        Object keys[];
        Object values[];
        modified = false;
        keys = _set;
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
        break MISSING_BLOCK_LABEL_96;
        Exception exception;
        exception;
        reenableAutoCompaction(true);
        throw exception;
        return modified;
    }

    public void transformValues(TObjectFunction function)
    {
        Object values[] = _values;
        Object set[] = _set;
        int i = values.length;
        do
        {
            if(i-- <= 0)
                break;
            if(set[i] != FREE && set[i] != REMOVED)
                values[i] = function.execute(values[i]);
        } while(true);
    }

    protected void rehash(int newCapacity)
    {
        int oldCapacity = _set.length;
        int oldSize = size();
        Object oldKeys[] = _set;
        Object oldVals[] = _values;
        _set = new Object[newCapacity];
        Arrays.fill(_set, FREE);
        _values = (Object[])new Object[newCapacity];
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
                    throwObjectContractViolation(_set[-index - 1], o, size(), oldSize, oldKeys);
                _values[index] = oldVals[i];
            }
        } while(true);
    }

    public Object get(Object key)
    {
        int index = index(key);
        if(index < 0 || !strategy.equals(_set[index], key))
            return null;
        else
            return _values[index];
    }

    public void clear()
    {
        if(size() == 0)
        {
            return;
        } else
        {
            super.clear();
            Arrays.fill(_set, 0, _set.length, FREE);
            Arrays.fill(_values, 0, _values.length, null);
            return;
        }
    }

    public Object remove(Object key)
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

    public void removeAt(int index)
    {
        _values[index] = null;
        super.removeAt(index);
    }

    public Collection values()
    {
        return new ValueView();
    }

    public Set keySet()
    {
        return new KeyView();
    }

    public Set entrySet()
    {
        return new EntryView();
    }

    public boolean containsValue(Object val)
    {
label0:
        {
            Object set[] = _set;
            Object vals[] = _values;
            int i;
            if(null == val)
            {
                i = vals.length;
                do
                    if(i-- <= 0)
                        break label0;
                while(set[i] == FREE || set[i] == REMOVED || val != vals[i]);
                return true;
            }
            i = vals.length;
            do
                if(i-- <= 0)
                    break label0;
            while(set[i] == FREE || set[i] == REMOVED || val != vals[i] && !strategy.equals(val, vals[i]));
            return true;
        }
        return false;
    }

    public boolean containsKey(Object key)
    {
        return contains(key);
    }

    public void putAll(Map map)
    {
        ensureCapacity(map.size());
        java.util.Map.Entry e;
        for(Iterator i$ = map.entrySet().iterator(); i$.hasNext(); put(e.getKey(), e.getValue()))
            e = (java.util.Map.Entry)i$.next();

    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(1);
        super.writeExternal(out);
        out.writeInt(_size);
        int i = _set.length;
        do
        {
            if(i-- <= 0)
                break;
            if(_set[i] != REMOVED && _set[i] != FREE)
            {
                out.writeObject(_set[i]);
                out.writeObject(_values[i]);
            }
        } while(true);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        byte version = in.readByte();
        if(version != 0)
            super.readExternal(in);
        int size = in.readInt();
        setUp(size);
        while(size-- > 0) 
        {
            Object key = in.readObject();
            Object val = in.readObject();
            put(key, val);
        }
    }

    static final long serialVersionUID = 1L;
    protected transient Object _values[];





}
