// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleFloatMapDecorator.java

package gnu.trove.decorator;

import gnu.trove.iterator.TDoubleFloatIterator;
import gnu.trove.map.TDoubleFloatMap;
import java.io.*;
import java.util.*;

public class TDoubleFloatMapDecorator extends AbstractMap
    implements Map, Externalizable, Cloneable
{

    public TDoubleFloatMapDecorator()
    {
    }

    public TDoubleFloatMapDecorator(TDoubleFloatMap map)
    {
        _map = map;
    }

    public TDoubleFloatMap getMap()
    {
        return _map;
    }

    public Float put(Double key, Float value)
    {
        double k;
        if(key == null)
            k = _map.getNoEntryKey();
        else
            k = unwrapKey(key);
        float v;
        if(value == null)
            v = _map.getNoEntryValue();
        else
            v = unwrapValue(value);
        float retval = _map.put(k, v);
        if(retval == _map.getNoEntryValue())
            return null;
        else
            return wrapValue(retval);
    }

    public Float get(Object key)
    {
        double k;
        if(key != null)
        {
            if(key instanceof Double)
                k = unwrapKey(key);
            else
                return null;
        } else
        {
            k = _map.getNoEntryKey();
        }
        float v = _map.get(k);
        if(v == _map.getNoEntryValue())
            return null;
        else
            return wrapValue(v);
    }

    public void clear()
    {
        _map.clear();
    }

    public Float remove(Object key)
    {
        double k;
        if(key != null)
        {
            if(key instanceof Double)
                k = unwrapKey(key);
            else
                return null;
        } else
        {
            k = _map.getNoEntryKey();
        }
        float v = _map.remove(k);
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
                return TDoubleFloatMapDecorator.this.isEmpty();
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
                        double ik = it.key();
                        final Double key = ik != _map.getNoEntryKey() ? wrapKey(ik) : null;
                        float iv = it.value();
                        final Float v = iv != _map.getNoEntryValue() ? wrapValue(iv) : null;
                        return new java.util.Map.Entry() {

                            public boolean equals(Object o)
                            {
                                return (o instanceof java.util.Map.Entry) && ((java.util.Map.Entry)o).getKey().equals(key) && ((java.util.Map.Entry)o).getValue().equals(val);
                            }

                            public Double getKey()
                            {
                                return key;
                            }

                            public Float getValue()
                            {
                                return val;
                            }

                            public int hashCode()
                            {
                                return key.hashCode() + val.hashCode();
                            }

                            public Float setValue(Float value)
                            {
                                val = value;
                                return put(key, value);
                            }

                            public volatile Object setValue(Object x0)
                            {
                                return setValue((Float)x0);
                            }

                            public volatile Object getValue()
                            {
                                return getValue();
                            }

                            public volatile Object getKey()
                            {
                                return getKey();
                            }

                            private Float val;
                            final Float val$v;
                            final Double val$key;
                            final _cls1 this$2;

                        
                        {
                            this$2 = _cls1.this;
                            v = float1;
                            key = double1;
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

                    private final TDoubleFloatIterator it;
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
                    Double key = (Double)((java.util.Map.Entry)o).getKey();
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
                TDoubleFloatMapDecorator.this.clear();
            }

            public volatile boolean add(Object x0)
            {
                return add((java.util.Map.Entry)x0);
            }

            final TDoubleFloatMapDecorator this$0;

            
            {
                this$0 = TDoubleFloatMapDecorator.this;
                super();
            }
        }
;
    }

    public boolean containsValue(Object val)
    {
        return (val instanceof Float) && _map.containsValue(unwrapValue(val));
    }

    public boolean containsKey(Object key)
    {
        if(key == null)
            return _map.containsKey(_map.getNoEntryKey());
        else
            return (key instanceof Double) && _map.containsKey(unwrapKey(key));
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
            put((Double)e.getKey(), (Float)e.getValue());
        }

    }

    protected Double wrapKey(double k)
    {
        return Double.valueOf(k);
    }

    protected double unwrapKey(Object key)
    {
        return ((Double)key).doubleValue();
    }

    protected Float wrapValue(float k)
    {
        return Float.valueOf(k);
    }

    protected float unwrapValue(Object value)
    {
        return ((Float)value).floatValue();
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        _map = (TDoubleFloatMap)in.readObject();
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
        return put((Double)x0, (Float)x1);
    }

    public volatile Object get(Object x0)
    {
        return get(x0);
    }

    static final long serialVersionUID = 1L;
    protected TDoubleFloatMap _map;
}
