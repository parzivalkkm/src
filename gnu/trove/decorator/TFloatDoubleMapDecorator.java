// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatDoubleMapDecorator.java

package gnu.trove.decorator;

import gnu.trove.iterator.TFloatDoubleIterator;
import gnu.trove.map.TFloatDoubleMap;
import java.io.*;
import java.util.*;

public class TFloatDoubleMapDecorator extends AbstractMap
    implements Map, Externalizable, Cloneable
{

    public TFloatDoubleMapDecorator()
    {
    }

    public TFloatDoubleMapDecorator(TFloatDoubleMap map)
    {
        _map = map;
    }

    public TFloatDoubleMap getMap()
    {
        return _map;
    }

    public Double put(Float key, Double value)
    {
        float k;
        if(key == null)
            k = _map.getNoEntryKey();
        else
            k = unwrapKey(key);
        double v;
        if(value == null)
            v = _map.getNoEntryValue();
        else
            v = unwrapValue(value);
        double retval = _map.put(k, v);
        if(retval == _map.getNoEntryValue())
            return null;
        else
            return wrapValue(retval);
    }

    public Double get(Object key)
    {
        float k;
        if(key != null)
        {
            if(key instanceof Float)
                k = unwrapKey(key);
            else
                return null;
        } else
        {
            k = _map.getNoEntryKey();
        }
        double v = _map.get(k);
        if(v == _map.getNoEntryValue())
            return null;
        else
            return wrapValue(v);
    }

    public void clear()
    {
        _map.clear();
    }

    public Double remove(Object key)
    {
        float k;
        if(key != null)
        {
            if(key instanceof Float)
                k = unwrapKey(key);
            else
                return null;
        } else
        {
            k = _map.getNoEntryKey();
        }
        double v = _map.remove(k);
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
                return TFloatDoubleMapDecorator.this.isEmpty();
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
                        float ik = it.key();
                        final Float key = ik != _map.getNoEntryKey() ? wrapKey(ik) : null;
                        double iv = it.value();
                        final Double v = iv != _map.getNoEntryValue() ? wrapValue(iv) : null;
                        return new java.util.Map.Entry() {

                            public boolean equals(Object o)
                            {
                                return (o instanceof java.util.Map.Entry) && ((java.util.Map.Entry)o).getKey().equals(key) && ((java.util.Map.Entry)o).getValue().equals(val);
                            }

                            public Float getKey()
                            {
                                return key;
                            }

                            public Double getValue()
                            {
                                return val;
                            }

                            public int hashCode()
                            {
                                return key.hashCode() + val.hashCode();
                            }

                            public Double setValue(Double value)
                            {
                                val = value;
                                return put(key, value);
                            }

                            public volatile Object setValue(Object x0)
                            {
                                return setValue((Double)x0);
                            }

                            public volatile Object getValue()
                            {
                                return getValue();
                            }

                            public volatile Object getKey()
                            {
                                return getKey();
                            }

                            private Double val;
                            final Double val$v;
                            final Float val$key;
                            final _cls1 this$2;

                        
                        {
                            this$2 = _cls1.this;
                            v = double1;
                            key = float1;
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

                    private final TFloatDoubleIterator it;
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
                    Float key = (Float)((java.util.Map.Entry)o).getKey();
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
                TFloatDoubleMapDecorator.this.clear();
            }

            public volatile boolean add(Object x0)
            {
                return add((java.util.Map.Entry)x0);
            }

            final TFloatDoubleMapDecorator this$0;

            
            {
                this$0 = TFloatDoubleMapDecorator.this;
                super();
            }
        }
;
    }

    public boolean containsValue(Object val)
    {
        return (val instanceof Double) && _map.containsValue(unwrapValue(val));
    }

    public boolean containsKey(Object key)
    {
        if(key == null)
            return _map.containsKey(_map.getNoEntryKey());
        else
            return (key instanceof Float) && _map.containsKey(unwrapKey(key));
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
            put((Float)e.getKey(), (Double)e.getValue());
        }

    }

    protected Float wrapKey(float k)
    {
        return Float.valueOf(k);
    }

    protected float unwrapKey(Object key)
    {
        return ((Float)key).floatValue();
    }

    protected Double wrapValue(double k)
    {
        return Double.valueOf(k);
    }

    protected double unwrapValue(Object value)
    {
        return ((Double)value).doubleValue();
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        _map = (TFloatDoubleMap)in.readObject();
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
        return put((Float)x0, (Double)x1);
    }

    public volatile Object get(Object x0)
    {
        return get(x0);
    }

    static final long serialVersionUID = 1L;
    protected TFloatDoubleMap _map;
}
