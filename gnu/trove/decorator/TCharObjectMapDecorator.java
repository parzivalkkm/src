// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharObjectMapDecorator.java

package gnu.trove.decorator;

import gnu.trove.iterator.TCharObjectIterator;
import gnu.trove.map.TCharObjectMap;
import java.io.*;
import java.util.*;

public class TCharObjectMapDecorator extends AbstractMap
    implements Map, Externalizable, Cloneable
{

    public TCharObjectMapDecorator()
    {
    }

    public TCharObjectMapDecorator(TCharObjectMap map)
    {
        _map = map;
    }

    public TCharObjectMap getMap()
    {
        return _map;
    }

    public Object put(Character key, Object value)
    {
        char k;
        if(key == null)
            k = _map.getNoEntryKey();
        else
            k = unwrapKey(key);
        return _map.put(k, value);
    }

    public Object get(Object key)
    {
        char k;
        if(key != null)
        {
            if(key instanceof Character)
                k = unwrapKey((Character)key);
            else
                return null;
        } else
        {
            k = _map.getNoEntryKey();
        }
        return _map.get(k);
    }

    public void clear()
    {
        _map.clear();
    }

    public Object remove(Object key)
    {
        char k;
        if(key != null)
        {
            if(key instanceof Character)
                k = unwrapKey((Character)key);
            else
                return null;
        } else
        {
            k = _map.getNoEntryKey();
        }
        return _map.remove(k);
    }

    public Set entrySet()
    {
        return new AbstractSet() {

            public int size()
            {
                return _map.size();
            }

            public boolean isEmpty()
            {
                return TCharObjectMapDecorator.this.isEmpty();
            }

            public boolean contains(Object o)
            {
                if(o instanceof java.util.Map.Entry)
                {
                    Object k = ((java.util.Map.Entry)o).getKey();
                    Object v = ((java.util.Map.Entry)o).getValue();
                    return containsKey(k) && get(k).equals(v);
                } else
                {
                    return false;
                }
            }

            public Iterator iterator()
            {
                return new Iterator() {

                    public java.util.Map.Entry next()
                    {
                        it.advance();
                        char k = it.key();
                        final Character key = k != _map.getNoEntryKey() ? wrapKey(k) : null;
                        final Object v = it.value();
                        return new java.util.Map.Entry() {

                            public boolean equals(Object o)
                            {
                                return (o instanceof java.util.Map.Entry) && ((java.util.Map.Entry)o).getKey().equals(key) && ((java.util.Map.Entry)o).getValue().equals(val);
                            }

                            public Character getKey()
                            {
                                return key;
                            }

                            public Object getValue()
                            {
                                return val;
                            }

                            public int hashCode()
                            {
                                return key.hashCode() + val.hashCode();
                            }

                            public Object setValue(Object value)
                            {
                                val = value;
                                return put(key, value);
                            }

                            public volatile Object getKey()
                            {
                                return getKey();
                            }

                            private Object val;
                            final Object val$v;
                            final Character val$key;
                            final _cls1 this$2;

                        
                        {
                            this$2 = _cls1.this;
                            v = obj;
                            key = character;
                            super();
                            val = v;
                        }
                        }
;
                    }

                    public boolean hasNext()
                    {
                        return it.hasNext();
                    }

                    public void remove()
                    {
                        it.remove();
                    }

                    public volatile Object next()
                    {
                        return next();
                    }

                    private final TCharObjectIterator it;
                    final _cls1 this$1;

                    
                    {
                        this$1 = _cls1.this;
                        super();
                        it = _map.iterator();
                    }
                }
;
            }

            public boolean add(java.util.Map.Entry o)
            {
                throw new UnsupportedOperationException();
            }

            public boolean remove(Object o)
            {
                boolean modified = false;
                if(contains(o))
                {
                    Character key = (Character)((java.util.Map.Entry)o).getKey();
                    _map.remove(unwrapKey(key));
                    modified = true;
                }
                return modified;
            }

            public boolean addAll(Collection c)
            {
                throw new UnsupportedOperationException();
            }

            public void clear()
            {
                TCharObjectMapDecorator.this.clear();
            }

            public volatile boolean add(Object x0)
            {
                return add((java.util.Map.Entry)x0);
            }

            final TCharObjectMapDecorator this$0;

            
            {
                this$0 = TCharObjectMapDecorator.this;
                super();
            }
        }
;
    }

    public boolean containsValue(Object val)
    {
        return _map.containsValue(val);
    }

    public boolean containsKey(Object key)
    {
        if(key == null)
            return _map.containsKey(_map.getNoEntryKey());
        else
            return (key instanceof Character) && _map.containsKey(((Character)key).charValue());
    }

    public int size()
    {
        return _map.size();
    }

    public boolean isEmpty()
    {
        return size() == 0;
    }

    public void putAll(Map map)
    {
        Iterator it = map.entrySet().iterator();
        for(int i = map.size(); i-- > 0;)
        {
            java.util.Map.Entry e = (java.util.Map.Entry)it.next();
            put((Character)e.getKey(), e.getValue());
        }

    }

    protected Character wrapKey(char k)
    {
        return Character.valueOf(k);
    }

    protected char unwrapKey(Character key)
    {
        return key.charValue();
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        _map = (TCharObjectMap)in.readObject();
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeObject(_map);
    }

    public volatile Object put(Object x0, Object x1)
    {
        return put((Character)x0, x1);
    }

    static final long serialVersionUID = 1L;
    protected TCharObjectMap _map;
}
