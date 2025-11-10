// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortSetDecorator.java

package gnu.trove.decorator;

import gnu.trove.iterator.TShortIterator;
import gnu.trove.set.TShortSet;
import java.io.*;
import java.util.*;

public class TShortSetDecorator extends AbstractSet
    implements Set, Externalizable
{

    public TShortSetDecorator()
    {
    }

    public TShortSetDecorator(TShortSet set)
    {
        _set = set;
    }

    public TShortSet getSet()
    {
        return _set;
    }

    public boolean add(Short value)
    {
        return value != null && _set.add(value.shortValue());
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
                if(val instanceof Short)
                {
                    short v = ((Short)val).shortValue();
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
        return (value instanceof Short) && _set.remove(((Short)value).shortValue());
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public Short next()
            {
                return Short.valueOf(it.next());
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

            private final TShortIterator it;
            final TShortSetDecorator this$0;

            
            {
                this$0 = TShortSetDecorator.this;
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
        if(!(o instanceof Short))
            return false;
        else
            return _set.contains(((Short)o).shortValue());
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        _set = (TShortSet)in.readObject();
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeObject(_set);
    }

    public volatile boolean add(Object x0)
    {
        return add((Short)x0);
    }

    static final long serialVersionUID = 1L;
    protected TShortSet _set;
}
