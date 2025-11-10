// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TObjectCharMapDecorator.java

package gnu.trove.decorator;

import gnu.trove.iterator.TObjectCharIterator;
import gnu.trove.map.TObjectCharMap;
import java.io.*;
import java.util.*;

public class TObjectCharMapDecorator extends AbstractMap
    implements Map, Externalizable, Cloneable
{

    public TObjectCharMapDecorator()
    {
    }

    public TObjectCharMapDecorator(TObjectCharMap map)
    {
        _map = map;
    }

    public TObjectCharMap getMap()
    {
        return _map;
    }

    public Character put(Object key, Character value)
    {
        if(value == null)
            return wrapValue(_map.put(key, _map.getNoEntryValue()));
        else
            return wrapValue(_map.put(key, unwrapValue(value)));
    }

    public Character get(Object key)
    {
        char v = _map.get(key);
        if(v == _map.getNoEntryValue())
            return null;
        else
            return wrapValue(v);
    }

    public void clear()
    {
        _map.clear();
    }

    public Character remove(Object key)
    {
        char v = _map.remove(key);
        if(v == _map.getNoEntryValue())
            return null;
        else
            return wrapValue(v);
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
                return TObjectCharMapDecorator.this.isEmpty();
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
                        final Object key = it.key();
                        final Character v = wrapValue(it.value());
                        return new java.util.Map.Entry() {

                            public boolean equals(Object o)
                            {
                                return (o instanceof java.util.Map.Entry) && ((java.util.Map.Entry)o).getKey().equals(key) && ((java.util.Map.Entry)o).getValue().equals(val);
                            }

                            public Object getKey()
                            {
                                return key;
                            }

                            public Character getValue()
                            {
                                return val;
                            }

                            public int hashCode()
                            {
                                return key.hashCode() + val.hashCode();
                            }

                            public Character setValue(Character value)
                            {
                                val = value;
                                return put(key, value);
                            }

                            public volatile Object setValue(Object x0)
                            {
                                return setValue((Character)x0);
                            }

                            public volatile Object getValue()
                            {
                                return getValue();
                            }

                            private Character val;
                            final Character val$v;
                            final Object val$key;
                            final _cls1 this$2;

                        
                        {
                            this$2 = _cls1.this;
                            v = character;
                            key = obj;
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

                    private final TObjectCharIterator it;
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
                    Object key = ((java.util.Map.Entry)o).getKey();
                    _map.remove(key);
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
                TObjectCharMapDecorator.this.clear();
            }

            public volatile boolean add(Object x0)
            {
                return add((java.util.Map.Entry)x0);
            }

            final TObjectCharMapDecorator this$0;

            
            {
                this$0 = TObjectCharMapDecorator.this;
                super();
            }
        }
;
    }

    public boolean containsValue(Object val)
    {
        return (val instanceof Character) && _map.containsValue(unwrapValue(val));
    }

    public boolean containsKey(Object key)
    {
        return _map.containsKey(key);
    }

    public int size()
    {
        return _map.size();
    }

    public boolean isEmpty()
    {
        return _map.size() == 0;
    }

    public void putAll(Map map)
    {
        Iterator it = map.entrySet().iterator();
        for(int i = map.size(); i-- > 0;)
        {
            java.util.Map.Entry e = (java.util.Map.Entry)it.next();
            put(e.getKey(), (Character)e.getValue());
        }

    }

    protected Character wrapValue(char k)
    {
        return Character.valueOf(k);
    }

    protected char unwrapValue(Object value)
    {
        return ((Character)value).charValue();
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        _map = (TObjectCharMap)in.readObject();
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeObject(_map);
    }

    public volatile Object remove(Object x0)
    {
        return remove(x0);
    }

    public volatile Object put(Object x0, Object x1)
    {
        return put(x0, (Character)x1);
    }

    public volatile Object get(Object x0)
    {
        return get(x0);
    }

    static final long serialVersionUID = 1L;
    protected TObjectCharMap _map;
}
