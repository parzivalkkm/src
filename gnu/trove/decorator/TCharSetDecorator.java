// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharSetDecorator.java

package gnu.trove.decorator;

import gnu.trove.iterator.TCharIterator;
import gnu.trove.set.TCharSet;
import java.io.*;
import java.util.*;

public class TCharSetDecorator extends AbstractSet
    implements Set, Externalizable
{

    public TCharSetDecorator()
    {
    }

    public TCharSetDecorator(TCharSet set)
    {
        _set = set;
    }

    public TCharSet getSet()
    {
        return _set;
    }

    public boolean add(Character value)
    {
        return value != null && _set.add(value.charValue());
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
                if(val instanceof Character)
                {
                    char v = ((Character)val).charValue();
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
        return (value instanceof Character) && _set.remove(((Character)value).charValue());
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public Character next()
            {
                return Character.valueOf(it.next());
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

            private final TCharIterator it;
            final TCharSetDecorator this$0;

            
            {
                this$0 = TCharSetDecorator.this;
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
        if(!(o instanceof Character))
            return false;
        else
            return _set.contains(((Character)o).charValue());
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        _set = (TCharSet)in.readObject();
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeObject(_set);
    }

    public volatile boolean add(Object x0)
    {
        return add((Character)x0);
    }

    static final long serialVersionUID = 1L;
    protected TCharSet _set;
}
