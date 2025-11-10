// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleSetDecorator.java

package gnu.trove.decorator;

import gnu.trove.iterator.TDoubleIterator;
import gnu.trove.set.TDoubleSet;
import java.io.*;
import java.util.*;

public class TDoubleSetDecorator extends AbstractSet
    implements Set, Externalizable
{

    public TDoubleSetDecorator()
    {
    }

    public TDoubleSetDecorator(TDoubleSet set)
    {
        _set = set;
    }

    public TDoubleSet getSet()
    {
        return _set;
    }

    public boolean add(Double value)
    {
        return value != null && _set.add(value.doubleValue());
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
                if(val instanceof Double)
                {
                    double v = ((Double)val).doubleValue();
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
        return (value instanceof Double) && _set.remove(((Double)value).doubleValue());
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public Double next()
            {
                return Double.valueOf(it.next());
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

            private final TDoubleIterator it;
            final TDoubleSetDecorator this$0;

            
            {
                this$0 = TDoubleSetDecorator.this;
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
        if(!(o instanceof Double))
            return false;
        else
            return _set.contains(((Double)o).doubleValue());
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        _set = (TDoubleSet)in.readObject();
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeObject(_set);
    }

    public volatile boolean add(Object x0)
    {
        return add((Double)x0);
    }

    static final long serialVersionUID = 1L;
    protected TDoubleSet _set;
}
