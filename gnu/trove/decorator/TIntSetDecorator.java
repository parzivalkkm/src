// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TIntSetDecorator.java

package gnu.trove.decorator;

import gnu.trove.iterator.TIntIterator;
import gnu.trove.set.TIntSet;
import java.io.*;
import java.util.*;

public class TIntSetDecorator extends AbstractSet
    implements Set, Externalizable
{

    public TIntSetDecorator()
    {
    }

    public TIntSetDecorator(TIntSet set)
    {
        _set = set;
    }

    public TIntSet getSet()
    {
        return _set;
    }

    public boolean add(Integer value)
    {
        return value != null && _set.add(value.intValue());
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
                if(val instanceof Integer)
                {
                    int v = ((Integer)val).intValue();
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
        return (value instanceof Integer) && _set.remove(((Integer)value).intValue());
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public Integer next()
            {
                return Integer.valueOf(it.next());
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

            private final TIntIterator it;
            final TIntSetDecorator this$0;

            
            {
                this$0 = TIntSetDecorator.this;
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
        if(!(o instanceof Integer))
            return false;
        else
            return _set.contains(((Integer)o).intValue());
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        _set = (TIntSet)in.readObject();
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeObject(_set);
    }

    public volatile boolean add(Object x0)
    {
        return add((Integer)x0);
    }

    static final long serialVersionUID = 1L;
    protected TIntSet _set;
}
