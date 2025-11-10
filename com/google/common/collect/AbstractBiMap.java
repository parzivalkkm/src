// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractBiMap.java

package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingMap, BiMap, CollectPreconditions, ForwardingMapEntry, 
//            ForwardingSet, Maps

abstract class AbstractBiMap extends ForwardingMap
    implements BiMap, Serializable
{
    static class Inverse extends AbstractBiMap
    {

        Object checkKey(Object key)
        {
            return inverse.checkValue(key);
        }

        Object checkValue(Object value)
        {
            return inverse.checkKey(value);
        }

        private void writeObject(ObjectOutputStream stream)
            throws IOException
        {
            stream.defaultWriteObject();
            stream.writeObject(inverse());
        }

        private void readObject(ObjectInputStream stream)
            throws IOException, ClassNotFoundException
        {
            stream.defaultReadObject();
            setInverse((AbstractBiMap)stream.readObject());
        }

        Object readResolve()
        {
            return inverse().inverse();
        }

        public volatile Collection values()
        {
            return values();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 0L;

        Inverse(Map backward, AbstractBiMap forward)
        {
            super(backward, forward, null);
        }
    }

    private class EntrySet extends ForwardingSet
    {

        protected Set _mthdelegate()
        {
            return esDelegate;
        }

        public void clear()
        {
            AbstractBiMap.this.clear();
        }

        public boolean remove(Object object)
        {
            if(!esDelegate.contains(object))
            {
                return false;
            } else
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)object;
                inverse._flddelegate.remove(entry.getValue());
                esDelegate.remove(entry);
                return true;
            }
        }

        public Iterator iterator()
        {
            return entrySetIterator();
        }

        public Object[] toArray()
        {
            return standardToArray();
        }

        public Object[] toArray(Object array[])
        {
            return standardToArray(array);
        }

        public boolean contains(Object o)
        {
            return Maps.containsEntryImpl(_mthdelegate(), o);
        }

        public boolean containsAll(Collection c)
        {
            return standardContainsAll(c);
        }

        public boolean removeAll(Collection c)
        {
            return standardRemoveAll(c);
        }

        public boolean retainAll(Collection c)
        {
            return standardRetainAll(c);
        }

        protected volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        final Set esDelegate;
        final AbstractBiMap this$0;

        private EntrySet()
        {
            this$0 = AbstractBiMap.this;
            super();
            esDelegate = _flddelegate.entrySet();
        }

    }

    class BiMapEntry extends ForwardingMapEntry
    {

        protected java.util.Map.Entry _mthdelegate()
        {
            return _flddelegate;
        }

        public Object setValue(Object value)
        {
            checkValue(value);
            Preconditions.checkState(entrySet().contains(this), "entry no longer in map");
            if(Objects.equal(value, getValue()))
            {
                return value;
            } else
            {
                Preconditions.checkArgument(!containsValue(value), "value already present: %s", value);
                Object oldValue = _flddelegate.setValue(value);
                Preconditions.checkState(Objects.equal(value, get(getKey())), "entry no longer in map");
                updateInverseMap(getKey(), true, oldValue, value);
                return oldValue;
            }
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private final java.util.Map.Entry _flddelegate;
        final AbstractBiMap this$0;

        BiMapEntry(java.util.Map.Entry delegate)
        {
            this.this$0 = AbstractBiMap.this;
            super();
            _flddelegate = delegate;
        }
    }

    private class ValueSet extends ForwardingSet
    {

        protected Set _mthdelegate()
        {
            return valuesDelegate;
        }

        public Iterator iterator()
        {
            return Maps.valueIterator(entrySet().iterator());
        }

        public Object[] toArray()
        {
            return standardToArray();
        }

        public Object[] toArray(Object array[])
        {
            return standardToArray(array);
        }

        public String toString()
        {
            return standardToString();
        }

        protected volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        final Set valuesDelegate;
        final AbstractBiMap this$0;

        private ValueSet()
        {
            this$0 = AbstractBiMap.this;
            super();
            valuesDelegate = inverse.keySet();
        }

    }

    private class KeySet extends ForwardingSet
    {

        protected Set _mthdelegate()
        {
            return _flddelegate.keySet();
        }

        public void clear()
        {
            AbstractBiMap.this.clear();
        }

        public boolean remove(Object key)
        {
            if(!contains(key))
            {
                return false;
            } else
            {
                removeFromBothMaps(key);
                return true;
            }
        }

        public boolean removeAll(Collection keysToRemove)
        {
            return standardRemoveAll(keysToRemove);
        }

        public boolean retainAll(Collection keysToRetain)
        {
            return standardRetainAll(keysToRetain);
        }

        public Iterator iterator()
        {
            return Maps.keyIterator(entrySet().iterator());
        }

        protected volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        final AbstractBiMap this$0;

        private KeySet()
        {
            this$0 = AbstractBiMap.this;
            super();
        }

    }


    AbstractBiMap(Map forward, Map backward)
    {
        setDelegates(forward, backward);
    }

    private AbstractBiMap(Map backward, AbstractBiMap forward)
    {
        _flddelegate = backward;
        inverse = forward;
    }

    protected Map _mthdelegate()
    {
        return _flddelegate;
    }

    Object checkKey(Object key)
    {
        return key;
    }

    Object checkValue(Object value)
    {
        return value;
    }

    void setDelegates(Map forward, Map backward)
    {
        Preconditions.checkState(_flddelegate == null);
        Preconditions.checkState(inverse == null);
        Preconditions.checkArgument(forward.isEmpty());
        Preconditions.checkArgument(backward.isEmpty());
        Preconditions.checkArgument(forward != backward);
        _flddelegate = forward;
        inverse = makeInverse(backward);
    }

    AbstractBiMap makeInverse(Map backward)
    {
        return new Inverse(backward, this);
    }

    void setInverse(AbstractBiMap inverse)
    {
        this.inverse = inverse;
    }

    public boolean containsValue(Object value)
    {
        return inverse.containsKey(value);
    }

    public Object put(Object key, Object value)
    {
        return putInBothMaps(key, value, false);
    }

    public Object forcePut(Object key, Object value)
    {
        return putInBothMaps(key, value, true);
    }

    private Object putInBothMaps(Object key, Object value, boolean force)
    {
        checkKey(key);
        checkValue(value);
        boolean containedKey = containsKey(key);
        if(containedKey && Objects.equal(value, get(key)))
            return value;
        if(force)
            inverse().remove(value);
        else
            Preconditions.checkArgument(!containsValue(value), "value already present: %s", value);
        Object oldValue = _flddelegate.put(key, value);
        updateInverseMap(key, containedKey, oldValue, value);
        return oldValue;
    }

    private void updateInverseMap(Object key, boolean containedKey, Object oldValue, Object newValue)
    {
        if(containedKey)
            removeFromInverseMap(oldValue);
        inverse._flddelegate.put(newValue, key);
    }

    public Object remove(Object key)
    {
        return containsKey(key) ? removeFromBothMaps(key) : null;
    }

    private Object removeFromBothMaps(Object key)
    {
        Object oldValue = _flddelegate.remove(key);
        removeFromInverseMap(oldValue);
        return oldValue;
    }

    private void removeFromInverseMap(Object oldValue)
    {
        inverse._flddelegate.remove(oldValue);
    }

    public void putAll(Map map)
    {
        java.util.Map.Entry entry;
        for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext(); put(entry.getKey(), entry.getValue()))
            entry = (java.util.Map.Entry)iterator.next();

    }

    public void clear()
    {
        _flddelegate.clear();
        inverse._flddelegate.clear();
    }

    public BiMap inverse()
    {
        return inverse;
    }

    public Set keySet()
    {
        Set result = keySet;
        return result != null ? result : (keySet = new KeySet());
    }

    public Set values()
    {
        Set result = valueSet;
        return result != null ? result : (valueSet = new ValueSet());
    }

    public Set entrySet()
    {
        Set result = entrySet;
        return result != null ? result : (entrySet = new EntrySet());
    }

    Iterator entrySetIterator()
    {
        final Iterator iterator = _flddelegate.entrySet().iterator();
        return new Iterator() {

            public boolean hasNext()
            {
                return iterator.hasNext();
            }

            public java.util.Map.Entry next()
            {
                entry = (java.util.Map.Entry)iterator.next();
                return new BiMapEntry(entry);
            }

            public void remove()
            {
                CollectPreconditions.checkRemove(entry != null);
                Object value = entry.getValue();
                iterator.remove();
                removeFromInverseMap(value);
                entry = null;
            }

            public volatile Object next()
            {
                return next();
            }

            java.util.Map.Entry entry;
            final Iterator val$iterator;
            final AbstractBiMap this$0;

            
            {
                this.this$0 = AbstractBiMap.this;
                iterator = iterator1;
                super();
            }
        }
;
    }

    public volatile Collection values()
    {
        return values();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }


    private transient Map _flddelegate;
    transient AbstractBiMap inverse;
    private transient Set keySet;
    private transient Set valueSet;
    private transient Set entrySet;
    private static final long serialVersionUID = 0L;




}
