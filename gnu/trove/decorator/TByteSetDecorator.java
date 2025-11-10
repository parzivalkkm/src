// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteSetDecorator.java

package gnu.trove.decorator;

import gnu.trove.iterator.TByteIterator;
import gnu.trove.set.TByteSet;
import java.io.*;
import java.util.*;

public class TByteSetDecorator extends AbstractSet
    implements Set, Externalizable
{

    public TByteSetDecorator()
    {
    }

    public TByteSetDecorator(TByteSet set)
    {
        _set = set;
    }

    public TByteSet getSet()
    {
        return _set;
    }

    public boolean add(Byte value)
    {
        return value != null && _set.add(value.byteValue());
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
                if(val instanceof Byte)
                {
                    byte v = ((Byte)val).byteValue();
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
        return (value instanceof Byte) && _set.remove(((Byte)value).byteValue());
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public Byte next()
            {
                return Byte.valueOf(it.next());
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

            private final TByteIterator it;
            final TByteSetDecorator this$0;

            
            {
                this$0 = TByteSetDecorator.this;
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
        if(!(o instanceof Byte))
            return false;
        else
            return _set.contains(((Byte)o).byteValue());
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        _set = (TByteSet)in.readObject();
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeObject(_set);
    }

    public volatile boolean add(Object x0)
    {
        return add((Byte)x0);
    }

    static final long serialVersionUID = 1L;
    protected TByteSet _set;
}
