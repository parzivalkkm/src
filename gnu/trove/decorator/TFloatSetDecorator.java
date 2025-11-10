// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatSetDecorator.java

package gnu.trove.decorator;

import gnu.trove.iterator.TFloatIterator;
import gnu.trove.set.TFloatSet;
import java.io.*;
import java.util.*;

public class TFloatSetDecorator extends AbstractSet
    implements Set, Externalizable
{

    public TFloatSetDecorator()
    {
    }

    public TFloatSetDecorator(TFloatSet set)
    {
        _set = set;
    }

    public TFloatSet getSet()
    {
        return _set;
    }

    public boolean add(Float value)
    {
        return value != null && _set.add(value.floatValue());
    }

    public boolean equals(Object other)
    {
        if(_set.equals(other))
            return true;
        if(other instanceof Set)
        {
            Set that = (Set)other;
            if(that.size() != _set.size())
                return false;
            Iterator it = that.iterator();
            for(int i = that.size(); i-- > 0;)
            {
                Object val = it.next();
                if(val instanceof Float)
                {
                    float v = ((Float)val).floatValue();
                    if(!_set.contains(v))
                        return false;
                } else
                {
                    return false;
                }
            }

            return true;
        } else
        {
            return false;
        }
    }

    public void clear()
    {
        _set.clear();
    }

    public boolean remove(Object value)
    {
        return (value instanceof Float) && _set.remove(((Float)value).floatValue());
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public Float next()
            {
                return Float.valueOf(it.next());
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

            private final TFloatIterator it;
            final TFloatSetDecorator this$0;

            
            {
                this$0 = TFloatSetDecorator.this;
                super();
                it = _set.iterator();
            }
        }
;
    }

    public int size()
    {
        return _set.size();
    }

    public boolean isEmpty()
    {
        return _set.size() == 0;
    }

    public boolean contains(Object o)
    {
        if(!(o instanceof Float))
            return false;
        else
            return _set.contains(((Float)o).floatValue());
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        _set = (TFloatSet)in.readObject();
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeObject(_set);
    }

    public volatile boolean add(Object x0)
    {
        return add((Float)x0);
    }

    static final long serialVersionUID = 1L;
    protected TFloatSet _set;
}
